// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nt8 extends xg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut8 b;

    public /* synthetic */ nt8(ut8 ut8Var, byte b) {
        this.a = b;
        this.b = ut8Var;
    }

    @Override // xg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        ut8 ut8Var = this.b;
        switch (b) {
            case 0:
                ut8Var.b.invalidate();
                ut8Var.y0();
                break;
            default:
                ut8Var.b.invalidate();
                ut8Var.y0();
                break;
        }
    }
}
