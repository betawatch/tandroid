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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class g89 {
    public final fw3 a;
    public final int b;
    public final int c;
    public final int d;
    public final k89 e;
    public final TextPaint f;
    public RectF g;

    public g89(fw3 fw3Var, Layout layout, Spanned spanned, k89 k89Var) {
        int i;
        int i2;
        this.a = fw3Var;
        this.e = k89Var;
        this.f = layout.getPaint();
        k89Var.c = spanned.getSpanStart(k89Var);
        boolean z = k89Var.a;
        int spanEnd = spanned.getSpanEnd(k89Var);
        k89Var.d = spanEnd;
        if (spanEnd - 1 >= 0 && spanEnd < spanned.length() && spanned.charAt(k89Var.d) != '\n' && spanned.charAt(k89Var.d - 1) == '\n') {
            k89Var.d--;
        }
        int lineForOffset = layout.getLineForOffset(k89Var.c);
        int lineForOffset2 = layout.getLineForOffset(k89Var.d);
        k89Var.f = lineForOffset2 - lineForOffset < 1;
        k89Var.h = lineForOffset <= 0;
        k89Var.n = lineForOffset2 + 1 >= layout.getLineCount();
        if (z) {
            int lineTop = layout.getLineTop(lineForOffset);
            if (k89Var.f) {
                i = 0;
            } else {
                i = (k89Var.h ? 2 : 0) + 3;
            }
            this.b = pl.M(3 - i) + lineTop;
            int lineBottom = layout.getLineBottom(lineForOffset2);
            if (k89Var.f) {
                i2 = 0;
            } else {
                i2 = (k89Var.n ? 2 : 0) + 3;
            }
            this.c = lineBottom - pl.M(2 - i2);
        } else {
            this.b = pl.M(3 - (k89Var.f ? 1 : 2)) + layout.getLineTop(lineForOffset);
            this.c = layout.getLineBottom(lineForOffset2) - pl.M(2 - (k89Var.f ? 1 : 2));
        }
        k89Var.r = false;
        float f = 0.0f;
        while (lineForOffset <= lineForOffset2) {
            f = Math.max(f, layout.getLineRight(lineForOffset));
            if (layout.getLineLeft(lineForOffset) > 0.0f) {
                k89Var.r = true;
            }
            lineForOffset++;
        }
        this.d = (int) Math.ceil(f);
        if (z && fw3Var != null && k89Var.K == null) {
            k89Var.K = new bf4(fw3Var);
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
        k89 k89Var = this.e;
        int i4 = k89Var.J;
        float[] fArr = k89Var.E;
        boolean z = k89Var.a;
        Paint paint = k89Var.y;
        Paint paint2 = k89Var.G;
        float[] fArr2 = k89Var.H;
        Drawable drawable = k89Var.x;
        if (i4 != i2) {
            k89Var.J = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
            paint2.setColor(i2);
            paint.setColor(mo2.o(i2, 30));
        }
        int M = z ? i : pl.M(32.0f) + this.d;
        int i5 = ((double) M) >= ((double) i) * 0.95d ? i : M;
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        RectF rectF = pl.P;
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
        float M2 = pl.M(4.0f);
        fArr[5] = M2;
        fArr[4] = M2;
        fArr[3] = M2;
        fArr[2] = M2;
        path = k89Var.F;
        path.rewind();
        path2 = k89Var.F;
        Path.Direction direction = Path.Direction.CW;
        path2.addRoundRect(rectF, fArr, direction);
        path3 = k89Var.F;
        canvas.drawPath(path3, paint);
        if (!z || this.a == null || k89Var.K == null) {
            i3 = i8;
            f = f2;
        } else {
            if (this.g == null) {
                this.g = new RectF();
            }
            int M3 = pl.M(3.333f);
            i3 = i8;
            f = f2;
            k89Var.K.c(canvas, this.g, i7 - M3, i8 - M3, i2, k89Var.e, b());
        }
        rectF.set(-pl.M(3.0f), f, 0.0f, f4);
        float M4 = pl.M(4.0f);
        fArr2[7] = M4;
        fArr2[6] = M4;
        fArr2[1] = M4;
        fArr2[0] = M4;
        fArr2[5] = 0.0f;
        fArr2[4] = 0.0f;
        fArr2[3] = 0.0f;
        fArr2[2] = 0.0f;
        path4 = k89Var.I;
        path4.rewind();
        path5 = k89Var.I;
        path5.addRoundRect(rectF, fArr2, direction);
        path6 = k89Var.I;
        canvas.drawPath(path6, paint2);
        if (!k89Var.r) {
            int intrinsicHeight = (int) (((i6 + i3) - drawable.getIntrinsicHeight()) / 2.0f);
            if (intrinsicHeight > pl.M(8.0f) + i6) {
                intrinsicHeight = pl.M(4.0f) + i6;
            }
            drawable.setBounds((i7 - drawable.getIntrinsicWidth()) - pl.M(4.0f), intrinsicHeight, i7 - pl.M(4.0f), drawable.getIntrinsicHeight() + intrinsicHeight);
            drawable.setAlpha(rt7.d4);
            drawable.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean b() {
        return this.e.a && ((float) (this.c - this.b)) > (this.f.getTextSize() * 1.3f) * 3.0f;
    }
}
