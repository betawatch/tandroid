// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class qb1 implements rb1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ qb1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rb1
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((mu4) obj).invoke(th);
                break;
            default:
                ((fr3) obj).dispose();
                break;
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) obj) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((mu4) obj).getClass().getSimpleName() + '@' + kb3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((fr3) obj) + ']';
        }
    }
}
