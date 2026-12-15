// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ht8 extends rg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot8 b;

    public /* synthetic */ ht8(ot8 ot8Var, byte b) {
        this.a = b;
        this.b = ot8Var;
    }

    @Override // rg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        ot8 ot8Var = this.b;
        switch (b) {
            case 0:
                ot8Var.b.invalidate();
                ot8Var.y0();
                break;
            default:
                ot8Var.b.invalidate();
                ot8Var.y0();
                break;
        }
    }
}
