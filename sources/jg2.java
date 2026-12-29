// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class jg2 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jg2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((js3) obj).b(runnable);
                break;
            case 1:
                ((k75) obj).post(runnable);
                break;
            case 2:
                lbf.c0(((l57) obj).l, runnable);
                break;
            case 3:
                ((d67) obj).m0(runnable);
                break;
            case 4:
                ((f77) obj).R(runnable);
                break;
            case 5:
                ((p1a) obj).b.post(runnable);
                break;
            default:
                ((ks3) obj).postRunnable(runnable);
                break;
        }
    }
}
