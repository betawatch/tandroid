// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l89 extends af0 {
    public final /* synthetic */ boolean H;
    public final /* synthetic */ m89 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public l89(m89 m89Var, Context context, int i) {
        super(context);
        this.I = m89Var;
        this.H = i;
    }

    @Override // af0, android.view.View
    public final void onDraw(Canvas canvas) {
        m89 m89Var = this.I;
        o92 o92Var = m89Var.F;
        y97 y97Var = m89.I;
        if (!this.H) {
            super.onDraw(canvas);
        } else {
            o92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            mcb.h(m89Var.E, canvas, getImageReceiver(), o92Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
