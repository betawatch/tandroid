// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class it6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ jt6 d;
    public long a = System.currentTimeMillis();
    public final ht6 c = new ht6(this, (byte) 0);

    public it6(jt6 jt6Var) {
        this.d = jt6Var;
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
