// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class sa1 implements ta1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ sa1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ta1
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((rs4) obj).invoke(th);
                break;
            default:
                ((op3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((rs4) obj).getClass().getSimpleName() + '@' + u93.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((op3) obj) + ']';
        }
    }
}
