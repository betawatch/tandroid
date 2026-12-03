// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class jw4 extends fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sw4 b;

    public /* synthetic */ jw4(sw4 sw4Var, byte b) {
        this.a = b;
        this.b = sw4Var;
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        sw4 sw4Var = this.b;
        switch (b) {
            case 0:
                sw4Var.invalidate();
                break;
            default:
                r7 r7Var = sw4Var.H;
                if (sw4Var.n.J1 && r7Var != null && r7Var.getSearchField() != null) {
                    ol.u1(r7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
