// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class sf2 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sf2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((zp3) obj).c(runnable);
                break;
            case 1:
                ((amb) obj).e(runnable);
                break;
            case 2:
                ((m25) obj).post(runnable);
                break;
            case 3:
                mhc.X(((b17) obj).l, runnable);
                break;
            case 4:
                ((t17) obj).m0(runnable);
                break;
            case 5:
                ((v27) obj).R(runnable);
                break;
            case 6:
                ((mw9) obj).b.post(runnable);
                break;
            default:
                ((aq3) obj).postRunnable(runnable);
                break;
        }
    }
}
