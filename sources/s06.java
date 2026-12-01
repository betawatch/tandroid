// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class s06 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ t06 c;

    public s06(t06 t06Var, boolean z, View view) {
        this.c = t06Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        t06 t06Var = this.c;
        if (z) {
            t06Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(t06Var.j);
        view2.addOnLayoutChangeListener(t06Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        t06 t06Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(t06Var.j);
        view2.removeOnLayoutChangeListener(t06Var.i);
    }
}
