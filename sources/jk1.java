// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jk1 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    private final Path e;
    private final Path f;
    public boolean h;
    public boolean n;
    public final o71 r;
    public boolean s;
    public final go w;
    public final /* synthetic */ kk1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk1(kk1 kk1Var, Activity activity) {
        super(activity);
        this.x = kk1Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Path();
        this.f = new Path();
        this.r = new o71(this);
        this.w = new go(this, 0L, 320L, c93.h);
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void a(mp7 mp7Var) {
        bqd bqdVar = this.x.a;
        boolean a = bqdVar != null ? bqdVar.a() : fqd.I.o();
        Paint paint = this.c;
        Paint paint2 = this.b;
        if (a && mp7Var.g() != mp7Var.f() && mp7Var.i() == mp7Var.f()) {
            paint2.setColor(mp7Var.e(1, bqdVar));
            paint.setColor(mp7Var.e(0, bqdVar));
        } else {
            paint2.setColor(mp7Var.e(0, bqdVar));
            paint.setColor(mp7Var.e(1, bqdVar));
        }
        this.d.setColor(mp7Var.e(2, bqdVar));
        this.h = mp7Var.g() != mp7Var.f();
        this.n = mp7Var.i() != mp7Var.f();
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
            RectF rectF = an.P;
            rectF.set((getMeasuredWidth() - an.M(12.4f)) / 2.0f, (getMeasuredHeight() - an.M(12.4f)) / 2.0f, (an.M(12.4f) + getMeasuredWidth()) / 2.0f, (an.M(12.4f) + getMeasuredHeight()) / 2.0f);
            canvas.rotate(45.0f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
            canvas.drawRoundRect(rectF, an.M(2.33f), an.M(2.33f), this.d);
            canvas.restore();
        }
        float e = this.w.e(this.s);
        if (e > 0.0f) {
            float O = an.O(2.0f);
            Paint paint = this.a;
            paint.setStrokeWidth(O);
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, an.V1((paint.getStrokeWidth() * 0.5f) + an.M(20.0f), an.M(20.0f) - (paint.getStrokeWidth() * 2.0f), e), paint);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(an.M(56.0f), an.M(56.0f));
        this.e.rewind();
        this.e.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, an.M(20.0f), Path.Direction.CW);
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
