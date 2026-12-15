// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class t14 extends s14 {
    public final /* synthetic */ u14 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t14(u14 u14Var, Context context, int i) {
        super(u14Var.s, context, i);
        this.P = u14Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
