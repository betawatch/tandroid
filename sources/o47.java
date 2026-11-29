// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class o47 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ q47 a;

    public o47(q47 q47Var) {
        this.a = q47Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
