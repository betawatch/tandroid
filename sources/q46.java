// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class q46 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ r46 c;

    public q46(r46 r46Var, boolean z, View view) {
        this.c = r46Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        r46 r46Var = this.c;
        if (z) {
            r46Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(r46Var.j);
        view2.addOnLayoutChangeListener(r46Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        r46 r46Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(r46Var.j);
        view2.removeOnLayoutChangeListener(r46Var.i);
    }
}
