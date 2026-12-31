// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class c89 extends wf0 {
    public final /* synthetic */ boolean K;
    public final /* synthetic */ d89 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c89(d89 d89Var, Context context, int i) {
        super(context);
        this.L = d89Var;
        this.K = i;
    }

    @Override // wf0, android.view.View
    public final void onDraw(Canvas canvas) {
        d89 d89Var = this.L;
        k82 k82Var = d89Var.I;
        c97 c97Var = d89.L;
        if (!this.K) {
            super.onDraw(canvas);
        } else {
            k82Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            h9b.h(d89Var.H, canvas, getImageReceiver(), k82Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.L.I.a(this, motionEvent);
    }
}
