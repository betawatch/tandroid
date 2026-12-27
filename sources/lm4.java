// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lm4 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewTreeObserver.OnPreDrawListener d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ lm4(ViewGroup viewGroup, View view, FrameLayout frameLayout, ViewTreeObserver.OnPreDrawListener onPreDrawListener, byte b) {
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
                ((tm4) viewGroup).y = null;
                xa1 xa1Var = (xa1) view;
                xa1Var.animate().cancel();
                xa1Var.animate().alpha(0.0f).setDuration(150L).setListener(new pi2(this, (byte) 29));
                break;
            default:
                ((hi6) viewGroup).s = null;
                xa1 xa1Var2 = (xa1) view;
                xa1Var2.animate().cancel();
                xa1Var2.animate().alpha(0.0f).setDuration(150L).setListener(new io4(this, (byte) 21));
                break;
        }
    }
}
