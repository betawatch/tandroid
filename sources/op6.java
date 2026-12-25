// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class op6 extends lo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bq6 b;

    public /* synthetic */ op6(bq6 bq6Var, byte b) {
        this.a = b;
        this.b = bq6Var;
    }

    @Override // lo9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        bq6 bq6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && bq6Var.x0 && bq6Var.y0) {
                    cn.x1(bq6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                bq6Var.Q = z;
                if (!z && bq6Var.L != null) {
                    bq6Var.L = null;
                    break;
                }
                break;
        }
    }

    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                bq6 bq6Var = this.b;
                bq6Var.V0(false);
                if (bq6Var.L != null) {
                    bq6Var.N += i2;
                    break;
                }
                break;
        }
    }
}
