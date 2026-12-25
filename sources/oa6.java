// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class oa6 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ pa6 c;

    public oa6(pa6 pa6Var, boolean z, View view) {
        this.c = pa6Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        pa6 pa6Var = this.c;
        if (z) {
            pa6Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(pa6Var.j);
        view2.addOnLayoutChangeListener(pa6Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        pa6 pa6Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(pa6Var.j);
        view2.removeOnLayoutChangeListener(pa6Var.i);
    }
}
