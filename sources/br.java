// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class br implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ br(Object obj, Object obj2, byte b) {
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
                ViewTreeObserver viewTreeObserver = ((cr) obj2).X.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((uq) obj);
                    break;
                }
                break;
            default:
                g16 g16Var = (g16) obj2;
                g16Var.m = null;
                g16Var.w((ViewGroup) obj);
                View view2 = g16Var.I0;
                if (view2 != null) {
                    view2.setPressed(false);
                    g16Var.I0 = null;
                }
                if (g16Var.H0 != null && (view = g16Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                g16Var.H0 = null;
                g16Var.Q();
                Runnable runnable = g16Var.p;
                if (runnable != null) {
                    runnable.run();
                    g16Var.p = null;
                    break;
                }
                break;
        }
    }
}
