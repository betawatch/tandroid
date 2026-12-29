// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class uf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zf4 b;

    public /* synthetic */ uf4(zf4 zf4Var, byte b) {
        this.a = b;
        this.b = zf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zf4 zf4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = zf4Var.m;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = zf4Var.m;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
