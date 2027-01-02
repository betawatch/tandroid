// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nv5 extends o8 {
    public final /* synthetic */ ViewGroup p;
    public final /* synthetic */ uv5 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv5(uv5 uv5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = uv5Var;
        this.p = viewGroup;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        uv5 uv5Var = this.q;
        uv5Var.w(viewGroup);
        Runnable runnable = uv5Var.p;
        if (runnable != null) {
            runnable.run();
            uv5Var.p = null;
        }
    }
}
