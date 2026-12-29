// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ts3 implements us3 {
    public final ScheduledFuture a;

    public ts3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // us3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
