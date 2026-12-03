// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class m5a extends m95 {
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
                    ey3 ey3Var = new ey3((byte) 3, recyclerView.getContext(), this);
                    ey3Var.a = i;
                    v0(ey3Var);
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            default:
                try {
                    ey3 ey3Var2 = new ey3((byte) 5, recyclerView.getContext(), this);
                    ey3Var2.a = i;
                    v0(ey3Var2);
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
        }
    }
}
