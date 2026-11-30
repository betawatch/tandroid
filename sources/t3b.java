// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class t3b {
    public final ol4 a;
    public r56 b;
    public final int c;
    public final /* synthetic */ u3b d;

    public t3b(u3b u3bVar, int i) {
        this.d = u3bVar;
        this.c = i;
        ol4 ol4Var = new ol4(u3bVar.getContext());
        ol4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        ol4Var.e = textPaint;
        ol4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        ol4Var.h = paint;
        Paint paint2 = new Paint(1);
        ol4Var.n = paint2;
        ol4Var.x = gl.M(35.0f);
        ol4Var.y = gl.M(22.0f);
        ol4Var.E = gl.M(8.0f);
        ol4Var.F = gl.M(3.5f);
        ol4Var.G = new RectF();
        ol4Var.H = 0.0f;
        textPaint.setTextSize(gl.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(gl.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(gl.M(2.0f));
        this.a = ol4Var;
        ol4Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        u3bVar.h.addView(ol4Var);
        u3bVar.n.add(this);
    }
}
