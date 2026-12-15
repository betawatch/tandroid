// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cc6 implements bk, vd, owa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc6 b;

    public /* synthetic */ cc6(mc6 mc6Var, byte b) {
        this.a = b;
        this.b = mc6Var;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        this.b.b0(i);
    }

    @Override // owa
    public final void k(int i) {
        byte b = this.a;
        mc6 mc6Var = this.b;
        switch (b) {
            case 2:
                if (i >= mc6Var.P.size()) {
                    mc6Var.x.setText("");
                    break;
                } else {
                    mc6Var.x.setText(hi6.s(mc6Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                mc6Var.G.clearFocus();
                mc6Var.O = true;
                ArrayList arrayList = mc6Var.R;
                int size = arrayList.size();
                hc6 hc6Var = mc6Var.G;
                if (i < size) {
                    hc6Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    hc6Var.setText("");
                }
                mc6Var.O = false;
                break;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        mc6 mc6Var = this.b;
        mc6Var.T.a(mc6Var.e);
        mc6Var.finishFragment();
    }

    @Override // owa
    public final void p() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
