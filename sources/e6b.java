// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class e6b {
    public final rm4 a;
    public s76 b;
    public final int c;
    public final /* synthetic */ f6b d;

    public e6b(f6b f6bVar, int i) {
        this.d = f6bVar;
        this.c = i;
        rm4 rm4Var = new rm4(f6bVar.getContext());
        rm4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        rm4Var.e = textPaint;
        rm4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        rm4Var.h = paint;
        Paint paint2 = new Paint(1);
        rm4Var.n = paint2;
        rm4Var.x = gl.M(35.0f);
        rm4Var.y = gl.M(22.0f);
        rm4Var.E = gl.M(8.0f);
        rm4Var.F = gl.M(3.5f);
        rm4Var.G = new RectF();
        rm4Var.H = 0.0f;
        textPaint.setTextSize(gl.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(gl.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(gl.M(2.0f));
        this.a = rm4Var;
        rm4Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        f6bVar.h.addView(rm4Var);
        f6bVar.n.add(this);
    }
}
