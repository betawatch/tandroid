// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class atb extends FrameLayout {
    public final Paint a;
    public final io b;
    public final /* synthetic */ h8c c;
    public final /* synthetic */ dtb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public atb(dtb dtbVar, Context context, h8c h8cVar) {
        super(context);
        this.d = dtbVar;
        this.c = h8cVar;
        this.a = new Paint(1);
        this.b = new io(this, 0L, 350L, m93.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0 = l8c.u0(l8c.b5, this.c);
        Paint paint = this.a;
        paint.setColor(u0);
        dtb dtbVar = this.d;
        float max = Math.max(0.0f, dtbVar.z0());
        boolean z = max < ((float) cn.m);
        io ioVar = this.b;
        float V1 = cn.V1(max, 0.0f, ioVar.e(z));
        RectF rectF = cn.P;
        rectF.set(dtbVar.v0, V1, getWidth() - dtbVar.v0, cn.M(14.0f) + getHeight());
        float M = (1.0f - ioVar.c) * cn.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        dtbVar.p1.setTranslationY(Math.max(cn.M(8.0f) + cn.m, cn.M(14.0f) + V1));
        canvas.save();
        canvas.clipRect(dtbVar.v0, cn.M(14.0f) + cn.m, getWidth() - dtbVar.v0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        dtb dtbVar = this.d;
        if (y >= dtbVar.z0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        dtbVar.dismiss();
        return true;
    }
}
