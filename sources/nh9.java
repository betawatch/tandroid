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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nh9 {
    public final pz3 a;
    public final int b;
    public final int c;
    public final int d;
    public final rh9 e;
    public final TextPaint f;
    public RectF g;

    public nh9(pz3 pz3Var, Layout layout, Spanned spanned, rh9 rh9Var) {
        int i;
        int i2;
        this.a = pz3Var;
        this.e = rh9Var;
        this.f = layout.getPaint();
        rh9Var.c = spanned.getSpanStart(rh9Var);
        boolean z = rh9Var.a;
        int spanEnd = spanned.getSpanEnd(rh9Var);
        rh9Var.d = spanEnd;
        if (spanEnd - 1 >= 0 && spanEnd < spanned.length() && spanned.charAt(rh9Var.d) != '\n' && spanned.charAt(rh9Var.d - 1) == '\n') {
            rh9Var.d--;
        }
        int lineForOffset = layout.getLineForOffset(rh9Var.c);
        int lineForOffset2 = layout.getLineForOffset(rh9Var.d);
        rh9Var.f = lineForOffset2 - lineForOffset < 1;
        rh9Var.h = lineForOffset <= 0;
        rh9Var.n = lineForOffset2 + 1 >= layout.getLineCount();
        if (z) {
            int lineTop = layout.getLineTop(lineForOffset);
            if (rh9Var.f) {
                i = 0;
            } else {
                i = (rh9Var.h ? 2 : 0) + 3;
            }
            this.b = cm.M(3 - i) + lineTop;
            int lineBottom = layout.getLineBottom(lineForOffset2);
            if (rh9Var.f) {
                i2 = 0;
            } else {
                i2 = (rh9Var.n ? 2 : 0) + 3;
            }
            this.c = lineBottom - cm.M(2 - i2);
        } else {
            this.b = cm.M(3 - (rh9Var.f ? 1 : 2)) + layout.getLineTop(lineForOffset);
            this.c = layout.getLineBottom(lineForOffset2) - cm.M(2 - (rh9Var.f ? 1 : 2));
        }
        rh9Var.r = false;
        float f = 0.0f;
        while (lineForOffset <= lineForOffset2) {
            f = Math.max(f, layout.getLineRight(lineForOffset));
            if (layout.getLineLeft(lineForOffset) > 0.0f) {
                rh9Var.r = true;
            }
            lineForOffset++;
        }
        this.d = (int) Math.ceil(f);
        if (z && pz3Var != null && rh9Var.N == null) {
            rh9Var.N = new mj4(pz3Var);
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
        rh9 rh9Var = this.e;
        int i4 = rh9Var.M;
        float[] fArr = rh9Var.H;
        boolean z = rh9Var.a;
        Paint paint = rh9Var.y;
        Paint paint2 = rh9Var.J;
        float[] fArr2 = rh9Var.K;
        Drawable drawable = rh9Var.x;
        if (i4 != i2) {
            rh9Var.M = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
            paint2.setColor(i2);
            paint.setColor(lq2.o(i2, 30));
        }
        int M = z ? i : cm.M(32.0f) + this.d;
        int i5 = ((double) M) >= ((double) i) * 0.95d ? i : M;
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        RectF rectF = cm.P;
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
        float M2 = cm.M(4.0f);
        fArr[5] = M2;
        fArr[4] = M2;
        fArr[3] = M2;
        fArr[2] = M2;
        path = rh9Var.I;
        path.rewind();
        path2 = rh9Var.I;
        Path.Direction direction = Path.Direction.CW;
        path2.addRoundRect(rectF, fArr, direction);
        path3 = rh9Var.I;
        canvas.drawPath(path3, paint);
        if (!z || this.a == null || rh9Var.N == null) {
            i3 = i8;
            f = f2;
        } else {
            if (this.g == null) {
                this.g = new RectF();
            }
            int M3 = cm.M(3.333f);
            i3 = i8;
            f = f2;
            rh9Var.N.c(canvas, this.g, i7 - M3, i8 - M3, i2, rh9Var.e, b());
        }
        rectF.set(-cm.M(3.0f), f, 0.0f, f4);
        float M4 = cm.M(4.0f);
        fArr2[7] = M4;
        fArr2[6] = M4;
        fArr2[1] = M4;
        fArr2[0] = M4;
        fArr2[5] = 0.0f;
        fArr2[4] = 0.0f;
        fArr2[3] = 0.0f;
        fArr2[2] = 0.0f;
        path4 = rh9Var.L;
        path4.rewind();
        path5 = rh9Var.L;
        path5.addRoundRect(rectF, fArr2, direction);
        path6 = rh9Var.L;
        canvas.drawPath(path6, paint2);
        if (!rh9Var.r) {
            int intrinsicHeight = (int) (((i6 + i3) - drawable.getIntrinsicHeight()) / 2.0f);
            if (intrinsicHeight > cm.M(8.0f) + i6) {
                intrinsicHeight = cm.M(4.0f) + i6;
            }
            drawable.setBounds((i7 - drawable.getIntrinsicWidth()) - cm.M(4.0f), intrinsicHeight, i7 - cm.M(4.0f), drawable.getIntrinsicHeight() + intrinsicHeight);
            drawable.setAlpha(v18.d4);
            drawable.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean b() {
        return this.e.a && ((float) (this.c - this.b)) > (this.f.getTextSize() * 1.3f) * 3.0f;
    }
}
