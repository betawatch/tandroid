// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ht7 extends ne4 {
    public final /* synthetic */ int I;
    public final /* synthetic */ ap0 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht7(ap0 ap0Var, Context context, nt7 nt7Var, wie wieVar, sk7 sk7Var, int i) {
        super(context, nt7Var, wieVar, sk7Var);
        this.J = ap0Var;
        this.I = i;
    }

    @Override // ne4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((st7) this.J.c).b1(this.I) && super.onInterceptTouchEvent(motionEvent);
    }
}
