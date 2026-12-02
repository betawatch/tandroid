// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class m89 extends af0 {
    public final /* synthetic */ boolean H;
    public final /* synthetic */ n89 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m89(n89 n89Var, Context context, int i) {
        super(context);
        this.I = n89Var;
        this.H = i;
    }

    @Override // af0, android.view.View
    public final void onDraw(Canvas canvas) {
        n89 n89Var = this.I;
        o92 o92Var = n89Var.F;
        z97 z97Var = n89.I;
        if (!this.H) {
            super.onDraw(canvas);
        } else {
            o92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            ncb.h(n89Var.E, canvas, getImageReceiver(), o92Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
