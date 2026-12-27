// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mm4 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewTreeObserver.OnPreDrawListener d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ mm4(ViewGroup viewGroup, View view, FrameLayout frameLayout, ViewTreeObserver.OnPreDrawListener onPreDrawListener, byte b) {
        this.a = b;
        this.e = viewGroup;
        this.c = view;
        this.b = frameLayout;
        this.d = onPreDrawListener;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        byte b = this.a;
        View view = this.c;
        ViewGroup viewGroup = this.e;
        switch (b) {
            case 0:
                ((um4) viewGroup).y = null;
                ya1 ya1Var = (ya1) view;
                ya1Var.animate().cancel();
                ya1Var.animate().alpha(0.0f).setDuration(150L).setListener(new qi2(this, (byte) 29));
                break;
            default:
                ((ji6) viewGroup).s = null;
                ya1 ya1Var2 = (ya1) view;
                ya1Var2.animate().cancel();
                ya1Var2.animate().alpha(0.0f).setDuration(150L).setListener(new jo4(this, (byte) 21));
                break;
        }
    }
}
