// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gq7 extends nc4 {
    public final /* synthetic */ int I;
    public final /* synthetic */ to0 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gq7(to0 to0Var, Context context, mq7 mq7Var, wue wueVar, uh7 uh7Var, int i) {
        super(context, mq7Var, wueVar, uh7Var);
        this.J = to0Var;
        this.I = i;
    }

    @Override // nc4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((rq7) this.J.c).b1(this.I) && super.onInterceptTouchEvent(motionEvent);
    }
}
