// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ce2 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ce2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((kp3) obj).b(runnable);
                break;
            case 1:
                ((u25) obj).post(runnable);
                break;
            case 2:
                ojf.c0(((gz6) obj).l, runnable);
                break;
            case 3:
                ((yz6) obj).m0(runnable);
                break;
            case 4:
                ((a17) obj).R(runnable);
                break;
            case 5:
                ((ir9) obj).b.post(runnable);
                break;
            default:
                ((lp3) obj).postRunnable(runnable);
                break;
        }
    }
}
