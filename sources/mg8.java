// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wh8 b;

    public /* synthetic */ mg8(wh8 wh8Var, byte b) {
        this.a = b;
        this.b = wh8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        wh8 wh8Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = wh8Var.d0;
                if (viewGroupArr == null || (viewGroup = viewGroupArr[0]) == null || viewGroup.getVisibility() != 0) {
                    return;
                }
                wh8Var.c0[0].requestFocus();
                cn.I3(wh8Var.c0[0]);
                return;
            case 1:
                wh8Var.presentFragment(wh8Var.l1, true);
                wh8Var.l1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = wh8Var.e0;
                if (editTextBoldCursorArr != null) {
                    wh8Var.T1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                cn.I3(wh8Var.c0[2]);
                return;
            case 4:
                wh8Var.I1();
                return;
            case 5:
                break;
            default:
                wh8Var.finishFragment();
                return;
        }
        while (i < wh8Var.g0.getChildCount()) {
            View childAt = wh8Var.g0.getChildAt(i);
            if (childAt instanceof vh8) {
                wh8Var.g0.removeView(childAt);
                i--;
            }
            i++;
        }
        wh8Var.I1();
        wh8Var.u1.clear();
        wh8Var.t1.clear();
        wh8Var.H.values.clear();
        wh8Var.c2();
    }
}
