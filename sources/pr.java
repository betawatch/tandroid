// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                uv5 uv5Var = (uv5) obj2;
                uv5Var.m = null;
                uv5Var.w((ViewGroup) obj);
                View view2 = uv5Var.L0;
                if (view2 != null) {
                    view2.setPressed(false);
                    uv5Var.L0 = null;
                }
                if (uv5Var.K0 != null && (view = uv5Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                uv5Var.K0 = null;
                uv5Var.Q();
                Runnable runnable = uv5Var.p;
                if (runnable != null) {
                    runnable.run();
                    uv5Var.p = null;
                    break;
                }
                break;
        }
    }
}
