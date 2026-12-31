// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class c16 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ d16 c;

    public c16(d16 d16Var, boolean z, View view) {
        this.c = d16Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        d16 d16Var = this.c;
        if (z) {
            d16Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(d16Var.j);
        view2.addOnLayoutChangeListener(d16Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        d16 d16Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(d16Var.j);
        view2.removeOnLayoutChangeListener(d16Var.i);
    }
}
