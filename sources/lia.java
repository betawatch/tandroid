// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lia extends ai5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ xja R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lia(xja xjaVar, byte b) {
        super(40);
        this.Q = b;
        this.R = xjaVar;
    }

    @Override // gp9
    public final void u0(RecyclerView recyclerView, sp9 sp9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    f34 f34Var = new f34((byte) 3, recyclerView.getContext(), this);
                    f34Var.a = i;
                    v0(f34Var);
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            default:
                try {
                    f34 f34Var2 = new f34((byte) 5, recyclerView.getContext(), this);
                    f34Var2.a = i;
                    v0(f34Var2);
                    break;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
        }
    }
}
