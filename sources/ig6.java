// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ig6 extends fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg6 b;

    public /* synthetic */ ig6(vg6 vg6Var, byte b) {
        this.a = b;
        this.b = vg6Var;
    }

    @Override // fd9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        vg6 vg6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && vg6Var.u0 && vg6Var.v0) {
                    ol.u1(vg6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                vg6Var.N = z;
                if (!z && vg6Var.I != null) {
                    vg6Var.I = null;
                    break;
                }
                break;
        }
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                vg6 vg6Var = this.b;
                vg6Var.N0(false);
                if (vg6Var.I != null) {
                    vg6Var.K += i2;
                    break;
                }
                break;
        }
    }
}
