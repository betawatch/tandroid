// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fc6 implements bk, vd, rwa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pc6 b;

    public /* synthetic */ fc6(pc6 pc6Var, byte b) {
        this.a = b;
        this.b = pc6Var;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        this.b.b0(i);
    }

    @Override // rwa
    public final void k(int i) {
        byte b = this.a;
        pc6 pc6Var = this.b;
        switch (b) {
            case 2:
                if (i >= pc6Var.P.size()) {
                    pc6Var.x.setText("");
                    break;
                } else {
                    pc6Var.x.setText(ki6.s(pc6Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                pc6Var.G.clearFocus();
                pc6Var.O = true;
                ArrayList arrayList = pc6Var.R;
                int size = arrayList.size();
                kc6 kc6Var = pc6Var.G;
                if (i < size) {
                    kc6Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    kc6Var.setText("");
                }
                pc6Var.O = false;
                break;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        pc6 pc6Var = this.b;
        pc6Var.T.a(pc6Var.e);
        pc6Var.finishFragment();
    }

    @Override // rwa
    public final void p() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
