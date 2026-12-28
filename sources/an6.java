// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class an6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ bn6 d;
    public long a = System.currentTimeMillis();
    public final zm6 c = new zm6(this, (byte) 0);

    public an6(bn6 bn6Var) {
        this.d = bn6Var;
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
