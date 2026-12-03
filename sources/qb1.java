// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class qb1 implements rb1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ qb1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rb1
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((mu4) obj).invoke(th);
                break;
            default:
                ((fr3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((mu4) obj).getClass().getSimpleName() + '@' + kb3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((fr3) obj) + ']';
        }
    }
}
