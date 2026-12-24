// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class gs3 implements hs3 {
    public final ScheduledFuture a;

    public gs3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // hs3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
