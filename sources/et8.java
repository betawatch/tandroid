// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class et8 extends ag9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lt8 b;

    public /* synthetic */ et8(lt8 lt8Var, byte b) {
        this.a = b;
        this.b = lt8Var;
    }

    @Override // ag9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        lt8 lt8Var = this.b;
        switch (b) {
            case 0:
                lt8Var.b.invalidate();
                lt8Var.z0();
                break;
            default:
                lt8Var.b.invalidate();
                lt8Var.z0();
                break;
        }
    }
}
