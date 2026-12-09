// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jb9 extends lf0 {
    public final /* synthetic */ boolean H;
    public final /* synthetic */ kb9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public jb9(kb9 kb9Var, Context context, int i) {
        super(context);
        this.I = kb9Var;
        this.H = i;
    }

    @Override // lf0, android.view.View
    public final void onDraw(Canvas canvas) {
        kb9 kb9Var = this.I;
        x92 x92Var = kb9Var.F;
        vb7 vb7Var = kb9.I;
        if (!this.H) {
            super.onDraw(canvas);
        } else {
            x92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            hfb.h(kb9Var.E, canvas, getImageReceiver(), x92Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
