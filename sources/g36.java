// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class g36 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ h36 c;

    public g36(h36 h36Var, boolean z, View view) {
        this.c = h36Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        h36 h36Var = this.c;
        if (z) {
            h36Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(h36Var.j);
        view2.addOnLayoutChangeListener(h36Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        h36 h36Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(h36Var.j);
        view2.removeOnLayoutChangeListener(h36Var.i);
    }
}
