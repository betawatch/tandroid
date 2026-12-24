// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class r08 extends ni4 {
    public final /* synthetic */ int I;
    public final /* synthetic */ aq0 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r08(aq0 aq0Var, Context context, x08 x08Var, h8c h8cVar, ds7 ds7Var, int i) {
        super(context, x08Var, h8cVar, ds7Var);
        this.J = aq0Var;
        this.I = i;
    }

    @Override // ni4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((c18) this.J.c).b1(this.I) && super.onInterceptTouchEvent(motionEvent);
    }
}
