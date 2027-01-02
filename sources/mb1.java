// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mb1 implements nb1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ mb1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nb1
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((ns4) obj).invoke(th);
                break;
            default:
                ((vp3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((ns4) obj).getClass().getSimpleName() + '@' + s83.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((vp3) obj) + ']';
        }
    }
}
