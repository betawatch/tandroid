// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class u57 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ w57 a;

    public u57(w57 w57Var) {
        this.a = w57Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
