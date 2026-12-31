// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dr3 implements er3 {
    public final ScheduledFuture a;

    public dr3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // er3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
