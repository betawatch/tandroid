// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
