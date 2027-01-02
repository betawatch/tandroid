// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe5 b;

    public /* synthetic */ fe5(qe5 qe5Var, byte b) {
        this.a = b;
        this.b = qe5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qe5 qe5Var = this.b;
        switch (b) {
            case 0:
                qe5Var.b0 = null;
                qe5Var.d0.b();
                qe5Var.h.b();
                qe5Var.u0();
                qe5Var.E0();
                qe5Var.F0();
                break;
            case 1:
                qe5Var.f.r.clearFocus();
                qe5Var.f.r.requestFocus();
                pm.J3(qe5Var.f.r);
                break;
            case 2:
                qe5Var.A0();
                break;
            case 3:
                qe5Var.z0(qe5Var.w0());
                break;
            default:
                qe5Var.z0(qe5Var.w0());
                break;
        }
    }
}
