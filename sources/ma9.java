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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ma9 {
    public final zw3 a;
    public final int b;
    public final int c;
    public final int d;
    public final qa9 e;
    public final TextPaint f;
    public RectF g;

    public ma9(zw3 zw3Var, Layout layout, Spanned spanned, qa9 qa9Var) {
        int i;
        int i2;
        this.a = zw3Var;
        this.e = qa9Var;
        this.f = layout.getPaint();
        qa9Var.c = spanned.getSpanStart(qa9Var);
        boolean z = qa9Var.a;
        int spanEnd = spanned.getSpanEnd(qa9Var);
        qa9Var.d = spanEnd;
        if (spanEnd - 1 >= 0 && spanEnd < spanned.length() && spanned.charAt(qa9Var.d) != '\n' && spanned.charAt(qa9Var.d - 1) == '\n') {
            qa9Var.d--;
        }
        int lineForOffset = layout.getLineForOffset(qa9Var.c);
        int lineForOffset2 = layout.getLineForOffset(qa9Var.d);
        qa9Var.f = lineForOffset2 - lineForOffset < 1;
        qa9Var.h = lineForOffset <= 0;
        qa9Var.n = lineForOffset2 + 1 >= layout.getLineCount();
        if (z) {
            int lineTop = layout.getLineTop(lineForOffset);
            if (qa9Var.f) {
                i = 0;
            } else {
                i = (qa9Var.h ? 2 : 0) + 3;
            }
            this.b = bm.M(3 - i) + lineTop;
            int lineBottom = layout.getLineBottom(lineForOffset2);
            if (qa9Var.f) {
                i2 = 0;
            } else {
                i2 = (qa9Var.n ? 2 : 0) + 3;
            }
            this.c = lineBottom - bm.M(2 - i2);
        } else {
            this.b = bm.M(3 - (qa9Var.f ? 1 : 2)) + layout.getLineTop(lineForOffset);
            this.c = layout.getLineBottom(lineForOffset2) - bm.M(2 - (qa9Var.f ? 1 : 2));
        }
        qa9Var.r = false;
        float f = 0.0f;
        while (lineForOffset <= lineForOffset2) {
            f = Math.max(f, layout.getLineRight(lineForOffset));
            if (layout.getLineLeft(lineForOffset) > 0.0f) {
                qa9Var.r = true;
            }
            lineForOffset++;
        }
        this.d = (int) Math.ceil(f);
        if (z && zw3Var != null && qa9Var.K == null) {
            qa9Var.K = new wf4(zw3Var);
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
        qa9 qa9Var = this.e;
        int i4 = qa9Var.J;
        float[] fArr = qa9Var.E;
        boolean z = qa9Var.a;
        Paint paint = qa9Var.y;
        Paint paint2 = qa9Var.G;
        float[] fArr2 = qa9Var.H;
        Drawable drawable = qa9Var.x;
        if (i4 != i2) {
            qa9Var.J = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
            paint2.setColor(i2);
            paint.setColor(hp2.o(i2, 30));
        }
        int M = z ? i : bm.M(32.0f) + this.d;
        int i5 = ((double) M) >= ((double) i) * 0.95d ? i : M;
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        RectF rectF = bm.P;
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
        float M2 = bm.M(4.0f);
        fArr[5] = M2;
        fArr[4] = M2;
        fArr[3] = M2;
        fArr[2] = M2;
        path = qa9Var.F;
        path.rewind();
        path2 = qa9Var.F;
        Path.Direction direction = Path.Direction.CW;
        path2.addRoundRect(rectF, fArr, direction);
        path3 = qa9Var.F;
        canvas.drawPath(path3, paint);
        if (!z || this.a == null || qa9Var.K == null) {
            i3 = i8;
            f = f2;
        } else {
            if (this.g == null) {
                this.g = new RectF();
            }
            int M3 = bm.M(3.333f);
            i3 = i8;
            f = f2;
            qa9Var.K.c(canvas, this.g, i7 - M3, i8 - M3, i2, qa9Var.e, b());
        }
        rectF.set(-bm.M(3.0f), f, 0.0f, f4);
        float M4 = bm.M(4.0f);
        fArr2[7] = M4;
        fArr2[6] = M4;
        fArr2[1] = M4;
        fArr2[0] = M4;
        fArr2[5] = 0.0f;
        fArr2[4] = 0.0f;
        fArr2[3] = 0.0f;
        fArr2[2] = 0.0f;
        path4 = qa9Var.I;
        path4.rewind();
        path5 = qa9Var.I;
        path5.addRoundRect(rectF, fArr2, direction);
        path6 = qa9Var.I;
        canvas.drawPath(path6, paint2);
        if (!qa9Var.r) {
            int intrinsicHeight = (int) (((i6 + i3) - drawable.getIntrinsicHeight()) / 2.0f);
            if (intrinsicHeight > bm.M(8.0f) + i6) {
                intrinsicHeight = bm.M(4.0f) + i6;
            }
            drawable.setBounds((i7 - drawable.getIntrinsicWidth()) - bm.M(4.0f), intrinsicHeight, i7 - bm.M(4.0f), drawable.getIntrinsicHeight() + intrinsicHeight);
            drawable.setAlpha(ov7.d4);
            drawable.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean b() {
        return this.e.a && ((float) (this.c - this.b)) > (this.f.getTextSize() * 1.3f) * 3.0f;
    }
}
