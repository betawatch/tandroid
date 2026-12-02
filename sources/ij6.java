// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ij6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ jj6 d;
    public long a = System.currentTimeMillis();
    public final hj6 c = new hj6(this, (byte) 0);

    public ij6(jj6 jj6Var) {
        this.d = jj6Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.b = true;
        view.post(this.c);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.b = false;
        view.removeCallbacks(this.c);
    }
}
