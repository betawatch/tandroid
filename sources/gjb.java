// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class gjb extends FrameLayout {
    public final Paint a;
    public final gn b;
    public final /* synthetic */ cyb c;
    public final /* synthetic */ jjb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gjb(jjb jjbVar, Context context, cyb cybVar) {
        super(context);
        this.d = jjbVar;
        this.c = cybVar;
        this.a = new Paint(1);
        this.b = new gn(this, 0L, 350L, f73.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0 = gyb.u0(gyb.b5, this.c);
        Paint paint = this.a;
        paint.setColor(u0);
        jjb jjbVar = this.d;
        float max = Math.max(0.0f, jjbVar.y0());
        boolean z = max < ((float) bm.m);
        gn gnVar = this.b;
        float U1 = bm.U1(max, 0.0f, gnVar.d(z));
        RectF rectF = bm.P;
        rectF.set(jjbVar.s0, U1, getWidth() - jjbVar.s0, bm.M(14.0f) + getHeight());
        float M = (1.0f - gnVar.c) * bm.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        jjbVar.m1.setTranslationY(Math.max(bm.M(8.0f) + bm.m, bm.M(14.0f) + U1));
        canvas.save();
        canvas.clipRect(jjbVar.s0, bm.M(14.0f) + bm.m, getWidth() - jjbVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        jjb jjbVar = this.d;
        if (y >= jjbVar.y0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        jjbVar.dismiss();
        return true;
    }
}
