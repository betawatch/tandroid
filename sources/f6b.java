// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class f6b {
    public final qm4 a;
    public r76 b;
    public final int c;
    public final /* synthetic */ g6b d;

    public f6b(g6b g6bVar, int i) {
        this.d = g6bVar;
        this.c = i;
        qm4 qm4Var = new qm4(g6bVar.getContext());
        qm4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        qm4Var.e = textPaint;
        qm4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        qm4Var.h = paint;
        Paint paint2 = new Paint(1);
        qm4Var.n = paint2;
        qm4Var.x = gl.M(35.0f);
        qm4Var.y = gl.M(22.0f);
        qm4Var.E = gl.M(8.0f);
        qm4Var.F = gl.M(3.5f);
        qm4Var.G = new RectF();
        qm4Var.H = 0.0f;
        textPaint.setTextSize(gl.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(gl.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(gl.M(2.0f));
        this.a = qm4Var;
        qm4Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        g6bVar.h.addView(qm4Var);
        g6bVar.n.add(this);
    }
}
