// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sf7 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ uf7 a;

    public sf7(uf7 uf7Var) {
        this.a = uf7Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
