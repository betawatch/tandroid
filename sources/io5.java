// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io5 implements jz4, ve, s78 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vo5 b;

    public /* synthetic */ io5(vo5 vo5Var, byte b) {
        this.a = b;
        this.b = vo5Var;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        int i = an.J0(w9fVar, false).d;
        vo5 vo5Var = this.b;
        vo5Var.q0 = i;
        za1 za1Var = vo5Var.J;
        if (za1Var != null) {
            za1Var.setPadding(0, 0, 0, i);
        }
        vo5Var.t0();
        vo5Var.r0();
        return w9f.b;
    }

    @Override // jz4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.g0));
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        vo5 vo5Var = this.b;
        switch (b) {
            case 1:
                vo5Var.A0();
                break;
            default:
                vo5Var.finishFragment();
                break;
        }
    }
}
