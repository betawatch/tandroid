package org.telegram.messenger.video;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class AudioConversions {
    private static final int BYTES_PER_SAMPLE_PER_CHANNEL = 2;
    private static final int BYTES_PER_SHORT = 2;
    private static final long MICROSECONDS_PER_SECOND = 1000000;

    public static long bytesToUs(int i, int i2, int i3) {
        return (i * MICROSECONDS_PER_SECOND) / ((i2 << 1) * i3);
    }

    public static long shortsToUs(int i, int i2, int i3) {
        return bytesToUs(i << 1, i2, i3);
    }

    public static int usToBytes(long j, int i, int i2) {
        return (int) Math.ceil((j * ((i << 1) * i2)) / 1000000.0d);
    }

    public static int usToShorts(long j, int i, int i2) {
        return usToBytes(j, i, i2) / 2;
    }
}
