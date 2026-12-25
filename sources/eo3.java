// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq3 b;

    public /* synthetic */ eo3(dq3 dq3Var, byte b) {
        this.a = b;
        this.b = dq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 1;
        dq3 dq3Var = this.b;
        switch (b) {
            case 0:
                dq3Var.d.f();
                break;
            case 1:
                eq3 eq3Var = dq3Var.O;
                aq3 aq3Var = dq3Var.a;
                if (aq3Var != null && aq3Var.getScrollState() == 0 && dq3Var.a.getChildCount() > 0 && dq3Var.a.getLayoutManager() != null) {
                    boolean z = dq3Var.s == 0 && eq3Var.F3() && dq3Var.w == 2;
                    float f = eq3Var.R;
                    bi6 bi6Var = (bi6) dq3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i3 = -1;
                    for (int i4 = 0; i4 < dq3Var.a.getChildCount(); i4++) {
                        int U = RecyclerView.U(dq3Var.a.getChildAt(i4));
                        View childAt = dq3Var.a.getChildAt(i4);
                        if (U != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = U;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - dq3Var.a.getPaddingTop();
                        if (eq3Var.O) {
                            f = 0.0f;
                        }
                        if (dq3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((dq3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            bi6Var.g1(i, (int) top);
                            break;
                        }
                    }
                }
                break;
            default:
                dq3Var.d.S(dq3Var.M);
                dq3Var.O.U = true;
                aq3 aq3Var2 = dq3Var.a;
                aq3Var2.n3 = true;
                dq3Var.L = false;
                aq3Var2.invalidate();
                break;
        }
    }
}
