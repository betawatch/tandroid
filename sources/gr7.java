// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class gr7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ fr7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ nr7 c;

    public gr7(nr7 nr7Var, fr7 fr7Var, int i) {
        this.c = nr7Var;
        this.a = fr7Var;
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
