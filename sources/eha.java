// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eha extends ph5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ pia R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eha(pia piaVar, byte b) {
        super(40);
        this.Q = b;
        this.R = piaVar;
    }

    @Override // bo9
    public final void u0(RecyclerView recyclerView, no9 no9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    z24 z24Var = new z24((byte) 3, recyclerView.getContext(), this);
                    z24Var.a = i;
                    v0(z24Var);
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                }
            default:
                try {
                    z24 z24Var2 = new z24((byte) 5, recyclerView.getContext(), this);
                    z24Var2.a = i;
                    v0(z24Var2);
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
        }
    }
}
