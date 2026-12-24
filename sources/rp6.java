// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rp6 extends lp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq6 b;

    public /* synthetic */ rp6(eq6 eq6Var, byte b) {
        this.a = b;
        this.b = eq6Var;
    }

    @Override // lp9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        eq6 eq6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && eq6Var.x0 && eq6Var.y0) {
                    cn.x1(eq6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                eq6Var.Q = z;
                if (!z && eq6Var.L != null) {
                    eq6Var.L = null;
                    break;
                }
                break;
        }
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                eq6 eq6Var = this.b;
                eq6Var.V0(false);
                if (eq6Var.L != null) {
                    eq6Var.N += i2;
                    break;
                }
                break;
        }
    }
}
