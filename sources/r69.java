// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r69 extends de0 {
    public final /* synthetic */ boolean H;
    public final /* synthetic */ s69 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public r69(s69 s69Var, Context context, int i) {
        super(context);
        this.I = s69Var;
        this.H = i;
    }

    @Override // de0, android.view.View
    public final void onDraw(Canvas canvas) {
        s69 s69Var = this.I;
        h82 h82Var = s69Var.F;
        f87 f87Var = s69.I;
        if (!this.H) {
            super.onDraw(canvas);
        } else {
            h82Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            pab.h(s69Var.E, canvas, getImageReceiver(), h82Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
