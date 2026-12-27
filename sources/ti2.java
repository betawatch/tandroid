// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ti2 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ti2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((iv3) obj).b(runnable);
                break;
            case 1:
                ((lb5) obj).post(runnable);
                break;
            case 2:
                ufe.c0(((ma7) obj).l, runnable);
                break;
            case 3:
                ((eb7) obj).m0(runnable);
                break;
            case 4:
                ((gc7) obj).R(runnable);
                break;
            case 5:
                ((m8a) obj).b.post(runnable);
                break;
            default:
                ((jv3) obj).postRunnable(runnable);
                break;
        }
    }
}
