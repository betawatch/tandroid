// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rb1 implements sb1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ rb1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sb1
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((vu4) obj).invoke(th);
                break;
            default:
                ((gr3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((vu4) obj).getClass().getSimpleName() + '@' + kb3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((gr3) obj) + ']';
        }
    }
}
