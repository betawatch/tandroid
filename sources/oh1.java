// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class oh1 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    private final Path e;
    private final Path f;
    public boolean h;
    public boolean n;
    public final w41 r;
    public boolean s;
    public final lm w;
    public final /* synthetic */ ph1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh1(ph1 ph1Var, Activity activity) {
        super(activity);
        this.x = ph1Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Path();
        this.f = new Path();
        this.r = new w41(this);
        this.w = new lm(this, 0L, 320L, t43.h);
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void a(sd7 sd7Var) {
        kqb kqbVar = this.x.a;
        boolean a = kqbVar != null ? kqbVar.a() : pqb.I.o();
        Paint paint = this.c;
        Paint paint2 = this.b;
        if (a && sd7Var.g() != sd7Var.f() && sd7Var.i() == sd7Var.f()) {
            paint2.setColor(sd7Var.e(1, kqbVar));
            paint.setColor(sd7Var.e(0, kqbVar));
        } else {
            paint2.setColor(sd7Var.e(0, kqbVar));
            paint.setColor(sd7Var.e(1, kqbVar));
        }
        this.d.setColor(sd7Var.e(2, kqbVar));
        this.h = sd7Var.g() != sd7Var.f();
        this.n = sd7Var.i() != sd7Var.f();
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
            RectF rectF = gl.P;
            rectF.set((getMeasuredWidth() - gl.M(12.4f)) / 2.0f, (getMeasuredHeight() - gl.M(12.4f)) / 2.0f, (gl.M(12.4f) + getMeasuredWidth()) / 2.0f, (gl.M(12.4f) + getMeasuredHeight()) / 2.0f);
            canvas.rotate(45.0f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
            canvas.drawRoundRect(rectF, gl.M(2.33f), gl.M(2.33f), this.d);
            canvas.restore();
        }
        float d = this.w.d(this.s);
        if (d > 0.0f) {
            float O = gl.O(2.0f);
            Paint paint = this.a;
            paint.setStrokeWidth(O);
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, gl.S1((paint.getStrokeWidth() * 0.5f) + gl.M(20.0f), gl.M(20.0f) - (paint.getStrokeWidth() * 2.0f), d), paint);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(gl.M(56.0f), gl.M(56.0f));
        this.e.rewind();
        this.e.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, gl.M(20.0f), Path.Direction.CW);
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
