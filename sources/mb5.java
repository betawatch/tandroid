// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mb5 extends ue9 {
    public final /* synthetic */ td5 a;

    public mb5(td5 td5Var) {
        this.a = td5Var;
    }

    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        td5 td5Var = this.a;
        td5Var.b.invalidate();
        td5Var.P3.invalidate();
    }
}
