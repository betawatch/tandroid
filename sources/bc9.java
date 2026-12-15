// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bc9 extends mf0 {
    public final /* synthetic */ boolean H;
    public final /* synthetic */ cc9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public bc9(cc9 cc9Var, Context context, int i) {
        super(context);
        this.I = cc9Var;
        this.H = i;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        cc9 cc9Var = this.I;
        v92 v92Var = cc9Var.F;
        dc7 dc7Var = cc9.I;
        if (!this.H) {
            super.onDraw(canvas);
        } else {
            v92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            ogb.h(cc9Var.E, canvas, getImageReceiver(), v92Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
