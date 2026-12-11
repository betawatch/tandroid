// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l9b {
    public final zn4 a;
    public ga6 b;
    public final int c;
    public final /* synthetic */ m9b d;

    public l9b(m9b m9bVar, int i) {
        this.d = m9bVar;
        this.c = i;
        zn4 zn4Var = new zn4(m9bVar.getContext());
        zn4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        zn4Var.e = textPaint;
        zn4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        zn4Var.h = paint;
        Paint paint2 = new Paint(1);
        zn4Var.n = paint2;
        zn4Var.x = am.M(35.0f);
        zn4Var.y = am.M(22.0f);
        zn4Var.E = am.M(8.0f);
        zn4Var.F = am.M(3.5f);
        zn4Var.G = new RectF();
        zn4Var.H = 0.0f;
        textPaint.setTextSize(am.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(am.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(am.M(2.0f));
        this.a = zn4Var;
        zn4Var.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        m9bVar.h.addView(zn4Var);
        m9bVar.n.add(this);
    }
}
