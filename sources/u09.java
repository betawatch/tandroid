// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class u09 {
    public final pl2 a;
    public boolean b;
    public t09 c;
    public final lm d;
    public final lm e;
    public final lm f;
    public final lm[] g;
    public final lm[] h;
    public final Paint i;
    private final Path j;

    public u09(pl2 pl2Var) {
        Paint paint = new Paint(1);
        this.i = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-8697);
        paint.setStrokeWidth(gl.M(6.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setShadowLayer(1.0804527E9f, 0.0f, gl.M(3.0f), gl.M(6.0f));
        this.j = new Path();
        this.a = pl2Var;
        t43 t43Var = t43.g;
        this.d = new lm(0.0f, pl2Var, 0L, 320L, t43Var);
        this.e = new lm(0.0f, pl2Var, 0L, 160L, t43Var);
        this.f = new lm(0.0f, pl2Var, 0L, 160L, t43Var);
        this.g = new lm[]{new lm(0.0f, pl2Var, 0L, 160L, t43Var), new lm(0.0f, pl2Var, 0L, 160L, t43Var), new lm(0.0f, pl2Var, 0L, 160L, t43Var), new lm(0.0f, pl2Var, 0L, 160L, t43Var)};
        this.h = new lm[]{new lm(0.0f, pl2Var, 0L, 160L, t43Var), new lm(0.0f, pl2Var, 0L, 160L, t43Var), new lm(0.0f, pl2Var, 0L, 160L, t43Var), new lm(0.0f, pl2Var, 0L, 160L, t43Var)};
    }

    public final void a(Canvas canvas, RectF rectF) {
        t09 t09Var = this.c;
        if (t09Var == null || t09Var.b.length <= 0) {
            return;
        }
        float d = this.d.d(this.b);
        int i = 0;
        float e = this.e.e(false, this.c.c);
        float width = (rectF.width() * e) + rectF.left;
        float e2 = this.f.e(false, this.c.d);
        float height = (rectF.height() * e2) + rectF.top;
        float S1 = gl.S1(0.5f, 1.1f, d);
        canvas.save();
        canvas.scale(S1, S1, width, height);
        if (d > 0.0f) {
            this.j.rewind();
            int min = Math.min(4, this.c.b.length);
            int i2 = 0;
            while (i2 < min) {
                int i3 = i2 - 1;
                if (i3 < 0) {
                    i3 = min - 1;
                }
                int i4 = i2 + 1;
                int i5 = i4 >= min ? i : i4;
                t09 t09Var2 = this.c;
                PointF[] pointFArr = t09Var2.b;
                PointF pointF = pointFArr[i3];
                PointF pointF2 = pointFArr[i2];
                PointF pointF3 = pointFArr[i5];
                float f = rectF.left;
                float f2 = d;
                lm[] lmVarArr = this.g;
                float f3 = e;
                float width2 = (rectF.width() * (lmVarArr[i3].e(false, pointF.x - t09Var2.c) + f3)) + f;
                float f4 = rectF.top;
                lm[] lmVarArr2 = this.h;
                float height2 = (rectF.height() * (lmVarArr2[i3].e(false, pointF.y - this.c.d) + e2)) + f4;
                float width3 = (rectF.width() * (lmVarArr[i2].e(false, pointF2.x - this.c.c) + f3)) + rectF.left;
                float height3 = (rectF.height() * (lmVarArr2[i2].e(false, pointF2.y - this.c.d) + e2)) + rectF.top;
                float width4 = (rectF.width() * (lmVarArr[i5].e(false, pointF3.x - this.c.c) + f3)) + rectF.left;
                float height4 = (rectF.height() * (lmVarArr2[i5].e(false, pointF3.y - this.c.d) + e2)) + rectF.top;
                this.j.moveTo(((width2 - width3) * 0.18f) + width3, ((height2 - height3) * 0.18f) + height3);
                this.j.lineTo(width3, height3);
                this.j.lineTo(((width4 - width3) * 0.18f) + width3, ((height4 - height3) * 0.18f) + height3);
                i = 0;
                i2 = i4;
                d = f2;
                e = f3;
            }
            int i6 = (int) (d * 255.0f);
            Paint paint = this.i;
            paint.setAlpha(i6);
            canvas.drawPath(this.j, paint);
        }
        canvas.restore();
    }

    public final void b(t09 t09Var) {
        if (t09Var != null) {
            this.c = t09Var;
            float f = t09Var.d;
            float f2 = t09Var.c;
            PointF[] pointFArr = t09Var.b;
            if (!this.b) {
                this.e.e(true, f2);
                this.f.e(true, f);
                for (int i = 0; i < Math.min(4, pointFArr.length); i++) {
                    this.g[i].e(true, pointFArr[i].x - f2);
                    this.h[i].e(true, pointFArr[i].y - f);
                }
            }
        }
        this.b = t09Var != null;
        this.a.run();
    }
}
