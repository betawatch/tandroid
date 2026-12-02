// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
