// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ig2 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ig2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((is3) obj).b(runnable);
                break;
            case 1:
                ((j75) obj).post(runnable);
                break;
            case 2:
                t7f.c0(((d47) obj).l, runnable);
                break;
            case 3:
                ((v47) obj).m0(runnable);
                break;
            case 4:
                ((x57) obj).R(runnable);
                break;
            case 5:
                ((wz9) obj).b.post(runnable);
                break;
            default:
                ((js3) obj).postRunnable(runnable);
                break;
        }
    }
}
