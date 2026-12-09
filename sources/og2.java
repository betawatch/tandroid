// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class og2 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ og2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dr3) obj).b(runnable);
                break;
            case 1:
                ((kpb) obj).e(runnable);
                break;
            case 2:
                ((b55) obj).post(runnable);
                break;
            case 3:
                wkc.X(((q37) obj).l, runnable);
                break;
            case 4:
                ((i47) obj).m0(runnable);
                break;
            case 5:
                ((k57) obj).R(runnable);
                break;
            case 6:
                ((pz9) obj).b.post(runnable);
                break;
            default:
                ((er3) obj).postRunnable(runnable);
                break;
        }
    }
}
