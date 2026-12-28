// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class m46 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ n46 c;

    public m46(n46 n46Var, boolean z, View view) {
        this.c = n46Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        n46 n46Var = this.c;
        if (z) {
            n46Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(n46Var.j);
        view2.addOnLayoutChangeListener(n46Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        n46 n46Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(n46Var.j);
        view2.removeOnLayoutChangeListener(n46Var.i);
    }
}
