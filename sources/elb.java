// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class elb extends FrameLayout {
    public final Paint a;
    public final gn b;
    public final /* synthetic */ k0c c;
    public final /* synthetic */ hlb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public elb(hlb hlbVar, Context context, k0c k0cVar) {
        super(context);
        this.d = hlbVar;
        this.c = k0cVar;
        this.a = new Paint(1);
        this.b = new gn(this, 0L, 350L, a73.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0 = p0c.u0(p0c.b5, this.c);
        Paint paint = this.a;
        paint.setColor(u0);
        hlb hlbVar = this.d;
        float max = Math.max(0.0f, hlbVar.z0());
        boolean z = max < ((float) bm.m);
        gn gnVar = this.b;
        float V1 = bm.V1(max, 0.0f, gnVar.e(z));
        RectF rectF = bm.P;
        rectF.set(hlbVar.s0, V1, getWidth() - hlbVar.s0, bm.M(14.0f) + getHeight());
        float M = (1.0f - gnVar.c) * bm.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        hlbVar.m1.setTranslationY(Math.max(bm.M(8.0f) + bm.m, bm.M(14.0f) + V1));
        canvas.save();
        canvas.clipRect(hlbVar.s0, bm.M(14.0f) + bm.m, getWidth() - hlbVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        hlb hlbVar = this.d;
        if (y >= hlbVar.z0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        hlbVar.dismiss();
        return true;
    }
}
