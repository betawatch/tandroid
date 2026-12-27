// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e56 extends go9 {
    public final /* synthetic */ vh6 a;
    public final /* synthetic */ q56 b;

    public e56(q56 q56Var, vh6 vh6Var) {
        this.b = q56Var;
        this.a = vh6Var;
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        q56 q56Var = this.b;
        q56Var.E0();
        if (!q56Var.K1 || q56Var.J1) {
            return;
        }
        if (q56Var.L1 - this.a.M0() < 10) {
            q56Var.A0();
        }
    }
}
