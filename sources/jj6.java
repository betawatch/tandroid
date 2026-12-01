// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jj6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ kj6 d;
    public long a = System.currentTimeMillis();
    public final ij6 c = new ij6(this, (byte) 0);

    public jj6(kj6 kj6Var) {
        this.d = kj6Var;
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
