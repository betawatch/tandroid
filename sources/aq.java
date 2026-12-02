// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
                hx5 hx5Var = (hx5) obj2;
                hx5Var.m = null;
                hx5Var.w((ViewGroup) obj);
                View view2 = hx5Var.A0;
                if (view2 != null) {
                    view2.setPressed(false);
                    hx5Var.A0 = null;
                }
                if (hx5Var.z0 != null && (view = hx5Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                hx5Var.z0 = null;
                hx5Var.Q();
                Runnable runnable = hx5Var.p;
                if (runnable != null) {
                    runnable.run();
                    hx5Var.p = null;
                    break;
                }
                break;
        }
    }
}
