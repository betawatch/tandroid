// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class gg2 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gg2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vq3) obj).b(runnable);
                break;
            case 1:
                ((tmb) obj).e(runnable);
                break;
            case 2:
                ((i35) obj).post(runnable);
                break;
            case 3:
                hic.X(((w17) obj).l, runnable);
                break;
            case 4:
                ((o27) obj).m0(runnable);
                break;
            case 5:
                ((q37) obj).R(runnable);
                break;
            case 6:
                ((bx9) obj).b.post(runnable);
                break;
            default:
                ((wq3) obj).postRunnable(runnable);
                break;
        }
    }
}
