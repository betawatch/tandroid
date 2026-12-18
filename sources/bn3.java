// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap3 b;

    public /* synthetic */ bn3(ap3 ap3Var, byte b) {
        this.a = b;
        this.b = ap3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 1;
        ap3 ap3Var = this.b;
        switch (b) {
            case 0:
                ap3Var.d.f();
                break;
            case 1:
                bp3 bp3Var = ap3Var.O;
                xo3 xo3Var = ap3Var.a;
                if (xo3Var != null && xo3Var.getScrollState() == 0 && ap3Var.a.getChildCount() > 0 && ap3Var.a.getLayoutManager() != null) {
                    boolean z = ap3Var.s == 0 && bp3Var.F3() && ap3Var.w == 2;
                    float f = bp3Var.R;
                    ug6 ug6Var = (ug6) ap3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i3 = -1;
                    for (int i4 = 0; i4 < ap3Var.a.getChildCount(); i4++) {
                        int U = RecyclerView.U(ap3Var.a.getChildAt(i4));
                        View childAt = ap3Var.a.getChildAt(i4);
                        if (U != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = U;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - ap3Var.a.getPaddingTop();
                        if (bp3Var.O) {
                            f = 0.0f;
                        }
                        if (ap3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((ap3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            ug6Var.g1(i, (int) top);
                            break;
                        }
                    }
                }
                break;
            default:
                ap3Var.d.S(ap3Var.M);
                ap3Var.O.U = true;
                xo3 xo3Var2 = ap3Var.a;
                xo3Var2.o3 = true;
                ap3Var.L = false;
                xo3Var2.invalidate();
                break;
        }
    }
}
