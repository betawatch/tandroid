// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class oe7 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ qe7 a;

    public oe7(qe7 qe7Var) {
        this.a = qe7Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
