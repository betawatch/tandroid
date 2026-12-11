// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ci6 extends pf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pi6 b;

    public /* synthetic */ ci6(pi6 pi6Var, byte b) {
        this.a = b;
        this.b = pi6Var;
    }

    @Override // pf9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        pi6 pi6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && pi6Var.u0 && pi6Var.v0) {
                    am.w1(pi6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                pi6Var.N = z;
                if (!z && pi6Var.I != null) {
                    pi6Var.I = null;
                    break;
                }
                break;
        }
    }

    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                pi6 pi6Var = this.b;
                pi6Var.O0(false);
                if (pi6Var.I != null) {
                    pi6Var.K += i2;
                    break;
                }
                break;
        }
    }
}
