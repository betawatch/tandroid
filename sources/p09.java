// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p09 extends go9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w09 b;

    public /* synthetic */ p09(w09 w09Var, byte b) {
        this.a = b;
        this.b = w09Var;
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        w09 w09Var = this.b;
        switch (b) {
            case 0:
                w09Var.b.invalidate();
                w09Var.z0();
                break;
            default:
                w09Var.b.invalidate();
                w09Var.z0();
                break;
        }
    }
}
