// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ar implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ar(Object obj, Object obj2, byte b) {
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
                ViewTreeObserver viewTreeObserver = ((br) obj2).X.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((tq) obj);
                    break;
                }
                break;
            default:
                uz5 uz5Var = (uz5) obj2;
                uz5Var.m = null;
                uz5Var.w((ViewGroup) obj);
                View view2 = uz5Var.I0;
                if (view2 != null) {
                    view2.setPressed(false);
                    uz5Var.I0 = null;
                }
                if (uz5Var.H0 != null && (view = uz5Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                uz5Var.H0 = null;
                uz5Var.Q();
                Runnable runnable = uz5Var.p;
                if (runnable != null) {
                    runnable.run();
                    uz5Var.p = null;
                    break;
                }
                break;
        }
    }
}
