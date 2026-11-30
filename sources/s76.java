// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s76 implements hj, fd, tqa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c86 b;

    public /* synthetic */ s76(c86 c86Var, byte b) {
        this.a = b;
        this.b = c86Var;
    }

    @Override // tqa
    public final void l(int i) {
        byte b = this.a;
        c86 c86Var = this.b;
        switch (b) {
            case 2:
                if (i >= c86Var.P.size()) {
                    c86Var.x.setText("");
                    break;
                } else {
                    c86Var.x.setText(xd6.s(c86Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                c86Var.G.clearFocus();
                c86Var.O = true;
                ArrayList arrayList = c86Var.R;
                int size = arrayList.size();
                x76 x76Var = c86Var.G;
                if (i < size) {
                    x76Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    x76Var.setText("");
                }
                c86Var.O = false;
                break;
        }
    }

    @Override // tqa
    public final void o() {
        byte b = this.a;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        c86 c86Var = this.b;
        c86Var.T.a(c86Var.e);
        c86Var.finishFragment();
    }

    @Override // hj
    public final void y(int i, int i2, boolean z) {
        this.b.Z(i);
    }

    private final void a() {
    }

    private final void b() {
    }
}
