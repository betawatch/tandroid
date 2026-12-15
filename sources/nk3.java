// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mm3 b;

    public /* synthetic */ nk3(mm3 mm3Var, byte b) {
        this.a = b;
        this.b = mm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 1;
        mm3 mm3Var = this.b;
        switch (b) {
            case 0:
                mm3Var.d.f();
                break;
            case 1:
                nm3 nm3Var = mm3Var.L;
                jm3 jm3Var = mm3Var.a;
                if (jm3Var != null && jm3Var.getScrollState() == 0 && mm3Var.a.getChildCount() > 0 && mm3Var.a.getLayoutManager() != null) {
                    boolean z = mm3Var.s == 0 && nm3Var.y3() && mm3Var.w == 2;
                    float f = nm3Var.O;
                    lb6 lb6Var = (lb6) mm3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i3 = -1;
                    for (int i4 = 0; i4 < mm3Var.a.getChildCount(); i4++) {
                        int T = RecyclerView.T(mm3Var.a.getChildAt(i4));
                        View childAt = mm3Var.a.getChildAt(i4);
                        if (T != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = T;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - mm3Var.a.getPaddingTop();
                        if (nm3Var.L) {
                            f = 0.0f;
                        }
                        if (mm3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((mm3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            lb6Var.g1(i, (int) top);
                            break;
                        }
                    }
                }
                break;
            default:
                mm3Var.d.S(mm3Var.J);
                mm3Var.L.R = true;
                jm3 jm3Var2 = mm3Var.a;
                jm3Var2.l3 = true;
                mm3Var.I = false;
                jm3Var2.invalidate();
                break;
        }
    }
}
