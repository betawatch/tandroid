// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
