// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class eq7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ dq7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ lq7 c;

    public eq7(lq7 lq7Var, dq7 dq7Var, int i) {
        this.c = lq7Var;
        this.a = dq7Var;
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
