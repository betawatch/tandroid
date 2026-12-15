// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                ((sv4) obj).invoke(th);
                break;
            default:
                ((ds3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((sv4) obj).getClass().getSimpleName() + '@' + gc3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((ds3) obj) + ']';
        }
    }
}
