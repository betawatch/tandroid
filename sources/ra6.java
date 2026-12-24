// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ra6 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ sa6 c;

    public ra6(sa6 sa6Var, boolean z, View view) {
        this.c = sa6Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        sa6 sa6Var = this.c;
        if (z) {
            sa6Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(sa6Var.j);
        view2.addOnLayoutChangeListener(sa6Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        sa6 sa6Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(sa6Var.j);
        view2.removeOnLayoutChangeListener(sa6Var.i);
    }
}
