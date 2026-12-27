// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ip6 extends go9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vp6 b;

    public /* synthetic */ ip6(vp6 vp6Var, byte b) {
        this.a = b;
        this.b = vp6Var;
    }

    @Override // go9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        vp6 vp6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && vp6Var.x0 && vp6Var.y0) {
                    an.x1(vp6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                vp6Var.Q = z;
                if (!z && vp6Var.L != null) {
                    vp6Var.L = null;
                    break;
                }
                break;
        }
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                vp6 vp6Var = this.b;
                vp6Var.V0(false);
                if (vp6Var.L != null) {
                    vp6Var.N += i2;
                    break;
                }
                break;
        }
    }
}
