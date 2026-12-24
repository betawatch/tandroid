// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
