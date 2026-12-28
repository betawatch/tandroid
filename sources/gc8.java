// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gc8 extends ag9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ mc8 b;

    /* JADX WARN: Multi-variable type inference failed */
    public gc8(mc8 mc8Var, int i) {
        this.b = mc8Var;
        this.a = i;
    }

    @Override // ag9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        mc8 mc8Var = this.b;
        mc8Var.h();
        if (mc8Var.O != null) {
            if (mc8Var.N == null || !mc8Var.b()) {
                return;
            }
            mc8Var.N.q(false);
            return;
        }
        uc8 uc8Var = mc8Var.t0;
        f5b f5bVar = this.a ? uc8Var.c : uc8Var.b;
        if (f5bVar == null || !mc8Var.b()) {
            return;
        }
        f5bVar.a();
    }
}
