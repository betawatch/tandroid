// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class mq7 extends oc4 {
    public final /* synthetic */ int F;
    public final /* synthetic */ zn0 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq7(zn0 zn0Var, Context context, tq7 tq7Var, stb stbVar, oi7 oi7Var, int i) {
        super(context, tq7Var, stbVar, oi7Var);
        this.G = zn0Var;
        this.F = i;
    }

    @Override // oc4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((xq7) this.G.c).F0(this.F) && super.onInterceptTouchEvent(motionEvent);
    }
}
