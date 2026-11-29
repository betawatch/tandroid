// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class c68 extends na9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ i68 b;

    /* JADX WARN: Multi-variable type inference failed */
    public c68(i68 i68Var, int i) {
        this.b = i68Var;
        this.a = i;
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        i68 i68Var = this.b;
        i68Var.h();
        if (i68Var.L != null) {
            if (i68Var.K == null || !i68Var.b()) {
                return;
            }
            i68Var.K.o(false);
            return;
        }
        p68 p68Var = i68Var.q0;
        vza vzaVar = this.a ? p68Var.c : p68Var.b;
        if (vzaVar == null || !i68Var.b()) {
            return;
        }
        vzaVar.a();
    }
}
