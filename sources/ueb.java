// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ueb extends FrameLayout {
    public final Paint a;
    public final tm b;
    public final /* synthetic */ rtb c;
    public final /* synthetic */ xeb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ueb(xeb xebVar, Context context, rtb rtbVar) {
        super(context);
        this.d = xebVar;
        this.c = rtbVar;
        this.a = new Paint(1);
        this.b = new tm(this, 0L, 350L, j63.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int v0 = wtb.v0(wtb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(v0);
        xeb xebVar = this.d;
        float max = Math.max(0.0f, xebVar.y0());
        boolean z = max < ((float) ol.m);
        tm tmVar = this.b;
        float S1 = ol.S1(max, 0.0f, tmVar.d(z));
        RectF rectF = ol.P;
        rectF.set(xebVar.s0, S1, getWidth() - xebVar.s0, ol.M(14.0f) + getHeight());
        float M = (1.0f - tmVar.c) * ol.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        xebVar.m1.setTranslationY(Math.max(ol.M(8.0f) + ol.m, ol.M(14.0f) + S1));
        canvas.save();
        canvas.clipRect(xebVar.s0, ol.M(14.0f) + ol.m, getWidth() - xebVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        xeb xebVar = this.d;
        if (y >= xebVar.y0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        xebVar.dismiss();
        return true;
    }
}
