// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sj1 b;

    public /* synthetic */ jj1(sj1 sj1Var, byte b) {
        this.a = b;
        this.b = sj1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sj1 sj1Var = this.b;
        switch (b) {
            case 0:
                sj1Var.m0(true);
                break;
            case 1:
                sj1Var.y = null;
                sj1Var.E = null;
                sj1Var.m0 = null;
                sj1Var.n0 = null;
                sj1Var.p0 = null;
                sj1Var.o0 = null;
                sj1Var.q0 = 0.0d;
                sj1Var.j0(false, true);
                sj1Var.e.n(null, null, sj1Var.s, null);
                sj1Var.h.setAnimation(sj1Var.K);
                sj1Var.K.I(0);
                break;
            case 2:
                sj1Var.k0 = true;
                sj1Var.n0();
                break;
            case 3:
                sj1Var.m0(false);
                vmc vmcVar = sj1Var.u0;
                if (vmcVar != null) {
                    vmcVar.a(sj1Var, Long.valueOf(sj1Var.j0));
                    break;
                }
                break;
            case 4:
                sj1Var.m0(false);
                vmc vmcVar2 = sj1Var.u0;
                if (vmcVar2 != null) {
                    vmcVar2.a(sj1Var, Long.valueOf(sj1Var.j0));
                    break;
                }
                break;
            default:
                sj1Var.k0 = true;
                if (sj1Var.x.length() > 0) {
                    sj1Var.d0(sj1Var.x.getText().toString());
                }
                sj1Var.n0();
                break;
        }
    }
}
