// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ja6 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ ka6 c;

    public ja6(ka6 ka6Var, boolean z, View view) {
        this.c = ka6Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        ka6 ka6Var = this.c;
        if (z) {
            ka6Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(ka6Var.j);
        view2.addOnLayoutChangeListener(ka6Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        ka6 ka6Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(ka6Var.j);
        view2.removeOnLayoutChangeListener(ka6Var.i);
    }
}
