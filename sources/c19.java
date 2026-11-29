// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class c19 {
    public final nm2 a;
    public boolean b;
    public b19 c;
    public final mn d;
    public final mn e;
    public final mn f;
    public final mn[] g;
    public final mn[] h;
    public final Paint i;
    private final Path j;

    public c19(nm2 nm2Var) {
        Paint paint = new Paint(1);
        this.i = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-8697);
        paint.setStrokeWidth(hm.L(6.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setShadowLayer(1.0804527E9f, 0.0f, hm.L(3.0f), hm.L(6.0f));
        this.j = new Path();
        this.a = nm2Var;
        r53 r53Var = r53.g;
        this.d = new mn(0.0f, nm2Var, 0L, 320L, r53Var);
        this.e = new mn(0.0f, nm2Var, 0L, 160L, r53Var);
        this.f = new mn(0.0f, nm2Var, 0L, 160L, r53Var);
        this.g = new mn[]{new mn(0.0f, nm2Var, 0L, 160L, r53Var), new mn(0.0f, nm2Var, 0L, 160L, r53Var), new mn(0.0f, nm2Var, 0L, 160L, r53Var), new mn(0.0f, nm2Var, 0L, 160L, r53Var)};
        this.h = new mn[]{new mn(0.0f, nm2Var, 0L, 160L, r53Var), new mn(0.0f, nm2Var, 0L, 160L, r53Var), new mn(0.0f, nm2Var, 0L, 160L, r53Var), new mn(0.0f, nm2Var, 0L, 160L, r53Var)};
    }

    public final void a(Canvas canvas, RectF rectF) {
        b19 b19Var = this.c;
        if (b19Var == null || b19Var.b.length <= 0) {
            return;
        }
        float d = this.d.d(this.b);
        int i = 0;
        float e = this.e.e(false, this.c.c);
        float width = (rectF.width() * e) + rectF.left;
        float e2 = this.f.e(false, this.c.d);
        float height = (rectF.height() * e2) + rectF.top;
        float R1 = hm.R1(0.5f, 1.1f, d);
        canvas.save();
        canvas.scale(R1, R1, width, height);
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
                b19 b19Var2 = this.c;
                PointF[] pointFArr = b19Var2.b;
                PointF pointF = pointFArr[i3];
                PointF pointF2 = pointFArr[i2];
                PointF pointF3 = pointFArr[i5];
                float f = rectF.left;
                float f2 = d;
                mn[] mnVarArr = this.g;
                float f3 = e;
                float width2 = (rectF.width() * (mnVarArr[i3].e(false, pointF.x - b19Var2.c) + f3)) + f;
                float f4 = rectF.top;
                mn[] mnVarArr2 = this.h;
                float height2 = (rectF.height() * (mnVarArr2[i3].e(false, pointF.y - this.c.d) + e2)) + f4;
                float width3 = (rectF.width() * (mnVarArr[i2].e(false, pointF2.x - this.c.c) + f3)) + rectF.left;
                float height3 = (rectF.height() * (mnVarArr2[i2].e(false, pointF2.y - this.c.d) + e2)) + rectF.top;
                float width4 = (rectF.width() * (mnVarArr[i5].e(false, pointF3.x - this.c.c) + f3)) + rectF.left;
                float height4 = (rectF.height() * (mnVarArr2[i5].e(false, pointF3.y - this.c.d) + e2)) + rectF.top;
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

    public final void b(b19 b19Var) {
        if (b19Var != null) {
            this.c = b19Var;
            float f = b19Var.d;
            float f2 = b19Var.c;
            PointF[] pointFArr = b19Var.b;
            if (!this.b) {
                this.e.e(true, f2);
                this.f.e(true, f);
                for (int i = 0; i < Math.min(4, pointFArr.length); i++) {
                    this.g[i].e(true, pointFArr[i].x - f2);
                    this.h[i].e(true, pointFArr[i].y - f);
                }
            }
        }
        this.b = b19Var != null;
        this.a.run();
    }
}
