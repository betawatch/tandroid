// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class er3 implements fr3 {
    public final ScheduledFuture a;

    public er3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // fr3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
