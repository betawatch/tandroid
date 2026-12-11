// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh5 implements au4, ud, ty7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ei5 b;

    public /* synthetic */ rh5(ei5 ei5Var, byte b) {
        this.a = b;
        this.b = ei5Var;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        int i = am.I0(kbdVar, false).d;
        ei5 ei5Var = this.b;
        ei5Var.n0 = i;
        m91 m91Var = ei5Var.G;
        if (m91Var != null) {
            m91Var.setPadding(0, 0, 0, i);
        }
        ei5Var.m0();
        ei5Var.k0();
        return kbd.b;
    }

    @Override // au4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.d0));
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        ei5 ei5Var = this.b;
        switch (b) {
            case 1:
                ei5Var.t0();
                break;
            default:
                ei5Var.finishFragment();
                break;
        }
    }
}
