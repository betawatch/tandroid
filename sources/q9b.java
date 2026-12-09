// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class q9b {
    public final ao4 a;
    public ia6 b;
    public final int c;
    public final /* synthetic */ r9b d;

    public q9b(r9b r9bVar, int i) {
        this.d = r9bVar;
        this.c = i;
        ao4 ao4Var = new ao4(r9bVar.getContext());
        ao4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        ao4Var.e = textPaint;
        ao4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        ao4Var.h = paint;
        Paint paint2 = new Paint(1);
        ao4Var.n = paint2;
        ao4Var.x = bm.M(35.0f);
        ao4Var.y = bm.M(22.0f);
        ao4Var.E = bm.M(8.0f);
        ao4Var.F = bm.M(3.5f);
        ao4Var.G = new RectF();
        ao4Var.H = 0.0f;
        textPaint.setTextSize(bm.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(bm.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(bm.M(2.0f));
        this.a = ao4Var;
        ao4Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        r9bVar.h.addView(ao4Var);
        r9bVar.n.add(this);
    }
}
