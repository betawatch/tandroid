// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hc1 implements ic1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ hc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ic1
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((xw4) obj).invoke(th);
                break;
            default:
                ((us3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((xw4) obj).getClass().getSimpleName() + '@' + mb3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((us3) obj) + ']';
        }
    }
}
