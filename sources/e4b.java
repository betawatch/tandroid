// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class e4b {
    public final ym4 a;
    public c86 b;
    public final int c;
    public final /* synthetic */ f4b d;

    public e4b(f4b f4bVar, int i) {
        this.d = f4bVar;
        this.c = i;
        ym4 ym4Var = new ym4(f4bVar.getContext());
        ym4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        ym4Var.e = textPaint;
        ym4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        ym4Var.h = paint;
        Paint paint2 = new Paint(1);
        ym4Var.n = paint2;
        ym4Var.x = pm.M(35.0f);
        ym4Var.y = pm.M(22.0f);
        ym4Var.H = pm.M(8.0f);
        ym4Var.I = pm.M(3.5f);
        ym4Var.J = new RectF();
        ym4Var.K = 0.0f;
        textPaint.setTextSize(pm.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(pm.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(pm.M(2.0f));
        this.a = ym4Var;
        ym4Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        f4bVar.h.addView(ym4Var);
        f4bVar.n.add(this);
    }
}
