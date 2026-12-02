// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ql3 b;

    public /* synthetic */ rj3(ql3 ql3Var, byte b) {
        this.a = b;
        this.b = ql3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 1;
        ql3 ql3Var = this.b;
        switch (b) {
            case 0:
                ql3Var.d.f();
                break;
            case 1:
                rl3 rl3Var = ql3Var.L;
                nl3 nl3Var = ql3Var.a;
                if (nl3Var != null && nl3Var.getScrollState() == 0 && ql3Var.a.getChildCount() > 0 && ql3Var.a.getLayoutManager() != null) {
                    boolean z = ql3Var.s == 0 && rl3Var.y3() && ql3Var.w == 2;
                    float f = rl3Var.O;
                    v86 v86Var = (v86) ql3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i3 = -1;
                    for (int i4 = 0; i4 < ql3Var.a.getChildCount(); i4++) {
                        int S = RecyclerView.S(ql3Var.a.getChildAt(i4));
                        View childAt = ql3Var.a.getChildAt(i4);
                        if (S != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = S;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - ql3Var.a.getPaddingTop();
                        if (rl3Var.L) {
                            f = 0.0f;
                        }
                        if (ql3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((ql3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            v86Var.g1(i, (int) top);
                            break;
                        }
                    }
                }
                break;
            default:
                ql3Var.d.S(ql3Var.J);
                ql3Var.L.R = true;
                nl3 nl3Var2 = ql3Var.a;
                nl3Var2.k3 = true;
                ql3Var.I = false;
                nl3Var2.invalidate();
                break;
        }
    }
}
