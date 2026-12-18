// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class o18 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ n18 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ v18 c;

    public o18(v18 v18Var, n18 n18Var, int i) {
        this.c = v18Var;
        this.a = n18Var;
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
