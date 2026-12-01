// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j58 b;

    public /* synthetic */ a48(j58 j58Var, byte b) {
        this.a = b;
        this.b = j58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        j58 j58Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = j58Var.a0;
                if (viewGroupArr == null || (viewGroup = viewGroupArr[0]) == null || viewGroup.getVisibility() != 0) {
                    return;
                }
                j58Var.Z[0].requestFocus();
                gl.F3(j58Var.Z[0]);
                return;
            case 1:
                j58Var.presentFragment(j58Var.i1, true);
                j58Var.i1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = j58Var.b0;
                if (editTextBoldCursorArr != null) {
                    j58Var.K1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                gl.F3(j58Var.Z[2]);
                return;
            case 4:
                j58Var.z1();
                return;
            case 5:
                break;
            default:
                j58Var.finishFragment();
                return;
        }
        while (i < j58Var.d0.getChildCount()) {
            View childAt = j58Var.d0.getChildAt(i);
            if (childAt instanceof i58) {
                j58Var.d0.removeView(childAt);
                i--;
            }
            i++;
        }
        j58Var.z1();
        j58Var.r1.clear();
        j58Var.q1.clear();
        j58Var.E.values.clear();
        j58Var.T1();
    }
}
