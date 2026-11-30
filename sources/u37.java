// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class u37 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ w37 a;

    public u37(w37 w37Var) {
        this.a = w37Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
