// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fza {
    public final el4 a;
    public x56 b;
    public final int c;
    public final /* synthetic */ gza d;

    public fza(gza gzaVar, int i) {
        this.d = gzaVar;
        this.c = i;
        el4 el4Var = new el4(gzaVar.getContext());
        el4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        el4Var.e = textPaint;
        el4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        el4Var.h = paint;
        Paint paint2 = new Paint(1);
        el4Var.n = paint2;
        el4Var.x = pm.M(35.0f);
        el4Var.y = pm.M(22.0f);
        el4Var.H = pm.M(8.0f);
        el4Var.I = pm.M(3.5f);
        el4Var.J = new RectF();
        el4Var.K = 0.0f;
        textPaint.setTextSize(pm.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(pm.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(pm.M(2.0f));
        this.a = el4Var;
        el4Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        gzaVar.h.addView(el4Var);
        gzaVar.n.add(this);
    }
}
