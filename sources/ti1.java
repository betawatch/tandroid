// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ti1 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    private final Path e;
    private final Path f;
    public boolean h;
    public boolean n;
    public final z51 r;
    public boolean s;
    public final zm w;
    public final /* synthetic */ ui1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti1(ui1 ui1Var, Activity activity) {
        super(activity);
        this.x = ui1Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Path();
        this.f = new Path();
        this.r = new z51(this);
        this.w = new zm(this, 0L, 320L, n63.h);
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void a(gh7 gh7Var) {
        nvb nvbVar = this.x.a;
        boolean b = nvbVar != null ? nvbVar.b() : svb.I.o();
        Paint paint = this.c;
        Paint paint2 = this.b;
        if (b && gh7Var.g() != gh7Var.f() && gh7Var.i() == gh7Var.f()) {
            paint2.setColor(gh7Var.e(1, nvbVar));
            paint.setColor(gh7Var.e(0, nvbVar));
        } else {
            paint2.setColor(gh7Var.e(0, nvbVar));
            paint.setColor(gh7Var.e(1, nvbVar));
        }
        this.d.setColor(gh7Var.e(2, nvbVar));
        this.h = gh7Var.g() != gh7Var.f();
        this.n = gh7Var.i() != gh7Var.f();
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
            RectF rectF = ul.P;
            rectF.set((getMeasuredWidth() - ul.M(12.4f)) / 2.0f, (getMeasuredHeight() - ul.M(12.4f)) / 2.0f, (ul.M(12.4f) + getMeasuredWidth()) / 2.0f, (ul.M(12.4f) + getMeasuredHeight()) / 2.0f);
            canvas.rotate(45.0f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
            canvas.drawRoundRect(rectF, ul.M(2.33f), ul.M(2.33f), this.d);
            canvas.restore();
        }
        float d = this.w.d(this.s);
        if (d > 0.0f) {
            float O = ul.O(2.0f);
            Paint paint = this.a;
            paint.setStrokeWidth(O);
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, ul.T1((paint.getStrokeWidth() * 0.5f) + ul.M(20.0f), ul.M(20.0f) - (paint.getStrokeWidth() * 2.0f), d), paint);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(ul.M(56.0f), ul.M(56.0f));
        this.e.rewind();
        this.e.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, ul.M(20.0f), Path.Direction.CW);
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
