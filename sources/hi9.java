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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hi9 {
    public final v04 a;
    public final int b;
    public final int c;
    public final int d;
    public final li9 e;
    public final TextPaint f;
    public RectF g;

    public hi9(v04 v04Var, Layout layout, Spanned spanned, li9 li9Var) {
        int i;
        int i2;
        this.a = v04Var;
        this.e = li9Var;
        this.f = layout.getPaint();
        li9Var.c = spanned.getSpanStart(li9Var);
        boolean z = li9Var.a;
        int spanEnd = spanned.getSpanEnd(li9Var);
        li9Var.d = spanEnd;
        if (spanEnd - 1 >= 0 && spanEnd < spanned.length() && spanned.charAt(li9Var.d) != '\n' && spanned.charAt(li9Var.d - 1) == '\n') {
            li9Var.d--;
        }
        int lineForOffset = layout.getLineForOffset(li9Var.c);
        int lineForOffset2 = layout.getLineForOffset(li9Var.d);
        li9Var.f = lineForOffset2 - lineForOffset < 1;
        li9Var.h = lineForOffset <= 0;
        li9Var.n = lineForOffset2 + 1 >= layout.getLineCount();
        if (z) {
            int lineTop = layout.getLineTop(lineForOffset);
            if (li9Var.f) {
                i = 0;
            } else {
                i = (li9Var.h ? 2 : 0) + 3;
            }
            this.b = cn.M(3 - i) + lineTop;
            int lineBottom = layout.getLineBottom(lineForOffset2);
            if (li9Var.f) {
                i2 = 0;
            } else {
                i2 = (li9Var.n ? 2 : 0) + 3;
            }
            this.c = lineBottom - cn.M(2 - i2);
        } else {
            this.b = cn.M(3 - (li9Var.f ? 1 : 2)) + layout.getLineTop(lineForOffset);
            this.c = layout.getLineBottom(lineForOffset2) - cn.M(2 - (li9Var.f ? 1 : 2));
        }
        li9Var.r = false;
        float f = 0.0f;
        while (lineForOffset <= lineForOffset2) {
            f = Math.max(f, layout.getLineRight(lineForOffset));
            if (layout.getLineLeft(lineForOffset) > 0.0f) {
                li9Var.r = true;
            }
            lineForOffset++;
        }
        this.d = (int) Math.ceil(f);
        if (z && v04Var != null && li9Var.N == null) {
            li9Var.N = new ok4(v04Var);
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
        li9 li9Var = this.e;
        int i4 = li9Var.M;
        float[] fArr = li9Var.H;
        boolean z = li9Var.a;
        Paint paint = li9Var.y;
        Paint paint2 = li9Var.J;
        float[] fArr2 = li9Var.K;
        Drawable drawable = li9Var.x;
        if (i4 != i2) {
            li9Var.M = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
            paint2.setColor(i2);
            paint.setColor(mr2.p(i2, 30));
        }
        int M = z ? i : cn.M(32.0f) + this.d;
        int i5 = ((double) M) >= ((double) i) * 0.95d ? i : M;
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        RectF rectF = cn.P;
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
        float M2 = cn.M(4.0f);
        fArr[5] = M2;
        fArr[4] = M2;
        fArr[3] = M2;
        fArr[2] = M2;
        path = li9Var.I;
        path.rewind();
        path2 = li9Var.I;
        Path.Direction direction = Path.Direction.CW;
        path2.addRoundRect(rectF, fArr, direction);
        path3 = li9Var.I;
        canvas.drawPath(path3, paint);
        if (!z || this.a == null || li9Var.N == null) {
            i3 = i8;
            f = f2;
        } else {
            if (this.g == null) {
                this.g = new RectF();
            }
            int M3 = cn.M(3.333f);
            i3 = i8;
            f = f2;
            li9Var.N.c(canvas, this.g, i7 - M3, i8 - M3, i2, li9Var.e, b());
        }
        rectF.set(-cn.M(3.0f), f, 0.0f, f4);
        float M4 = cn.M(4.0f);
        fArr2[7] = M4;
        fArr2[6] = M4;
        fArr2[1] = M4;
        fArr2[0] = M4;
        fArr2[5] = 0.0f;
        fArr2[4] = 0.0f;
        fArr2[3] = 0.0f;
        fArr2[2] = 0.0f;
        path4 = li9Var.L;
        path4.rewind();
        path5 = li9Var.L;
        path5.addRoundRect(rectF, fArr2, direction);
        path6 = li9Var.L;
        canvas.drawPath(path6, paint2);
        if (!li9Var.r) {
            int intrinsicHeight = (int) (((i6 + i3) - drawable.getIntrinsicHeight()) / 2.0f);
            if (intrinsicHeight > cn.M(8.0f) + i6) {
                intrinsicHeight = cn.M(4.0f) + i6;
            }
            drawable.setBounds((i7 - drawable.getIntrinsicWidth()) - cn.M(4.0f), intrinsicHeight, i7 - cn.M(4.0f), drawable.getIntrinsicHeight() + intrinsicHeight);
            drawable.setAlpha(v28.d4);
            drawable.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean b() {
        return this.e.a && ((float) (this.c - this.b)) > (this.f.getTextSize() * 1.3f) * 3.0f;
    }
}
