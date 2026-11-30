// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                ((ws4) obj).invoke(th);
                break;
            default:
                ((rp3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((ws4) obj).getClass().getSimpleName() + '@' + x93.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((rp3) obj) + ']';
        }
    }
}
