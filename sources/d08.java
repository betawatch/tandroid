// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d08 extends li4 {
    public final /* synthetic */ int I;
    public final /* synthetic */ zp0 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d08(zp0 zp0Var, Context context, j08 j08Var, z6c z6cVar, pr7 pr7Var, int i) {
        super(context, j08Var, z6cVar, pr7Var);
        this.J = zp0Var;
        this.I = i;
    }

    @Override // li4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((o08) this.J.c).b1(this.I) && super.onInterceptTouchEvent(motionEvent);
    }
}
