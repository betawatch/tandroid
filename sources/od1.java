// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class od1 implements pd1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ od1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pd1
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((w05) obj).invoke(th);
                break;
            default:
                ((uv3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((w05) obj).getClass().getSimpleName() + '@' + ie3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((uv3) obj) + ']';
        }
    }
}
