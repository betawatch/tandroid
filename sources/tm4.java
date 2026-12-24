// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tm4 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewTreeObserver.OnPreDrawListener d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ tm4(ViewGroup viewGroup, View view, FrameLayout frameLayout, ViewTreeObserver.OnPreDrawListener onPreDrawListener, byte b) {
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
                ((bn4) viewGroup).y = null;
                eb1 eb1Var = (eb1) view;
                eb1Var.animate().cancel();
                eb1Var.animate().alpha(0.0f).setDuration(150L).setListener(new zi2(this, (byte) 29));
                break;
            default:
                ((pi6) viewGroup).s = null;
                eb1 eb1Var2 = (eb1) view;
                eb1Var2.animate().cancel();
                eb1Var2.animate().alpha(0.0f).setDuration(150L).setListener(new so4(this, (byte) 21));
                break;
        }
    }
}
