// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class k64 extends tg5 {
    public final /* synthetic */ i84 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k64(i84 i84Var) {
        super(8);
        this.Q = i84Var;
    }

    @Override // nn9
    public final void u0(RecyclerView recyclerView, zn9 zn9Var, int i) {
        try {
            x14 x14Var = new x14((byte) 2, recyclerView.getContext(), this);
            x14Var.a = i;
            v0(x14Var);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
