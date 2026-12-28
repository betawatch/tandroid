// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class k8a extends nd5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ v9a R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k8a(v9a v9aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = v9aVar;
    }

    @Override // vf9
    public final void u0(RecyclerView recyclerView, hg9 hg9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    yz3 yz3Var = new yz3((byte) 3, recyclerView.getContext(), this);
                    yz3Var.a = i;
                    v0(yz3Var);
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            default:
                try {
                    yz3 yz3Var2 = new yz3((byte) 5, recyclerView.getContext(), this);
                    yz3Var2.a = i;
                    v0(yz3Var2);
                    break;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
        }
    }
}
