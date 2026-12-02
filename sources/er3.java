// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
