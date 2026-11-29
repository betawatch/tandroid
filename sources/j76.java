// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j76 implements hk, fe, tpa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t76 b;

    public /* synthetic */ j76(t76 t76Var, byte b) {
        this.a = b;
        this.b = t76Var;
    }

    @Override // tpa
    public final void l(int i) {
        byte b = this.a;
        t76 t76Var = this.b;
        switch (b) {
            case 2:
                if (i >= t76Var.P.size()) {
                    t76Var.x.setText("");
                    break;
                } else {
                    t76Var.x.setText(nd6.s(t76Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                t76Var.G.clearFocus();
                t76Var.O = true;
                ArrayList arrayList = t76Var.R;
                int size = arrayList.size();
                o76 o76Var = t76Var.G;
                if (i < size) {
                    o76Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    o76Var.setText("");
                }
                t76Var.O = false;
                break;
        }
    }

    @Override // tpa
    public final void n() {
        byte b = this.a;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        t76 t76Var = this.b;
        t76Var.T.a(t76Var.e);
        t76Var.finishFragment();
    }

    @Override // hk
    public final void y(int i, int i2, boolean z) {
        this.b.a0(i);
    }

    private final void a() {
    }

    private final void b() {
    }
}
