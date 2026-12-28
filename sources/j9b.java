// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class j9b {
    public final jp4 a;
    public jb6 b;
    public final int c;
    public final /* synthetic */ k9b d;

    public j9b(k9b k9bVar, int i) {
        this.d = k9bVar;
        this.c = i;
        jp4 jp4Var = new jp4(k9bVar.getContext());
        jp4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        jp4Var.e = textPaint;
        jp4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        jp4Var.h = paint;
        Paint paint2 = new Paint(1);
        jp4Var.n = paint2;
        jp4Var.x = nm.M(35.0f);
        jp4Var.y = nm.M(22.0f);
        jp4Var.H = nm.M(8.0f);
        jp4Var.I = nm.M(3.5f);
        jp4Var.J = new RectF();
        jp4Var.K = 0.0f;
        textPaint.setTextSize(nm.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(nm.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(nm.M(2.0f));
        this.a = jp4Var;
        jp4Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        k9bVar.h.addView(jp4Var);
        k9bVar.n.add(this);
    }
}
