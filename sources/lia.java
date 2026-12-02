// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class lia extends pc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jja b;

    public /* synthetic */ lia(jja jjaVar, byte b) {
        this.a = b;
        this.b = jjaVar;
    }

    @Override // pc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        l21 l21Var;
        byte b = this.a;
        jja jjaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    jjaVar.P0();
                    jjaVar.h2 = jjaVar.g2;
                }
                h31 h31Var = h31.x;
                if (h31Var != null && (l21Var = h31Var.e) != null && (l21Var.getParent() instanceof View) && ((View) h31.x.e.getParent()).getParent() == jjaVar.s1) {
                    h31.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    jjaVar.P0();
                    jjaVar.h2 = jjaVar.g2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    jjaVar.P0();
                    jjaVar.h2 = jjaVar.g2;
                    break;
                }
                break;
        }
    }
}
