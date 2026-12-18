// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ez7 extends jh4 {
    public final /* synthetic */ int I;
    public final /* synthetic */ ap0 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez7(ap0 ap0Var, Context context, kz7 kz7Var, f6c f6cVar, do7 do7Var, int i) {
        super(context, kz7Var, f6cVar, do7Var);
        this.J = ap0Var;
        this.I = i;
    }

    @Override // jh4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((pz7) this.J.c).e1(this.I) && super.onInterceptTouchEvent(motionEvent);
    }
}
