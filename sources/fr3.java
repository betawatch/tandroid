// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class fr3 implements gr3 {
    public final ScheduledFuture a;

    public fr3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // gr3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
