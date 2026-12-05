// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug2 implements uj7, nd, id9, jd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh2 b;

    public /* synthetic */ ug2(rh2 rh2Var, byte b) {
        this.a = b;
        this.b = rh2Var;
    }

    @Override // jd9
    public final boolean c(int i, View view) {
        rh2 rh2Var = this.b;
        if (rh2Var.getParentActivity() != null) {
            yd9 adapter = rh2Var.c.getAdapter();
            nh2 nh2Var = rh2Var.a;
            if (adapter == nh2Var) {
                return rh2Var.i0(nh2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // id9
    public final boolean e0(View view) {
        return false;
    }

    @Override // id9
    public final void f(float f, float f2, int i, View view) {
        this.b.s0(i, view);
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        rh2 rh2Var = this.b;
        switch (b) {
            case 1:
                rh2Var.y0();
                break;
            default:
                rh2Var.finishFragment();
                break;
        }
    }

    @Override // uj7
    public final void run(long j) {
        this.b.t0(j);
    }

    @Override // id9
    public final void H(View view, float f, float f2) {
    }
}
