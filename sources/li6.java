// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class li6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ mi6 d;
    public long a = System.currentTimeMillis();
    public final ki6 c = new ki6(this, (byte) 0);

    public li6(mi6 mi6Var) {
        this.d = mi6Var;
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
