// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ok6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ pk6 d;
    public long a = System.currentTimeMillis();
    public final nk6 c = new nk6(this, (byte) 0);

    public ok6(pk6 pk6Var) {
        this.d = pk6Var;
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
