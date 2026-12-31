// default package

import android.view.View;
import android.widget.PopupWindow;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
                    q7Var.x();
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
                wu1 wu1Var = (wu1) obj;
                wu1Var.p9 = null;
                wu1Var.u9 = null;
                wu1Var.t9 = null;
                wu1Var.G0.R = true;
                wu1Var.F6(false, true, 0.0f);
                xr1 xr1Var = wu1Var.e0;
                if (xr1Var != null && xr1Var.getEditField() != null) {
                    wu1Var.e0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 3:
                er1 er1Var = (er1) obj;
                er1Var.b = null;
                wu1 wu1Var2 = er1Var.x;
                wu1Var2.p9 = null;
                wu1Var2.u9 = null;
                wu1Var2.t9 = null;
                wu1Var2.G0.R = true;
                if (wu1Var2.q9) {
                    wu1Var2.F6(false, true, 0.0f);
                } else {
                    wu1Var2.q9 = true;
                }
                xr1 xr1Var2 = wu1Var2.e0;
                if (xr1Var2 != null && xr1Var2.getEditField() != null) {
                    wu1Var2.e0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 4:
                i9 i9Var = (i9) obj;
                i9Var.l();
                i9Var.a = false;
                break;
            case 5:
                ((j26) obj).x1.d();
                break;
            case 6:
                ((g38) obj).o1.d();
                break;
            default:
                d4g d4gVar = (d4g) obj;
                d4gVar.getViewTreeObserver().removeOnGlobalLayoutListener(d4gVar.L);
                d4gVar.getViewTreeObserver().removeOnScrollChangedListener(d4gVar.M);
                break;
        }
    }
}
