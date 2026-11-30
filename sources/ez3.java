// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ez3 extends dz3 {
    public final /* synthetic */ fz3 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez3(fz3 fz3Var, Context context, int i) {
        super(fz3Var.s, context, i);
        this.P = fz3Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
