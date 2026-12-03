// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class m5a extends n95 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ y6a R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m5a(y6a y6aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = y6aVar;
    }

    @Override // ad9
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    fy3 fy3Var = new fy3((byte) 3, recyclerView.getContext(), this);
                    fy3Var.a = i;
                    v0(fy3Var);
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            default:
                try {
                    fy3 fy3Var2 = new fy3((byte) 5, recyclerView.getContext(), this);
                    fy3Var2.a = i;
                    v0(fy3Var2);
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
        }
    }
}
