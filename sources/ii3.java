// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ck3 b;

    public /* synthetic */ ii3(ck3 ck3Var, byte b) {
        this.a = b;
        this.b = ck3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 1;
        ck3 ck3Var = this.b;
        switch (b) {
            case 0:
                ck3Var.d.f();
                break;
            case 1:
                dk3 dk3Var = ck3Var.O;
                zj3 zj3Var = ck3Var.a;
                if (zj3Var != null && zj3Var.getScrollState() == 0 && ck3Var.a.getChildCount() > 0 && ck3Var.a.getLayoutManager() != null) {
                    boolean z = ck3Var.s == 0 && dk3Var.F3() && ck3Var.w == 2;
                    float f = dk3Var.R;
                    h66 h66Var = (h66) ck3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i3 = -1;
                    for (int i4 = 0; i4 < ck3Var.a.getChildCount(); i4++) {
                        int U = RecyclerView.U(ck3Var.a.getChildAt(i4));
                        View childAt = ck3Var.a.getChildAt(i4);
                        if (U != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = U;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - ck3Var.a.getPaddingTop();
                        if (dk3Var.O) {
                            f = 0.0f;
                        }
                        if (ck3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((ck3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            h66Var.g1(i, (int) top);
                            break;
                        }
                    }
                }
                break;
            default:
                ck3Var.d.S(ck3Var.M);
                ck3Var.O.U = true;
                zj3 zj3Var2 = ck3Var.a;
                zj3Var2.n3 = true;
                ck3Var.L = false;
                zj3Var2.invalidate();
                break;
        }
    }
}
