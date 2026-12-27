// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ef7 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ gf7 a;

    public ef7(gf7 gf7Var) {
        this.a = gf7Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
