// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qe6 extends kb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df6 b;

    public /* synthetic */ qe6(df6 df6Var, byte b) {
        this.a = b;
        this.b = df6Var;
    }

    @Override // kb9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        df6 df6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && df6Var.u0 && df6Var.v0) {
                    hl.u1(df6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                df6Var.N = z;
                if (!z && df6Var.I != null) {
                    df6Var.I = null;
                    break;
                }
                break;
        }
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                df6 df6Var = this.b;
                df6Var.M0(false);
                if (df6Var.I != null) {
                    df6Var.K += i2;
                    break;
                }
                break;
        }
    }
}
