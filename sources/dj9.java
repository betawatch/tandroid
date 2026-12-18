// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dj9 extends xf0 {
    public final /* synthetic */ boolean K;
    public final /* synthetic */ ej9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public dj9(ej9 ej9Var, Context context, int i) {
        super(context);
        this.L = ej9Var;
        this.K = i;
    }

    @Override // xf0, android.view.View
    public final void onDraw(Canvas canvas) {
        ej9 ej9Var = this.L;
        ya2 ya2Var = ej9Var.I;
        zh7 zh7Var = ej9.L;
        if (!this.K) {
            super.onDraw(canvas);
        } else {
            ya2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            mob.h(ej9Var.H, canvas, getImageReceiver(), ya2Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.L.I.a(this, motionEvent);
    }
}
