package org.webrtc;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public class TimestampAligner {
    private final NativeLifecycleLock lifecycleLock;

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
    interface Natives {
        long createTimestampAligner(long j);

        void releaseTimestampAligner(long j);

        long translateTimestamp(long j, long j2);
    }

    public TimestampAligner(Environment environment) {
        this.lifecycleLock = new NativeLifecycleLock("TimestampAligner", TimestampAlignerJni.get().createTimestampAligner(environment.ref()));
    }

    @Deprecated
    public static long getRtcTimeNanos() {
        return Environment.builder().build().getCurrentTimeNanos();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$dispose$1(long j) {
        TimestampAlignerJni.get().releaseTimestampAligner(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$translateTimestamp$0(long j, long j2) {
        return Long.valueOf(TimestampAlignerJni.get().translateTimestamp(j2, j));
    }

    public void dispose() {
        this.lifecycleLock.dispose(new zwd((byte) 0));
    }

    public long translateTimestamp(long j) {
        return ((Long) this.lifecycleLock.call(new y60((byte) 6, j))).longValue();
    }

    @Deprecated
    public TimestampAligner() {
        this(Environment.builder().build());
    }
}
