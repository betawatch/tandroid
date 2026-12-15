// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                q06 q06Var = (q06) obj2;
                q06Var.m = null;
                q06Var.w((ViewGroup) obj);
                View view2 = q06Var.I0;
                if (view2 != null) {
                    view2.setPressed(false);
                    q06Var.I0 = null;
                }
                if (q06Var.H0 != null && (view = q06Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                q06Var.H0 = null;
                q06Var.Q();
                Runnable runnable = q06Var.p;
                if (runnable != null) {
                    runnable.run();
                    q06Var.p = null;
                    break;
                }
                break;
        }
    }
}
