// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class oe9 {
    public final vo2 a;
    public boolean b;
    public ne9 c;
    public final hn d;
    public final hn e;
    public final hn f;
    public final hn[] g;
    public final hn[] h;
    public final Paint i;
    private final Path j;

    public oe9(vo2 vo2Var) {
        Paint paint = new Paint(1);
        this.i = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-8697);
        paint.setStrokeWidth(cm.M(6.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setShadowLayer(1.0804527E9f, 0.0f, cm.M(3.0f), cm.M(6.0f));
        this.j = new Path();
        this.a = vo2Var;
        i83 i83Var = i83.g;
        this.d = new hn(0.0f, vo2Var, 0L, 320L, i83Var);
        this.e = new hn(0.0f, vo2Var, 0L, 160L, i83Var);
        this.f = new hn(0.0f, vo2Var, 0L, 160L, i83Var);
        this.g = new hn[]{new hn(0.0f, vo2Var, 0L, 160L, i83Var), new hn(0.0f, vo2Var, 0L, 160L, i83Var), new hn(0.0f, vo2Var, 0L, 160L, i83Var), new hn(0.0f, vo2Var, 0L, 160L, i83Var)};
        this.h = new hn[]{new hn(0.0f, vo2Var, 0L, 160L, i83Var), new hn(0.0f, vo2Var, 0L, 160L, i83Var), new hn(0.0f, vo2Var, 0L, 160L, i83Var), new hn(0.0f, vo2Var, 0L, 160L, i83Var)};
    }

    public final void a(Canvas canvas, RectF rectF) {
        ne9 ne9Var = this.c;
        if (ne9Var == null || ne9Var.b.length <= 0) {
            return;
        }
        float d = this.d.d(this.b);
        int i = 0;
        float e = this.e.e(false, this.c.c);
        float width = (rectF.width() * e) + rectF.left;
        float e2 = this.f.e(false, this.c.d);
        float height = (rectF.height() * e2) + rectF.top;
        float U1 = cm.U1(0.5f, 1.1f, d);
        canvas.save();
        canvas.scale(U1, U1, width, height);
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
                ne9 ne9Var2 = this.c;
                PointF[] pointFArr = ne9Var2.b;
                PointF pointF = pointFArr[i3];
                PointF pointF2 = pointFArr[i2];
                PointF pointF3 = pointFArr[i5];
                float f = rectF.left;
                float f2 = d;
                hn[] hnVarArr = this.g;
                float f3 = e;
                float width2 = (rectF.width() * (hnVarArr[i3].e(false, pointF.x - ne9Var2.c) + f3)) + f;
                float f4 = rectF.top;
                hn[] hnVarArr2 = this.h;
                float height2 = (rectF.height() * (hnVarArr2[i3].e(false, pointF.y - this.c.d) + e2)) + f4;
                float width3 = (rectF.width() * (hnVarArr[i2].e(false, pointF2.x - this.c.c) + f3)) + rectF.left;
                float height3 = (rectF.height() * (hnVarArr2[i2].e(false, pointF2.y - this.c.d) + e2)) + rectF.top;
                float width4 = (rectF.width() * (hnVarArr[i5].e(false, pointF3.x - this.c.c) + f3)) + rectF.left;
                float height4 = (rectF.height() * (hnVarArr2[i5].e(false, pointF3.y - this.c.d) + e2)) + rectF.top;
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

    public final void b(ne9 ne9Var) {
        if (ne9Var != null) {
            this.c = ne9Var;
            float f = ne9Var.d;
            float f2 = ne9Var.c;
            PointF[] pointFArr = ne9Var.b;
            if (!this.b) {
                this.e.e(true, f2);
                this.f.e(true, f);
                for (int i = 0; i < Math.min(4, pointFArr.length); i++) {
                    this.g[i].e(true, pointFArr[i].x - f2);
                    this.h[i].e(true, pointFArr[i].y - f);
                }
            }
        }
        this.b = ne9Var != null;
        this.a.run();
    }
}
