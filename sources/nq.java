// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nq implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nq(Object obj, Object obj2, byte b) {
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
                ViewTreeObserver viewTreeObserver = ((oq) obj2).X.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((gq) obj);
                    break;
                }
                break;
            default:
                by5 by5Var = (by5) obj2;
                by5Var.m = null;
                by5Var.w((ViewGroup) obj);
                View view2 = by5Var.A0;
                if (view2 != null) {
                    view2.setPressed(false);
                    by5Var.A0 = null;
                }
                if (by5Var.z0 != null && (view = by5Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                by5Var.z0 = null;
                by5Var.Q();
                Runnable runnable = by5Var.p;
                if (runnable != null) {
                    runnable.run();
                    by5Var.p = null;
                    break;
                }
                break;
        }
    }
}
