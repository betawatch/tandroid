// default package

import android.view.View;
import android.widget.PopupWindow;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a7 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                q7 q7Var = ((t7) obj).U;
                if (q7Var != null) {
                    q7Var.m();
                    break;
                }
                break;
            case 1:
                l lVar = (l) obj;
                View view = lVar.f;
                if (view != null) {
                    lVar.d = null;
                    view.invalidate();
                    lVar.f = null;
                    break;
                }
                break;
            case 2:
                ku1 ku1Var = (ku1) obj;
                ku1Var.p9 = null;
                ku1Var.u9 = null;
                ku1Var.t9 = null;
                ku1Var.G0.R = true;
                ku1Var.F6(false, true, 0.0f);
                pr1 pr1Var = ku1Var.e0;
                if (pr1Var != null && pr1Var.getEditField() != null) {
                    ku1Var.e0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 3:
                xq1 xq1Var = (xq1) obj;
                xq1Var.b = null;
                ku1 ku1Var2 = xq1Var.x;
                ku1Var2.p9 = null;
                ku1Var2.u9 = null;
                ku1Var2.t9 = null;
                ku1Var2.G0.R = true;
                if (ku1Var2.q9) {
                    ku1Var2.F6(false, true, 0.0f);
                } else {
                    ku1Var2.q9 = true;
                }
                pr1 pr1Var2 = ku1Var2.e0;
                if (pr1Var2 != null && pr1Var2.getEditField() != null) {
                    ku1Var2.e0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 4:
                i9 i9Var = (i9) obj;
                i9Var.l();
                i9Var.a = false;
                break;
            case 5:
                ((g06) obj).x1.d();
                break;
            case 6:
                ((q08) obj).o1.d();
                break;
            default:
                a4g a4gVar = (a4g) obj;
                a4gVar.getViewTreeObserver().removeOnGlobalLayoutListener(a4gVar.L);
                a4gVar.getViewTreeObserver().removeOnScrollChangedListener(a4gVar.M);
                break;
        }
    }
}
