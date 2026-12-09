// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class nr3 implements or3 {
    public final ScheduledFuture a;

    public nr3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // or3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
