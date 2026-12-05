// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class tw4 extends ke9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cx4 b;

    public /* synthetic */ tw4(cx4 cx4Var, byte b) {
        this.a = b;
        this.b = cx4Var;
    }

    @Override // ke9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        cx4 cx4Var = this.b;
        switch (b) {
            case 0:
                cx4Var.invalidate();
                break;
            default:
                s7 s7Var = cx4Var.H;
                if (cx4Var.n.J1 && s7Var != null && s7Var.getSearchField() != null) {
                    pl.v1(s7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
