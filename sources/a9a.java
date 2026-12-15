// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class a9a extends bc5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ naa R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a9a(naa naaVar, byte b) {
        super(40);
        this.Q = b;
        this.R = naaVar;
    }

    @Override // qg9
    public final void u0(RecyclerView recyclerView, ch9 ch9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    dz3 dz3Var = new dz3((byte) 3, recyclerView.getContext(), this);
                    dz3Var.a = i;
                    v0(dz3Var);
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            default:
                try {
                    dz3 dz3Var2 = new dz3((byte) 5, recyclerView.getContext(), this);
                    dz3Var2.a = i;
                    v0(dz3Var2);
                    break;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
        }
    }
}
