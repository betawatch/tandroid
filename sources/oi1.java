// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi1 b;

    public /* synthetic */ oi1(xi1 xi1Var, byte b) {
        this.a = b;
        this.b = xi1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xi1 xi1Var = this.b;
        switch (b) {
            case 0:
                xi1Var.y = null;
                xi1Var.H = null;
                xi1Var.p0 = null;
                xi1Var.q0 = null;
                xi1Var.s0 = null;
                xi1Var.r0 = null;
                xi1Var.t0 = 0.0d;
                xi1Var.p0(false, true);
                xi1Var.e.m(null, null, xi1Var.s, null);
                xi1Var.h.setAnimation(xi1Var.N);
                xi1Var.N.I(0);
                break;
            case 1:
                xi1Var.n0 = true;
                xi1Var.u0();
                break;
            case 2:
                xi1Var.t0(false);
                qjf qjfVar = xi1Var.x0;
                if (qjfVar != null) {
                    qjfVar.a(xi1Var, Long.valueOf(xi1Var.m0));
                    break;
                }
                break;
            case 3:
                xi1Var.t0(false);
                qjf qjfVar2 = xi1Var.x0;
                if (qjfVar2 != null) {
                    qjfVar2.a(xi1Var, Long.valueOf(xi1Var.m0));
                    break;
                }
                break;
            case 4:
                xi1Var.t0(true);
                break;
            default:
                xi1Var.n0 = true;
                if (xi1Var.x.length() > 0) {
                    xi1Var.i0(xi1Var.x.getText().toString());
                }
                xi1Var.u0();
                break;
        }
    }
}
