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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p89 {
    public final jw3 a;
    public final int b;
    public final int c;
    public final int d;
    public final t89 e;
    public final TextPaint f;
    public RectF g;

    public p89(jw3 jw3Var, Layout layout, Spanned spanned, t89 t89Var) {
        int i;
        int i2;
        this.a = jw3Var;
        this.e = t89Var;
        this.f = layout.getPaint();
        t89Var.c = spanned.getSpanStart(t89Var);
        boolean z = t89Var.a;
        int spanEnd = spanned.getSpanEnd(t89Var);
        t89Var.d = spanEnd;
        if (spanEnd - 1 >= 0 && spanEnd < spanned.length() && spanned.charAt(t89Var.d) != '\n' && spanned.charAt(t89Var.d - 1) == '\n') {
            t89Var.d--;
        }
        int lineForOffset = layout.getLineForOffset(t89Var.c);
        int lineForOffset2 = layout.getLineForOffset(t89Var.d);
        t89Var.f = lineForOffset2 - lineForOffset < 1;
        t89Var.h = lineForOffset <= 0;
        t89Var.n = lineForOffset2 + 1 >= layout.getLineCount();
        if (z) {
            int lineTop = layout.getLineTop(lineForOffset);
            if (t89Var.f) {
                i = 0;
            } else {
                i = (t89Var.h ? 2 : 0) + 3;
            }
            this.b = ul.M(3 - i) + lineTop;
            int lineBottom = layout.getLineBottom(lineForOffset2);
            if (t89Var.f) {
                i2 = 0;
            } else {
                i2 = (t89Var.n ? 2 : 0) + 3;
            }
            this.c = lineBottom - ul.M(2 - i2);
        } else {
            this.b = ul.M(3 - (t89Var.f ? 1 : 2)) + layout.getLineTop(lineForOffset);
            this.c = layout.getLineBottom(lineForOffset2) - ul.M(2 - (t89Var.f ? 1 : 2));
        }
        t89Var.r = false;
        float f = 0.0f;
        while (lineForOffset <= lineForOffset2) {
            f = Math.max(f, layout.getLineRight(lineForOffset));
            if (layout.getLineLeft(lineForOffset) > 0.0f) {
                t89Var.r = true;
            }
            lineForOffset++;
        }
        this.d = (int) Math.ceil(f);
        if (z && jw3Var != null && t89Var.K == null) {
            t89Var.K = new ff4(jw3Var);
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
        t89 t89Var = this.e;
        int i4 = t89Var.J;
        float[] fArr = t89Var.E;
        boolean z = t89Var.a;
        Paint paint = t89Var.y;
        Paint paint2 = t89Var.G;
        float[] fArr2 = t89Var.H;
        Drawable drawable = t89Var.x;
        if (i4 != i2) {
            t89Var.J = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
            paint2.setColor(i2);
            paint.setColor(qo2.o(i2, 30));
        }
        int M = z ? i : ul.M(32.0f) + this.d;
        int i5 = ((double) M) >= ((double) i) * 0.95d ? i : M;
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        RectF rectF = ul.P;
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
        float M2 = ul.M(4.0f);
        fArr[5] = M2;
        fArr[4] = M2;
        fArr[3] = M2;
        fArr[2] = M2;
        path = t89Var.F;
        path.rewind();
        path2 = t89Var.F;
        Path.Direction direction = Path.Direction.CW;
        path2.addRoundRect(rectF, fArr, direction);
        path3 = t89Var.F;
        canvas.drawPath(path3, paint);
        if (!z || this.a == null || t89Var.K == null) {
            i3 = i8;
            f = f2;
        } else {
            if (this.g == null) {
                this.g = new RectF();
            }
            int M3 = ul.M(3.333f);
            i3 = i8;
            f = f2;
            t89Var.K.c(canvas, this.g, i7 - M3, i8 - M3, i2, t89Var.e, b());
        }
        rectF.set(-ul.M(3.0f), f, 0.0f, f4);
        float M4 = ul.M(4.0f);
        fArr2[7] = M4;
        fArr2[6] = M4;
        fArr2[1] = M4;
        fArr2[0] = M4;
        fArr2[5] = 0.0f;
        fArr2[4] = 0.0f;
        fArr2[3] = 0.0f;
        fArr2[2] = 0.0f;
        path4 = t89Var.I;
        path4.rewind();
        path5 = t89Var.I;
        path5.addRoundRect(rectF, fArr2, direction);
        path6 = t89Var.I;
        canvas.drawPath(path6, paint2);
        if (!t89Var.r) {
            int intrinsicHeight = (int) (((i6 + i3) - drawable.getIntrinsicHeight()) / 2.0f);
            if (intrinsicHeight > ul.M(8.0f) + i6) {
                intrinsicHeight = ul.M(4.0f) + i6;
            }
            drawable.setBounds((i7 - drawable.getIntrinsicWidth()) - ul.M(4.0f), intrinsicHeight, i7 - ul.M(4.0f), drawable.getIntrinsicHeight() + intrinsicHeight);
            drawable.setAlpha(yt7.d4);
            drawable.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean b() {
        return this.e.a && ((float) (this.c - this.b)) > (this.f.getTextSize() * 1.3f) * 3.0f;
    }
}
