// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sj1 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    private final Path e;
    private final Path f;
    public boolean h;
    public boolean n;
    public final v61 r;
    public boolean s;
    public final hn w;
    public final /* synthetic */ tj1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj1(tj1 tj1Var, Activity activity) {
        super(activity);
        this.x = tj1Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Path();
        this.f = new Path();
        this.r = new v61(this);
        this.w = new hn(this, 0L, 320L, i83.h);
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void a(uo7 uo7Var) {
        f6c f6cVar = this.x.a;
        boolean a = f6cVar != null ? f6cVar.a() : j6c.I.o();
        Paint paint = this.c;
        Paint paint2 = this.b;
        if (a && uo7Var.g() != uo7Var.f() && uo7Var.i() == uo7Var.f()) {
            paint2.setColor(uo7Var.e(1, f6cVar));
            paint.setColor(uo7Var.e(0, f6cVar));
        } else {
            paint2.setColor(uo7Var.e(0, f6cVar));
            paint.setColor(uo7Var.e(1, f6cVar));
        }
        this.d.setColor(uo7Var.e(2, f6cVar));
        this.h = uo7Var.g() != uo7Var.f();
        this.n = uo7Var.i() != uo7Var.f();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float a = this.r.a(0.05f);
        canvas.scale(a, a, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        canvas.save();
        canvas.clipPath(this.e);
        canvas.drawPaint(this.b);
        if (this.h) {
            canvas.drawPath(this.f, this.c);
        }
        canvas.restore();
        if (this.n) {
            canvas.save();
            RectF rectF = cm.P;
            rectF.set((getMeasuredWidth() - cm.M(12.4f)) / 2.0f, (getMeasuredHeight() - cm.M(12.4f)) / 2.0f, (cm.M(12.4f) + getMeasuredWidth()) / 2.0f, (cm.M(12.4f) + getMeasuredHeight()) / 2.0f);
            canvas.rotate(45.0f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
            canvas.drawRoundRect(rectF, cm.M(2.33f), cm.M(2.33f), this.d);
            canvas.restore();
        }
        float d = this.w.d(this.s);
        if (d > 0.0f) {
            float O = cm.O(2.0f);
            Paint paint = this.a;
            paint.setStrokeWidth(O);
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, cm.U1((paint.getStrokeWidth() * 0.5f) + cm.M(20.0f), cm.M(20.0f) - (paint.getStrokeWidth() * 2.0f), d), paint);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(cm.M(56.0f), cm.M(56.0f));
        this.e.rewind();
        this.e.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, cm.M(20.0f), Path.Direction.CW);
        this.f.rewind();
        this.f.moveTo(getMeasuredWidth(), 0.0f);
        this.f.lineTo(getMeasuredWidth(), getMeasuredHeight());
        this.f.lineTo(0.0f, getMeasuredHeight());
        this.f.close();
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        this.a.setColor(i);
    }

    @Override // android.view.View
    public final void setPressed(boolean z) {
        super.setPressed(z);
        this.r.c(z);
    }
}
