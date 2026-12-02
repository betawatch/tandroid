// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class r06 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ s06 c;

    public r06(s06 s06Var, boolean z, View view) {
        this.c = s06Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        s06 s06Var = this.c;
        if (z) {
            s06Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(s06Var.j);
        view2.addOnLayoutChangeListener(s06Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        s06 s06Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(s06Var.j);
        view2.removeOnLayoutChangeListener(s06Var.i);
    }
}
