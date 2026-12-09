// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                wz5 wz5Var = (wz5) obj2;
                wz5Var.m = null;
                wz5Var.w((ViewGroup) obj);
                View view2 = wz5Var.I0;
                if (view2 != null) {
                    view2.setPressed(false);
                    wz5Var.I0 = null;
                }
                if (wz5Var.H0 != null && (view = wz5Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                wz5Var.H0 = null;
                wz5Var.Q();
                Runnable runnable = wz5Var.p;
                if (runnable != null) {
                    runnable.run();
                    wz5Var.p = null;
                    break;
                }
                break;
        }
    }
}
