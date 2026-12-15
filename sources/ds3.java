// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ds3 implements es3 {
    public final ScheduledFuture a;

    public ds3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // es3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
