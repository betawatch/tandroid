// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class i78 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final w41 l;
    public boolean m;
    public final mm n;
    public int o;
    public final /* synthetic */ j78 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public i78(j78 j78Var) {
        this.r = j78Var;
        this.l = new w41(j78Var);
        this.n = new mm(j78Var, 0L, 320L, v43.h);
    }

    public final void a(Canvas canvas) {
        j78 j78Var = this.r;
        Paint paint = j78Var.b;
        canvas.save();
        float a = this.l.a(0.05f);
        RectF rectF = this.p;
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        this.d.rewind();
        this.d.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), Path.Direction.CW);
        canvas.clipPath(this.d);
        canvas.drawPaint(this.a);
        if (this.f) {
            this.e.rewind();
            this.e.moveTo(rectF.right, rectF.top);
            this.e.lineTo(rectF.right, rectF.bottom);
            this.e.lineTo(rectF.left, rectF.bottom);
            this.e.close();
            canvas.drawPath(this.e, this.b);
        }
        canvas.restore();
        if (this.g) {
            canvas.save();
            float width = rectF.width() * 0.315f;
            RectF rectF2 = hl.P;
            float f = width / 2.0f;
            rectF2.set(rectF.centerX() - f, rectF.centerY() - f, rectF.centerX() + f, rectF.centerY() + f);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, hl.M(2.33f), hl.M(2.33f), this.c);
            canvas.restore();
        }
        float d = this.n.d(this.m);
        if (d > 0.0f) {
            paint.setStrokeWidth(hl.O(2.0f));
            paint.setColor(xrb.v0(xrb.d6, j78Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (hl.S1(0.5f, -2.0f, d) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (j78Var.e) {
                if (this.k == null) {
                    Drawable drawable = j78Var.getContext().getResources().getDrawable(R.drawable.msg_mini_lock3);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) jl9.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) jl9.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) b00.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) b00.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
                this.k.draw(canvas);
            } else {
                if (this.i == null) {
                    this.i = new Path();
                }
                if (this.j == null) {
                    Paint paint2 = new Paint(1);
                    this.j = paint2;
                    paint2.setColor(-1);
                    this.j.setStyle(Paint.Style.STROKE);
                    this.j.setStrokeCap(Paint.Cap.ROUND);
                }
                this.j.setStrokeWidth(hl.M(2.0f));
                this.i.rewind();
                float V1 = hl.V1(d, hl.M(5.0f), hl.M(4.0f));
                this.i.moveTo(rectF.centerX() - V1, rectF.centerY() - V1);
                this.i.lineTo(rectF.centerX() + V1, rectF.centerY() + V1);
                this.i.moveTo(rectF.centerX() + V1, rectF.centerY() - V1);
                this.i.lineTo(rectF.centerX() - V1, rectF.centerY() + V1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(ue7 ue7Var) {
        j78 j78Var = this.r;
        trb trbVar = j78Var.a;
        if (ue7Var == null) {
            return;
        }
        int[] iArr = ue7Var.g;
        int[] iArr2 = ue7Var.h;
        boolean o = trbVar == null ? xrb.I.o() : trbVar.a();
        byte b = j78Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        if (b != 1) {
            paint2.setColor(ue7Var.e(0, trbVar));
            paint.setColor(ue7Var.o(o) ? ue7Var.e(1, trbVar) : ue7Var.e(0, trbVar));
            this.f = ue7Var.o(o);
            this.g = false;
            return;
        }
        if (o && ue7Var.g() != ue7Var.f() && ue7Var.i() == ue7Var.f()) {
            paint2.setColor(ue7Var.e(1, trbVar));
            paint.setColor(ue7Var.e(0, trbVar));
        } else {
            paint2.setColor(ue7Var.e(0, trbVar));
            paint.setColor(ue7Var.e(1, trbVar));
        }
        this.c.setColor(ue7Var.e(2, trbVar));
        this.f = ue7Var.h(o) != (o ? iArr2 : iArr)[0];
        int j = ue7Var.j(o);
        if (o) {
            iArr = iArr2;
        }
        this.g = j != iArr[0];
    }
}
