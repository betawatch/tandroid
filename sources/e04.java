// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class e04 extends d04 {
    public final /* synthetic */ f04 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e04(f04 f04Var, Context context, int i) {
        super(f04Var.s, context, i);
        this.P = f04Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
