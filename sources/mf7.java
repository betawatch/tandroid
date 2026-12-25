// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mf7 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ of7 a;

    public mf7(of7 of7Var) {
        this.a = of7Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
