// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nd1 implements od1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ nd1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // od1
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((v05) obj).invoke(th);
                break;
            default:
                ((tv3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((v05) obj).getClass().getSimpleName() + '@' + he3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((tv3) obj) + ']';
        }
    }
}
