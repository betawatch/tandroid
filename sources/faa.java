// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class faa extends pd5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ qba R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ faa(qba qbaVar, byte b) {
        super(40);
        this.Q = b;
        this.R = qbaVar;
    }

    @Override // nh9
    public final void u0(RecyclerView recyclerView, zh9 zh9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    zz3 zz3Var = new zz3((byte) 3, recyclerView.getContext(), this);
                    zz3Var.a = i;
                    v0(zz3Var);
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            default:
                try {
                    zz3 zz3Var2 = new zz3((byte) 5, recyclerView.getContext(), this);
                    zz3Var2.a = i;
                    v0(zz3Var2);
                    break;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
        }
    }
}
