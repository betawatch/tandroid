// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pjb {
    public final gt4 a;
    public lh6 b;
    public final int c;
    public final /* synthetic */ qjb d;

    public pjb(qjb qjbVar, int i) {
        this.d = qjbVar;
        this.c = i;
        gt4 gt4Var = new gt4(qjbVar.getContext());
        gt4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        gt4Var.e = textPaint;
        gt4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        gt4Var.h = paint;
        Paint paint2 = new Paint(1);
        gt4Var.n = paint2;
        gt4Var.x = an.M(35.0f);
        gt4Var.y = an.M(22.0f);
        gt4Var.H = an.M(8.0f);
        gt4Var.I = an.M(3.5f);
        gt4Var.J = new RectF();
        gt4Var.K = 0.0f;
        textPaint.setTextSize(an.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(an.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(an.M(2.0f));
        this.a = gt4Var;
        gt4Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        qjbVar.h.addView(gt4Var);
        qjbVar.n.add(this);
    }
}
