// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rs8 extends yf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ys8 b;

    public /* synthetic */ rs8(ys8 ys8Var, byte b) {
        this.a = b;
        this.b = ys8Var;
    }

    @Override // yf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        ys8 ys8Var = this.b;
        switch (b) {
            case 0:
                ys8Var.b.invalidate();
                ys8Var.y0();
                break;
            default:
                ys8Var.b.invalidate();
                ys8Var.y0();
                break;
        }
    }
}
