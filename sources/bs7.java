// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bs7 extends fd4 {
    public final /* synthetic */ int F;
    public final /* synthetic */ ko0 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs7(ko0 ko0Var, Context context, hs7 hs7Var, ewb ewbVar, jh7 jh7Var, int i) {
        super(context, hs7Var, ewbVar, jh7Var);
        this.G = ko0Var;
        this.F = i;
    }

    @Override // fd4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((ms7) this.G.c).X0(this.F) && super.onInterceptTouchEvent(motionEvent);
    }
}
