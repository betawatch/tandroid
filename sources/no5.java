// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class no5 implements nz4, we, a78 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap5 b;

    public /* synthetic */ no5(ap5 ap5Var, byte b) {
        this.a = b;
        this.b = ap5Var;
    }

    @Override // nz4
    public final void c(int i) {
        this.b.b.a(Math.min(i, r1.g0));
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        ap5 ap5Var = this.b;
        switch (b) {
            case 1:
                ap5Var.A0();
                break;
            default:
                ap5Var.finishFragment();
                break;
        }
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        int i = cn.J0(ipdVar, false).d;
        ap5 ap5Var = this.b;
        ap5Var.q0 = i;
        db1 db1Var = ap5Var.J;
        if (db1Var != null) {
            db1Var.setPadding(0, 0, 0, i);
        }
        ap5Var.s0();
        ap5Var.q0();
        return ipd.b;
    }
}
