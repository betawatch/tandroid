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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cj9 {
    public final s04 a;
    public final int b;
    public final int c;
    public final int d;
    public final gj9 e;
    public final TextPaint f;
    public RectF g;

    public cj9(s04 s04Var, Layout layout, Spanned spanned, gj9 gj9Var) {
        int i;
        int i2;
        this.a = s04Var;
        this.e = gj9Var;
        this.f = layout.getPaint();
        gj9Var.c = spanned.getSpanStart(gj9Var);
        boolean z = gj9Var.a;
        int spanEnd = spanned.getSpanEnd(gj9Var);
        gj9Var.d = spanEnd;
        if (spanEnd - 1 >= 0 && spanEnd < spanned.length() && spanned.charAt(gj9Var.d) != '\n' && spanned.charAt(gj9Var.d - 1) == '\n') {
            gj9Var.d--;
        }
        int lineForOffset = layout.getLineForOffset(gj9Var.c);
        int lineForOffset2 = layout.getLineForOffset(gj9Var.d);
        gj9Var.f = lineForOffset2 - lineForOffset < 1;
        gj9Var.h = lineForOffset <= 0;
        gj9Var.n = lineForOffset2 + 1 >= layout.getLineCount();
        if (z) {
            int lineTop = layout.getLineTop(lineForOffset);
            if (gj9Var.f) {
                i = 0;
            } else {
                i = (gj9Var.h ? 2 : 0) + 3;
            }
            this.b = an.M(3 - i) + lineTop;
            int lineBottom = layout.getLineBottom(lineForOffset2);
            if (gj9Var.f) {
                i2 = 0;
            } else {
                i2 = (gj9Var.n ? 2 : 0) + 3;
            }
            this.c = lineBottom - an.M(2 - i2);
        } else {
            this.b = an.M(3 - (gj9Var.f ? 1 : 2)) + layout.getLineTop(lineForOffset);
            this.c = layout.getLineBottom(lineForOffset2) - an.M(2 - (gj9Var.f ? 1 : 2));
        }
        gj9Var.r = false;
        float f = 0.0f;
        while (lineForOffset <= lineForOffset2) {
            f = Math.max(f, layout.getLineRight(lineForOffset));
            if (layout.getLineLeft(lineForOffset) > 0.0f) {
                gj9Var.r = true;
            }
            lineForOffset++;
        }
        this.d = (int) Math.ceil(f);
        if (z && s04Var != null && gj9Var.N == null) {
            gj9Var.N = new jk4(s04Var);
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
        gj9 gj9Var = this.e;
        int i4 = gj9Var.M;
        float[] fArr = gj9Var.H;
        boolean z = gj9Var.a;
        Paint paint = gj9Var.y;
        Paint paint2 = gj9Var.J;
        float[] fArr2 = gj9Var.K;
        Drawable drawable = gj9Var.x;
        if (i4 != i2) {
            gj9Var.M = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
            paint2.setColor(i2);
            paint.setColor(gr2.p(i2, 30));
        }
        int M = z ? i : an.M(32.0f) + this.d;
        int i5 = ((double) M) >= ((double) i) * 0.95d ? i : M;
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        RectF rectF = an.P;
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
        float M2 = an.M(4.0f);
        fArr[5] = M2;
        fArr[4] = M2;
        fArr[3] = M2;
        fArr[2] = M2;
        path = gj9Var.I;
        path.rewind();
        path2 = gj9Var.I;
        Path.Direction direction = Path.Direction.CW;
        path2.addRoundRect(rectF, fArr, direction);
        path3 = gj9Var.I;
        canvas.drawPath(path3, paint);
        if (!z || this.a == null || gj9Var.N == null) {
            i3 = i8;
            f = f2;
        } else {
            if (this.g == null) {
                this.g = new RectF();
            }
            int M3 = an.M(3.333f);
            i3 = i8;
            f = f2;
            gj9Var.N.c(canvas, this.g, i7 - M3, i8 - M3, i2, gj9Var.e, b());
        }
        rectF.set(-an.M(3.0f), f, 0.0f, f4);
        float M4 = an.M(4.0f);
        fArr2[7] = M4;
        fArr2[6] = M4;
        fArr2[1] = M4;
        fArr2[0] = M4;
        fArr2[5] = 0.0f;
        fArr2[4] = 0.0f;
        fArr2[3] = 0.0f;
        fArr2[2] = 0.0f;
        path4 = gj9Var.L;
        path4.rewind();
        path5 = gj9Var.L;
        path5.addRoundRect(rectF, fArr2, direction);
        path6 = gj9Var.L;
        canvas.drawPath(path6, paint2);
        if (!gj9Var.r) {
            int intrinsicHeight = (int) (((i6 + i3) - drawable.getIntrinsicHeight()) / 2.0f);
            if (intrinsicHeight > an.M(8.0f) + i6) {
                intrinsicHeight = an.M(4.0f) + i6;
            }
            drawable.setBounds((i7 - drawable.getIntrinsicWidth()) - an.M(4.0f), intrinsicHeight, i7 - an.M(4.0f), drawable.getIntrinsicHeight() + intrinsicHeight);
            drawable.setAlpha(e38.d4);
            drawable.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean b() {
        return this.e.a && ((float) (this.c - this.b)) > (this.f.getTextSize() * 1.3f) * 3.0f;
    }
}
