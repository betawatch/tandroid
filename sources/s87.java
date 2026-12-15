// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class s87 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ u87 a;

    public s87(u87 u87Var) {
        this.a = u87Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
