// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class hp8 extends pc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ op8 b;

    public /* synthetic */ hp8(op8 op8Var, byte b) {
        this.a = b;
        this.b = op8Var;
    }

    @Override // pc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        op8 op8Var = this.b;
        switch (b) {
            case 0:
                op8Var.b.invalidate();
                op8Var.y0();
                break;
            default:
                op8Var.b.invalidate();
                op8Var.y0();
                break;
        }
    }
}
