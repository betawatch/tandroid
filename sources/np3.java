// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class np3 implements op3 {
    public final ScheduledFuture a;

    public np3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // op3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
