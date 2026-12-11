// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                ((dv4) obj).invoke(th);
                break;
            default:
                ((nr3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((dv4) obj).getClass().getSimpleName() + '@' + sb3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((nr3) obj) + ']';
        }
    }
}
