// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cbb {
    public final kp4 a;
    public nb6 b;
    public final int c;
    public final /* synthetic */ dbb d;

    public cbb(dbb dbbVar, int i) {
        this.d = dbbVar;
        this.c = i;
        kp4 kp4Var = new kp4(dbbVar.getContext());
        kp4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        kp4Var.e = textPaint;
        kp4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        kp4Var.h = paint;
        Paint paint2 = new Paint(1);
        kp4Var.n = paint2;
        kp4Var.x = nm.M(35.0f);
        kp4Var.y = nm.M(22.0f);
        kp4Var.H = nm.M(8.0f);
        kp4Var.I = nm.M(3.5f);
        kp4Var.J = new RectF();
        kp4Var.K = 0.0f;
        textPaint.setTextSize(nm.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(nm.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(nm.M(2.0f));
        this.a = kp4Var;
        kp4Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        dbbVar.h.addView(kp4Var);
        dbbVar.n.add(this);
    }
}
