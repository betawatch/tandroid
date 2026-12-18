// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pl4 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewTreeObserver.OnPreDrawListener d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ pl4(ViewGroup viewGroup, View view, FrameLayout frameLayout, ViewTreeObserver.OnPreDrawListener onPreDrawListener, byte b) {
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
                ((xl4) viewGroup).y = null;
                ea1 ea1Var = (ea1) view;
                ea1Var.animate().cancel();
                ea1Var.animate().alpha(0.0f).setDuration(150L).setListener(new bk2(this, (byte) 27));
                break;
            default:
                ((gh6) viewGroup).s = null;
                ea1 ea1Var2 = (ea1) view;
                ea1Var2.animate().cancel();
                ea1Var2.animate().alpha(0.0f).setDuration(150L).setListener(new g15(this, (byte) 19));
                break;
        }
    }
}
