// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hp7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ gp7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ op7 c;

    public hp7(op7 op7Var, gp7 gp7Var, int i) {
        this.c = op7Var;
        this.a = gp7Var;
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
