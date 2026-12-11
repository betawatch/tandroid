// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bya extends CharacterStyle {
    public final Paint a;
    private final Path b;

    public bya() {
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
        bya[] byaVarArr = (bya[]) spanned.getSpans(0, spanned.length(), bya.class);
        if (byaVarArr == null || byaVarArr.length == 0) {
            return;
        }
        int i = 0;
        while (i < byaVarArr.length) {
            bya byaVar = byaVarArr[i];
            int spanStart = spanned.getSpanStart(byaVar);
            int spanEnd = spanned.getSpanEnd(byaVar);
            int lineForOffset = layout2.getLineForOffset(spanStart);
            int lineForOffset2 = layout2.getLineForOffset(spanEnd);
            int i2 = lineForOffset;
            while (i2 <= lineForOffset2) {
                float lineBottom = layout2.getLineBottom(i2) - am.M(1.0f);
                float primaryHorizontal = layout2.getPrimaryHorizontal(i2 == lineForOffset ? spanStart : layout2.getLineStart(i2));
                float primaryHorizontal2 = layout2.getPrimaryHorizontal(i2 == lineForOffset2 ? spanEnd : layout2.getLineEnd(i2) - 1);
                byaVar.getClass();
                float M = am.M(1.33f);
                float M2 = am.M(10.0f);
                float M3 = am.M(2.0f);
                Paint paint = byaVar.a;
                Spanned spanned2 = spanned;
                bya[] byaVarArr2 = byaVarArr;
                int i3 = i;
                paint.setColor(jwb.x0(null, jwb.Di, false));
                paint.setStrokeWidth(M);
                byaVar.b.rewind();
                byaVar.b.moveTo(primaryHorizontal, lineBottom);
                float f = primaryHorizontal;
                while (f < primaryHorizontal2) {
                    byaVar.b.quadTo((M2 / 4.0f) + f, lineBottom - M3, (M2 / 2.0f) + f, lineBottom);
                    f += M2;
                    byaVar.b.quadTo(xz6.d(M2, 3.0f, 4.0f, f), lineBottom + M3, f, lineBottom);
                    spanStart = spanStart;
                    spanEnd = spanEnd;
                }
                int i4 = spanStart;
                int i5 = spanEnd;
                if (f > primaryHorizontal2) {
                    canvas.save();
                    float f2 = M / 2.0f;
                    canvas.clipRect(primaryHorizontal - f2, (lineBottom - M3) - f2, primaryHorizontal2 + f2, lineBottom + M3 + f2);
                    canvas.drawPath(byaVar.b, paint);
                    canvas.restore();
                } else {
                    canvas.drawPath(byaVar.b, paint);
                }
                i2++;
                layout2 = layout;
                spanned = spanned2;
                byaVarArr = byaVarArr2;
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
