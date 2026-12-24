// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qw7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ pw7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ xw7 c;

    public qw7(xw7 xw7Var, pw7 pw7Var, int i) {
        this.c = xw7Var;
        this.a = pw7Var;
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
