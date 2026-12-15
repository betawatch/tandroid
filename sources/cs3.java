// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cs3 implements ds3 {
    public final ScheduledFuture a;

    public cs3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // ds3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
