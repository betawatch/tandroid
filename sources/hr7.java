// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class hr7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ gr7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ or7 c;

    public hr7(or7 or7Var, gr7 gr7Var, int i) {
        this.c = or7Var;
        this.a = gr7Var;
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
