// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nr implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nr(Object obj, Object obj2, byte b) {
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
                ViewTreeObserver viewTreeObserver = ((or) obj2).a0.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((gr) obj);
                    break;
                }
                break;
            default:
                h16 h16Var = (h16) obj2;
                h16Var.m = null;
                h16Var.w((ViewGroup) obj);
                View view2 = h16Var.L0;
                if (view2 != null) {
                    view2.setPressed(false);
                    h16Var.L0 = null;
                }
                if (h16Var.K0 != null && (view = h16Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                h16Var.K0 = null;
                h16Var.Q();
                Runnable runnable = h16Var.p;
                if (runnable != null) {
                    runnable.run();
                    h16Var.p = null;
                    break;
                }
                break;
        }
    }
}
