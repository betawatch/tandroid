// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kv7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ jv7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ rv7 c;

    public kv7(rv7 rv7Var, jv7 jv7Var, int i) {
        this.c = rv7Var;
        this.a = jv7Var;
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
