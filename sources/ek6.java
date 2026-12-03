// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
