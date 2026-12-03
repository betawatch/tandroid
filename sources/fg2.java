// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                ((tmb) obj).e(runnable);
                break;
            case 2:
                ((h35) obj).post(runnable);
                break;
            case 3:
                hic.X(((v17) obj).l, runnable);
                break;
            case 4:
                ((n27) obj).m0(runnable);
                break;
            case 5:
                ((p37) obj).R(runnable);
                break;
            case 6:
                ((bx9) obj).b.post(runnable);
                break;
            default:
                ((vq3) obj).postRunnable(runnable);
                break;
        }
    }
}
