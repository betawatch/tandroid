// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn5 implements ly4, wd, i68 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn5 b;

    public /* synthetic */ kn5(xn5 xn5Var, byte b) {
        this.a = b;
        this.b = xn5Var;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        int i = cm.I0(codVar, false).d;
        xn5 xn5Var = this.b;
        xn5Var.q0 = i;
        ga1 ga1Var = xn5Var.J;
        if (ga1Var != null) {
            ga1Var.setPadding(0, 0, 0, i);
        }
        xn5Var.s0();
        xn5Var.q0();
        return cod.b;
    }

    @Override // ly4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.g0));
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        xn5 xn5Var = this.b;
        switch (b) {
            case 1:
                xn5Var.A0();
                break;
            default:
                xn5Var.finishFragment();
                break;
        }
    }
}
