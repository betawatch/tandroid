// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gp8 extends oc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ np8 b;

    public /* synthetic */ gp8(np8 np8Var, byte b) {
        this.a = b;
        this.b = np8Var;
    }

    @Override // oc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        np8 np8Var = this.b;
        switch (b) {
            case 0:
                np8Var.b.invalidate();
                np8Var.y0();
                break;
            default:
                np8Var.b.invalidate();
                np8Var.y0();
                break;
        }
    }
}
