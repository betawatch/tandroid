// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ni1 extends View {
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
    public final /* synthetic */ oi1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni1(oi1 oi1Var, Activity activity) {
        super(activity);
        this.x = oi1Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Path();
        this.f = new Path();
        this.r = new u51(this);
        this.w = new um(this, 0L, 320L, j63.h);
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void a(ah7 ah7Var) {
        hvb hvbVar = this.x.a;
        boolean b = hvbVar != null ? hvbVar.b() : lvb.I.o();
        Paint paint = this.c;
        Paint paint2 = this.b;
        if (b && ah7Var.g() != ah7Var.f() && ah7Var.i() == ah7Var.f()) {
            paint2.setColor(ah7Var.e(1, hvbVar));
            paint.setColor(ah7Var.e(0, hvbVar));
        } else {
            paint2.setColor(ah7Var.e(0, hvbVar));
            paint.setColor(ah7Var.e(1, hvbVar));
        }
        this.d.setColor(ah7Var.e(2, hvbVar));
        this.h = ah7Var.g() != ah7Var.f();
        this.n = ah7Var.i() != ah7Var.f();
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
