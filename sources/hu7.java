// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hu7 extends td4 {
    public final /* synthetic */ int F;
    public final /* synthetic */ io0 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu7(io0 io0Var, Context context, nu7 nu7Var, k0c k0cVar, cm7 cm7Var, int i) {
        super(context, nu7Var, k0cVar, cm7Var);
        this.G = io0Var;
        this.F = i;
    }

    @Override // td4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((su7) this.G.c).U0(this.F) && super.onInterceptTouchEvent(motionEvent);
    }
}
