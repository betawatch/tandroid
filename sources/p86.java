// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p86 implements gj, ed, xra {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z86 b;

    public /* synthetic */ p86(z86 z86Var, byte b) {
        this.a = b;
        this.b = z86Var;
    }

    @Override // xra
    public final void j(int i) {
        byte b = this.a;
        z86 z86Var = this.b;
        switch (b) {
            case 2:
                if (i >= z86Var.P.size()) {
                    z86Var.x.setText("");
                    break;
                } else {
                    z86Var.x.setText(ve6.s(z86Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                z86Var.G.clearFocus();
                z86Var.O = true;
                ArrayList arrayList = z86Var.R;
                int size = arrayList.size();
                u86 u86Var = z86Var.G;
                if (i < size) {
                    u86Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    u86Var.setText("");
                }
                z86Var.O = false;
                break;
        }
    }

    @Override // xra
    public final void m() {
        byte b = this.a;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        z86 z86Var = this.b;
        z86Var.T.a(z86Var.e);
        z86Var.finishFragment();
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        this.b.Z(i);
    }

    private final void a() {
    }

    private final void b() {
    }
}
