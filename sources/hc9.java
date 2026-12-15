// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hc9 extends mf0 {
    public final /* synthetic */ boolean H;
    public final /* synthetic */ ic9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public hc9(ic9 ic9Var, Context context, int i) {
        super(context);
        this.I = ic9Var;
        this.H = i;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        ic9 ic9Var = this.I;
        v92 v92Var = ic9Var.F;
        kc7 kc7Var = ic9.I;
        if (!this.H) {
            super.onDraw(canvas);
        } else {
            v92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            ugb.h(ic9Var.E, canvas, getImageReceiver(), v92Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
