// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ng9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ch9 b;

    public /* synthetic */ ng9(ch9 ch9Var, byte b) {
        this.a = b;
        this.b = ch9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ch9 ch9Var = this.b;
        switch (b) {
            case 0:
                ch9Var.O0();
                break;
            case 1:
                if (ch9Var.O0 != 0) {
                    ch9Var.e0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (ch9Var.O0 != 1) {
                    ch9Var.l0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (ch9Var.O0 != 2) {
                    ch9Var.z0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                ch9Var.v0();
                break;
            case 5:
                ch9Var.E0(2147483646, 0, true);
                h77 h77Var = ch9Var.S0;
                if (h77Var != null) {
                    h77Var.f(false);
                    ch9Var.S0 = null;
                    break;
                }
                break;
            default:
                ch9Var.E0(0, 0, false);
                h77 h77Var2 = ch9Var.S0;
                if (h77Var2 != null) {
                    h77Var2.f(true);
                    ch9Var.S0 = null;
                    break;
                }
                break;
        }
    }
}
