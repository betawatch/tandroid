// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v78 b;

    public /* synthetic */ r78(v78 v78Var, byte b) {
        this.a = b;
        this.b = v78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v78 v78Var = this.b;
        switch (b) {
            case 0:
                if (v78Var.j2) {
                    v78Var.j2 = false;
                    v78Var.b2.setLoading(false);
                    v78Var.W0();
                    break;
                }
                break;
            case 1:
                if (!v78Var.h2) {
                    v78Var.h2 = true;
                    v78Var.g2 = false;
                    v78Var.f2 = false;
                    v78Var.dismiss();
                    Runnable runnable = v78Var.q2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!v78Var.i2) {
                    v78Var.i2 = true;
                    Runnable runnable2 = v78Var.s2;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 2:
                v78Var.V0();
                break;
            default:
                v78Var.dismiss();
                break;
        }
    }
}
