// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uk1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ el1 b;

    public /* synthetic */ uk1(el1 el1Var, byte b) {
        this.a = b;
        this.b = el1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        el1 el1Var = this.b;
        switch (b) {
            case 0:
                el1Var.t0(true);
                break;
            case 1:
                el1Var.y = null;
                el1Var.H = null;
                el1Var.p0 = null;
                el1Var.q0 = null;
                el1Var.s0 = null;
                el1Var.r0 = null;
                el1Var.t0 = 0.0d;
                el1Var.q0(false, true);
                el1Var.e.m(null, null, el1Var.s, null);
                el1Var.h.setAnimation(el1Var.N);
                el1Var.N.I(0);
                break;
            case 2:
                el1Var.n0 = true;
                el1Var.u0();
                break;
            case 3:
                el1Var.t0(false);
                xfe xfeVar = el1Var.x0;
                if (xfeVar != null) {
                    xfeVar.a(el1Var, Long.valueOf(el1Var.m0));
                    break;
                }
                break;
            case 4:
                el1Var.t0(false);
                xfe xfeVar2 = el1Var.x0;
                if (xfeVar2 != null) {
                    xfeVar2.a(el1Var, Long.valueOf(el1Var.m0));
                    break;
                }
                break;
            default:
                el1Var.n0 = true;
                if (el1Var.x.length() > 0) {
                    el1Var.k0(el1Var.x.getText().toString());
                }
                el1Var.u0();
                break;
        }
    }
}
