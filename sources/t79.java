// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class t79 extends ne0 {
    public final /* synthetic */ boolean H;
    public final /* synthetic */ u79 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public t79(u79 u79Var, Context context, int i) {
        super(context);
        this.I = u79Var;
        this.H = i;
    }

    @Override // ne0, android.view.View
    public final void onDraw(Canvas canvas) {
        u79 u79Var = this.I;
        b92 b92Var = u79Var.F;
        g97 g97Var = u79.I;
        if (!this.H) {
            super.onDraw(canvas);
        } else {
            b92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            tbb.h(u79Var.E, canvas, getImageReceiver(), b92Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
