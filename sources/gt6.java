// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gt6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ ht6 d;
    public long a = System.currentTimeMillis();
    public final ft6 c = new ft6(this, (byte) 0);

    public gt6(ht6 ht6Var) {
        this.d = ht6Var;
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
