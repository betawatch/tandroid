// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fc9 extends mf0 {
    public final /* synthetic */ boolean H;
    public final /* synthetic */ gc9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public fc9(gc9 gc9Var, Context context, int i) {
        super(context);
        this.I = gc9Var;
        this.H = i;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        gc9 gc9Var = this.I;
        v92 v92Var = gc9Var.F;
        ic7 ic7Var = gc9.I;
        if (!this.H) {
            super.onDraw(canvas);
        } else {
            v92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            sgb.h(gc9Var.E, canvas, getImageReceiver(), v92Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
