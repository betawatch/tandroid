// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class d46 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ e46 c;

    public d46(e46 e46Var, boolean z, View view) {
        this.c = e46Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        e46 e46Var = this.c;
        if (z) {
            e46Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(e46Var.j);
        view2.addOnLayoutChangeListener(e46Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        e46 e46Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(e46Var.j);
        view2.removeOnLayoutChangeListener(e46Var.i);
    }
}
