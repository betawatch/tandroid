// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class f46 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ g46 c;

    public f46(g46 g46Var, boolean z, View view) {
        this.c = g46Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        g46 g46Var = this.c;
        if (z) {
            g46Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(g46Var.j);
        view2.addOnLayoutChangeListener(g46Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        g46 g46Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(g46Var.j);
        view2.removeOnLayoutChangeListener(g46Var.i);
    }
}
