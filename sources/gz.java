// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gz {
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

    public gz(int i, Drawable drawable) {
        this.a = drawable;
        this.b = i;
    }

    public final void a(Canvas canvas, tz tzVar) {
        float M = pm.M(12.0f) * tzVar.v;
        float M2 = pm.M(45.0f) + tzVar.e;
        if (M < 1.0f) {
            canvas.clipRect(tzVar.h, tzVar.u, tzVar.i, M2);
            return;
        }
        float f = this.h;
        float f2 = tzVar.u;
        if (f != f2 || this.i != M || this.j != tzVar.h || this.k != tzVar.i || this.l != M2) {
            this.h = f2;
            this.i = M;
            this.j = tzVar.h;
            this.k = tzVar.i;
            this.l = M2;
            this.f.rewind();
            float f3 = tzVar.h;
            float f4 = tzVar.u;
            float f5 = tzVar.i;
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

    public final void b(Canvas canvas, tz tzVar, int i, int i2) {
        Drawable drawable = this.a;
        drawable.setAlpha(jq7.d4);
        int i3 = this.b;
        drawable.setBounds(0, i2 - i3, i, s98.u(45.0f, tzVar.e, i3));
        drawable.draw(canvas);
        if (tzVar.v < 1.0f) {
            int i4 = tzVar.w;
            Paint paint = this.c;
            paint.setColor(i4);
            paint.setAlpha((int) ((1.0f - tzVar.v) * Color.alpha(tzVar.w)));
            int M = pm.M(24.0f);
            float f = i2;
            float f2 = i2 + M;
            canvas.drawRect(tzVar.h, f, r10 + M, f2, paint);
            canvas.drawRect(r8 - M, f, tzVar.i, f2, paint);
        }
    }

    public final void c(Canvas canvas, tz tzVar, int i, int i2, float f, float f2, float f3, float f4) {
        if (f3 <= f || f4 <= f2) {
            return;
        }
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        b(canvas, tzVar, i, i2);
        canvas.restore();
    }
}
