// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class l74 extends rh5 {
    public final /* synthetic */ j94 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l74(j94 j94Var) {
        super(8);
        this.Q = j94Var;
    }

    @Override // ap9
    public final void u0(RecyclerView recyclerView, mp9 mp9Var, int i) {
        try {
            a34 a34Var = new a34((byte) 2, recyclerView.getContext(), this);
            a34Var.a = i;
            v0(a34Var);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
