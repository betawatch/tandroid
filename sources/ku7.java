// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ku7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ ju7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ru7 c;

    public ku7(ru7 ru7Var, ju7 ju7Var, int i) {
        this.c = ru7Var;
        this.a = ju7Var;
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
