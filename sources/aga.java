// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class aga extends da9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xga b;

    public /* synthetic */ aga(xga xgaVar, byte b) {
        this.a = b;
        this.b = xgaVar;
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a21 a21Var;
        byte b = this.a;
        xga xgaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    xgaVar.V0();
                    xgaVar.l2 = xgaVar.k2;
                }
                w21 w21Var = w21.x;
                if (w21Var != null && (a21Var = w21Var.e) != null && (a21Var.getParent() instanceof View) && ((View) w21.x.e.getParent()).getParent() == xgaVar.w1) {
                    w21.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    xgaVar.V0();
                    xgaVar.l2 = xgaVar.k2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    xgaVar.V0();
                    xgaVar.l2 = xgaVar.k2;
                    break;
                }
                break;
        }
    }
}
