// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                ny5 ny5Var = (ny5) obj2;
                ny5Var.m = null;
                ny5Var.w((ViewGroup) obj);
                View view2 = ny5Var.H0;
                if (view2 != null) {
                    view2.setPressed(false);
                    ny5Var.H0 = null;
                }
                if (ny5Var.G0 != null && (view = ny5Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                ny5Var.G0 = null;
                ny5Var.Q();
                Runnable runnable = ny5Var.p;
                if (runnable != null) {
                    runnable.run();
                    ny5Var.p = null;
                    break;
                }
                break;
        }
    }
}
