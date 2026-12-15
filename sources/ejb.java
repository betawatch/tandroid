// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class ejb extends FrameLayout {
    public final Paint a;
    public final gn b;
    public final /* synthetic */ ayb c;
    public final /* synthetic */ hjb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ejb(hjb hjbVar, Context context, ayb aybVar) {
        super(context);
        this.d = hjbVar;
        this.c = aybVar;
        this.a = new Paint(1);
        this.b = new gn(this, 0L, 350L, f73.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0 = eyb.u0(eyb.b5, this.c);
        Paint paint = this.a;
        paint.setColor(u0);
        hjb hjbVar = this.d;
        float max = Math.max(0.0f, hjbVar.y0());
        boolean z = max < ((float) bm.m);
        gn gnVar = this.b;
        float U1 = bm.U1(max, 0.0f, gnVar.d(z));
        RectF rectF = bm.P;
        rectF.set(hjbVar.s0, U1, getWidth() - hjbVar.s0, bm.M(14.0f) + getHeight());
        float M = (1.0f - gnVar.c) * bm.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        hjbVar.m1.setTranslationY(Math.max(bm.M(8.0f) + bm.m, bm.M(14.0f) + U1));
        canvas.save();
        canvas.clipRect(hjbVar.s0, bm.M(14.0f) + bm.m, getWidth() - hjbVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        hjb hjbVar = this.d;
        if (y >= hjbVar.y0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        hjbVar.dismiss();
        return true;
    }
}
