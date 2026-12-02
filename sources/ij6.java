// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
