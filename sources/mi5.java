// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi5 implements nu4, vd, sz7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zi5 b;

    public /* synthetic */ mi5(zi5 zi5Var, byte b) {
        this.a = b;
        this.b = zi5Var;
    }

    @Override // nu4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.d0));
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        zi5 zi5Var = this.b;
        switch (b) {
            case 1:
                zi5Var.t0();
                break;
            default:
                zi5Var.finishFragment();
                break;
        }
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        int i = bm.I0(eddVar, false).d;
        zi5 zi5Var = this.b;
        zi5Var.n0 = i;
        p91 p91Var = zi5Var.G;
        if (p91Var != null) {
            p91Var.setPadding(0, 0, 0, i);
        }
        zi5Var.m0();
        zi5Var.k0();
        return edd.b;
    }
}
