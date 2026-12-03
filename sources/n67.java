// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class n67 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ p67 a;

    public n67(p67 p67Var) {
        this.a = p67Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
