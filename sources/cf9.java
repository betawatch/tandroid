// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class cf9 {
    public final op2 a;
    public boolean b;
    public bf9 c;
    public final go d;
    public final go e;
    public final go f;
    public final go[] g;
    public final go[] h;
    public final Paint i;
    private final Path j;

    public cf9(op2 op2Var) {
        Paint paint = new Paint(1);
        this.i = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-8697);
        paint.setStrokeWidth(an.M(6.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setShadowLayer(1.0804527E9f, 0.0f, an.M(3.0f), an.M(6.0f));
        this.j = new Path();
        this.a = op2Var;
        c93 c93Var = c93.g;
        this.d = new go(0.0f, op2Var, 0L, 320L, c93Var);
        this.e = new go(0.0f, op2Var, 0L, 160L, c93Var);
        this.f = new go(0.0f, op2Var, 0L, 160L, c93Var);
        this.g = new go[]{new go(0.0f, op2Var, 0L, 160L, c93Var), new go(0.0f, op2Var, 0L, 160L, c93Var), new go(0.0f, op2Var, 0L, 160L, c93Var), new go(0.0f, op2Var, 0L, 160L, c93Var)};
        this.h = new go[]{new go(0.0f, op2Var, 0L, 160L, c93Var), new go(0.0f, op2Var, 0L, 160L, c93Var), new go(0.0f, op2Var, 0L, 160L, c93Var), new go(0.0f, op2Var, 0L, 160L, c93Var)};
    }

    public final void a(Canvas canvas, RectF rectF) {
        bf9 bf9Var = this.c;
        if (bf9Var == null || bf9Var.b.length <= 0) {
            return;
        }
        float e = this.d.e(this.b);
        int i = 0;
        float f = this.e.f(false, this.c.c);
        float width = (rectF.width() * f) + rectF.left;
        float f2 = this.f.f(false, this.c.d);
        float height = (rectF.height() * f2) + rectF.top;
        float V1 = an.V1(0.5f, 1.1f, e);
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
                bf9 bf9Var2 = this.c;
                PointF[] pointFArr = bf9Var2.b;
                PointF pointF = pointFArr[i3];
                PointF pointF2 = pointFArr[i2];
                PointF pointF3 = pointFArr[i5];
                float f3 = rectF.left;
                float f4 = e;
                go[] goVarArr = this.g;
                float f5 = f;
                float width2 = (rectF.width() * (goVarArr[i3].f(false, pointF.x - bf9Var2.c) + f5)) + f3;
                float f6 = rectF.top;
                go[] goVarArr2 = this.h;
                float height2 = (rectF.height() * (goVarArr2[i3].f(false, pointF.y - this.c.d) + f2)) + f6;
                float width3 = (rectF.width() * (goVarArr[i2].f(false, pointF2.x - this.c.c) + f5)) + rectF.left;
                float height3 = (rectF.height() * (goVarArr2[i2].f(false, pointF2.y - this.c.d) + f2)) + rectF.top;
                float width4 = (rectF.width() * (goVarArr[i5].f(false, pointF3.x - this.c.c) + f5)) + rectF.left;
                float height4 = (rectF.height() * (goVarArr2[i5].f(false, pointF3.y - this.c.d) + f2)) + rectF.top;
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

    public final void b(bf9 bf9Var) {
        if (bf9Var != null) {
            this.c = bf9Var;
            float f = bf9Var.d;
            float f2 = bf9Var.c;
            PointF[] pointFArr = bf9Var.b;
            if (!this.b) {
                this.e.f(true, f2);
                this.f.f(true, f);
                for (int i = 0; i < Math.min(4, pointFArr.length); i++) {
                    this.g[i].f(true, pointFArr[i].x - f2);
                    this.h[i].f(true, pointFArr[i].y - f);
                }
            }
        }
        this.b = bf9Var != null;
        this.a.run();
    }
}
