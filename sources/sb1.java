// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sb1 implements tb1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ sb1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // tb1
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((ws4) obj).invoke(th);
                break;
            default:
                ((lq3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((ws4) obj).getClass().getSimpleName() + '@' + ta3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((lq3) obj) + ']';
        }
    }
}
