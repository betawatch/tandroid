// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class j31 extends FrameLayout {
    public final tm a;
    public final tm b;
    public final Paint c;
    public final RectF d;
    public final long e;
    public final /* synthetic */ k31 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j31(k31 k31Var, Activity activity) {
        super(activity);
        this.f = k31Var;
        j63 j63Var = j63.h;
        this.a = new tm(320L, this, j63Var);
        this.b = new tm(320L, this, j63Var);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(268435455);
        paint.setStrokeWidth(ol.M(1.66f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.d = new RectF();
        this.e = System.currentTimeMillis();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        k31 k31Var = this.f;
        float e = this.a.e(false, k31Var.a);
        float d = this.b.d(k31Var.a >= 1.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float O = width - ol.O(13.0f);
        float O2 = height - ol.O(13.0f);
        float O3 = ol.O(13.0f) + width;
        float O4 = ol.O(13.0f) + height;
        RectF rectF = this.d;
        rectF.set(O, O2, O3, O4);
        float currentTimeMillis = ((System.currentTimeMillis() - this.e) * 0.45f) % 5400.0f;
        float max = Math.max(0.0f, ((1520.0f * currentTimeMillis) / 5400.0f) - 20.0f);
        for (int i = 0; i < 4; i++) {
            ya4 ya4Var = sj2.h;
            ya4Var.getInterpolation((currentTimeMillis - (i * 1350)) / 667.0f);
            max += ya4Var.getInterpolation((currentTimeMillis - (r8 + 667)) / 667.0f) * 250.0f;
        }
        int p1 = xtb.p1((1.0f - d) * 1.0f, -1);
        Paint paint = this.c;
        paint.setColor(p1);
        canvas.drawArc(rectF, (-90.0f) - max, Math.max(0.02f, e) * (-360.0f), false, paint);
        if (e < 1.0f && d < 1.0f) {
            invalidate();
        }
        super.onDraw(canvas);
    }
}
