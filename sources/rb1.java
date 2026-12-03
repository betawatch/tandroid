// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                ((nu4) obj).invoke(th);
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
                return "CancelHandler.UserSupplied[" + ((nu4) obj).getClass().getSimpleName() + '@' + lb3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((gr3) obj) + ']';
        }
    }
}
