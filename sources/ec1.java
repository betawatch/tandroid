// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                ((qv4) obj).invoke(th);
                break;
            default:
                ((bs3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((qv4) obj).getClass().getSimpleName() + '@' + gc3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((bs3) obj) + ']';
        }
    }
}
