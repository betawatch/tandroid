// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l56 extends lo9 {
    public final /* synthetic */ bi6 a;
    public final /* synthetic */ x56 b;

    public l56(x56 x56Var, bi6 bi6Var) {
        this.b = x56Var;
        this.a = bi6Var;
    }

    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        x56 x56Var = this.b;
        x56Var.E0();
        if (!x56Var.K1 || x56Var.J1) {
            return;
        }
        if (x56Var.L1 - this.a.M0() < 10) {
            x56Var.A0();
        }
    }
}
