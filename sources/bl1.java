// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ll1 b;

    public /* synthetic */ bl1(ll1 ll1Var, byte b) {
        this.a = b;
        this.b = ll1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ll1 ll1Var = this.b;
        switch (b) {
            case 0:
                ll1Var.s0(true);
                break;
            case 1:
                ll1Var.y = null;
                ll1Var.H = null;
                ll1Var.p0 = null;
                ll1Var.q0 = null;
                ll1Var.s0 = null;
                ll1Var.r0 = null;
                ll1Var.t0 = 0.0d;
                ll1Var.p0(false, true);
                ll1Var.e.m(null, null, ll1Var.s, null);
                ll1Var.h.setAnimation(ll1Var.N);
                ll1Var.N.I(0);
                break;
            case 2:
                ll1Var.n0 = true;
                ll1Var.t0();
                break;
            case 3:
                ll1Var.s0(false);
                dyc dycVar = ll1Var.x0;
                if (dycVar != null) {
                    dycVar.a(ll1Var, Long.valueOf(ll1Var.m0));
                    break;
                }
                break;
            case 4:
                ll1Var.s0(false);
                dyc dycVar2 = ll1Var.x0;
                if (dycVar2 != null) {
                    dycVar2.a(ll1Var, Long.valueOf(ll1Var.m0));
                    break;
                }
                break;
            default:
                ll1Var.n0 = true;
                if (ll1Var.x.length() > 0) {
                    ll1Var.j0(ll1Var.x.getText().toString());
                }
                ll1Var.t0();
                break;
        }
    }
}
