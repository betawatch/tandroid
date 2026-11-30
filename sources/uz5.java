// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class uz5 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ vz5 c;

    public uz5(vz5 vz5Var, boolean z, View view) {
        this.c = vz5Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        vz5 vz5Var = this.c;
        if (z) {
            vz5Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(vz5Var.j);
        view2.addOnLayoutChangeListener(vz5Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        vz5 vz5Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(vz5Var.j);
        view2.removeOnLayoutChangeListener(vz5Var.i);
    }
}
