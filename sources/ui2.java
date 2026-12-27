// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ui2 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ui2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((jv3) obj).b(runnable);
                break;
            case 1:
                ((mb5) obj).post(runnable);
                break;
            case 2:
                ghe.c0(((ab7) obj).l, runnable);
                break;
            case 3:
                ((sb7) obj).m0(runnable);
                break;
            case 4:
                ((uc7) obj).R(runnable);
                break;
            case 5:
                ((l9a) obj).b.post(runnable);
                break;
            default:
                ((kv3) obj).postRunnable(runnable);
                break;
        }
    }
}
