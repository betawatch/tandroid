// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rb9 extends cg0 {
    public final /* synthetic */ boolean K;
    public final /* synthetic */ sb9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public rb9(sb9 sb9Var, Context context, int i) {
        super(context);
        this.L = sb9Var;
        this.K = i;
    }

    @Override // cg0, android.view.View
    public final void onDraw(Canvas canvas) {
        sb9 sb9Var = this.L;
        q92 q92Var = sb9Var.I;
        ac7 ac7Var = sb9.L;
        if (!this.K) {
            super.onDraw(canvas);
        } else {
            q92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            teb.h(sb9Var.H, canvas, getImageReceiver(), q92Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.L.I.a(this, motionEvent);
    }
}
