// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kd9 extends cg0 {
    public final /* synthetic */ boolean K;
    public final /* synthetic */ ld9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public kd9(ld9 ld9Var, Context context, int i) {
        super(context);
        this.L = ld9Var;
        this.K = i;
    }

    @Override // cg0, android.view.View
    public final void onDraw(Canvas canvas) {
        ld9 ld9Var = this.L;
        r92 r92Var = ld9Var.I;
        gd7 gd7Var = ld9.L;
        if (!this.K) {
            super.onDraw(canvas);
        } else {
            r92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            mgb.h(ld9Var.H, canvas, getImageReceiver(), r92Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.L.I.a(this, motionEvent);
    }
}
