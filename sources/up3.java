// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class up3 implements vp3 {
    public final ScheduledFuture a;

    public up3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // vp3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
