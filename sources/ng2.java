// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ng2 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ng2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((cr3) obj).b(runnable);
                break;
            case 1:
                ((gpb) obj).e(runnable);
                break;
            case 2:
                ((b55) obj).post(runnable);
                break;
            case 3:
                nkc.X(((e37) obj).l, runnable);
                break;
            case 4:
                ((w37) obj).m0(runnable);
                break;
            case 5:
                ((y47) obj).R(runnable);
                break;
            case 6:
                ((gz9) obj).b.post(runnable);
                break;
            default:
                ((dr3) obj).postRunnable(runnable);
                break;
        }
    }
}
