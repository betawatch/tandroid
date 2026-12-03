// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
