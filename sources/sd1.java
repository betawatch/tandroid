// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sd1 implements td1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ sd1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // td1
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((a15) obj).invoke(th);
                break;
            default:
                ((yv3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((a15) obj).getClass().getSimpleName() + '@' + oe3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((yv3) obj) + ']';
        }
    }
}
