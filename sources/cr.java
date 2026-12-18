// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cr implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cr(Object obj, Object obj2, byte b) {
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
                ViewTreeObserver viewTreeObserver = ((dr) obj2).a0.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((vq) obj);
                    break;
                }
                break;
            default:
                y56 y56Var = (y56) obj2;
                y56Var.m = null;
                y56Var.w((ViewGroup) obj);
                View view2 = y56Var.I0;
                if (view2 != null) {
                    view2.setPressed(false);
                    y56Var.I0 = null;
                }
                if (y56Var.H0 != null && (view = y56Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                y56Var.H0 = null;
                y56Var.Q();
                Runnable runnable = y56Var.p;
                if (runnable != null) {
                    runnable.run();
                    y56Var.p = null;
                    break;
                }
                break;
        }
    }
}
