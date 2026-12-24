// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class mn6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ nn6 d;
    public long a = System.currentTimeMillis();
    public final ln6 c = new ln6(this, (byte) 0);

    public mn6(nn6 nn6Var) {
        this.d = nn6Var;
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
