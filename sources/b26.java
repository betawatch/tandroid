// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class b26 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ c26 c;

    public b26(c26 c26Var, boolean z, View view) {
        this.c = c26Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        c26 c26Var = this.c;
        if (z) {
            c26Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(c26Var.j);
        view2.addOnLayoutChangeListener(c26Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        c26 c26Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(c26Var.j);
        view2.removeOnLayoutChangeListener(c26Var.i);
    }
}
