// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class f77 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ h77 a;

    public f77(h77 h77Var) {
        this.a = h77Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
