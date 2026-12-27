// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sv3 implements tv3 {
    public final ScheduledFuture a;

    public sv3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // tv3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
