// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg5 implements tt4, nd, ux7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug5 b;

    public /* synthetic */ hg5(ug5 ug5Var, byte b) {
        this.a = b;
        this.b = ug5Var;
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        int i = pl.I0(tadVar, false).d;
        ug5 ug5Var = this.b;
        ug5Var.n0 = i;
        b91 b91Var = ug5Var.G;
        if (b91Var != null) {
            b91Var.setPadding(0, 0, 0, i);
        }
        ug5Var.l0();
        ug5Var.j0();
        return tad.b;
    }

    @Override // tt4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.d0));
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        ug5 ug5Var = this.b;
        switch (b) {
            case 1:
                ug5Var.s0();
                break;
            default:
                ug5Var.finishFragment();
                break;
        }
    }
}
