// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                ((aq3) obj).c(runnable);
                break;
            case 1:
                ((zlb) obj).e(runnable);
                break;
            case 2:
                ((n25) obj).post(runnable);
                break;
            case 3:
                jhc.X(((c17) obj).l, runnable);
                break;
            case 4:
                ((u17) obj).m0(runnable);
                break;
            case 5:
                ((w27) obj).R(runnable);
                break;
            case 6:
                ((lw9) obj).b.post(runnable);
                break;
            default:
                ((bq3) obj).postRunnable(runnable);
                break;
        }
    }
}
