// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
