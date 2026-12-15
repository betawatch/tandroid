// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class c9a extends dc5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ paa R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c9a(paa paaVar, byte b) {
        super(40);
        this.Q = b;
        this.R = paaVar;
    }

    @Override // sg9
    public final void u0(RecyclerView recyclerView, eh9 eh9Var, int i) {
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
