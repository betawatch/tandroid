// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kia extends oc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ija b;

    public /* synthetic */ kia(ija ijaVar, byte b) {
        this.a = b;
        this.b = ijaVar;
    }

    @Override // oc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        l21 l21Var;
        byte b = this.a;
        ija ijaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    ijaVar.P0();
                    ijaVar.h2 = ijaVar.g2;
                }
                h31 h31Var = h31.x;
                if (h31Var != null && (l21Var = h31Var.e) != null && (l21Var.getParent() instanceof View) && ((View) h31.x.e.getParent()).getParent() == ijaVar.s1) {
                    h31.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    ijaVar.P0();
                    ijaVar.h2 = ijaVar.g2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    ijaVar.P0();
                    ijaVar.h2 = ijaVar.g2;
                    break;
                }
                break;
        }
    }
}
