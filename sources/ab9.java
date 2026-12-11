// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ab9 extends lf0 {
    public final /* synthetic */ boolean H;
    public final /* synthetic */ bb9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ab9(bb9 bb9Var, Context context, int i) {
        super(context);
        this.I = bb9Var;
        this.H = i;
    }

    @Override // lf0, android.view.View
    public final void onDraw(Canvas canvas) {
        bb9 bb9Var = this.I;
        v92 v92Var = bb9Var.F;
        jb7 jb7Var = bb9.I;
        if (!this.H) {
            super.onDraw(canvas);
        } else {
            v92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            cfb.h(bb9Var.E, canvas, getImageReceiver(), v92Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
