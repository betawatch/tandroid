// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ud1 implements vd1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ ud1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vd1
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((c15) obj).invoke(th);
                break;
            default:
                ((aw3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((c15) obj).getClass().getSimpleName() + '@' + qe3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((aw3) obj) + ']';
        }
    }
}
