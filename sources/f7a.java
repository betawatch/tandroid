// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class f7a extends ba5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ r8a R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f7a(r8a r8aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = r8aVar;
    }

    @Override // pe9
    public final void u0(RecyclerView recyclerView, bf9 bf9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    ky3 ky3Var = new ky3((byte) 3, recyclerView.getContext(), this);
                    ky3Var.a = i;
                    v0(ky3Var);
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                }
            default:
                try {
                    ky3 ky3Var2 = new ky3((byte) 5, recyclerView.getContext(), this);
                    ky3Var2.a = i;
                    v0(ky3Var2);
                    break;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
        }
    }
}
