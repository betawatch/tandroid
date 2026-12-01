// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class qv4 extends oc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv4 b;

    public /* synthetic */ qv4(zv4 zv4Var, byte b) {
        this.a = b;
        this.b = zv4Var;
    }

    @Override // oc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        zv4 zv4Var = this.b;
        switch (b) {
            case 0:
                zv4Var.invalidate();
                break;
            default:
                r7 r7Var = zv4Var.H;
                if (zv4Var.n.J1 && r7Var != null && r7Var.getSearchField() != null) {
                    gl.u1(r7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
