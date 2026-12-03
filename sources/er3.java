// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class er3 implements fr3 {
    public final ScheduledFuture a;

    public er3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // fr3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
