// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t3a extends u75 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ f5a R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t3a(f5a f5aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = f5aVar;
    }

    @Override // fb9
    public final void u0(RecyclerView recyclerView, rb9 rb9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    mw3 mw3Var = new mw3((byte) 3, recyclerView.getContext(), this);
                    mw3Var.a = i;
                    v0(mw3Var);
                    break;
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            default:
                try {
                    mw3 mw3Var2 = new mw3((byte) 5, recyclerView.getContext(), this);
                    mw3Var2.a = i;
                    v0(mw3Var2);
                    break;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
        }
    }
}
