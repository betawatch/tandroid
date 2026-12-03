// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class aja extends ed9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yja b;

    public /* synthetic */ aja(yja yjaVar, byte b) {
        this.a = b;
        this.b = yjaVar;
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        x21 x21Var;
        byte b = this.a;
        yja yjaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    yjaVar.P0();
                    yjaVar.h2 = yjaVar.g2;
                }
                t31 t31Var = t31.x;
                if (t31Var != null && (x21Var = t31Var.e) != null && (x21Var.getParent() instanceof View) && ((View) t31.x.e.getParent()).getParent() == yjaVar.s1) {
                    t31.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    yjaVar.P0();
                    yjaVar.h2 = yjaVar.g2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    yjaVar.P0();
                    yjaVar.h2 = yjaVar.g2;
                    break;
                }
                break;
        }
    }
}
