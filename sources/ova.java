// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ova extends CharacterStyle {
    public final Paint a;
    private final Path b;

    public ova() {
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
        ova[] ovaVarArr = (ova[]) spanned.getSpans(0, spanned.length(), ova.class);
        if (ovaVarArr == null || ovaVarArr.length == 0) {
            return;
        }
        int i = 0;
        while (i < ovaVarArr.length) {
            ova ovaVar = ovaVarArr[i];
            int spanStart = spanned.getSpanStart(ovaVar);
            int spanEnd = spanned.getSpanEnd(ovaVar);
            int lineForOffset = layout2.getLineForOffset(spanStart);
            int lineForOffset2 = layout2.getLineForOffset(spanEnd);
            int i2 = lineForOffset;
            while (i2 <= lineForOffset2) {
                float lineBottom = layout2.getLineBottom(i2) - ol.M(1.0f);
                float primaryHorizontal = layout2.getPrimaryHorizontal(i2 == lineForOffset ? spanStart : layout2.getLineStart(i2));
                float primaryHorizontal2 = layout2.getPrimaryHorizontal(i2 == lineForOffset2 ? spanEnd : layout2.getLineEnd(i2) - 1);
                ovaVar.getClass();
                float M = ol.M(1.33f);
                float M2 = ol.M(10.0f);
                float M3 = ol.M(2.0f);
                Paint paint = ovaVar.a;
                Spanned spanned2 = spanned;
                ova[] ovaVarArr2 = ovaVarArr;
                int i3 = i;
                paint.setColor(wtb.w0(null, wtb.Fi, false));
                paint.setStrokeWidth(M);
                ovaVar.b.rewind();
                ovaVar.b.moveTo(primaryHorizontal, lineBottom);
                float f = primaryHorizontal;
                while (f < primaryHorizontal2) {
                    ovaVar.b.quadTo((M2 / 4.0f) + f, lineBottom - M3, (M2 / 2.0f) + f, lineBottom);
                    f += M2;
                    ovaVar.b.quadTo(my6.d(M2, 3.0f, 4.0f, f), lineBottom + M3, f, lineBottom);
                    spanStart = spanStart;
                    spanEnd = spanEnd;
                }
                int i4 = spanStart;
                int i5 = spanEnd;
                if (f > primaryHorizontal2) {
                    canvas.save();
                    float f2 = M / 2.0f;
                    canvas.clipRect(primaryHorizontal - f2, (lineBottom - M3) - f2, primaryHorizontal2 + f2, lineBottom + M3 + f2);
                    canvas.drawPath(ovaVar.b, paint);
                    canvas.restore();
                } else {
                    canvas.drawPath(ovaVar.b, paint);
                }
                i2++;
                layout2 = layout;
                spanned = spanned2;
                ovaVarArr = ovaVarArr2;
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
