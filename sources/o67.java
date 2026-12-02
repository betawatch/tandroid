// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
