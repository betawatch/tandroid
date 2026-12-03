// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class n16 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ o16 c;

    public n16(o16 o16Var, boolean z, View view) {
        this.c = o16Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        o16 o16Var = this.c;
        if (z) {
            o16Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(o16Var.j);
        view2.addOnLayoutChangeListener(o16Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        o16 o16Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(o16Var.j);
        view2.removeOnLayoutChangeListener(o16Var.i);
    }
}
