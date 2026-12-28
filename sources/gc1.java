// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gc1 implements hc1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ gc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hc1
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((ww4) obj).invoke(th);
                break;
            default:
                ((ts3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((ww4) obj).getClass().getSimpleName() + '@' + lb3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((ts3) obj) + ']';
        }
    }
}
