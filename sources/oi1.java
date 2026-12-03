// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class oi1 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    private final Path e;
    private final Path f;
    public boolean h;
    public boolean n;
    public final u51 r;
    public boolean s;
    public final um w;
    public final /* synthetic */ pi1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi1(pi1 pi1Var, Activity activity) {
        super(activity);
        this.x = pi1Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Path();
        this.f = new Path();
        this.r = new u51(this);
        this.w = new um(this, 0L, 320L, k63.h);
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void a(qg7 qg7Var) {
        stb stbVar = this.x.a;
        boolean b = stbVar != null ? stbVar.b() : wtb.I.o();
        Paint paint = this.c;
        Paint paint2 = this.b;
        if (b && qg7Var.g() != qg7Var.f() && qg7Var.i() == qg7Var.f()) {
            paint2.setColor(qg7Var.e(1, stbVar));
            paint.setColor(qg7Var.e(0, stbVar));
        } else {
            paint2.setColor(qg7Var.e(0, stbVar));
            paint.setColor(qg7Var.e(1, stbVar));
        }
        this.d.setColor(qg7Var.e(2, stbVar));
        this.h = qg7Var.g() != qg7Var.f();
        this.n = qg7Var.i() != qg7Var.f();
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
            RectF rectF = pl.P;
            rectF.set((getMeasuredWidth() - pl.M(12.4f)) / 2.0f, (getMeasuredHeight() - pl.M(12.4f)) / 2.0f, (pl.M(12.4f) + getMeasuredWidth()) / 2.0f, (pl.M(12.4f) + getMeasuredHeight()) / 2.0f);
            canvas.rotate(45.0f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
            canvas.drawRoundRect(rectF, pl.M(2.33f), pl.M(2.33f), this.d);
            canvas.restore();
        }
        float d = this.w.d(this.s);
        if (d > 0.0f) {
            float O = pl.O(2.0f);
            Paint paint = this.a;
            paint.setStrokeWidth(O);
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, pl.T1((paint.getStrokeWidth() * 0.5f) + pl.M(20.0f), pl.M(20.0f) - (paint.getStrokeWidth() * 2.0f), d), paint);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(pl.M(56.0f), pl.M(56.0f));
        this.e.rewind();
        this.e.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, pl.M(20.0f), Path.Direction.CW);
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
