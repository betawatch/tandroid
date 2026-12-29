// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class n46 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ o46 c;

    public n46(o46 o46Var, boolean z, View view) {
        this.c = o46Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        o46 o46Var = this.c;
        if (z) {
            o46Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(o46Var.j);
        view2.addOnLayoutChangeListener(o46Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        o46 o46Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(o46Var.j);
        view2.removeOnLayoutChangeListener(o46Var.i);
    }
}
