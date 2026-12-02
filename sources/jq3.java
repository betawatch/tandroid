// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
