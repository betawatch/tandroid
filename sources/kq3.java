// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class kq3 implements lq3 {
    public final ScheduledFuture a;

    public kq3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // lq3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
