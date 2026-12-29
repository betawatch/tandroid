// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class se5 extends sh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og5 b;

    public /* synthetic */ se5(og5 og5Var, byte b) {
        this.a = b;
        this.b = og5Var;
    }

    @Override // sh9
    public final void a(RecyclerView recyclerView, int i) {
        mg9 mg9Var;
        switch (this.a) {
            case 2:
                og5 og5Var = this.b;
                qx qxVar = og5Var.I1;
                if (i != 0) {
                    bn5 bn5Var = og5Var.e2;
                    if (bn5Var != null) {
                        bn5Var.a();
                    }
                    bn5 bn5Var2 = og5Var.f2;
                    if (bn5Var2 != null) {
                        bn5Var2.a();
                        break;
                    }
                } else {
                    float M = og5Var.r2 - nm.M(74.0f);
                    qxVar.getChildAt(0);
                    if (M + og5Var.u0 < a.getCurrentActionBarHeight() && qxVar.canScrollVertically(1) && (mg9Var = (mg9) qxVar.N(0)) != null) {
                        View view = mg9Var.a;
                        if (view.getTop() > 0) {
                            qxVar.C0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // sh9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        oe2 oe2Var;
        byte b = this.a;
        og5 og5Var = this.b;
        switch (b) {
            case 0:
                og5Var.b.invalidate();
                break;
            case 1:
                og5Var.b.invalidate();
                og5Var.S3.invalidate();
                break;
            default:
                if (og5Var.I1.getChildCount() > 0 && (oe2Var = og5Var.S2) != null) {
                    if (!oe2Var.u && !oe2Var.t && og5Var.Q1.M0() > og5Var.H1.J - 5) {
                        og5Var.S2.l(false);
                    }
                    og5Var.B1();
                    og5Var.b.invalidate();
                    break;
                }
                break;
        }
    }
}
