// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qp3 implements rp3 {
    public final ScheduledFuture a;

    public qp3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // rp3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
