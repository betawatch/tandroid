// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc6 implements bk, vd, qya {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bd6 b;

    public /* synthetic */ rc6(bd6 bd6Var, byte b) {
        this.a = b;
        this.b = bd6Var;
    }

    @Override // bk
    public final void F(int i, int i2, boolean z) {
        this.b.a0(i);
    }

    @Override // qya
    public final void l(int i) {
        byte b = this.a;
        bd6 bd6Var = this.b;
        switch (b) {
            case 2:
                if (i >= bd6Var.P.size()) {
                    bd6Var.x.setText("");
                    break;
                } else {
                    bd6Var.x.setText(wi6.s(bd6Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                bd6Var.G.clearFocus();
                bd6Var.O = true;
                ArrayList arrayList = bd6Var.R;
                int size = arrayList.size();
                wc6 wc6Var = bd6Var.G;
                if (i < size) {
                    wc6Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    wc6Var.setText("");
                }
                bd6Var.O = false;
                break;
        }
    }

    @Override // qya
    public final void p() {
        byte b = this.a;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        bd6 bd6Var = this.b;
        bd6Var.T.a(bd6Var.e);
        bd6Var.finishFragment();
    }

    private final void a() {
    }

    private final void b() {
    }
}
