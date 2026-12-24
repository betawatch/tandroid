// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class v14 extends u14 {
    public final /* synthetic */ w14 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v14(w14 w14Var, Context context, int i) {
        super(w14Var.s, context, i);
        this.P = w14Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
