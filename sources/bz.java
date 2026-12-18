// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bz {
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

    public bz(int i, Drawable drawable) {
        this.a = drawable;
        this.b = i;
    }

    public final void a(Canvas canvas, nz nzVar) {
        float M = cm.M(12.0f) * nzVar.v;
        float M2 = cm.M(45.0f) + nzVar.e;
        if (M < 1.0f) {
            canvas.clipRect(nzVar.h, nzVar.u, nzVar.i, M2);
            return;
        }
        float f = this.h;
        float f2 = nzVar.u;
        if (f != f2 || this.i != M || this.j != nzVar.h || this.k != nzVar.i || this.l != M2) {
            this.h = f2;
            this.i = M;
            this.j = nzVar.h;
            this.k = nzVar.i;
            this.l = M2;
            this.f.rewind();
            float f3 = nzVar.h;
            float f4 = nzVar.u;
            float f5 = nzVar.i;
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

    public final void b(Canvas canvas, nz nzVar, int i, int i2) {
        Drawable drawable = this.a;
        drawable.setAlpha(v18.d4);
        int i3 = this.b;
        drawable.setBounds(0, i2 - i3, i, le9.w(45.0f, nzVar.e, i3));
        drawable.draw(canvas);
        if (nzVar.v < 1.0f) {
            int i4 = nzVar.w;
            Paint paint = this.c;
            paint.setColor(i4);
            paint.setAlpha((int) ((1.0f - nzVar.v) * Color.alpha(nzVar.w)));
            int M = cm.M(24.0f);
            float f = i2;
            float f2 = i2 + M;
            canvas.drawRect(nzVar.h, f, r10 + M, f2, paint);
            canvas.drawRect(r8 - M, f, nzVar.i, f2, paint);
        }
    }

    public final void c(Canvas canvas, nz nzVar, int i, int i2, float f, float f2, float f3, float f4) {
        if (f3 <= f || f4 <= f2) {
            return;
        }
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        b(canvas, nzVar, i, i2);
        canvas.restore();
    }
}
