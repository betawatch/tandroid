// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fx5 extends tsb {
    public final /* synthetic */ gx5 E;
    public final hw3 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx5(gx5 gx5Var, Context context) {
        super(context);
        this.E = gx5Var;
        this.x = new hw3(this, (byte) 18);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hw3 hw3Var = this.x;
        pl.r(hw3Var);
        if (this.y) {
            pl.f3(hw3Var, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pl.r(this.x);
    }
}
