// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c8b extends CharacterStyle {
    public final Paint a;
    private final Path b;

    public c8b() {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Path();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    public static void a(Canvas canvas, Layout layout) {
        CharSequence text;
        Layout layout2 = layout;
        if (layout2 == null || (text = layout2.getText()) == null || !(text instanceof Spanned)) {
            return;
        }
        Spanned spanned = (Spanned) text;
        c8b[] c8bVarArr = (c8b[]) spanned.getSpans(0, spanned.length(), c8b.class);
        if (c8bVarArr == null || c8bVarArr.length == 0) {
            return;
        }
        int i = 0;
        while (i < c8bVarArr.length) {
            c8b c8bVar = c8bVarArr[i];
            int spanStart = spanned.getSpanStart(c8bVar);
            int spanEnd = spanned.getSpanEnd(c8bVar);
            int lineForOffset = layout2.getLineForOffset(spanStart);
            int lineForOffset2 = layout2.getLineForOffset(spanEnd);
            int i2 = lineForOffset;
            while (i2 <= lineForOffset2) {
                float lineBottom = layout2.getLineBottom(i2) - an.M(1.0f);
                float primaryHorizontal = layout2.getPrimaryHorizontal(i2 == lineForOffset ? spanStart : layout2.getLineStart(i2));
                float primaryHorizontal2 = layout2.getPrimaryHorizontal(i2 == lineForOffset2 ? spanEnd : layout2.getLineEnd(i2) - 1);
                c8bVar.getClass();
                float M = an.M(1.33f);
                float M2 = an.M(10.0f);
                float M3 = an.M(2.0f);
                Paint paint = c8bVar.a;
                Spanned spanned2 = spanned;
                c8b[] c8bVarArr2 = c8bVarArr;
                int i3 = i;
                paint.setColor(fqd.v0(null, fqd.xi, false));
                paint.setStrokeWidth(M);
                c8bVar.b.rewind();
                c8bVar.b.moveTo(primaryHorizontal, lineBottom);
                float f = primaryHorizontal;
                while (f < primaryHorizontal2) {
                    c8bVar.b.quadTo((M2 / 4.0f) + f, lineBottom - M3, (M2 / 2.0f) + f, lineBottom);
                    f += M2;
                    c8bVar.b.quadTo(cz6.c(M2, 3.0f, 4.0f, f), lineBottom + M3, f, lineBottom);
                    spanStart = spanStart;
                    spanEnd = spanEnd;
                }
                int i4 = spanStart;
                int i5 = spanEnd;
                if (f > primaryHorizontal2) {
                    canvas.save();
                    float f2 = M / 2.0f;
                    canvas.clipRect(primaryHorizontal - f2, (lineBottom - M3) - f2, primaryHorizontal2 + f2, lineBottom + M3 + f2);
                    canvas.drawPath(c8bVar.b, paint);
                    canvas.restore();
                } else {
                    canvas.drawPath(c8bVar.b, paint);
                }
                i2++;
                layout2 = layout;
                spanned = spanned2;
                c8bVarArr = c8bVarArr2;
                i = i3;
                spanStart = i4;
                spanEnd = i5;
            }
            i++;
            layout2 = layout;
        }
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
    }
}
