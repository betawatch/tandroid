// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ec9 extends mf0 {
    public final /* synthetic */ boolean H;
    public final /* synthetic */ fc9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ec9(fc9 fc9Var, Context context, int i) {
        super(context);
        this.I = fc9Var;
        this.H = i;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        fc9 fc9Var = this.I;
        v92 v92Var = fc9Var.F;
        hc7 hc7Var = fc9.I;
        if (!this.H) {
            super.onDraw(canvas);
        } else {
            v92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            rgb.h(fc9Var.E, canvas, getImageReceiver(), v92Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
