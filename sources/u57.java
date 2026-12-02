// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
