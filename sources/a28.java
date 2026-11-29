// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j38 b;

    public /* synthetic */ a28(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = j38Var.a0;
                if (viewGroupArr == null || (viewGroup = viewGroupArr[0]) == null || viewGroup.getVisibility() != 0) {
                    return;
                }
                j38Var.Z[0].requestFocus();
                hm.E3(j38Var.Z[0]);
                return;
            case 1:
                j38Var.presentFragment(j38Var.i1, true);
                j38Var.i1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = j38Var.b0;
                if (editTextBoldCursorArr != null) {
                    j38Var.L1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                hm.E3(j38Var.Z[2]);
                return;
            case 4:
                j38Var.A1();
                return;
            case 5:
                break;
            default:
                j38Var.finishFragment();
                return;
        }
        while (i < j38Var.d0.getChildCount()) {
            View childAt = j38Var.d0.getChildAt(i);
            if (childAt instanceof i38) {
                j38Var.d0.removeView(childAt);
                i--;
            }
            i++;
        }
        j38Var.A1();
        j38Var.r1.clear();
        j38Var.q1.clear();
        j38Var.E.values.clear();
        j38Var.U1();
    }
}
