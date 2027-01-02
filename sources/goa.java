// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class goa extends CharacterStyle {
    public final Paint a;
    private final Path b;

    public goa() {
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
        goa[] goaVarArr = (goa[]) spanned.getSpans(0, spanned.length(), goa.class);
        if (goaVarArr == null || goaVarArr.length == 0) {
            return;
        }
        int i = 0;
        while (i < goaVarArr.length) {
            goa goaVar = goaVarArr[i];
            int spanStart = spanned.getSpanStart(goaVar);
            int spanEnd = spanned.getSpanEnd(goaVar);
            int lineForOffset = layout2.getLineForOffset(spanStart);
            int lineForOffset2 = layout2.getLineForOffset(spanEnd);
            int i2 = lineForOffset;
            while (i2 <= lineForOffset2) {
                float lineBottom = layout2.getLineBottom(i2) - pm.M(1.0f);
                float primaryHorizontal = layout2.getPrimaryHorizontal(i2 == lineForOffset ? spanStart : layout2.getLineStart(i2));
                float primaryHorizontal2 = layout2.getPrimaryHorizontal(i2 == lineForOffset2 ? spanEnd : layout2.getLineEnd(i2) - 1);
                goaVar.getClass();
                float M = pm.M(1.33f);
                float M2 = pm.M(10.0f);
                float M3 = pm.M(2.0f);
                Paint paint = goaVar.a;
                Spanned spanned2 = spanned;
                goa[] goaVarArr2 = goaVarArr;
                int i3 = i;
                paint.setColor(eve.v0(null, eve.xi, false));
                paint.setStrokeWidth(M);
                goaVar.b.rewind();
                goaVar.b.moveTo(primaryHorizontal, lineBottom);
                float f = primaryHorizontal;
                while (f < primaryHorizontal2) {
                    goaVar.b.quadTo((M2 / 4.0f) + f, lineBottom - M3, (M2 / 2.0f) + f, lineBottom);
                    f += M2;
                    goaVar.b.quadTo(tm6.f(M2, 3.0f, 4.0f, f), lineBottom + M3, f, lineBottom);
                    spanStart = spanStart;
                    spanEnd = spanEnd;
                }
                int i4 = spanStart;
                int i5 = spanEnd;
                if (f > primaryHorizontal2) {
                    canvas.save();
                    float f2 = M / 2.0f;
                    canvas.clipRect(primaryHorizontal - f2, (lineBottom - M3) - f2, primaryHorizontal2 + f2, lineBottom + M3 + f2);
                    canvas.drawPath(goaVar.b, paint);
                    canvas.restore();
                } else {
                    canvas.drawPath(goaVar.b, paint);
                }
                i2++;
                layout2 = layout;
                spanned = spanned2;
                goaVarArr = goaVarArr2;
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
