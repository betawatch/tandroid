// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
