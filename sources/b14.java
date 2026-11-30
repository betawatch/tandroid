// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class b14 extends u75 {
    public final /* synthetic */ a34 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b14(a34 a34Var) {
        super(8);
        this.Q = a34Var;
    }

    @Override // fb9
    public final void u0(RecyclerView recyclerView, rb9 rb9Var, int i) {
        try {
            mw3 mw3Var = new mw3((byte) 2, recyclerView.getContext(), this);
            mw3Var.a = i;
            v0(mw3Var);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
