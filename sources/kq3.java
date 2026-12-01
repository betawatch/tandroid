// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kq3 implements lq3 {
    public final ScheduledFuture a;

    public kq3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // lq3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
