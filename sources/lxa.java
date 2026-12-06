// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lxa extends CharacterStyle {
    public final Paint a;
    private final Path b;

    public lxa() {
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
        lxa[] lxaVarArr = (lxa[]) spanned.getSpans(0, spanned.length(), lxa.class);
        if (lxaVarArr == null || lxaVarArr.length == 0) {
            return;
        }
        int i = 0;
        while (i < lxaVarArr.length) {
            lxa lxaVar = lxaVarArr[i];
            int spanStart = spanned.getSpanStart(lxaVar);
            int spanEnd = spanned.getSpanEnd(lxaVar);
            int lineForOffset = layout2.getLineForOffset(spanStart);
            int lineForOffset2 = layout2.getLineForOffset(spanEnd);
            int i2 = lineForOffset;
            while (i2 <= lineForOffset2) {
                float lineBottom = layout2.getLineBottom(i2) - ul.M(1.0f);
                float primaryHorizontal = layout2.getPrimaryHorizontal(i2 == lineForOffset ? spanStart : layout2.getLineStart(i2));
                float primaryHorizontal2 = layout2.getPrimaryHorizontal(i2 == lineForOffset2 ? spanEnd : layout2.getLineEnd(i2) - 1);
                lxaVar.getClass();
                float M = ul.M(1.33f);
                float M2 = ul.M(10.0f);
                float M3 = ul.M(2.0f);
                Paint paint = lxaVar.a;
                Spanned spanned2 = spanned;
                lxa[] lxaVarArr2 = lxaVarArr;
                int i3 = i;
                paint.setColor(svb.x0(null, svb.Di, false));
                paint.setStrokeWidth(M);
                lxaVar.b.rewind();
                lxaVar.b.moveTo(primaryHorizontal, lineBottom);
                float f = primaryHorizontal;
                while (f < primaryHorizontal2) {
                    lxaVar.b.quadTo((M2 / 4.0f) + f, lineBottom - M3, (M2 / 2.0f) + f, lineBottom);
                    f += M2;
                    lxaVar.b.quadTo(ez6.d(M2, 3.0f, 4.0f, f), lineBottom + M3, f, lineBottom);
                    spanStart = spanStart;
                    spanEnd = spanEnd;
                }
                int i4 = spanStart;
                int i5 = spanEnd;
                if (f > primaryHorizontal2) {
                    canvas.save();
                    float f2 = M / 2.0f;
                    canvas.clipRect(primaryHorizontal - f2, (lineBottom - M3) - f2, primaryHorizontal2 + f2, lineBottom + M3 + f2);
                    canvas.drawPath(lxaVar.b, paint);
                    canvas.restore();
                } else {
                    canvas.drawPath(lxaVar.b, paint);
                }
                i2++;
                layout2 = layout;
                spanned = spanned2;
                lxaVarArr = lxaVarArr2;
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
