// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hf8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rg8 b;

    public /* synthetic */ hf8(rg8 rg8Var, byte b) {
        this.a = b;
        this.b = rg8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        rg8 rg8Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = rg8Var.d0;
                if (viewGroupArr == null || (viewGroup = viewGroupArr[0]) == null || viewGroup.getVisibility() != 0) {
                    return;
                }
                rg8Var.c0[0].requestFocus();
                an.J3(rg8Var.c0[0]);
                return;
            case 1:
                rg8Var.presentFragment(rg8Var.l1, true);
                rg8Var.l1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = rg8Var.e0;
                if (editTextBoldCursorArr != null) {
                    rg8Var.T1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                an.J3(rg8Var.c0[2]);
                return;
            case 4:
                break;
            case 5:
                rg8Var.I1();
                return;
            default:
                rg8Var.finishFragment();
                return;
        }
        while (i < rg8Var.g0.getChildCount()) {
            View childAt = rg8Var.g0.getChildAt(i);
            if (childAt instanceof qg8) {
                rg8Var.g0.removeView(childAt);
                i--;
            }
            i++;
        }
        rg8Var.I1();
        rg8Var.u1.clear();
        rg8Var.t1.clear();
        rg8Var.H.values.clear();
        rg8Var.c2();
    }
}
