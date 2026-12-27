// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p19 extends fp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w19 b;

    public /* synthetic */ p19(w19 w19Var, byte b) {
        this.a = b;
        this.b = w19Var;
    }

    @Override // fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        w19 w19Var = this.b;
        switch (b) {
            case 0:
                w19Var.b.invalidate();
                w19Var.z0();
                break;
            default:
                w19Var.b.invalidate();
                w19Var.z0();
                break;
        }
    }
}
