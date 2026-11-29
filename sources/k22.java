// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k22 extends tr4 {
    public final o22 L;

    public k22(o22 o22Var, wqb wqbVar, Context context) {
        super(context, wqbVar);
        this.L = o22Var;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.L.d1(this.r, true);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
