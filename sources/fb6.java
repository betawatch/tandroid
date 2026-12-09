// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fb6 implements bk, vd, jva {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pb6 b;

    public /* synthetic */ fb6(pb6 pb6Var, byte b) {
        this.a = b;
        this.b = pb6Var;
    }

    @Override // bk
    public final void A(int i, int i2, boolean z) {
        this.b.a0(i);
    }

    @Override // jva
    public final void k(int i) {
        byte b = this.a;
        pb6 pb6Var = this.b;
        switch (b) {
            case 2:
                if (i >= pb6Var.P.size()) {
                    pb6Var.x.setText("");
                    break;
                } else {
                    pb6Var.x.setText(kh6.s(pb6Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                pb6Var.G.clearFocus();
                pb6Var.O = true;
                ArrayList arrayList = pb6Var.R;
                int size = arrayList.size();
                kb6 kb6Var = pb6Var.G;
                if (i < size) {
                    kb6Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    kb6Var.setText("");
                }
                pb6Var.O = false;
                break;
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        pb6 pb6Var = this.b;
        pb6Var.T.a(pb6Var.e);
        pb6Var.finishFragment();
    }

    @Override // jva
    public final void n() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
