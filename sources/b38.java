// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class b38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i48 b;

    public /* synthetic */ b38(i48 i48Var, byte b) {
        this.a = b;
        this.b = i48Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        i48 i48Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = i48Var.d0;
                if (viewGroupArr == null || (viewGroup = viewGroupArr[0]) == null || viewGroup.getVisibility() != 0) {
                    return;
                }
                i48Var.c0[0].requestFocus();
                pm.J3(i48Var.c0[0]);
                return;
            case 1:
                i48Var.presentFragment(i48Var.l1, true);
                i48Var.l1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = i48Var.e0;
                if (editTextBoldCursorArr != null) {
                    i48Var.T1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                pm.J3(i48Var.c0[2]);
                return;
            case 4:
                break;
            case 5:
                i48Var.I1();
                return;
            default:
                i48Var.finishFragment();
                return;
        }
        while (i < i48Var.g0.getChildCount()) {
            View childAt = i48Var.g0.getChildAt(i);
            if (childAt instanceof h48) {
                i48Var.g0.removeView(childAt);
                i--;
            }
            i++;
        }
        i48Var.I1();
        i48Var.u1.clear();
        i48Var.t1.clear();
        i48Var.H.values.clear();
        i48Var.c2();
    }
}
