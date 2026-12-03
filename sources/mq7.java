// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class mq7 extends oc4 {
    public final /* synthetic */ int F;
    public final /* synthetic */ yn0 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq7(yn0 yn0Var, Context context, tq7 tq7Var, stb stbVar, ni7 ni7Var, int i) {
        super(context, tq7Var, stbVar, ni7Var);
        this.G = yn0Var;
        this.F = i;
    }

    @Override // oc4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((xq7) this.G.c).F0(this.F) && super.onInterceptTouchEvent(motionEvent);
    }
}
