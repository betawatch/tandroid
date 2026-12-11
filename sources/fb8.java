// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fb8 extends pf9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ lb8 b;

    /* JADX WARN: Multi-variable type inference failed */
    public fb8(lb8 lb8Var, int i) {
        this.b = lb8Var;
        this.a = i;
    }

    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        lb8 lb8Var = this.b;
        lb8Var.h();
        if (lb8Var.L != null) {
            if (lb8Var.K == null || !lb8Var.b()) {
                return;
            }
            lb8Var.K.p(false);
            return;
        }
        sb8 sb8Var = lb8Var.q0;
        f5b f5bVar = this.a ? sb8Var.c : sb8Var.b;
        if (f5bVar == null || !lb8Var.b()) {
            return;
        }
        f5bVar.a();
    }
}
