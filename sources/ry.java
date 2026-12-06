// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ry {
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

    public ry(int i, Drawable drawable) {
        this.a = drawable;
        this.b = i;
    }

    public final void a(Canvas canvas, dz dzVar) {
        float M = ul.M(12.0f) * dzVar.v;
        float M2 = ul.M(45.0f) + dzVar.e;
        if (M < 1.0f) {
            canvas.clipRect(dzVar.h, dzVar.u, dzVar.i, M2);
            return;
        }
        float f = this.h;
        float f2 = dzVar.u;
        if (f != f2 || this.i != M || this.j != dzVar.h || this.k != dzVar.i || this.l != M2) {
            this.h = f2;
            this.i = M;
            this.j = dzVar.h;
            this.k = dzVar.i;
            this.l = M2;
            this.f.rewind();
            float f3 = dzVar.h;
            float f4 = dzVar.u;
            float f5 = dzVar.i;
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

    public final void b(Canvas canvas, dz dzVar, int i, int i2) {
        Drawable drawable = this.a;
        drawable.setAlpha(yt7.d4);
        int i3 = this.b;
        drawable.setBounds(0, i2 - i3, i, to9.w(45.0f, dzVar.e, i3));
        drawable.draw(canvas);
        if (dzVar.v < 1.0f) {
            int i4 = dzVar.w;
            Paint paint = this.c;
            paint.setColor(i4);
            paint.setAlpha((int) ((1.0f - dzVar.v) * Color.alpha(dzVar.w)));
            int M = ul.M(24.0f);
            float f = i2;
            float f2 = i2 + M;
            canvas.drawRect(dzVar.h, f, r10 + M, f2, paint);
            canvas.drawRect(r8 - M, f, dzVar.i, f2, paint);
        }
    }

    public final void c(Canvas canvas, dz dzVar, int i, int i2, float f, float f2, float f3, float f4) {
        if (f3 <= f || f4 <= f2) {
            return;
        }
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        b(canvas, dzVar, i, i2);
        canvas.restore();
    }
}
