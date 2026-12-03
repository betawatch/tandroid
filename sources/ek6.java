// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ek6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ fk6 d;
    public long a = System.currentTimeMillis();
    public final dk6 c = new dk6(this, (byte) 0);

    public ek6(fk6 fk6Var) {
        this.d = fk6Var;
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
