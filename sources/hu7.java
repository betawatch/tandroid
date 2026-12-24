// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hu7 extends td4 {
    public final /* synthetic */ int F;
    public final /* synthetic */ io0 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu7(io0 io0Var, Context context, nu7 nu7Var, k0c k0cVar, cm7 cm7Var, int i) {
        super(context, nu7Var, k0cVar, cm7Var);
        this.G = io0Var;
        this.F = i;
    }

    @Override // td4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((su7) this.G.c).U0(this.F) && super.onInterceptTouchEvent(motionEvent);
    }
}
