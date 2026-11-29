// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
                bw5 bw5Var = (bw5) obj2;
                bw5Var.m = null;
                bw5Var.v((ViewGroup) obj);
                View view2 = bw5Var.v0;
                if (view2 != null) {
                    view2.setPressed(false);
                    bw5Var.v0 = null;
                }
                if (bw5Var.u0 != null && (view = bw5Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                bw5Var.u0 = null;
                bw5Var.O();
                Runnable runnable = bw5Var.p;
                if (runnable != null) {
                    runnable.run();
                    bw5Var.p = null;
                    break;
                }
                break;
        }
    }
}
