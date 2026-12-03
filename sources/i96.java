// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i96 implements oj, md, qsa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s96 b;

    public /* synthetic */ i96(s96 s96Var, byte b) {
        this.a = b;
        this.b = s96Var;
    }

    @Override // qsa
    public final void k(int i) {
        byte b = this.a;
        s96 s96Var = this.b;
        switch (b) {
            case 2:
                if (i >= s96Var.P.size()) {
                    s96Var.x.setText("");
                    break;
                } else {
                    s96Var.x.setText(of6.s(s96Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                s96Var.G.clearFocus();
                s96Var.O = true;
                ArrayList arrayList = s96Var.R;
                int size = arrayList.size();
                n96 n96Var = s96Var.G;
                if (i < size) {
                    n96Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    n96Var.setText("");
                }
                s96Var.O = false;
                break;
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        s96 s96Var = this.b;
        s96Var.T.a(s96Var.e);
        s96Var.finishFragment();
    }

    @Override // qsa
    public final void p() {
        byte b = this.a;
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        this.b.a0(i);
    }

    private final void a() {
    }

    private final void b() {
    }
}
