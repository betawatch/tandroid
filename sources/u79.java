// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class u79 extends ne0 {
    public final /* synthetic */ boolean H;
    public final /* synthetic */ v79 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public u79(v79 v79Var, Context context, int i) {
        super(context);
        this.I = v79Var;
        this.H = i;
    }

    @Override // ne0, android.view.View
    public final void onDraw(Canvas canvas) {
        v79 v79Var = this.I;
        b92 b92Var = v79Var.F;
        f97 f97Var = v79.I;
        if (!this.H) {
            super.onDraw(canvas);
        } else {
            b92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            vbb.h(v79Var.E, canvas, getImageReceiver(), b92Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
