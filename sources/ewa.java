// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ewa extends fp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bxa b;

    public /* synthetic */ ewa(bxa bxaVar, byte b) {
        this.a = b;
        this.b = bxaVar;
    }

    @Override // fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        u41 u41Var;
        byte b = this.a;
        bxa bxaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    bxaVar.Q0();
                    bxaVar.k2 = bxaVar.j2;
                }
                q51 q51Var = q51.x;
                if (q51Var != null && (u41Var = q51Var.e) != null && (u41Var.getParent() instanceof View) && ((View) q51.x.e.getParent()).getParent() == bxaVar.v1) {
                    q51.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    bxaVar.Q0();
                    bxaVar.k2 = bxaVar.j2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    bxaVar.Q0();
                    bxaVar.k2 = bxaVar.j2;
                    break;
                }
                break;
        }
    }
}
