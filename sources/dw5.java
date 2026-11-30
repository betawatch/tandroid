// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dw5 extends m8 {
    public final /* synthetic */ ViewGroup o;
    public final /* synthetic */ jw5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw5(jw5 jw5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.p = jw5Var;
        this.o = viewGroup;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.o;
        jw5 jw5Var = this.p;
        jw5Var.w(viewGroup);
        Runnable runnable = jw5Var.p;
        if (runnable != null) {
            runnable.run();
            jw5Var.p = null;
        }
    }
}
