// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class su3 implements tu3 {
    public final ScheduledFuture a;

    public su3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // tu3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
