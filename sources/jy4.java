// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky4 b;

    public /* synthetic */ jy4(ky4 ky4Var, byte b) {
        this.a = b;
        this.b = ky4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ky4 ky4Var = this.b;
        switch (b) {
            case 0:
                if (ky4Var.d.N == ky4Var) {
                    ky4Var.d.d0 = false;
                    ky4Var.d.e0 = null;
                    ky4Var.d.h();
                    break;
                }
                break;
            default:
                if (ky4Var.d.N == ky4Var && !ky4Var.b) {
                    ky4Var.d.d0 = true;
                    Runnable runnable = ky4Var.d.e0;
                    ky4Var.d.e0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
