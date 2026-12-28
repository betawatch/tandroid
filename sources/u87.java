// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class u87 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ w87 a;

    public u87(w87 w87Var) {
        this.a = w87Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
