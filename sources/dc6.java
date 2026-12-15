// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dc6 implements bk, vd, pwa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nc6 b;

    public /* synthetic */ dc6(nc6 nc6Var, byte b) {
        this.a = b;
        this.b = nc6Var;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        this.b.b0(i);
    }

    @Override // pwa
    public final void k(int i) {
        byte b = this.a;
        nc6 nc6Var = this.b;
        switch (b) {
            case 2:
                if (i >= nc6Var.P.size()) {
                    nc6Var.x.setText("");
                    break;
                } else {
                    nc6Var.x.setText(ii6.s(nc6Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                nc6Var.G.clearFocus();
                nc6Var.O = true;
                ArrayList arrayList = nc6Var.R;
                int size = arrayList.size();
                ic6 ic6Var = nc6Var.G;
                if (i < size) {
                    ic6Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    ic6Var.setText("");
                }
                nc6Var.O = false;
                break;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        nc6 nc6Var = this.b;
        nc6Var.T.a(nc6Var.e);
        nc6Var.finishFragment();
    }

    @Override // pwa
    public final void p() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
