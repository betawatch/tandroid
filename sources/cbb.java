// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cbb {
    public final qo4 a;
    public fb6 b;
    public final int c;
    public final /* synthetic */ dbb d;

    public cbb(dbb dbbVar, int i) {
        this.d = dbbVar;
        this.c = i;
        qo4 qo4Var = new qo4(dbbVar.getContext());
        qo4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        qo4Var.e = textPaint;
        qo4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        qo4Var.h = paint;
        Paint paint2 = new Paint(1);
        qo4Var.n = paint2;
        qo4Var.x = bm.M(35.0f);
        qo4Var.y = bm.M(22.0f);
        qo4Var.E = bm.M(8.0f);
        qo4Var.F = bm.M(3.5f);
        qo4Var.G = new RectF();
        qo4Var.H = 0.0f;
        textPaint.setTextSize(bm.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(bm.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(bm.M(2.0f));
        this.a = qo4Var;
        qo4Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        dbbVar.h.addView(qo4Var);
        dbbVar.n.add(this);
    }
}
