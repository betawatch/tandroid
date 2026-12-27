// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class r56 extends xod {
    public final /* synthetic */ s56 H;
    public final u04 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r56(s56 s56Var, Context context) {
        super(context);
        this.H = s56Var;
        this.x = new u04(this, (byte) 18);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        u04 u04Var = this.x;
        an.r(u04Var);
        if (this.y) {
            an.i3(u04Var, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        an.r(this.x);
    }
}
