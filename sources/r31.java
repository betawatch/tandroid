// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class r31 extends FrameLayout {
    public final gn a;
    public final gn b;
    public final Paint c;
    public final RectF d;
    public final long e;
    public final /* synthetic */ s31 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r31(s31 s31Var, Activity activity) {
        super(activity);
        this.f = s31Var;
        a73 a73Var = a73.h;
        this.a = new gn(320L, this, a73Var);
        this.b = new gn(320L, this, a73Var);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(268435455);
        paint.setStrokeWidth(bm.M(1.66f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.d = new RectF();
        this.e = System.currentTimeMillis();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        s31 s31Var = this.f;
        float f = this.a.f(false, s31Var.a);
        float e = this.b.e(s31Var.a >= 1.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float O = width - bm.O(13.0f);
        float O2 = height - bm.O(13.0f);
        float O3 = bm.O(13.0f) + width;
        float O4 = bm.O(13.0f) + height;
        RectF rectF = this.d;
        rectF.set(O, O2, O3, O4);
        float currentTimeMillis = ((System.currentTimeMillis() - this.e) * 0.45f) % 5400.0f;
        float max = Math.max(0.0f, ((1520.0f * currentTimeMillis) / 5400.0f) - 20.0f);
        for (int i = 0; i < 4; i++) {
            sb4 sb4Var = nk2.h;
            sb4Var.getInterpolation((currentTimeMillis - (i * 1350)) / 667.0f);
            max += sb4Var.getInterpolation((currentTimeMillis - (r8 + 667)) / 667.0f) * 250.0f;
        }
        int p1 = p0c.p1((1.0f - e) * 1.0f, -1);
        Paint paint = this.c;
        paint.setColor(p1);
        canvas.drawArc(rectF, (-90.0f) - max, Math.max(0.02f, f) * (-360.0f), false, paint);
        if (f < 1.0f && e < 1.0f) {
            invalidate();
        }
        super.onDraw(canvas);
    }
}
