// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class e4a extends va5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ q5a R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e4a(q5a q5aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = q5aVar;
    }

    @Override // cc9
    public final void u0(RecyclerView recyclerView, oc9 oc9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    iy3 iy3Var = new iy3((byte) 3, recyclerView.getContext(), this);
                    iy3Var.a = i;
                    v0(iy3Var);
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            default:
                try {
                    iy3 iy3Var2 = new iy3((byte) 5, recyclerView.getContext(), this);
                    iy3Var2.a = i;
                    v0(iy3Var2);
                    break;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
        }
    }
}
