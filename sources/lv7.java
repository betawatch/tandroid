// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class lv7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ kv7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ sv7 c;

    public lv7(sv7 sv7Var, kv7 kv7Var, int i) {
        this.c = sv7Var;
        this.a = kv7Var;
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
