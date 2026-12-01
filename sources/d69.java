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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class d69 {
    public final kv3 a;
    public final int b;
    public final int c;
    public final int d;
    public final h69 e;
    public final TextPaint f;
    public RectF g;

    public d69(kv3 kv3Var, Layout layout, Spanned spanned, h69 h69Var) {
        int i;
        int i2;
        this.a = kv3Var;
        this.e = h69Var;
        this.f = layout.getPaint();
        h69Var.c = spanned.getSpanStart(h69Var);
        boolean z = h69Var.a;
        int spanEnd = spanned.getSpanEnd(h69Var);
        h69Var.d = spanEnd;
        if (spanEnd - 1 >= 0 && spanEnd < spanned.length() && spanned.charAt(h69Var.d) != '\n' && spanned.charAt(h69Var.d - 1) == '\n') {
            h69Var.d--;
        }
        int lineForOffset = layout.getLineForOffset(h69Var.c);
        int lineForOffset2 = layout.getLineForOffset(h69Var.d);
        h69Var.f = lineForOffset2 - lineForOffset < 1;
        h69Var.h = lineForOffset <= 0;
        h69Var.n = lineForOffset2 + 1 >= layout.getLineCount();
        if (z) {
            int lineTop = layout.getLineTop(lineForOffset);
            if (h69Var.f) {
                i = 0;
            } else {
                i = (h69Var.h ? 2 : 0) + 3;
            }
            this.b = gl.M(3 - i) + lineTop;
            int lineBottom = layout.getLineBottom(lineForOffset2);
            if (h69Var.f) {
                i2 = 0;
            } else {
                i2 = (h69Var.n ? 2 : 0) + 3;
            }
            this.c = lineBottom - gl.M(2 - i2);
        } else {
            this.b = gl.M(3 - (h69Var.f ? 1 : 2)) + layout.getLineTop(lineForOffset);
            this.c = layout.getLineBottom(lineForOffset2) - gl.M(2 - (h69Var.f ? 1 : 2));
        }
        h69Var.r = false;
        float f = 0.0f;
        while (lineForOffset <= lineForOffset2) {
            f = Math.max(f, layout.getLineRight(lineForOffset));
            if (layout.getLineLeft(lineForOffset) > 0.0f) {
                h69Var.r = true;
            }
            lineForOffset++;
        }
        this.d = (int) Math.ceil(f);
        if (z && kv3Var != null && h69Var.K == null) {
            h69Var.K = new xd4(kv3Var);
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
        h69 h69Var = this.e;
        int i4 = h69Var.J;
        float[] fArr = h69Var.E;
        boolean z = h69Var.a;
        Paint paint = h69Var.y;
        Paint paint2 = h69Var.G;
        float[] fArr2 = h69Var.H;
        Drawable drawable = h69Var.x;
        if (i4 != i2) {
            h69Var.J = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
            paint2.setColor(i2);
            paint.setColor(yn2.o(i2, 30));
        }
        int M = z ? i : gl.M(32.0f) + this.d;
        int i5 = ((double) M) >= ((double) i) * 0.95d ? i : M;
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        RectF rectF = gl.P;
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
        float M2 = gl.M(4.0f);
        fArr[5] = M2;
        fArr[4] = M2;
        fArr[3] = M2;
        fArr[2] = M2;
        path = h69Var.F;
        path.rewind();
        path2 = h69Var.F;
        Path.Direction direction = Path.Direction.CW;
        path2.addRoundRect(rectF, fArr, direction);
        path3 = h69Var.F;
        canvas.drawPath(path3, paint);
        if (!z || this.a == null || h69Var.K == null) {
            i3 = i8;
            f = f2;
        } else {
            if (this.g == null) {
                this.g = new RectF();
            }
            int M3 = gl.M(3.333f);
            i3 = i8;
            f = f2;
            h69Var.K.c(canvas, this.g, i7 - M3, i8 - M3, i2, h69Var.e, b());
        }
        rectF.set(-gl.M(3.0f), f, 0.0f, f4);
        float M4 = gl.M(4.0f);
        fArr2[7] = M4;
        fArr2[6] = M4;
        fArr2[1] = M4;
        fArr2[0] = M4;
        fArr2[5] = 0.0f;
        fArr2[4] = 0.0f;
        fArr2[3] = 0.0f;
        fArr2[2] = 0.0f;
        path4 = h69Var.I;
        path4.rewind();
        path5 = h69Var.I;
        path5.addRoundRect(rectF, fArr2, direction);
        path6 = h69Var.I;
        canvas.drawPath(path6, paint2);
        if (!h69Var.r) {
            int intrinsicHeight = (int) (((i6 + i3) - drawable.getIntrinsicHeight()) / 2.0f);
            if (intrinsicHeight > gl.M(8.0f) + i6) {
                intrinsicHeight = gl.M(4.0f) + i6;
            }
            drawable.setBounds((i7 - drawable.getIntrinsicWidth()) - gl.M(4.0f), intrinsicHeight, i7 - gl.M(4.0f), drawable.getIntrinsicHeight() + intrinsicHeight);
            drawable.setAlpha(nr7.d4);
            drawable.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean b() {
        return this.e.a && ((float) (this.c - this.b)) > (this.f.getTextSize() * 1.3f) * 3.0f;
    }
}
