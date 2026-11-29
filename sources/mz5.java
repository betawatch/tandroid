// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class mz5 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ nz5 c;

    public mz5(nz5 nz5Var, boolean z, View view) {
        this.c = nz5Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        nz5 nz5Var = this.c;
        if (z) {
            nz5Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(nz5Var.j);
        view2.addOnLayoutChangeListener(nz5Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        nz5 nz5Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(nz5Var.j);
        view2.removeOnLayoutChangeListener(nz5Var.i);
    }
}
