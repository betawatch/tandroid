// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cs implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cs(Object obj, Object obj2, byte b) {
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
                ViewTreeObserver viewTreeObserver = ((ds) obj2).a0.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((vr) obj);
                    break;
                }
                break;
            default:
                g76 g76Var = (g76) obj2;
                g76Var.m = null;
                g76Var.w((ViewGroup) obj);
                View view2 = g76Var.I0;
                if (view2 != null) {
                    view2.setPressed(false);
                    g76Var.I0 = null;
                }
                if (g76Var.H0 != null && (view = g76Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                g76Var.H0 = null;
                g76Var.Q();
                Runnable runnable = g76Var.p;
                if (runnable != null) {
                    runnable.run();
                    g76Var.p = null;
                    break;
                }
                break;
        }
    }
}
