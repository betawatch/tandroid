// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bbb {
    public final po4 a;
    public eb6 b;
    public final int c;
    public final /* synthetic */ cbb d;

    public bbb(cbb cbbVar, int i) {
        this.d = cbbVar;
        this.c = i;
        po4 po4Var = new po4(cbbVar.getContext());
        po4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        po4Var.e = textPaint;
        po4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        po4Var.h = paint;
        Paint paint2 = new Paint(1);
        po4Var.n = paint2;
        po4Var.x = bm.M(35.0f);
        po4Var.y = bm.M(22.0f);
        po4Var.E = bm.M(8.0f);
        po4Var.F = bm.M(3.5f);
        po4Var.G = new RectF();
        po4Var.H = 0.0f;
        textPaint.setTextSize(bm.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(bm.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(bm.M(2.0f));
        this.a = po4Var;
        po4Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        cbbVar.h.addView(po4Var);
        cbbVar.n.add(this);
    }
}
