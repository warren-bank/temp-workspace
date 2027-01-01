package com.github.warren_bank.exoplayer_airplay_receiver.exoplayer2.customizations;

public interface TextSynchronizer extends TimeSynchronizer {
  long getTextOffset();
  void setTextOffset(long value);
  void addTextOffset(long value);

  @Override
  default long getTimeOffset() {
    return getTextOffset();
  }

  @Override
  default void setTimeOffset(long value) {
    setTextOffset(value);
  }

  @Override
  default void addTimeOffset(long value) {
    addTextOffset(value);
  }
}
