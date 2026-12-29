// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mu7 extends oe4 {
    public final /* synthetic */ int I;
    public final /* synthetic */ ap0 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu7(ap0 ap0Var, Context context, su7 su7Var, ule uleVar, yl7 yl7Var, int i) {
        super(context, su7Var, uleVar, yl7Var);
        this.J = ap0Var;
        this.I = i;
    }

    @Override // oe4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((xu7) this.J.c).b1(this.I) && super.onInterceptTouchEvent(motionEvent);
    }
}
