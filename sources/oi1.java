// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui1 b;

    public /* synthetic */ oi1(ui1 ui1Var, byte b) {
        this.a = b;
        this.b = ui1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ui1 ui1Var = this.b;
        switch (b) {
            case 0:
                ui1Var.h0(view);
                break;
            case 1:
                ui1Var.x.n(ui1Var.E != null, new li1(ui1Var, (byte) 2), new o1(ui1Var, (byte) 11), 0);
                ui1Var.L.H(0);
                ui1Var.L.K(43);
                ui1Var.n.d();
                break;
            case 2:
                if (!ui1Var.l0) {
                    ui1Var.l0();
                    break;
                } else if (ui1Var.c0) {
                    ui1Var.c0 = false;
                    ui1Var.n0();
                    break;
                }
                break;
            default:
                if (!ui1Var.c0) {
                    ui1Var.c0 = true;
                    ui1Var.n0();
                    break;
                }
                break;
        }
    }
}
