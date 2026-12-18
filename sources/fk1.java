// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk1 b;

    public /* synthetic */ fk1(mk1 mk1Var, byte b) {
        this.a = b;
        this.b = mk1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 1;
        mk1 mk1Var = this.b;
        switch (b) {
            case 0:
                mk1Var.m0(view);
                break;
            case 1:
                mk1Var.w.n(mk1Var.y != null, new dk1(mk1Var, b2), new n1(mk1Var, (byte) 11), 0);
                mk1Var.N.I(0);
                mk1Var.N.L(43);
                mk1Var.h.d();
                break;
            case 2:
                if (!mk1Var.n0) {
                    mk1Var.r0();
                    break;
                } else if (mk1Var.e0) {
                    mk1Var.e0 = false;
                    mk1Var.t0();
                    break;
                }
                break;
            default:
                if (!mk1Var.e0) {
                    mk1Var.e0 = true;
                    mk1Var.t0();
                    break;
                }
                break;
        }
    }
}
