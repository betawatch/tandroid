// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fr7 extends cd4 {
    public final /* synthetic */ int F;
    public final /* synthetic */ eo0 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr7(eo0 eo0Var, Context context, mr7 mr7Var, nvb nvbVar, ej7 ej7Var, int i) {
        super(context, mr7Var, nvbVar, ej7Var);
        this.G = eo0Var;
        this.F = i;
    }

    @Override // cd4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((rr7) this.G.c).T0(this.F) && super.onInterceptTouchEvent(motionEvent);
    }
}
