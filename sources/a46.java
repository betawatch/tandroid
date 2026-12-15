// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class a46 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ b46 c;

    public a46(b46 b46Var, boolean z, View view) {
        this.c = b46Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        b46 b46Var = this.c;
        if (z) {
            b46Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(b46Var.j);
        view2.addOnLayoutChangeListener(b46Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        b46 b46Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(b46Var.j);
        view2.removeOnLayoutChangeListener(b46Var.i);
    }
}
