// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class o67 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ q67 a;

    public o67(q67 q67Var) {
        this.a = q67Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
