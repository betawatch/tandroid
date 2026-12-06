// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class kg2 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kg2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ar3) obj).b(runnable);
                break;
            case 1:
                ((oob) obj).e(runnable);
                break;
            case 2:
                ((w35) obj).post(runnable);
                break;
            case 3:
                dkc.X(((m27) obj).l, runnable);
                break;
            case 4:
                ((e37) obj).m0(runnable);
                break;
            case 5:
                ((g47) obj).R(runnable);
                break;
            case 6:
                ((uy9) obj).b.post(runnable);
                break;
            default:
                ((br3) obj).postRunnable(runnable);
                break;
        }
    }
}
