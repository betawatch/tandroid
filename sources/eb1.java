// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class eb1 implements fb1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ eb1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fb1
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((st4) obj).invoke(th);
                break;
            default:
                ((kq3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((st4) obj).getClass().getSimpleName() + '@' + ra3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((kq3) obj) + ']';
        }
    }
}
