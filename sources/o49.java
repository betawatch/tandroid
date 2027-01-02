// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o49 extends vf0 {
    public final /* synthetic */ boolean K;
    public final /* synthetic */ p49 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public o49(p49 p49Var, Context context, int i) {
        super(context);
        this.L = p49Var;
        this.K = i;
    }

    @Override // vf0, android.view.View
    public final void onDraw(Canvas canvas) {
        p49 p49Var = this.L;
        t72 t72Var = p49Var.I;
        o67 o67Var = p49.L;
        if (!this.K) {
            super.onDraw(canvas);
        } else {
            t72Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            c4b.h(p49Var.H, canvas, getImageReceiver(), t72Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.L.I.a(this, motionEvent);
    }
}
