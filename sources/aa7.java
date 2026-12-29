// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
