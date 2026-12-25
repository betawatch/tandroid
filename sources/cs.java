// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                d76 d76Var = (d76) obj2;
                d76Var.m = null;
                d76Var.w((ViewGroup) obj);
                View view2 = d76Var.L0;
                if (view2 != null) {
                    view2.setPressed(false);
                    d76Var.L0 = null;
                }
                if (d76Var.K0 != null && (view = d76Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                d76Var.K0 = null;
                d76Var.Q();
                Runnable runnable = d76Var.p;
                if (runnable != null) {
                    runnable.run();
                    d76Var.p = null;
                    break;
                }
                break;
        }
    }
}
