// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ss3 implements ts3 {
    public final ScheduledFuture a;

    public ss3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // ts3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
