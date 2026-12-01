// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o86 implements gj, ed, yra {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y86 b;

    public /* synthetic */ o86(y86 y86Var, byte b) {
        this.a = b;
        this.b = y86Var;
    }

    @Override // yra
    public final void l(int i) {
        byte b = this.a;
        y86 y86Var = this.b;
        switch (b) {
            case 2:
                if (i >= y86Var.P.size()) {
                    y86Var.x.setText("");
                    break;
                } else {
                    y86Var.x.setText(ue6.s(y86Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                y86Var.G.clearFocus();
                y86Var.O = true;
                ArrayList arrayList = y86Var.R;
                int size = arrayList.size();
                t86 t86Var = y86Var.G;
                if (i < size) {
                    t86Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    t86Var.setText("");
                }
                y86Var.O = false;
                break;
        }
    }

    @Override // yra
    public final void n() {
        byte b = this.a;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        y86 y86Var = this.b;
        y86Var.T.a(y86Var.e);
        y86Var.finishFragment();
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        this.b.a0(i);
    }

    private final void a() {
    }

    private final void b() {
    }
}
