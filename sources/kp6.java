// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kp6 extends fp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp6 b;

    public /* synthetic */ kp6(xp6 xp6Var, byte b) {
        this.a = b;
        this.b = xp6Var;
    }

    @Override // fp9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        xp6 xp6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && xp6Var.x0 && xp6Var.y0) {
                    an.x1(xp6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                xp6Var.Q = z;
                if (!z && xp6Var.L != null) {
                    xp6Var.L = null;
                    break;
                }
                break;
        }
    }

    @Override // fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                xp6 xp6Var = this.b;
                xp6Var.V0(false);
                if (xp6Var.L != null) {
                    xp6Var.N += i2;
                    break;
                }
                break;
        }
    }
}
