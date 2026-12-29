// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class uy4 extends sh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz4 b;

    public /* synthetic */ uy4(dz4 dz4Var, byte b) {
        this.a = b;
        this.b = dz4Var;
    }

    @Override // sh9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        dz4 dz4Var = this.b;
        switch (b) {
            case 0:
                dz4Var.invalidate();
                break;
            default:
                r7 r7Var = dz4Var.K;
                if (dz4Var.n.M1 && r7Var != null && r7Var.getSearchField() != null) {
                    nm.x1(r7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
