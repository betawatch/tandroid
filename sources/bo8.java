// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bo8 extends kb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ io8 b;

    public /* synthetic */ bo8(io8 io8Var, byte b) {
        this.a = b;
        this.b = io8Var;
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        io8 io8Var = this.b;
        switch (b) {
            case 0:
                io8Var.b.invalidate();
                io8Var.E0();
                break;
            default:
                io8Var.b.invalidate();
                io8Var.E0();
                break;
        }
    }
}
