// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class urb extends FrameLayout {
    public final Paint a;
    public final go b;
    public final /* synthetic */ bqd c;
    public final /* synthetic */ xrb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public urb(xrb xrbVar, Context context, bqd bqdVar) {
        super(context);
        this.d = xrbVar;
        this.c = bqdVar;
        this.a = new Paint(1);
        this.b = new go(this, 0L, 350L, c93.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0 = fqd.u0(fqd.b5, this.c);
        Paint paint = this.a;
        paint.setColor(u0);
        xrb xrbVar = this.d;
        float max = Math.max(0.0f, xrbVar.z0());
        boolean z = max < ((float) an.m);
        go goVar = this.b;
        float V1 = an.V1(max, 0.0f, goVar.e(z));
        RectF rectF = an.P;
        rectF.set(xrbVar.v0, V1, getWidth() - xrbVar.v0, an.M(14.0f) + getHeight());
        float M = (1.0f - goVar.c) * an.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        xrbVar.p1.setTranslationY(Math.max(an.M(8.0f) + an.m, an.M(14.0f) + V1));
        canvas.save();
        canvas.clipRect(xrbVar.v0, an.M(14.0f) + an.m, getWidth() - xrbVar.v0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        xrb xrbVar = this.d;
        if (y >= xrbVar.z0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        xrbVar.dismiss();
        return true;
    }
}
