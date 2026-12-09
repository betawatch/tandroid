// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class os7 extends gd4 {
    public final /* synthetic */ int F;
    public final /* synthetic */ jo0 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os7(jo0 jo0Var, Context context, us7 us7Var, iwb iwbVar, xh7 xh7Var, int i) {
        super(context, us7Var, iwbVar, xh7Var);
        this.G = jo0Var;
        this.F = i;
    }

    @Override // gd4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((zs7) this.G.c).W0(this.F) && super.onInterceptTouchEvent(motionEvent);
    }
}
