// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
