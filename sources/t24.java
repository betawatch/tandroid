// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class t24 extends n95 {
    public final /* synthetic */ s44 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t24(s44 s44Var) {
        super(8);
        this.Q = s44Var;
    }

    @Override // ad9
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        try {
            fy3 fy3Var = new fy3((byte) 2, recyclerView.getContext(), this);
            fy3Var.a = i;
            v0(fy3Var);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
