// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi1 b;

    public /* synthetic */ ri1(xi1 xi1Var, byte b) {
        this.a = b;
        this.b = xi1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        xi1 xi1Var = this.b;
        switch (b) {
            case 0:
                xi1Var.l0(view);
                break;
            case 1:
                xi1Var.w.n(xi1Var.y != null, new oi1(xi1Var, (byte) 0), new n1(xi1Var, (byte) 11), 0);
                xi1Var.N.I(0);
                xi1Var.N.L(43);
                xi1Var.h.d();
                break;
            case 2:
                if (!xi1Var.n0) {
                    xi1Var.s0();
                    break;
                } else if (xi1Var.e0) {
                    xi1Var.e0 = false;
                    xi1Var.u0();
                    break;
                }
                break;
            default:
                if (!xi1Var.e0) {
                    xi1Var.e0 = true;
                    xi1Var.u0();
                    break;
                }
                break;
        }
    }
}
