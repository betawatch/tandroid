// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ec1 implements fc1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ ec1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fc1
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((vv4) obj).invoke(th);
                break;
            default:
                ((es3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((vv4) obj).getClass().getSimpleName() + '@' + gc3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((es3) obj) + ']';
        }
    }
}
