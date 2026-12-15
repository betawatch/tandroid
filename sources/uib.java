// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class uib extends FrameLayout {
    public final Paint a;
    public final gn b;
    public final /* synthetic */ rxb c;
    public final /* synthetic */ xib d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uib(xib xibVar, Context context, rxb rxbVar) {
        super(context);
        this.d = xibVar;
        this.c = rxbVar;
        this.a = new Paint(1);
        this.b = new gn(this, 0L, 350L, f73.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0 = vxb.u0(vxb.b5, this.c);
        Paint paint = this.a;
        paint.setColor(u0);
        xib xibVar = this.d;
        float max = Math.max(0.0f, xibVar.y0());
        boolean z = max < ((float) bm.m);
        gn gnVar = this.b;
        float U1 = bm.U1(max, 0.0f, gnVar.d(z));
        RectF rectF = bm.P;
        rectF.set(xibVar.s0, U1, getWidth() - xibVar.s0, bm.M(14.0f) + getHeight());
        float M = (1.0f - gnVar.c) * bm.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        xibVar.m1.setTranslationY(Math.max(bm.M(8.0f) + bm.m, bm.M(14.0f) + U1));
        canvas.save();
        canvas.clipRect(xibVar.s0, bm.M(14.0f) + bm.m, getWidth() - xibVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        xib xibVar = this.d;
        if (y >= xibVar.y0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        xibVar.dismiss();
        return true;
    }
}
