// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
