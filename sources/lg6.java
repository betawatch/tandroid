// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lg6 extends hc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg6 b;

    public /* synthetic */ lg6(vg6 vg6Var, byte b) {
        this.a = b;
        this.b = vg6Var;
    }

    @Override // hc9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        vg6 vg6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && vg6Var.x0 && vg6Var.y0) {
                    pm.x1(vg6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                vg6Var.Q = z;
                if (!z && vg6Var.L != null) {
                    vg6Var.L = null;
                    break;
                }
                break;
        }
    }

    @Override // hc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                vg6 vg6Var = this.b;
                vg6Var.V0(false);
                if (vg6Var.L != null) {
                    vg6Var.N += i2;
                    break;
                }
                break;
        }
    }
}
