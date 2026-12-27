// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                y66 y66Var = (y66) obj2;
                y66Var.m = null;
                y66Var.w((ViewGroup) obj);
                View view2 = y66Var.L0;
                if (view2 != null) {
                    view2.setPressed(false);
                    y66Var.L0 = null;
                }
                if (y66Var.K0 != null && (view = y66Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                y66Var.K0 = null;
                y66Var.Q();
                Runnable runnable = y66Var.p;
                if (runnable != null) {
                    runnable.run();
                    y66Var.p = null;
                    break;
                }
                break;
        }
    }
}
