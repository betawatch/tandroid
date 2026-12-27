// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tv3 implements uv3 {
    public final ScheduledFuture a;

    public tv3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // uv3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
