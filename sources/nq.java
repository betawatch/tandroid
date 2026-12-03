// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                cy5 cy5Var = (cy5) obj2;
                cy5Var.m = null;
                cy5Var.w((ViewGroup) obj);
                View view2 = cy5Var.A0;
                if (view2 != null) {
                    view2.setPressed(false);
                    cy5Var.A0 = null;
                }
                if (cy5Var.z0 != null && (view = cy5Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                cy5Var.z0 = null;
                cy5Var.Q();
                Runnable runnable = cy5Var.p;
                if (runnable != null) {
                    runnable.run();
                    cy5Var.p = null;
                    break;
                }
                break;
        }
    }
}
