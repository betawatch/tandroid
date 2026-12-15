package org.webrtc;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public class TimestampAligner {
    private final NativeLifecycleLock lifecycleLock;

    /* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        this.lifecycleLock.dispose(new irb((byte) 22));
    }

    public long translateTimestamp(long j) {
        return ((Long) this.lifecycleLock.call(new p50((byte) 6, j))).longValue();
    }

    @Deprecated
    public TimestampAligner() {
        this(Environment.builder().build());
    }
}
