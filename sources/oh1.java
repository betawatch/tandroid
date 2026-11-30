// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
    public final mm w;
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
        this.w = new mm(this, 0L, 320L, v43.h);
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void a(ue7 ue7Var) {
        trb trbVar = this.x.a;
        boolean a = trbVar != null ? trbVar.a() : xrb.I.o();
        Paint paint = this.c;
        Paint paint2 = this.b;
        if (a && ue7Var.g() != ue7Var.f() && ue7Var.i() == ue7Var.f()) {
            paint2.setColor(ue7Var.e(1, trbVar));
            paint.setColor(ue7Var.e(0, trbVar));
        } else {
            paint2.setColor(ue7Var.e(0, trbVar));
            paint.setColor(ue7Var.e(1, trbVar));
        }
        this.d.setColor(ue7Var.e(2, trbVar));
        this.h = ue7Var.g() != ue7Var.f();
        this.n = ue7Var.i() != ue7Var.f();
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
            RectF rectF = hl.P;
            rectF.set((getMeasuredWidth() - hl.M(12.4f)) / 2.0f, (getMeasuredHeight() - hl.M(12.4f)) / 2.0f, (hl.M(12.4f) + getMeasuredWidth()) / 2.0f, (hl.M(12.4f) + getMeasuredHeight()) / 2.0f);
            canvas.rotate(45.0f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
            canvas.drawRoundRect(rectF, hl.M(2.33f), hl.M(2.33f), this.d);
            canvas.restore();
        }
        float d = this.w.d(this.s);
        if (d > 0.0f) {
            float O = hl.O(2.0f);
            Paint paint = this.a;
            paint.setStrokeWidth(O);
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, hl.S1((paint.getStrokeWidth() * 0.5f) + hl.M(20.0f), hl.M(20.0f) - (paint.getStrokeWidth() * 2.0f), d), paint);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(hl.M(56.0f), hl.M(56.0f));
        this.e.rewind();
        this.e.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, hl.M(20.0f), Path.Direction.CW);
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
