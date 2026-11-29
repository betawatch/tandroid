// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s59 extends df0 {
    public final /* synthetic */ boolean H;
    public final /* synthetic */ t59 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public s59(t59 t59Var, Context context, int i) {
        super(context);
        this.I = t59Var;
        this.H = i;
    }

    @Override // df0, android.view.View
    public final void onDraw(Canvas canvas) {
        t59 t59Var = this.I;
        d92 d92Var = t59Var.F;
        x77 x77Var = t59.I;
        if (!this.H) {
            super.onDraw(canvas);
        } else {
            d92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            q9b.h(t59Var.E, canvas, getImageReceiver(), d92Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
