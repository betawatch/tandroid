// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                ((tv4) obj).invoke(th);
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
                return "CancelHandler.UserSupplied[" + ((tv4) obj).getClass().getSimpleName() + '@' + gc3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((es3) obj) + ']';
        }
    }
}
