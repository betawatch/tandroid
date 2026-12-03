// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class p67 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ r67 a;

    public p67(r67 r67Var) {
        this.a = r67Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
