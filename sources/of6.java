// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class of6 extends oc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bg6 b;

    public /* synthetic */ of6(bg6 bg6Var, byte b) {
        this.a = b;
        this.b = bg6Var;
    }

    @Override // oc9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        bg6 bg6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && bg6Var.u0 && bg6Var.v0) {
                    gl.u1(bg6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                bg6Var.N = z;
                if (!z && bg6Var.I != null) {
                    bg6Var.I = null;
                    break;
                }
                break;
        }
    }

    @Override // oc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                bg6 bg6Var = this.b;
                bg6Var.M0(false);
                if (bg6Var.I != null) {
                    bg6Var.K += i2;
                    break;
                }
                break;
        }
    }
}
