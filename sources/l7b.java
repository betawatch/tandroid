// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l7b extends CharacterStyle {
    public final Paint a;
    private final Path b;

    public l7b() {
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
        l7b[] l7bVarArr = (l7b[]) spanned.getSpans(0, spanned.length(), l7b.class);
        if (l7bVarArr == null || l7bVarArr.length == 0) {
            return;
        }
        int i = 0;
        while (i < l7bVarArr.length) {
            l7b l7bVar = l7bVarArr[i];
            int spanStart = spanned.getSpanStart(l7bVar);
            int spanEnd = spanned.getSpanEnd(l7bVar);
            int lineForOffset = layout2.getLineForOffset(spanStart);
            int lineForOffset2 = layout2.getLineForOffset(spanEnd);
            int i2 = lineForOffset;
            while (i2 <= lineForOffset2) {
                float lineBottom = layout2.getLineBottom(i2) - cm.M(1.0f);
                float primaryHorizontal = layout2.getPrimaryHorizontal(i2 == lineForOffset ? spanStart : layout2.getLineStart(i2));
                float primaryHorizontal2 = layout2.getPrimaryHorizontal(i2 == lineForOffset2 ? spanEnd : layout2.getLineEnd(i2) - 1);
                l7bVar.getClass();
                float M = cm.M(1.33f);
                float M2 = cm.M(10.0f);
                float M3 = cm.M(2.0f);
                Paint paint = l7bVar.a;
                Spanned spanned2 = spanned;
                l7b[] l7bVarArr2 = l7bVarArr;
                int i3 = i;
                paint.setColor(j6c.v0(null, j6c.xi, false));
                paint.setStrokeWidth(M);
                l7bVar.b.rewind();
                l7bVar.b.moveTo(primaryHorizontal, lineBottom);
                float f = primaryHorizontal;
                while (f < primaryHorizontal2) {
                    l7bVar.b.quadTo((M2 / 4.0f) + f, lineBottom - M3, (M2 / 2.0f) + f, lineBottom);
                    f += M2;
                    l7bVar.b.quadTo(ny6.b(M2, 3.0f, 4.0f, f), lineBottom + M3, f, lineBottom);
                    spanStart = spanStart;
                    spanEnd = spanEnd;
                }
                int i4 = spanStart;
                int i5 = spanEnd;
                if (f > primaryHorizontal2) {
                    canvas.save();
                    float f2 = M / 2.0f;
                    canvas.clipRect(primaryHorizontal - f2, (lineBottom - M3) - f2, primaryHorizontal2 + f2, lineBottom + M3 + f2);
                    canvas.drawPath(l7bVar.b, paint);
                    canvas.restore();
                } else {
                    canvas.drawPath(l7bVar.b, paint);
                }
                i2++;
                layout2 = layout;
                spanned = spanned2;
                l7bVarArr = l7bVarArr2;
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
