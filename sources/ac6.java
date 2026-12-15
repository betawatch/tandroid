// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ac6 implements bk, vd, lwa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc6 b;

    public /* synthetic */ ac6(kc6 kc6Var, byte b) {
        this.a = b;
        this.b = kc6Var;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        this.b.b0(i);
    }

    @Override // lwa
    public final void k(int i) {
        byte b = this.a;
        kc6 kc6Var = this.b;
        switch (b) {
            case 2:
                if (i >= kc6Var.P.size()) {
                    kc6Var.x.setText("");
                    break;
                } else {
                    kc6Var.x.setText(fi6.s(kc6Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                kc6Var.G.clearFocus();
                kc6Var.O = true;
                ArrayList arrayList = kc6Var.R;
                int size = arrayList.size();
                fc6 fc6Var = kc6Var.G;
                if (i < size) {
                    fc6Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    fc6Var.setText("");
                }
                kc6Var.O = false;
                break;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        kc6 kc6Var = this.b;
        kc6Var.T.a(kc6Var.e);
        kc6Var.finishFragment();
    }

    @Override // lwa
    public final void p() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
