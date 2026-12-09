// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bc1 implements cc1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ bc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cc1
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((fv4) obj).invoke(th);
                break;
            default:
                ((or3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((fv4) obj).getClass().getSimpleName() + '@' + ub3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((or3) obj) + ']';
        }
    }
}
