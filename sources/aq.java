// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class aq implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ aq(Object obj, Object obj2, byte b) {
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
                ViewTreeObserver viewTreeObserver = ((bq) obj2).X.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((tp) obj);
                    break;
                }
                break;
            default:
                ix5 ix5Var = (ix5) obj2;
                ix5Var.m = null;
                ix5Var.w((ViewGroup) obj);
                View view2 = ix5Var.A0;
                if (view2 != null) {
                    view2.setPressed(false);
                    ix5Var.A0 = null;
                }
                if (ix5Var.z0 != null && (view = ix5Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                ix5Var.z0 = null;
                ix5Var.Q();
                Runnable runnable = ix5Var.p;
                if (runnable != null) {
                    runnable.run();
                    ix5Var.p = null;
                    break;
                }
                break;
        }
    }
}
