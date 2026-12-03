// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k96 implements pj, nd, rsa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u96 b;

    public /* synthetic */ k96(u96 u96Var, byte b) {
        this.a = b;
        this.b = u96Var;
    }

    @Override // rsa
    public final void k(int i) {
        byte b = this.a;
        u96 u96Var = this.b;
        switch (b) {
            case 2:
                if (i >= u96Var.P.size()) {
                    u96Var.x.setText("");
                    break;
                } else {
                    u96Var.x.setText(qf6.s(u96Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                u96Var.G.clearFocus();
                u96Var.O = true;
                ArrayList arrayList = u96Var.R;
                int size = arrayList.size();
                p96 p96Var = u96Var.G;
                if (i < size) {
                    p96Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    p96Var.setText("");
                }
                u96Var.O = false;
                break;
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        u96 u96Var = this.b;
        u96Var.T.a(u96Var.e);
        u96Var.finishFragment();
    }

    @Override // rsa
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
