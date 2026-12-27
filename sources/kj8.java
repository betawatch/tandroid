// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kj8 extends go9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ qj8 b;

    /* JADX WARN: Multi-variable type inference failed */
    public kj8(qj8 qj8Var, int i) {
        this.b = qj8Var;
        this.a = i;
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qj8 qj8Var = this.b;
        qj8Var.h();
        if (qj8Var.O != null) {
            if (qj8Var.N == null || !qj8Var.b()) {
                return;
            }
            qj8Var.N.q(false);
            return;
        }
        xj8 xj8Var = qj8Var.t0;
        kfb kfbVar = this.a ? xj8Var.c : xj8Var.b;
        if (kfbVar == null || !qj8Var.b()) {
            return;
        }
        kfbVar.a();
    }
}
