// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
