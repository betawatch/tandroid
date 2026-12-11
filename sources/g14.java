// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class g14 extends f14 {
    public final /* synthetic */ h14 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g14(h14 h14Var, Context context, int i) {
        super(h14Var.s, context, i);
        this.P = h14Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
