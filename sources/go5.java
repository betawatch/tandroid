// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class go5 implements iz4, ve, v68 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ to5 b;

    public /* synthetic */ go5(to5 to5Var, byte b) {
        this.a = b;
        this.b = to5Var;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        int i = an.J0(h8fVar, false).d;
        to5 to5Var = this.b;
        to5Var.q0 = i;
        ya1 ya1Var = to5Var.J;
        if (ya1Var != null) {
            ya1Var.setPadding(0, 0, 0, i);
        }
        to5Var.t0();
        to5Var.r0();
        return h8f.b;
    }

    @Override // iz4
    public final void c(int i) {
        this.b.b.a(Math.min(i, r1.g0));
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        to5 to5Var = this.b;
        switch (b) {
            case 1:
                to5Var.A0();
                break;
            default:
                to5Var.finishFragment();
                break;
        }
    }
}
