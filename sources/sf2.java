// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
