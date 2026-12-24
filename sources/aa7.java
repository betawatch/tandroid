// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class aa7 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ ca7 a;

    public aa7(ca7 ca7Var) {
        this.a = ca7Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
