// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class p99 {
    public final qn2 a;
    public boolean b;
    public o99 c;
    public final gn d;
    public final gn e;
    public final gn f;
    public final gn[] g;
    public final gn[] h;
    public final Paint i;
    private final Path j;

    public p99(qn2 qn2Var) {
        Paint paint = new Paint(1);
        this.i = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-8697);
        paint.setStrokeWidth(bm.M(6.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setShadowLayer(1.0804527E9f, 0.0f, bm.M(3.0f), bm.M(6.0f));
        this.j = new Path();
        this.a = qn2Var;
        a73 a73Var = a73.g;
        this.d = new gn(0.0f, qn2Var, 0L, 320L, a73Var);
        this.e = new gn(0.0f, qn2Var, 0L, 160L, a73Var);
        this.f = new gn(0.0f, qn2Var, 0L, 160L, a73Var);
        this.g = new gn[]{new gn(0.0f, qn2Var, 0L, 160L, a73Var), new gn(0.0f, qn2Var, 0L, 160L, a73Var), new gn(0.0f, qn2Var, 0L, 160L, a73Var), new gn(0.0f, qn2Var, 0L, 160L, a73Var)};
        this.h = new gn[]{new gn(0.0f, qn2Var, 0L, 160L, a73Var), new gn(0.0f, qn2Var, 0L, 160L, a73Var), new gn(0.0f, qn2Var, 0L, 160L, a73Var), new gn(0.0f, qn2Var, 0L, 160L, a73Var)};
    }

    public final void a(Canvas canvas, RectF rectF) {
        o99 o99Var = this.c;
        if (o99Var == null || o99Var.b.length <= 0) {
            return;
        }
        float e = this.d.e(this.b);
        int i = 0;
        float f = this.e.f(false, this.c.c);
        float width = (rectF.width() * f) + rectF.left;
        float f2 = this.f.f(false, this.c.d);
        float height = (rectF.height() * f2) + rectF.top;
        float V1 = bm.V1(0.5f, 1.1f, e);
        canvas.save();
        canvas.scale(V1, V1, width, height);
        if (e > 0.0f) {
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
                o99 o99Var2 = this.c;
                PointF[] pointFArr = o99Var2.b;
                PointF pointF = pointFArr[i3];
                PointF pointF2 = pointFArr[i2];
                PointF pointF3 = pointFArr[i5];
                float f3 = rectF.left;
                float f4 = e;
                gn[] gnVarArr = this.g;
                float f5 = f;
                float width2 = (rectF.width() * (gnVarArr[i3].f(false, pointF.x - o99Var2.c) + f5)) + f3;
                float f6 = rectF.top;
                gn[] gnVarArr2 = this.h;
                float height2 = (rectF.height() * (gnVarArr2[i3].f(false, pointF.y - this.c.d) + f2)) + f6;
                float width3 = (rectF.width() * (gnVarArr[i2].f(false, pointF2.x - this.c.c) + f5)) + rectF.left;
                float height3 = (rectF.height() * (gnVarArr2[i2].f(false, pointF2.y - this.c.d) + f2)) + rectF.top;
                float width4 = (rectF.width() * (gnVarArr[i5].f(false, pointF3.x - this.c.c) + f5)) + rectF.left;
                float height4 = (rectF.height() * (gnVarArr2[i5].f(false, pointF3.y - this.c.d) + f2)) + rectF.top;
                this.j.moveTo(((width2 - width3) * 0.18f) + width3, ((height2 - height3) * 0.18f) + height3);
                this.j.lineTo(width3, height3);
                this.j.lineTo(((width4 - width3) * 0.18f) + width3, ((height4 - height3) * 0.18f) + height3);
                i = 0;
                i2 = i4;
                e = f4;
                f = f5;
            }
            int i6 = (int) (e * 255.0f);
            Paint paint = this.i;
            paint.setAlpha(i6);
            canvas.drawPath(this.j, paint);
        }
        canvas.restore();
    }

    public final void b(o99 o99Var) {
        if (o99Var != null) {
            this.c = o99Var;
            float f = o99Var.d;
            float f2 = o99Var.c;
            PointF[] pointFArr = o99Var.b;
            if (!this.b) {
                this.e.f(true, f2);
                this.f.f(true, f);
                for (int i = 0; i < Math.min(4, pointFArr.length); i++) {
                    this.g[i].f(true, pointFArr[i].x - f2);
                    this.h[i].f(true, pointFArr[i].y - f);
                }
            }
        }
        this.b = o99Var != null;
        this.a.run();
    }
}
