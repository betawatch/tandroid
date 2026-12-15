// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ebb {
    public final qo4 a;
    public hb6 b;
    public final int c;
    public final /* synthetic */ fbb d;

    public ebb(fbb fbbVar, int i) {
        this.d = fbbVar;
        this.c = i;
        qo4 qo4Var = new qo4(fbbVar.getContext());
        qo4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        qo4Var.e = textPaint;
        qo4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        qo4Var.h = paint;
        Paint paint2 = new Paint(1);
        qo4Var.n = paint2;
        qo4Var.x = bm.M(35.0f);
        qo4Var.y = bm.M(22.0f);
        qo4Var.E = bm.M(8.0f);
        qo4Var.F = bm.M(3.5f);
        qo4Var.G = new RectF();
        qo4Var.H = 0.0f;
        textPaint.setTextSize(bm.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(bm.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(bm.M(2.0f));
        this.a = qo4Var;
        qo4Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        fbbVar.h.addView(qo4Var);
        fbbVar.n.add(this);
    }
}
