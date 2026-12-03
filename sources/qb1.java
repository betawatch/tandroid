// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                ((lu4) obj).invoke(th);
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
                return "CancelHandler.UserSupplied[" + ((lu4) obj).getClass().getSimpleName() + '@' + kb3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((fr3) obj) + ']';
        }
    }
}
