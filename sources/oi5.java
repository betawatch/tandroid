// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi5 implements pu4, vd, vz7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bj5 b;

    public /* synthetic */ oi5(bj5 bj5Var, byte b) {
        this.a = b;
        this.b = bj5Var;
    }

    @Override // pu4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.d0));
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        bj5 bj5Var = this.b;
        switch (b) {
            case 1:
                bj5Var.t0();
                break;
            default:
                bj5Var.finishFragment();
                break;
        }
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        int i = bm.I0(nddVar, false).d;
        bj5 bj5Var = this.b;
        bj5Var.n0 = i;
        p91 p91Var = bj5Var.G;
        if (p91Var != null) {
            p91Var.setPadding(0, 0, 0, i);
        }
        bj5Var.m0();
        bj5Var.k0();
        return ndd.b;
    }
}
