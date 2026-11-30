// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ry5 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ sy5 c;

    public ry5(sy5 sy5Var, boolean z, View view) {
        this.c = sy5Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        sy5 sy5Var = this.c;
        if (z) {
            sy5Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(sy5Var.j);
        view2.addOnLayoutChangeListener(sy5Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        sy5 sy5Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(sy5Var.j);
        view2.removeOnLayoutChangeListener(sy5Var.i);
    }
}
