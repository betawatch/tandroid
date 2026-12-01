// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
