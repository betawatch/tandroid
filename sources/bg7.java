// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bg7 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ dg7 a;

    public bg7(dg7 dg7Var) {
        this.a = dg7Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
