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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class f69 {
    public final jv3 a;
    public final int b;
    public final int c;
    public final int d;
    public final j69 e;
    public final TextPaint f;
    public RectF g;

    public f69(jv3 jv3Var, Layout layout, Spanned spanned, j69 j69Var) {
        int i;
        int i2;
        this.a = jv3Var;
        this.e = j69Var;
        this.f = layout.getPaint();
        j69Var.c = spanned.getSpanStart(j69Var);
        boolean z = j69Var.a;
        int spanEnd = spanned.getSpanEnd(j69Var);
        j69Var.d = spanEnd;
        if (spanEnd - 1 >= 0 && spanEnd < spanned.length() && spanned.charAt(j69Var.d) != '\n' && spanned.charAt(j69Var.d - 1) == '\n') {
            j69Var.d--;
        }
        int lineForOffset = layout.getLineForOffset(j69Var.c);
        int lineForOffset2 = layout.getLineForOffset(j69Var.d);
        j69Var.f = lineForOffset2 - lineForOffset < 1;
        j69Var.h = lineForOffset <= 0;
        j69Var.n = lineForOffset2 + 1 >= layout.getLineCount();
        if (z) {
            int lineTop = layout.getLineTop(lineForOffset);
            if (j69Var.f) {
                i = 0;
            } else {
                i = (j69Var.h ? 2 : 0) + 3;
            }
            this.b = gl.M(3 - i) + lineTop;
            int lineBottom = layout.getLineBottom(lineForOffset2);
            if (j69Var.f) {
                i2 = 0;
            } else {
                i2 = (j69Var.n ? 2 : 0) + 3;
            }
            this.c = lineBottom - gl.M(2 - i2);
        } else {
            this.b = gl.M(3 - (j69Var.f ? 1 : 2)) + layout.getLineTop(lineForOffset);
            this.c = layout.getLineBottom(lineForOffset2) - gl.M(2 - (j69Var.f ? 1 : 2));
        }
        j69Var.r = false;
        float f = 0.0f;
        while (lineForOffset <= lineForOffset2) {
            f = Math.max(f, layout.getLineRight(lineForOffset));
            if (layout.getLineLeft(lineForOffset) > 0.0f) {
                j69Var.r = true;
            }
            lineForOffset++;
        }
        this.d = (int) Math.ceil(f);
        if (z && jv3Var != null && j69Var.K == null) {
            j69Var.K = new wd4(jv3Var);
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
        j69 j69Var = this.e;
        int i4 = j69Var.J;
        float[] fArr = j69Var.E;
        boolean z = j69Var.a;
        Paint paint = j69Var.y;
        Paint paint2 = j69Var.G;
        float[] fArr2 = j69Var.H;
        Drawable drawable = j69Var.x;
        if (i4 != i2) {
            j69Var.J = i2;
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
        path = j69Var.F;
        path.rewind();
        path2 = j69Var.F;
        Path.Direction direction = Path.Direction.CW;
        path2.addRoundRect(rectF, fArr, direction);
        path3 = j69Var.F;
        canvas.drawPath(path3, paint);
        if (!z || this.a == null || j69Var.K == null) {
            i3 = i8;
            f = f2;
        } else {
            if (this.g == null) {
                this.g = new RectF();
            }
            int M3 = gl.M(3.333f);
            i3 = i8;
            f = f2;
            j69Var.K.c(canvas, this.g, i7 - M3, i8 - M3, i2, j69Var.e, b());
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
        path4 = j69Var.I;
        path4.rewind();
        path5 = j69Var.I;
        path5.addRoundRect(rectF, fArr2, direction);
        path6 = j69Var.I;
        canvas.drawPath(path6, paint2);
        if (!j69Var.r) {
            int intrinsicHeight = (int) (((i6 + i3) - drawable.getIntrinsicHeight()) / 2.0f);
            if (intrinsicHeight > gl.M(8.0f) + i6) {
                intrinsicHeight = gl.M(4.0f) + i6;
            }
            drawable.setBounds((i7 - drawable.getIntrinsicWidth()) - gl.M(4.0f), intrinsicHeight, i7 - gl.M(4.0f), drawable.getIntrinsicHeight() + intrinsicHeight);
            drawable.setAlpha(or7.d4);
            drawable.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean b() {
        return this.e.a && ((float) (this.c - this.b)) > (this.f.getTextSize() * 1.3f) * 3.0f;
    }
}
