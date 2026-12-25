// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mt6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ nt6 d;
    public long a = System.currentTimeMillis();
    public final lt6 c = new lt6(this, (byte) 0);

    public mt6(nt6 nt6Var) {
        this.d = nt6Var;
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
