// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class c38 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ b38 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ j38 c;

    public c38(j38 j38Var, b38 b38Var, int i) {
        this.c = j38Var;
        this.a = b38Var;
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
