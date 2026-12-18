// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class j96 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ k96 c;

    public j96(k96 k96Var, boolean z, View view) {
        this.c = k96Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        k96 k96Var = this.c;
        if (z) {
            k96Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(k96Var.j);
        view2.addOnLayoutChangeListener(k96Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        k96 k96Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(k96Var.j);
        view2.removeOnLayoutChangeListener(k96Var.i);
    }
}
