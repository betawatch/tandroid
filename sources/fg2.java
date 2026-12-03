// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class fg2 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fg2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((uq3) obj).c(runnable);
                break;
            case 1:
                ((smb) obj).e(runnable);
                break;
            case 2:
                ((g35) obj).post(runnable);
                break;
            case 3:
                gic.X(((u17) obj).l, runnable);
                break;
            case 4:
                ((m27) obj).m0(runnable);
                break;
            case 5:
                ((o37) obj).R(runnable);
                break;
            case 6:
                ((ax9) obj).b.post(runnable);
                break;
            default:
                ((vq3) obj).postRunnable(runnable);
                break;
        }
    }
}
