// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class rv7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ qv7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ yv7 c;

    public rv7(yv7 yv7Var, qv7 qv7Var, int i) {
        this.c = yv7Var;
        this.a = qv7Var;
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
