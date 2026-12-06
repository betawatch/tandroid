// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tq implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tq(Object obj, Object obj2, byte b) {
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
                ViewTreeObserver viewTreeObserver = ((uq) obj2).X.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((mq) obj);
                    break;
                }
                break;
            default:
                sy5 sy5Var = (sy5) obj2;
                sy5Var.m = null;
                sy5Var.w((ViewGroup) obj);
                View view2 = sy5Var.I0;
                if (view2 != null) {
                    view2.setPressed(false);
                    sy5Var.I0 = null;
                }
                if (sy5Var.H0 != null && (view = sy5Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                sy5Var.H0 = null;
                sy5Var.Q();
                Runnable runnable = sy5Var.p;
                if (runnable != null) {
                    runnable.run();
                    sy5Var.p = null;
                    break;
                }
                break;
        }
    }
}
