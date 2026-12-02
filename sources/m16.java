// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class m16 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ n16 c;

    public m16(n16 n16Var, boolean z, View view) {
        this.c = n16Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        n16 n16Var = this.c;
        if (z) {
            n16Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(n16Var.j);
        view2.addOnLayoutChangeListener(n16Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        n16 n16Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(n16Var.j);
        view2.removeOnLayoutChangeListener(n16Var.i);
    }
}
