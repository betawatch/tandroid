// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rta extends CharacterStyle {
    public final Paint a;
    private final Path b;

    public rta() {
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
        rta[] rtaVarArr = (rta[]) spanned.getSpans(0, spanned.length(), rta.class);
        if (rtaVarArr == null || rtaVarArr.length == 0) {
            return;
        }
        int i = 0;
        while (i < rtaVarArr.length) {
            rta rtaVar = rtaVarArr[i];
            int spanStart = spanned.getSpanStart(rtaVar);
            int spanEnd = spanned.getSpanEnd(rtaVar);
            int lineForOffset = layout2.getLineForOffset(spanStart);
            int lineForOffset2 = layout2.getLineForOffset(spanEnd);
            int i2 = lineForOffset;
            while (i2 <= lineForOffset2) {
                float lineBottom = layout2.getLineBottom(i2) - hl.M(1.0f);
                float primaryHorizontal = layout2.getPrimaryHorizontal(i2 == lineForOffset ? spanStart : layout2.getLineStart(i2));
                float primaryHorizontal2 = layout2.getPrimaryHorizontal(i2 == lineForOffset2 ? spanEnd : layout2.getLineEnd(i2) - 1);
                rtaVar.getClass();
                float M = hl.M(1.33f);
                float M2 = hl.M(10.0f);
                float M3 = hl.M(2.0f);
                Paint paint = rtaVar.a;
                Spanned spanned2 = spanned;
                rta[] rtaVarArr2 = rtaVarArr;
                int i3 = i;
                paint.setColor(xrb.w0(null, xrb.Fi, false));
                paint.setStrokeWidth(M);
                rtaVar.b.rewind();
                rtaVar.b.moveTo(primaryHorizontal, lineBottom);
                float f = primaryHorizontal;
                while (f < primaryHorizontal2) {
                    rtaVar.b.quadTo((M2 / 4.0f) + f, lineBottom - M3, (M2 / 2.0f) + f, lineBottom);
                    f += M2;
                    rtaVar.b.quadTo(uv6.d(M2, 3.0f, 4.0f, f), lineBottom + M3, f, lineBottom);
                    spanStart = spanStart;
                    spanEnd = spanEnd;
                }
                int i4 = spanStart;
                int i5 = spanEnd;
                if (f > primaryHorizontal2) {
                    canvas.save();
                    float f2 = M / 2.0f;
                    canvas.clipRect(primaryHorizontal - f2, (lineBottom - M3) - f2, primaryHorizontal2 + f2, lineBottom + M3 + f2);
                    canvas.drawPath(rtaVar.b, paint);
                    canvas.restore();
                } else {
                    canvas.drawPath(rtaVar.b, paint);
                }
                i2++;
                layout2 = layout;
                spanned = spanned2;
                rtaVarArr = rtaVarArr2;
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
