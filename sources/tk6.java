// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tk6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ uk6 d;
    public long a = System.currentTimeMillis();
    public final sk6 c = new sk6(this, (byte) 0);

    public tk6(uk6 uk6Var) {
        this.d = uk6Var;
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
