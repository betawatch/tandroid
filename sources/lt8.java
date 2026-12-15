// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lt8 extends vg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ st8 b;

    public /* synthetic */ lt8(st8 st8Var, byte b) {
        this.a = b;
        this.b = st8Var;
    }

    @Override // vg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        st8 st8Var = this.b;
        switch (b) {
            case 0:
                st8Var.b.invalidate();
                st8Var.y0();
                break;
            default:
                st8Var.b.invalidate();
                st8Var.y0();
                break;
        }
    }
}
