// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj1 b;

    public /* synthetic */ gj1(pj1 pj1Var, byte b) {
        this.a = b;
        this.b = pj1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pj1 pj1Var = this.b;
        switch (b) {
            case 0:
                pj1Var.m0(true);
                break;
            case 1:
                pj1Var.y = null;
                pj1Var.E = null;
                pj1Var.m0 = null;
                pj1Var.n0 = null;
                pj1Var.p0 = null;
                pj1Var.o0 = null;
                pj1Var.q0 = 0.0d;
                pj1Var.j0(false, true);
                pj1Var.e.n(null, null, pj1Var.s, null);
                pj1Var.h.setAnimation(pj1Var.K);
                pj1Var.K.I(0);
                break;
            case 2:
                pj1Var.k0 = true;
                pj1Var.n0();
                break;
            case 3:
                pj1Var.m0(false);
                qkc qkcVar = pj1Var.u0;
                if (qkcVar != null) {
                    qkcVar.a(pj1Var, Long.valueOf(pj1Var.j0));
                    break;
                }
                break;
            case 4:
                pj1Var.m0(false);
                qkc qkcVar2 = pj1Var.u0;
                if (qkcVar2 != null) {
                    qkcVar2.a(pj1Var, Long.valueOf(pj1Var.j0));
                    break;
                }
                break;
            default:
                pj1Var.k0 = true;
                if (pj1Var.x.length() > 0) {
                    pj1Var.d0(pj1Var.x.getText().toString());
                }
                pj1Var.n0();
                break;
        }
    }
}
