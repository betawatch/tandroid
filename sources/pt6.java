// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pt6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ qt6 d;
    public long a = System.currentTimeMillis();
    public final ot6 c = new ot6(this, (byte) 0);

    public pt6(qt6 qt6Var) {
        this.d = qt6Var;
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
