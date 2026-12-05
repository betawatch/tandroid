// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class l8b {
    public final un4 a;
    public x86 b;
    public final int c;
    public final /* synthetic */ m8b d;

    public l8b(m8b m8bVar, int i) {
        this.d = m8bVar;
        this.c = i;
        un4 un4Var = new un4(m8bVar.getContext());
        un4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        un4Var.e = textPaint;
        un4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        un4Var.h = paint;
        Paint paint2 = new Paint(1);
        un4Var.n = paint2;
        un4Var.x = pl.M(35.0f);
        un4Var.y = pl.M(22.0f);
        un4Var.E = pl.M(8.0f);
        un4Var.F = pl.M(3.5f);
        un4Var.G = new RectF();
        un4Var.H = 0.0f;
        textPaint.setTextSize(pl.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(pl.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(pl.M(2.0f));
        this.a = un4Var;
        un4Var.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        m8bVar.h.addView(un4Var);
        m8bVar.n.add(this);
    }
}
