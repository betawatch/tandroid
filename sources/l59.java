// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class l59 extends de0 {
    public final /* synthetic */ boolean H;
    public final /* synthetic */ m59 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public l59(m59 m59Var, Context context, int i) {
        super(context);
        this.I = m59Var;
        this.H = i;
    }

    @Override // de0, android.view.View
    public final void onDraw(Canvas canvas) {
        m59 m59Var = this.I;
        g82 g82Var = m59Var.F;
        d77 d77Var = m59.I;
        if (!this.H) {
            super.onDraw(canvas);
        } else {
            g82Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            i9b.h(m59Var.E, canvas, getImageReceiver(), g82Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
