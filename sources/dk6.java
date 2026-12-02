// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class dk6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ ek6 d;
    public long a = System.currentTimeMillis();
    public final ck6 c = new ck6(this, (byte) 0);

    public dk6(ek6 ek6Var) {
        this.d = ek6Var;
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
