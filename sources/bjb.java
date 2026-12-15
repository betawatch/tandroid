// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class bjb extends FrameLayout {
    public final Paint a;
    public final gn b;
    public final /* synthetic */ yxb c;
    public final /* synthetic */ ejb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bjb(ejb ejbVar, Context context, yxb yxbVar) {
        super(context);
        this.d = ejbVar;
        this.c = yxbVar;
        this.a = new Paint(1);
        this.b = new gn(this, 0L, 350L, f73.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0 = cyb.u0(cyb.b5, this.c);
        Paint paint = this.a;
        paint.setColor(u0);
        ejb ejbVar = this.d;
        float max = Math.max(0.0f, ejbVar.y0());
        boolean z = max < ((float) bm.m);
        gn gnVar = this.b;
        float U1 = bm.U1(max, 0.0f, gnVar.d(z));
        RectF rectF = bm.P;
        rectF.set(ejbVar.s0, U1, getWidth() - ejbVar.s0, bm.M(14.0f) + getHeight());
        float M = (1.0f - gnVar.c) * bm.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        ejbVar.m1.setTranslationY(Math.max(bm.M(8.0f) + bm.m, bm.M(14.0f) + U1));
        canvas.save();
        canvas.clipRect(ejbVar.s0, bm.M(14.0f) + bm.m, getWidth() - ejbVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        ejb ejbVar = this.d;
        if (y >= ejbVar.y0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        ejbVar.dismiss();
        return true;
    }
}
