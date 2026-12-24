// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                ((aw4) obj).invoke(th);
                break;
            default:
                ((hs3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((aw4) obj).getClass().getSimpleName() + '@' + bc3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((hs3) obj) + ']';
        }
    }
}
