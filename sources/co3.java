// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo3 b;

    public /* synthetic */ co3(mo3 mo3Var, byte b) {
        this.a = b;
        this.b = mo3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mo3 mo3Var = this.b;
        switch (b) {
            case 0:
                lk4 lk4Var = mo3Var.B0;
                if (lk4Var != null) {
                    ((sj3) lk4Var).h(false, null, mo3Var.z0, mo3Var.A0);
                    break;
                }
                break;
            default:
                mo3Var.c = jo3.d;
                mo3Var.J.clear();
                int i = mo3Var.G0;
                if (i >= 0 && i < mo3Var.b()) {
                    mo3Var.g(mo3Var.G0);
                }
                mo3Var.P();
                break;
        }
    }
}
