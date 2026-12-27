// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a00 {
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

    public a00(int i, Drawable drawable) {
        this.a = drawable;
        this.b = i;
    }

    public final void a(Canvas canvas, n00 n00Var) {
        float M = an.M(12.0f) * n00Var.v;
        float M2 = an.M(45.0f) + n00Var.e;
        if (M < 1.0f) {
            canvas.clipRect(n00Var.h, n00Var.u, n00Var.i, M2);
            return;
        }
        float f = this.h;
        float f2 = n00Var.u;
        if (f != f2 || this.i != M || this.j != n00Var.h || this.k != n00Var.i || this.l != M2) {
            this.h = f2;
            this.i = M;
            this.j = n00Var.h;
            this.k = n00Var.i;
            this.l = M2;
            this.f.rewind();
            float f3 = n00Var.h;
            float f4 = n00Var.u;
            float f5 = n00Var.i;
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

    public final void b(Canvas canvas, n00 n00Var, int i, int i2) {
        Drawable drawable = this.a;
        drawable.setAlpha(q28.d4);
        int i3 = this.b;
        drawable.setBounds(0, i2 - i3, i, dd9.v(45.0f, n00Var.e, i3));
        drawable.draw(canvas);
        if (n00Var.v < 1.0f) {
            int i4 = n00Var.w;
            Paint paint = this.c;
            paint.setColor(i4);
            paint.setAlpha((int) ((1.0f - n00Var.v) * Color.alpha(n00Var.w)));
            int M = an.M(24.0f);
            float f = i2;
            float f2 = i2 + M;
            canvas.drawRect(n00Var.h, f, r10 + M, f2, paint);
            canvas.drawRect(r8 - M, f, n00Var.i, f2, paint);
        }
    }

    public final void c(Canvas canvas, n00 n00Var, int i, int i2, float f, float f2, float f3, float f4) {
        if (f3 <= f || f4 <= f2) {
            return;
        }
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        b(canvas, n00Var, i, i2);
        canvas.restore();
    }
}
