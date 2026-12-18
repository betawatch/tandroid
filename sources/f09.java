// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f09 extends sn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m09 b;

    public /* synthetic */ f09(m09 m09Var, byte b) {
        this.a = b;
        this.b = m09Var;
    }

    @Override // sn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        m09 m09Var = this.b;
        switch (b) {
            case 0:
                m09Var.b.invalidate();
                m09Var.x0();
                break;
            default:
                m09Var.b.invalidate();
                m09Var.x0();
                break;
        }
    }
}
