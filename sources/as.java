// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class as implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ as(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        View view;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ViewTreeObserver viewTreeObserver = ((bs) obj2).a0.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((tr) obj);
                    break;
                }
                break;
            default:
                w66 w66Var = (w66) obj2;
                w66Var.m = null;
                w66Var.w((ViewGroup) obj);
                View view2 = w66Var.L0;
                if (view2 != null) {
                    view2.setPressed(false);
                    w66Var.L0 = null;
                }
                if (w66Var.K0 != null && (view = w66Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                w66Var.K0 = null;
                w66Var.Q();
                Runnable runnable = w66Var.p;
                if (runnable != null) {
                    runnable.run();
                    w66Var.p = null;
                    break;
                }
                break;
        }
    }
}
