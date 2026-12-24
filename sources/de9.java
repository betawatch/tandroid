// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class de9 extends mf0 {
    public final /* synthetic */ boolean H;
    public final /* synthetic */ ee9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public de9(ee9 ee9Var, Context context, int i) {
        super(context);
        this.I = ee9Var;
        this.H = i;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        ee9 ee9Var = this.I;
        u92 u92Var = ee9Var.F;
        ld7 ld7Var = ee9.I;
        if (!this.H) {
            super.onDraw(canvas);
        } else {
            u92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            oib.h(ee9Var.E, canvas, getImageReceiver(), u92Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
