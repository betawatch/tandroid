// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh5 implements cu4, vd, gz7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ei5 b;

    public /* synthetic */ rh5(ei5 ei5Var, byte b) {
        this.a = b;
        this.b = ei5Var;
    }

    @Override // cu4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.d0));
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        int i = bm.I0(sbdVar, false).d;
        ei5 ei5Var = this.b;
        ei5Var.n0 = i;
        m91 m91Var = ei5Var.G;
        if (m91Var != null) {
            m91Var.setPadding(0, 0, 0, i);
        }
        ei5Var.l0();
        ei5Var.j0();
        return sbd.b;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        ei5 ei5Var = this.b;
        switch (b) {
            case 1:
                ei5Var.s0();
                break;
            default:
                ei5Var.finishFragment();
                break;
        }
    }
}
