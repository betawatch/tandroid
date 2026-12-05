// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u96 implements pj, nd, dua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ea6 b;

    public /* synthetic */ u96(ea6 ea6Var, byte b) {
        this.a = b;
        this.b = ea6Var;
    }

    @Override // dua
    public final void l(int i) {
        byte b = this.a;
        ea6 ea6Var = this.b;
        switch (b) {
            case 2:
                if (i >= ea6Var.P.size()) {
                    ea6Var.x.setText("");
                    break;
                } else {
                    ea6Var.x.setText(ag6.s(ea6Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                ea6Var.G.clearFocus();
                ea6Var.O = true;
                ArrayList arrayList = ea6Var.R;
                int size = arrayList.size();
                z96 z96Var = ea6Var.G;
                if (i < size) {
                    z96Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    z96Var.setText("");
                }
                ea6Var.O = false;
                break;
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        ea6 ea6Var = this.b;
        ea6Var.T.a(ea6Var.e);
        ea6Var.finishFragment();
    }

    @Override // dua
    public final void p() {
        byte b = this.a;
    }

    @Override // pj
    public final void y(int i, int i2, boolean z) {
        this.b.a0(i);
    }

    private final void a() {
    }

    private final void b() {
    }
}
