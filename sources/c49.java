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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class c49 {
    public final kv3 a;
    public final int b;
    public final int c;
    public final int d;
    public final g49 e;
    public final TextPaint f;
    public RectF g;

    public c49(kv3 kv3Var, Layout layout, Spanned spanned, g49 g49Var) {
        int i;
        int i2;
        this.a = kv3Var;
        this.e = g49Var;
        this.f = layout.getPaint();
        g49Var.c = spanned.getSpanStart(g49Var);
        boolean z = g49Var.a;
        int spanEnd = spanned.getSpanEnd(g49Var);
        g49Var.d = spanEnd;
        if (spanEnd - 1 >= 0 && spanEnd < spanned.length() && spanned.charAt(g49Var.d) != '\n' && spanned.charAt(g49Var.d - 1) == '\n') {
            g49Var.d--;
        }
        int lineForOffset = layout.getLineForOffset(g49Var.c);
        int lineForOffset2 = layout.getLineForOffset(g49Var.d);
        g49Var.f = lineForOffset2 - lineForOffset < 1;
        g49Var.h = lineForOffset <= 0;
        g49Var.n = lineForOffset2 + 1 >= layout.getLineCount();
        if (z) {
            int lineTop = layout.getLineTop(lineForOffset);
            if (g49Var.f) {
                i = 0;
            } else {
                i = (g49Var.h ? 2 : 0) + 3;
            }
            this.b = hm.L(3 - i) + lineTop;
            int lineBottom = layout.getLineBottom(lineForOffset2);
            if (g49Var.f) {
                i2 = 0;
            } else {
                i2 = (g49Var.n ? 2 : 0) + 3;
            }
            this.c = lineBottom - hm.L(2 - i2);
        } else {
            this.b = hm.L(3 - (g49Var.f ? 1 : 2)) + layout.getLineTop(lineForOffset);
            this.c = layout.getLineBottom(lineForOffset2) - hm.L(2 - (g49Var.f ? 1 : 2));
        }
        g49Var.r = false;
        float f = 0.0f;
        while (lineForOffset <= lineForOffset2) {
            f = Math.max(f, layout.getLineRight(lineForOffset));
            if (layout.getLineLeft(lineForOffset) > 0.0f) {
                g49Var.r = true;
            }
            lineForOffset++;
        }
        this.d = (int) Math.ceil(f);
        if (z && kv3Var != null && g49Var.K == null) {
            g49Var.K = new cd4(kv3Var);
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
        g49 g49Var = this.e;
        int i4 = g49Var.J;
        float[] fArr = g49Var.E;
        boolean z = g49Var.a;
        Paint paint = g49Var.y;
        Paint paint2 = g49Var.G;
        float[] fArr2 = g49Var.H;
        Drawable drawable = g49Var.x;
        if (i4 != i2) {
            g49Var.J = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
            paint2.setColor(i2);
            paint.setColor(co2.p(i2, 30));
        }
        int L = z ? i : hm.L(32.0f) + this.d;
        int i5 = ((double) L) >= ((double) i) * 0.95d ? i : L;
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        RectF rectF = hm.P;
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
        float L2 = hm.L(4.0f);
        fArr[5] = L2;
        fArr[4] = L2;
        fArr[3] = L2;
        fArr[2] = L2;
        path = g49Var.F;
        path.rewind();
        path2 = g49Var.F;
        Path.Direction direction = Path.Direction.CW;
        path2.addRoundRect(rectF, fArr, direction);
        path3 = g49Var.F;
        canvas.drawPath(path3, paint);
        if (!z || this.a == null || g49Var.K == null) {
            i3 = i8;
            f = f2;
        } else {
            if (this.g == null) {
                this.g = new RectF();
            }
            int L3 = hm.L(3.333f);
            i3 = i8;
            f = f2;
            g49Var.K.c(canvas, this.g, i7 - L3, i8 - L3, i2, g49Var.e, b());
        }
        rectF.set(-hm.L(3.0f), f, 0.0f, f4);
        float L4 = hm.L(4.0f);
        fArr2[7] = L4;
        fArr2[6] = L4;
        fArr2[1] = L4;
        fArr2[0] = L4;
        fArr2[5] = 0.0f;
        fArr2[4] = 0.0f;
        fArr2[3] = 0.0f;
        fArr2[2] = 0.0f;
        path4 = g49Var.I;
        path4.rewind();
        path5 = g49Var.I;
        path5.addRoundRect(rectF, fArr2, direction);
        path6 = g49Var.I;
        canvas.drawPath(path6, paint2);
        if (!g49Var.r) {
            int intrinsicHeight = (int) (((i6 + i3) - drawable.getIntrinsicHeight()) / 2.0f);
            if (intrinsicHeight > hm.L(8.0f) + i6) {
                intrinsicHeight = hm.L(4.0f) + i6;
            }
            drawable.setBounds((i7 - drawable.getIntrinsicWidth()) - hm.L(4.0f), intrinsicHeight, i7 - hm.L(4.0f), drawable.getIntrinsicHeight() + intrinsicHeight);
            drawable.setAlpha(op7.d4);
            drawable.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean b() {
        return this.e.a && ((float) (this.c - this.b)) > (this.f.getTextSize() * 1.3f) * 3.0f;
    }
}
