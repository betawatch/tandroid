// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class s24 extends m95 {
    public final /* synthetic */ r44 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s24(r44 r44Var) {
        super(8);
        this.Q = r44Var;
    }

    @Override // ad9
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        try {
            ey3 ey3Var = new ey3((byte) 2, recyclerView.getContext(), this);
            ey3Var.a = i;
            v0(ey3Var);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
