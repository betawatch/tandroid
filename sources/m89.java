// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class m89 extends bf0 {
    public final /* synthetic */ boolean H;
    public final /* synthetic */ n89 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m89(n89 n89Var, Context context, int i) {
        super(context);
        this.I = n89Var;
        this.H = i;
    }

    @Override // bf0, android.view.View
    public final void onDraw(Canvas canvas) {
        n89 n89Var = this.I;
        p92 p92Var = n89Var.F;
        aa7 aa7Var = n89.I;
        if (!this.H) {
            super.onDraw(canvas);
        } else {
            p92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            ocb.h(n89Var.E, canvas, getImageReceiver(), p92Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
