// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class i14 extends h14 {
    public final /* synthetic */ j14 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i14(j14 j14Var, Context context, int i) {
        super(j14Var.s, context, i);
        this.P = j14Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
