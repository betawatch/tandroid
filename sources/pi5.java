// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi5 implements qu4, vd, wz7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cj5 b;

    public /* synthetic */ pi5(cj5 cj5Var, byte b) {
        this.a = b;
        this.b = cj5Var;
    }

    @Override // qu4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.d0));
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        cj5 cj5Var = this.b;
        switch (b) {
            case 1:
                cj5Var.t0();
                break;
            default:
                cj5Var.finishFragment();
                break;
        }
    }

    @Override // wz7
    public final pdd r1(View view, pdd pddVar) {
        int i = bm.I0(pddVar, false).d;
        cj5 cj5Var = this.b;
        cj5Var.n0 = i;
        p91 p91Var = cj5Var.G;
        if (p91Var != null) {
            p91Var.setPadding(0, 0, 0, i);
        }
        cj5Var.m0();
        cj5Var.k0();
        return pdd.b;
    }
}
