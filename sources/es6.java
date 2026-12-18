// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class es6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ fs6 d;
    public long a = System.currentTimeMillis();
    public final ds6 c = new ds6(this, (byte) 0);

    public es6(fs6 fs6Var) {
        this.d = fs6Var;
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
