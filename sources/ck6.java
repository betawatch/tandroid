// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ck6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ dk6 d;
    public long a = System.currentTimeMillis();
    public final bk6 c = new bk6(this, (byte) 0);

    public ck6(dk6 dk6Var) {
        this.d = dk6Var;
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
