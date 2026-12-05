// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                ((vq3) obj).b(runnable);
                break;
            case 1:
                ((gob) obj).e(runnable);
                break;
            case 2:
                ((q35) obj).post(runnable);
                break;
            case 3:
                wjc.X(((g27) obj).l, runnable);
                break;
            case 4:
                ((y27) obj).m0(runnable);
                break;
            case 5:
                ((a47) obj).R(runnable);
                break;
            case 6:
                ((jy9) obj).b.post(runnable);
                break;
            default:
                ((wq3) obj).postRunnable(runnable);
                break;
        }
    }
}
