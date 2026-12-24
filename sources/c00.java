// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c00 {
    public final Drawable a;
    public final int b;
    public final Paint c = new Paint();
    public final Paint d = new Paint(1);
    public final RectF e = new RectF();
    private final Path f = new Path();
    public final float[] g = new float[8];
    public float h = Float.NaN;
    public float i;
    public float j;
    public float k;
    public float l;

    public c00(int i, Drawable drawable) {
        this.a = drawable;
        this.b = i;
    }

    public final void a(Canvas canvas, p00 p00Var) {
        float M = cn.M(12.0f) * p00Var.v;
        float M2 = cn.M(45.0f) + p00Var.e;
        if (M < 1.0f) {
            canvas.clipRect(p00Var.h, p00Var.u, p00Var.i, M2);
            return;
        }
        float f = this.h;
        float f2 = p00Var.u;
        if (f != f2 || this.i != M || this.j != p00Var.h || this.k != p00Var.i || this.l != M2) {
            this.h = f2;
            this.i = M;
            this.j = p00Var.h;
            this.k = p00Var.i;
            this.l = M2;
            this.f.rewind();
            float f3 = p00Var.h;
            float f4 = p00Var.u;
            float f5 = p00Var.i;
            RectF rectF = this.e;
            rectF.set(f3, f4, f5, M2);
            float[] fArr = this.g;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
        }
        canvas.clipPath(this.f);
    }

    public final void b(Canvas canvas, p00 p00Var, int i, int i2) {
        Drawable drawable = this.a;
        drawable.setAlpha(j38.d4);
        int i3 = this.b;
        drawable.setBounds(0, i2 - i3, i, dg9.w(45.0f, p00Var.e, i3));
        drawable.draw(canvas);
        if (p00Var.v < 1.0f) {
            int i4 = p00Var.w;
            Paint paint = this.c;
            paint.setColor(i4);
            paint.setAlpha((int) ((1.0f - p00Var.v) * Color.alpha(p00Var.w)));
            int M = cn.M(24.0f);
            float f = i2;
            float f2 = i2 + M;
            canvas.drawRect(p00Var.h, f, r10 + M, f2, paint);
            canvas.drawRect(r8 - M, f, p00Var.i, f2, paint);
        }
    }

    public final void c(Canvas canvas, p00 p00Var, int i, int i2, float f, float f2, float f3, float f4) {
        if (f3 <= f || f4 <= f2) {
            return;
        }
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        b(canvas, p00Var, i, i2);
        canvas.restore();
    }
}
