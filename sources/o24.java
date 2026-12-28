// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class o24 extends n24 {
    public final /* synthetic */ p24 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o24(p24 p24Var, Context context, int i) {
        super(p24Var.s, context, i);
        this.S = p24Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.S.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
