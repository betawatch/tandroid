// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pr implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pr(Object obj, Object obj2, byte b) {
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
                ViewTreeObserver viewTreeObserver = ((qr) obj2).a0.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((ir) obj);
                    break;
                }
                break;
            default:
                wx5 wx5Var = (wx5) obj2;
                wx5Var.m = null;
                wx5Var.w((ViewGroup) obj);
                View view2 = wx5Var.L0;
                if (view2 != null) {
                    view2.setPressed(false);
                    wx5Var.L0 = null;
                }
                if (wx5Var.K0 != null && (view = wx5Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                wx5Var.K0 = null;
                wx5Var.Q();
                Runnable runnable = wx5Var.p;
                if (runnable != null) {
                    runnable.run();
                    wx5Var.p = null;
                    break;
                }
                break;
        }
    }
}
