// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kr3 implements lr3 {
    public final ScheduledFuture a;

    public kr3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // lr3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
