// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class dj2 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dj2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pv3) obj).b(runnable);
                break;
            case 1:
                ((sb5) obj).post(runnable);
                break;
            case 2:
                ayc.c0(((ib7) obj).l, runnable);
                break;
            case 3:
                ((ac7) obj).m0(runnable);
                break;
            case 4:
                ((cd7) obj).R(runnable);
                break;
            case 5:
                ((s9a) obj).b.post(runnable);
                break;
            default:
                ((qv3) obj).postRunnable(runnable);
                break;
        }
    }
}
