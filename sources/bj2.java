// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class bj2 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bj2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((nv3) obj).b(runnable);
                break;
            case 1:
                ((pb5) obj).post(runnable);
                break;
            case 2:
                swc.c0(((ta7) obj).l, runnable);
                break;
            case 3:
                ((lb7) obj).m0(runnable);
                break;
            case 4:
                ((nc7) obj).R(runnable);
                break;
            case 5:
                ((s8a) obj).b.post(runnable);
                break;
            default:
                ((ov3) obj).postRunnable(runnable);
                break;
        }
    }
}
