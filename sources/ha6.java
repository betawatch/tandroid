// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ha6 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ ia6 c;

    public ha6(ia6 ia6Var, boolean z, View view) {
        this.c = ia6Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        ia6 ia6Var = this.c;
        if (z) {
            ia6Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(ia6Var.j);
        view2.addOnLayoutChangeListener(ia6Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        ia6 ia6Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(ia6Var.j);
        view2.removeOnLayoutChangeListener(ia6Var.i);
    }
}
