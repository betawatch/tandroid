// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class jq3 implements kq3 {
    public final ScheduledFuture a;

    public jq3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // kq3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
