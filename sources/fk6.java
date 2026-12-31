// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fk6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ gk6 d;
    public long a = System.currentTimeMillis();
    public final ek6 c = new ek6(this, (byte) 0);

    public fk6(gk6 gk6Var) {
        this.d = gk6Var;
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
