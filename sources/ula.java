// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ula extends ag9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rma b;

    public /* synthetic */ ula(rma rmaVar, byte b) {
        this.a = b;
        this.b = rmaVar;
    }

    @Override // ag9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        s31 s31Var;
        byte b = this.a;
        rma rmaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    rmaVar.Q0();
                    rmaVar.k2 = rmaVar.j2;
                }
                n41 n41Var = n41.x;
                if (n41Var != null && (s31Var = n41Var.e) != null && (s31Var.getParent() instanceof View) && ((View) n41.x.e.getParent()).getParent() == rmaVar.v1) {
                    n41.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    rmaVar.Q0();
                    rmaVar.k2 = rmaVar.j2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    rmaVar.Q0();
                    rmaVar.k2 = rmaVar.j2;
                    break;
                }
                break;
        }
    }
}
