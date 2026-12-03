// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class oq implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oq(Object obj, Object obj2, byte b) {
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
                ViewTreeObserver viewTreeObserver = ((pq) obj2).X.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((hq) obj);
                    break;
                }
                break;
            default:
                dy5 dy5Var = (dy5) obj2;
                dy5Var.m = null;
                dy5Var.w((ViewGroup) obj);
                View view2 = dy5Var.A0;
                if (view2 != null) {
                    view2.setPressed(false);
                    dy5Var.A0 = null;
                }
                if (dy5Var.z0 != null && (view = dy5Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                dy5Var.z0 = null;
                dy5Var.Q();
                Runnable runnable = dy5Var.p;
                if (runnable != null) {
                    runnable.run();
                    dy5Var.p = null;
                    break;
                }
                break;
        }
    }
}
