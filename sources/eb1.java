// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class eb1 implements fb1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ eb1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fb1
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((tt4) obj).invoke(th);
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
                return "CancelHandler.UserSupplied[" + ((tt4) obj).getClass().getSimpleName() + '@' + ra3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((lq3) obj) + ']';
        }
    }
}
