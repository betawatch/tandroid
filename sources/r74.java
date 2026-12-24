// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class r74 extends ai5 {
    public final /* synthetic */ p94 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r74(p94 p94Var) {
        super(8);
        this.Q = p94Var;
    }

    @Override // gp9
    public final void u0(RecyclerView recyclerView, sp9 sp9Var, int i) {
        try {
            f34 f34Var = new f34((byte) 2, recyclerView.getContext(), this);
            f34Var.a = i;
            v0(f34Var);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
