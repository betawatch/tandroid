// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class eia extends rh5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ pja R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eia(pja pjaVar, byte b) {
        super(40);
        this.Q = b;
        this.R = pjaVar;
    }

    @Override // ap9
    public final void u0(RecyclerView recyclerView, mp9 mp9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    a34 a34Var = new a34((byte) 3, recyclerView.getContext(), this);
                    a34Var.a = i;
                    v0(a34Var);
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            default:
                try {
                    a34 a34Var2 = new a34((byte) 5, recyclerView.getContext(), this);
                    a34Var2.a = i;
                    v0(a34Var2);
                    break;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
        }
    }
}
