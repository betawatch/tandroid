// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class nv7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ mv7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ uv7 c;

    public nv7(uv7 uv7Var, mv7 mv7Var, int i) {
        this.c = uv7Var;
        this.a = mv7Var;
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
