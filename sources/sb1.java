// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
                ((hu4) obj).invoke(th);
                break;
            default:
                ((er3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((hu4) obj).getClass().getSimpleName() + '@' + x93.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((er3) obj) + ']';
        }
    }
}
