// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k28 b;

    public /* synthetic */ g28(k28 k28Var, byte b) {
        this.a = b;
        this.b = k28Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k28 k28Var = this.b;
        switch (b) {
            case 0:
                if (k28Var.g2) {
                    k28Var.g2 = false;
                    k28Var.Y1.setLoading(false);
                    k28Var.W0();
                    break;
                }
                break;
            case 1:
                if (!k28Var.e2) {
                    k28Var.e2 = true;
                    k28Var.d2 = false;
                    k28Var.c2 = false;
                    k28Var.dismiss();
                    Runnable runnable = k28Var.n2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!k28Var.f2) {
                    k28Var.f2 = true;
                    Runnable runnable2 = k28Var.p2;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 2:
                k28Var.V0();
                break;
            default:
                k28Var.dismiss();
                break;
        }
    }
}
