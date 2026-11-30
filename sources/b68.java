// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class b68 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final w41 l;
    public boolean m;
    public final lm n;
    public int o;
    public final /* synthetic */ c68 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public b68(c68 c68Var) {
        this.r = c68Var;
        this.l = new w41(c68Var);
        this.n = new lm(c68Var, 0L, 320L, t43.h);
    }

    public final void a(Canvas canvas) {
        c68 c68Var = this.r;
        Paint paint = c68Var.b;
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
            RectF rectF2 = gl.P;
            float f = width / 2.0f;
            rectF2.set(rectF.centerX() - f, rectF.centerY() - f, rectF.centerX() + f, rectF.centerY() + f);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, gl.M(2.33f), gl.M(2.33f), this.c);
            canvas.restore();
        }
        float d = this.n.d(this.m);
        if (d > 0.0f) {
            paint.setStrokeWidth(gl.O(2.0f));
            paint.setColor(pqb.v0(pqb.d6, c68Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (gl.S1(0.5f, -2.0f, d) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (c68Var.e) {
                if (this.k == null) {
                    Drawable drawable = c68Var.getContext().getResources().getDrawable(R.drawable.msg_mini_lock3);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) ck9.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) ck9.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) b00.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) b00.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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
                this.j.setStrokeWidth(gl.M(2.0f));
                this.i.rewind();
                float V1 = gl.V1(d, gl.M(5.0f), gl.M(4.0f));
                this.i.moveTo(rectF.centerX() - V1, rectF.centerY() - V1);
                this.i.lineTo(rectF.centerX() + V1, rectF.centerY() + V1);
                this.i.moveTo(rectF.centerX() + V1, rectF.centerY() - V1);
                this.i.lineTo(rectF.centerX() - V1, rectF.centerY() + V1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(sd7 sd7Var) {
        c68 c68Var = this.r;
        kqb kqbVar = c68Var.a;
        if (sd7Var == null) {
            return;
        }
        int[] iArr = sd7Var.g;
        int[] iArr2 = sd7Var.h;
        boolean o = kqbVar == null ? pqb.I.o() : kqbVar.a();
        byte b = c68Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        if (b != 1) {
            paint2.setColor(sd7Var.e(0, kqbVar));
            paint.setColor(sd7Var.o(o) ? sd7Var.e(1, kqbVar) : sd7Var.e(0, kqbVar));
            this.f = sd7Var.o(o);
            this.g = false;
            return;
        }
        if (o && sd7Var.g() != sd7Var.f() && sd7Var.i() == sd7Var.f()) {
            paint2.setColor(sd7Var.e(1, kqbVar));
            paint.setColor(sd7Var.e(0, kqbVar));
        } else {
            paint2.setColor(sd7Var.e(0, kqbVar));
            paint.setColor(sd7Var.e(1, kqbVar));
        }
        this.c.setColor(sd7Var.e(2, kqbVar));
        this.f = sd7Var.h(o) != (o ? iArr2 : iArr)[0];
        int j = sd7Var.j(o);
        if (o) {
            iArr = iArr2;
        }
        this.g = j != iArr[0];
    }
}
