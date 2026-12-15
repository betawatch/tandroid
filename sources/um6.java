// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class um6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ vm6 d;
    public long a = System.currentTimeMillis();
    public final tm6 c = new tm6(this, (byte) 0);

    public um6(vm6 vm6Var) {
        this.d = vm6Var;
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
