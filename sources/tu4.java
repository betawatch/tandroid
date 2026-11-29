// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class tu4 extends na9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv4 b;

    public /* synthetic */ tu4(cv4 cv4Var, byte b) {
        this.a = b;
        this.b = cv4Var;
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        cv4 cv4Var = this.b;
        switch (b) {
            case 0:
                cv4Var.invalidate();
                break;
            default:
                r7 r7Var = cv4Var.H;
                if (cv4Var.n.J1 && r7Var != null && r7Var.getSearchField() != null) {
                    hm.t1(r7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
