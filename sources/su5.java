// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class su5 extends kb9 {
    public final /* synthetic */ e76 a;
    public final /* synthetic */ ev5 b;

    public su5(ev5 ev5Var, e76 e76Var) {
        this.b = ev5Var;
        this.a = e76Var;
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ev5 ev5Var = this.b;
        ev5Var.J0();
        if (!ev5Var.L1 || ev5Var.K1) {
            return;
        }
        if (ev5Var.M1 - this.a.M0() < 10) {
            ev5Var.F0();
        }
    }
}
