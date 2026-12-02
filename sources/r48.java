// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b68 b;

    public /* synthetic */ r48(b68 b68Var, byte b) {
        this.a = b;
        this.b = b68Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = b68Var.a0;
                if (viewGroupArr == null || (viewGroup = viewGroupArr[0]) == null || viewGroup.getVisibility() != 0) {
                    return;
                }
                b68Var.Z[0].requestFocus();
                ol.F3(b68Var.Z[0]);
                return;
            case 1:
                b68Var.presentFragment(b68Var.i1, true);
                b68Var.i1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = b68Var.b0;
                if (editTextBoldCursorArr != null) {
                    b68Var.L1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                ol.F3(b68Var.Z[2]);
                return;
            case 4:
                b68Var.A1();
                return;
            case 5:
                break;
            default:
                b68Var.finishFragment();
                return;
        }
        while (i < b68Var.d0.getChildCount()) {
            View childAt = b68Var.d0.getChildAt(i);
            if (childAt instanceof a68) {
                b68Var.d0.removeView(childAt);
                i--;
            }
            i++;
        }
        b68Var.A1();
        b68Var.r1.clear();
        b68Var.q1.clear();
        b68Var.E.values.clear();
        b68Var.U1();
    }
}
