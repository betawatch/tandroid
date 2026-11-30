// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gh6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ hh6 d;
    public long a = System.currentTimeMillis();
    public final fh6 c = new fh6(this, (byte) 0);

    public gh6(hh6 hh6Var) {
        this.d = hh6Var;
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
