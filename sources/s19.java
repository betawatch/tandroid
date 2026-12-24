// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class s19 extends lp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z19 b;

    public /* synthetic */ s19(z19 z19Var, byte b) {
        this.a = b;
        this.b = z19Var;
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        z19 z19Var = this.b;
        switch (b) {
            case 0:
                z19Var.b.invalidate();
                z19Var.z0();
                break;
            default:
                z19Var.b.invalidate();
                z19Var.z0();
                break;
        }
    }
}
