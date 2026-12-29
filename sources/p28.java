// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class p28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u28 b;

    public /* synthetic */ p28(u28 u28Var, byte b) {
        this.a = b;
        this.b = u28Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u28 u28Var = this.b;
        switch (b) {
            case 0:
                if (u28Var.j2) {
                    u28Var.j2 = false;
                    u28Var.b2.setLoading(false);
                    u28Var.W0();
                    break;
                }
                break;
            case 1:
                if (!u28Var.h2) {
                    u28Var.h2 = true;
                    u28Var.g2 = false;
                    u28Var.f2 = false;
                    u28Var.dismiss();
                    Runnable runnable = u28Var.q2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!u28Var.i2) {
                    u28Var.i2 = true;
                    Runnable runnable2 = u28Var.s2;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 2:
                u28Var.V0();
                break;
            default:
                u28Var.dismiss();
                break;
        }
    }
}
