// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class q59 {
    public final bn2 a;
    public boolean b;
    public p59 c;
    public final zm d;
    public final zm e;
    public final zm f;
    public final zm[] g;
    public final zm[] h;
    public final Paint i;
    private final Path j;

    public q59(bn2 bn2Var) {
        Paint paint = new Paint(1);
        this.i = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-8697);
        paint.setStrokeWidth(ul.M(6.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setShadowLayer(1.0804527E9f, 0.0f, ul.M(3.0f), ul.M(6.0f));
        this.j = new Path();
        this.a = bn2Var;
        n63 n63Var = n63.g;
        this.d = new zm(0.0f, bn2Var, 0L, 320L, n63Var);
        this.e = new zm(0.0f, bn2Var, 0L, 160L, n63Var);
        this.f = new zm(0.0f, bn2Var, 0L, 160L, n63Var);
        this.g = new zm[]{new zm(0.0f, bn2Var, 0L, 160L, n63Var), new zm(0.0f, bn2Var, 0L, 160L, n63Var), new zm(0.0f, bn2Var, 0L, 160L, n63Var), new zm(0.0f, bn2Var, 0L, 160L, n63Var)};
        this.h = new zm[]{new zm(0.0f, bn2Var, 0L, 160L, n63Var), new zm(0.0f, bn2Var, 0L, 160L, n63Var), new zm(0.0f, bn2Var, 0L, 160L, n63Var), new zm(0.0f, bn2Var, 0L, 160L, n63Var)};
    }

    public final void a(Canvas canvas, RectF rectF) {
        p59 p59Var = this.c;
        if (p59Var == null || p59Var.b.length <= 0) {
            return;
        }
        float d = this.d.d(this.b);
        int i = 0;
        float e = this.e.e(false, this.c.c);
        float width = (rectF.width() * e) + rectF.left;
        float e2 = this.f.e(false, this.c.d);
        float height = (rectF.height() * e2) + rectF.top;
        float T1 = ul.T1(0.5f, 1.1f, d);
        canvas.save();
        canvas.scale(T1, T1, width, height);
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
                p59 p59Var2 = this.c;
                PointF[] pointFArr = p59Var2.b;
                PointF pointF = pointFArr[i3];
                PointF pointF2 = pointFArr[i2];
                PointF pointF3 = pointFArr[i5];
                float f = rectF.left;
                float f2 = d;
                zm[] zmVarArr = this.g;
                float f3 = e;
                float width2 = (rectF.width() * (zmVarArr[i3].e(false, pointF.x - p59Var2.c) + f3)) + f;
                float f4 = rectF.top;
                zm[] zmVarArr2 = this.h;
                float height2 = (rectF.height() * (zmVarArr2[i3].e(false, pointF.y - this.c.d) + e2)) + f4;
                float width3 = (rectF.width() * (zmVarArr[i2].e(false, pointF2.x - this.c.c) + f3)) + rectF.left;
                float height3 = (rectF.height() * (zmVarArr2[i2].e(false, pointF2.y - this.c.d) + e2)) + rectF.top;
                float width4 = (rectF.width() * (zmVarArr[i5].e(false, pointF3.x - this.c.c) + f3)) + rectF.left;
                float height4 = (rectF.height() * (zmVarArr2[i5].e(false, pointF3.y - this.c.d) + e2)) + rectF.top;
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

    public final void b(p59 p59Var) {
        if (p59Var != null) {
            this.c = p59Var;
            float f = p59Var.d;
            float f2 = p59Var.c;
            PointF[] pointFArr = p59Var.b;
            if (!this.b) {
                this.e.e(true, f2);
                this.f.e(true, f);
                for (int i = 0; i < Math.min(4, pointFArr.length); i++) {
                    this.g[i].e(true, pointFArr[i].x - f2);
                    this.h[i].e(true, pointFArr[i].y - f);
                }
            }
        }
        this.b = p59Var != null;
        this.a.run();
    }
}
