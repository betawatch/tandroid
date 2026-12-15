// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class c46 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ d46 c;

    public c46(d46 d46Var, boolean z, View view) {
        this.c = d46Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        d46 d46Var = this.c;
        if (z) {
            d46Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(d46Var.j);
        view2.addOnLayoutChangeListener(d46Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        d46 d46Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(d46Var.j);
        view2.removeOnLayoutChangeListener(d46Var.i);
    }
}
