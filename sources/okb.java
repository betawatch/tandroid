// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class okb {
    public final ht4 a;
    public nh6 b;
    public final int c;
    public final /* synthetic */ pkb d;

    public okb(pkb pkbVar, int i) {
        this.d = pkbVar;
        this.c = i;
        ht4 ht4Var = new ht4(pkbVar.getContext());
        ht4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        ht4Var.e = textPaint;
        ht4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        ht4Var.h = paint;
        Paint paint2 = new Paint(1);
        ht4Var.n = paint2;
        ht4Var.x = an.M(35.0f);
        ht4Var.y = an.M(22.0f);
        ht4Var.H = an.M(8.0f);
        ht4Var.I = an.M(3.5f);
        ht4Var.J = new RectF();
        ht4Var.K = 0.0f;
        textPaint.setTextSize(an.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(an.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(an.M(2.0f));
        this.a = ht4Var;
        ht4Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        pkbVar.h.addView(ht4Var);
        pkbVar.n.add(this);
    }
}
