// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm3 b;

    public /* synthetic */ nk3(nm3 nm3Var, byte b) {
        this.a = b;
        this.b = nm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 1;
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                nm3Var.d.f();
                break;
            case 1:
                om3 om3Var = nm3Var.L;
                km3 km3Var = nm3Var.a;
                if (km3Var != null && km3Var.getScrollState() == 0 && nm3Var.a.getChildCount() > 0 && nm3Var.a.getLayoutManager() != null) {
                    boolean z = nm3Var.s == 0 && om3Var.y3() && nm3Var.w == 2;
                    float f = om3Var.O;
                    cc6 cc6Var = (cc6) nm3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i3 = -1;
                    for (int i4 = 0; i4 < nm3Var.a.getChildCount(); i4++) {
                        int U = RecyclerView.U(nm3Var.a.getChildAt(i4));
                        View childAt = nm3Var.a.getChildAt(i4);
                        if (U != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = U;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - nm3Var.a.getPaddingTop();
                        if (om3Var.L) {
                            f = 0.0f;
                        }
                        if (nm3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((nm3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            cc6Var.g1(i, (int) top);
                            break;
                        }
                    }
                }
                break;
            default:
                nm3Var.d.S(nm3Var.J);
                nm3Var.L.R = true;
                km3 km3Var2 = nm3Var.a;
                km3Var2.k3 = true;
                nm3Var.I = false;
                km3Var2.invalidate();
                break;
        }
    }
}
