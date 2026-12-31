// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg5 b;

    public /* synthetic */ bg5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 0:
                mg5Var.b0 = null;
                mg5Var.d0.b();
                mg5Var.h.b();
                mg5Var.t0();
                mg5Var.D0();
                mg5Var.E0();
                break;
            case 1:
                mg5Var.f.r.clearFocus();
                mg5Var.f.r.requestFocus();
                pm.J3(mg5Var.f.r);
                break;
            case 2:
                mg5Var.z0();
                break;
            case 3:
                mg5Var.y0(mg5Var.v0());
                break;
            default:
                mg5Var.y0(mg5Var.v0());
                break;
        }
    }
}
