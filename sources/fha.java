// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fha extends hc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bia b;

    public /* synthetic */ fha(bia biaVar, byte b) {
        this.a = b;
        this.b = biaVar;
    }

    @Override // hc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        h31 h31Var;
        byte b = this.a;
        bia biaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    biaVar.Q0();
                    biaVar.k2 = biaVar.j2;
                }
                c41 c41Var = c41.x;
                if (c41Var != null && (h31Var = c41Var.e) != null && (h31Var.getParent() instanceof View) && ((View) c41.x.e.getParent()).getParent() == biaVar.v1) {
                    c41.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    biaVar.Q0();
                    biaVar.k2 = biaVar.j2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    biaVar.Q0();
                    biaVar.k2 = biaVar.j2;
                    break;
                }
                break;
        }
    }
}
