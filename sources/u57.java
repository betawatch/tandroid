// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
