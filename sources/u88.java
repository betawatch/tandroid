// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class u88 extends fd9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ a98 b;

    /* JADX WARN: Multi-variable type inference failed */
    public u88(a98 a98Var, int i) {
        this.b = a98Var;
        this.a = i;
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a98 a98Var = this.b;
        a98Var.h();
        if (a98Var.L != null) {
            if (a98Var.K == null || !a98Var.b()) {
                return;
            }
            a98Var.K.o(false);
            return;
        }
        h98 h98Var = a98Var.q0;
        t2b t2bVar = this.a ? h98Var.c : h98Var.b;
        if (t2bVar == null || !a98Var.b()) {
            return;
        }
        t2bVar.a();
    }
}
