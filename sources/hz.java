// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hz {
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

    public hz(int i, Drawable drawable) {
        this.a = drawable;
        this.b = i;
    }

    public final void a(Canvas canvas, uz uzVar) {
        float M = pm.M(12.0f) * uzVar.v;
        float M2 = pm.M(45.0f) + uzVar.e;
        if (M < 1.0f) {
            canvas.clipRect(uzVar.h, uzVar.u, uzVar.i, M2);
            return;
        }
        float f = this.h;
        float f2 = uzVar.u;
        if (f != f2 || this.i != M || this.j != uzVar.h || this.k != uzVar.i || this.l != M2) {
            this.h = f2;
            this.i = M;
            this.j = uzVar.h;
            this.k = uzVar.i;
            this.l = M2;
            this.f.rewind();
            float f3 = uzVar.h;
            float f4 = uzVar.u;
            float f5 = uzVar.i;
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

    public final void b(Canvas canvas, uz uzVar, int i, int i2) {
        Drawable drawable = this.a;
        drawable.setAlpha(ws7.d4);
        int i3 = this.b;
        drawable.setBounds(0, i2 - i3, i, dd8.v(45.0f, uzVar.e, i3));
        drawable.draw(canvas);
        if (uzVar.v < 1.0f) {
            int i4 = uzVar.w;
            Paint paint = this.c;
            paint.setColor(i4);
            paint.setAlpha((int) ((1.0f - uzVar.v) * Color.alpha(uzVar.w)));
            int M = pm.M(24.0f);
            float f = i2;
            float f2 = i2 + M;
            canvas.drawRect(uzVar.h, f, r10 + M, f2, paint);
            canvas.drawRect(r8 - M, f, uzVar.i, f2, paint);
        }
    }

    public final void c(Canvas canvas, uz uzVar, int i, int i2, float f, float f2, float f3, float f4) {
        if (f3 <= f || f4 <= f2) {
            return;
        }
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        b(canvas, uzVar, i, i2);
        canvas.restore();
    }
}
