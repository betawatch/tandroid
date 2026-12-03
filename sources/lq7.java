// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lq7 extends nc4 {
    public final /* synthetic */ int F;
    public final /* synthetic */ yn0 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq7(yn0 yn0Var, Context context, sq7 sq7Var, rtb rtbVar, mi7 mi7Var, int i) {
        super(context, sq7Var, rtbVar, mi7Var);
        this.G = yn0Var;
        this.F = i;
    }

    @Override // nc4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((wq7) this.G.c).F0(this.F) && super.onInterceptTouchEvent(motionEvent);
    }
}
