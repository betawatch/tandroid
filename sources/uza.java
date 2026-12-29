// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uza extends CharacterStyle {
    public final Paint a;
    private final Path b;

    public uza() {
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
        uza[] uzaVarArr = (uza[]) spanned.getSpans(0, spanned.length(), uza.class);
        if (uzaVarArr == null || uzaVarArr.length == 0) {
            return;
        }
        int i = 0;
        while (i < uzaVarArr.length) {
            uza uzaVar = uzaVarArr[i];
            int spanStart = spanned.getSpanStart(uzaVar);
            int spanEnd = spanned.getSpanEnd(uzaVar);
            int lineForOffset = layout2.getLineForOffset(spanStart);
            int lineForOffset2 = layout2.getLineForOffset(spanEnd);
            int i2 = lineForOffset;
            while (i2 <= lineForOffset2) {
                float lineBottom = layout2.getLineBottom(i2) - nm.M(1.0f);
                float primaryHorizontal = layout2.getPrimaryHorizontal(i2 == lineForOffset ? spanStart : layout2.getLineStart(i2));
                float primaryHorizontal2 = layout2.getPrimaryHorizontal(i2 == lineForOffset2 ? spanEnd : layout2.getLineEnd(i2) - 1);
                uzaVar.getClass();
                float M = nm.M(1.33f);
                float M2 = nm.M(10.0f);
                float M3 = nm.M(2.0f);
                Paint paint = uzaVar.a;
                Spanned spanned2 = spanned;
                uza[] uzaVarArr2 = uzaVarArr;
                int i3 = i;
                paint.setColor(yle.v0(null, yle.xi, false));
                paint.setStrokeWidth(M);
                uzaVar.b.rewind();
                uzaVar.b.moveTo(primaryHorizontal, lineBottom);
                float f = primaryHorizontal;
                while (f < primaryHorizontal2) {
                    uzaVar.b.quadTo((M2 / 4.0f) + f, lineBottom - M3, (M2 / 2.0f) + f, lineBottom);
                    f += M2;
                    uzaVar.b.quadTo(zt6.d(M2, 3.0f, 4.0f, f), lineBottom + M3, f, lineBottom);
                    spanStart = spanStart;
                    spanEnd = spanEnd;
                }
                int i4 = spanStart;
                int i5 = spanEnd;
                if (f > primaryHorizontal2) {
                    canvas.save();
                    float f2 = M / 2.0f;
                    canvas.clipRect(primaryHorizontal - f2, (lineBottom - M3) - f2, primaryHorizontal2 + f2, lineBottom + M3 + f2);
                    canvas.drawPath(uzaVar.b, paint);
                    canvas.restore();
                } else {
                    canvas.drawPath(uzaVar.b, paint);
                }
                i2++;
                layout2 = layout;
                spanned = spanned2;
                uzaVarArr = uzaVarArr2;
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
