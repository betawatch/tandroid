// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class a67 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ c67 a;

    public a67(c67 c67Var) {
        this.a = c67Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
