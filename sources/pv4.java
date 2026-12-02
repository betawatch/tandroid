// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class pv4 extends pc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv4 b;

    public /* synthetic */ pv4(yv4 yv4Var, byte b) {
        this.a = b;
        this.b = yv4Var;
    }

    @Override // pc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        yv4 yv4Var = this.b;
        switch (b) {
            case 0:
                yv4Var.invalidate();
                break;
            default:
                r7 r7Var = yv4Var.H;
                if (yv4Var.n.J1 && r7Var != null && r7Var.getSearchField() != null) {
                    gl.u1(r7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
