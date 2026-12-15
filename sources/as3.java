// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class as3 implements bs3 {
    public final ScheduledFuture a;

    public as3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // bs3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
