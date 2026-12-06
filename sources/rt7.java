// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rt7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ qt7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ yt7 c;

    public rt7(yt7 yt7Var, qt7 qt7Var, int i) {
        this.c = yt7Var;
        this.a = qt7Var;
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
