// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mr3 implements nr3 {
    public final ScheduledFuture a;

    public mr3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // nr3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
