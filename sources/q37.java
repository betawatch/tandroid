// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class q37 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ s37 a;

    public q37(s37 s37Var) {
        this.a = s37Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
