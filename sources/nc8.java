// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nc8 extends xg9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ tc8 b;

    /* JADX WARN: Multi-variable type inference failed */
    public nc8(tc8 tc8Var, int i) {
        this.b = tc8Var;
        this.a = i;
    }

    @Override // xg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        tc8 tc8Var = this.b;
        tc8Var.h();
        if (tc8Var.L != null) {
            if (tc8Var.K == null || !tc8Var.b()) {
                return;
            }
            tc8Var.K.q(false);
            return;
        }
        ad8 ad8Var = tc8Var.q0;
        x6b x6bVar = this.a ? ad8Var.c : ad8Var.b;
        if (x6bVar == null || !tc8Var.b()) {
            return;
        }
        x6bVar.a();
    }
}
