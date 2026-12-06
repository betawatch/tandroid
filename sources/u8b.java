// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class u8b {
    public final vn4 a;
    public c96 b;
    public final int c;
    public final /* synthetic */ v8b d;

    public u8b(v8b v8bVar, int i) {
        this.d = v8bVar;
        this.c = i;
        vn4 vn4Var = new vn4(v8bVar.getContext());
        vn4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        vn4Var.e = textPaint;
        vn4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        vn4Var.h = paint;
        Paint paint2 = new Paint(1);
        vn4Var.n = paint2;
        vn4Var.x = ul.M(35.0f);
        vn4Var.y = ul.M(22.0f);
        vn4Var.E = ul.M(8.0f);
        vn4Var.F = ul.M(3.5f);
        vn4Var.G = new RectF();
        vn4Var.H = 0.0f;
        textPaint.setTextSize(ul.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(ul.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(ul.M(2.0f));
        this.a = vn4Var;
        vn4Var.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        v8bVar.h.addView(vn4Var);
        v8bVar.n.add(this);
    }
}
