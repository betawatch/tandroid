// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class n08 extends gi4 {
    public final /* synthetic */ int I;
    public final /* synthetic */ wp0 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n08(wp0 wp0Var, Context context, t08 t08Var, krd krdVar, xr7 xr7Var, int i) {
        super(context, t08Var, krdVar, xr7Var);
        this.J = wp0Var;
        this.I = i;
    }

    @Override // gi4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((y08) this.J.c).b1(this.I) && super.onInterceptTouchEvent(motionEvent);
    }
}
