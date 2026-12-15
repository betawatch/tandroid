// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hv7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ gv7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ov7 c;

    public hv7(ov7 ov7Var, gv7 gv7Var, int i) {
        this.c = ov7Var;
        this.a = gv7Var;
        this.b = i;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.c.a(this.a, this.b);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.c.n(this.a, this.b);
    }
}
