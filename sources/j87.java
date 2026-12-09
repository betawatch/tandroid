// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class j87 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ l87 a;

    public j87(l87 l87Var) {
        this.a = l87Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
