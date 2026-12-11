// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l99 {
    public final mw3 a;
    public final int b;
    public final int c;
    public final int d;
    public final p99 e;
    public final TextPaint f;
    public RectF g;

    public l99(mw3 mw3Var, Layout layout, Spanned spanned, p99 p99Var) {
        int i;
        int i2;
        this.a = mw3Var;
        this.e = p99Var;
        this.f = layout.getPaint();
        p99Var.c = spanned.getSpanStart(p99Var);
        boolean z = p99Var.a;
        int spanEnd = spanned.getSpanEnd(p99Var);
        p99Var.d = spanEnd;
        if (spanEnd - 1 >= 0 && spanEnd < spanned.length() && spanned.charAt(p99Var.d) != '\n' && spanned.charAt(p99Var.d - 1) == '\n') {
            p99Var.d--;
        }
        int lineForOffset = layout.getLineForOffset(p99Var.c);
        int lineForOffset2 = layout.getLineForOffset(p99Var.d);
        p99Var.f = lineForOffset2 - lineForOffset < 1;
        p99Var.h = lineForOffset <= 0;
        p99Var.n = lineForOffset2 + 1 >= layout.getLineCount();
        if (z) {
            int lineTop = layout.getLineTop(lineForOffset);
            if (p99Var.f) {
                i = 0;
            } else {
                i = (p99Var.h ? 2 : 0) + 3;
            }
            this.b = am.M(3 - i) + lineTop;
            int lineBottom = layout.getLineBottom(lineForOffset2);
            if (p99Var.f) {
                i2 = 0;
            } else {
                i2 = (p99Var.n ? 2 : 0) + 3;
            }
            this.c = lineBottom - am.M(2 - i2);
        } else {
            this.b = am.M(3 - (p99Var.f ? 1 : 2)) + layout.getLineTop(lineForOffset);
            this.c = layout.getLineBottom(lineForOffset2) - am.M(2 - (p99Var.f ? 1 : 2));
        }
        p99Var.r = false;
        float f = 0.0f;
        while (lineForOffset <= lineForOffset2) {
            f = Math.max(f, layout.getLineRight(lineForOffset));
            if (layout.getLineLeft(lineForOffset) > 0.0f) {
                p99Var.r = true;
            }
            lineForOffset++;
        }
        this.d = (int) Math.ceil(f);
        if (z && mw3Var != null && p99Var.K == null) {
            p99Var.K = new if4(mw3Var);
        }
    }

    public final void a(Canvas canvas, int i, int i2) {
        Path path;
        Path path2;
        Path path3;
        int i3;
        float f;
        Path path4;
        Path path5;
        Path path6;
        p99 p99Var = this.e;
        int i4 = p99Var.J;
        float[] fArr = p99Var.E;
        boolean z = p99Var.a;
        Paint paint = p99Var.y;
        Paint paint2 = p99Var.G;
        float[] fArr2 = p99Var.H;
        Drawable drawable = p99Var.x;
        if (i4 != i2) {
            p99Var.J = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
            paint2.setColor(i2);
            paint.setColor(vo2.o(i2, 30));
        }
        int M = z ? i : am.M(32.0f) + this.d;
        int i5 = ((double) M) >= ((double) i) * 0.95d ? i : M;
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        RectF rectF = am.P;
        int i6 = this.b;
        float f2 = i6;
        float f3 = i5;
        int i7 = i5;
        int i8 = this.c;
        float f4 = i8;
        rectF.set(0.0f, f2, f3, f4);
        fArr[7] = 0.0f;
        fArr[6] = 0.0f;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        float M2 = am.M(4.0f);
        fArr[5] = M2;
        fArr[4] = M2;
        fArr[3] = M2;
        fArr[2] = M2;
        path = p99Var.F;
        path.rewind();
        path2 = p99Var.F;
        Path.Direction direction = Path.Direction.CW;
        path2.addRoundRect(rectF, fArr, direction);
        path3 = p99Var.F;
        canvas.drawPath(path3, paint);
        if (!z || this.a == null || p99Var.K == null) {
            i3 = i8;
            f = f2;
        } else {
            if (this.g == null) {
                this.g = new RectF();
            }
            int M3 = am.M(3.333f);
            i3 = i8;
            f = f2;
            p99Var.K.c(canvas, this.g, i7 - M3, i8 - M3, i2, p99Var.e, b());
        }
        rectF.set(-am.M(3.0f), f, 0.0f, f4);
        float M4 = am.M(4.0f);
        fArr2[7] = M4;
        fArr2[6] = M4;
        fArr2[1] = M4;
        fArr2[0] = M4;
        fArr2[5] = 0.0f;
        fArr2[4] = 0.0f;
        fArr2[3] = 0.0f;
        fArr2[2] = 0.0f;
        path4 = p99Var.I;
        path4.rewind();
        path5 = p99Var.I;
        path5.addRoundRect(rectF, fArr2, direction);
        path6 = p99Var.I;
        canvas.drawPath(path6, paint2);
        if (!p99Var.r) {
            int intrinsicHeight = (int) (((i6 + i3) - drawable.getIntrinsicHeight()) / 2.0f);
            if (intrinsicHeight > am.M(8.0f) + i6) {
                intrinsicHeight = am.M(4.0f) + i6;
            }
            drawable.setBounds((i7 - drawable.getIntrinsicWidth()) - am.M(4.0f), intrinsicHeight, i7 - am.M(4.0f), drawable.getIntrinsicHeight() + intrinsicHeight);
            drawable.setAlpha(ru7.d4);
            drawable.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean b() {
        return this.e.a && ((float) (this.c - this.b)) > (this.f.getTextSize() * 1.3f) * 3.0f;
    }
}
