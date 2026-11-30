// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z28 b;

    public /* synthetic */ q18(z28 z28Var, byte b) {
        this.a = b;
        this.b = z28Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        z28 z28Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = z28Var.a0;
                if (viewGroupArr == null || (viewGroup = viewGroupArr[0]) == null || viewGroup.getVisibility() != 0) {
                    return;
                }
                z28Var.Z[0].requestFocus();
                gl.F3(z28Var.Z[0]);
                return;
            case 1:
                z28Var.presentFragment(z28Var.i1, true);
                z28Var.i1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = z28Var.b0;
                if (editTextBoldCursorArr != null) {
                    z28Var.K1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                gl.F3(z28Var.Z[2]);
                return;
            case 4:
                z28Var.z1();
                return;
            case 5:
                break;
            default:
                z28Var.finishFragment();
                return;
        }
        while (i < z28Var.d0.getChildCount()) {
            View childAt = z28Var.d0.getChildAt(i);
            if (childAt instanceof y28) {
                z28Var.d0.removeView(childAt);
                i--;
            }
            i++;
        }
        z28Var.z1();
        z28Var.r1.clear();
        z28Var.q1.clear();
        z28Var.E.values.clear();
        z28Var.T1();
    }
}
