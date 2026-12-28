// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u98 b;

    public /* synthetic */ m88(u98 u98Var, byte b) {
        this.a = b;
        this.b = u98Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        u98 u98Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = u98Var.d0;
                if (viewGroupArr == null || (viewGroup = viewGroupArr[0]) == null || viewGroup.getVisibility() != 0) {
                    return;
                }
                u98Var.c0[0].requestFocus();
                nm.J3(u98Var.c0[0]);
                return;
            case 1:
                u98Var.presentFragment(u98Var.l1, true);
                u98Var.l1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = u98Var.e0;
                if (editTextBoldCursorArr != null) {
                    u98Var.T1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                nm.J3(u98Var.c0[2]);
                return;
            case 4:
                break;
            case 5:
                u98Var.I1();
                return;
            default:
                u98Var.finishFragment();
                return;
        }
        while (i < u98Var.g0.getChildCount()) {
            View childAt = u98Var.g0.getChildAt(i);
            if (childAt instanceof t98) {
                u98Var.g0.removeView(childAt);
                i--;
            }
            i++;
        }
        u98Var.I1();
        u98Var.u1.clear();
        u98Var.t1.clear();
        u98Var.H.values.clear();
        u98Var.c2();
    }
}
