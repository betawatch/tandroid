// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ea9 extends gf0 {
    public final /* synthetic */ boolean H;
    public final /* synthetic */ fa9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ea9(fa9 fa9Var, Context context, int i) {
        super(context);
        this.I = fa9Var;
        this.H = i;
    }

    @Override // gf0, android.view.View
    public final void onDraw(Canvas canvas) {
        fa9 fa9Var = this.I;
        t92 t92Var = fa9Var.F;
        qa7 qa7Var = fa9.I;
        if (!this.H) {
            super.onDraw(canvas);
        } else {
            t92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            meb.h(fa9Var.E, canvas, getImageReceiver(), t92Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
