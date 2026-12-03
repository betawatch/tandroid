// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class c98 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final u51 l;
    public boolean m;
    public final um n;
    public int o;
    public final /* synthetic */ d98 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public c98(d98 d98Var) {
        this.r = d98Var;
        this.l = new u51(d98Var);
        this.n = new um(d98Var, 0L, 320L, k63.h);
    }

    public final void a(Canvas canvas) {
        d98 d98Var = this.r;
        Paint paint = d98Var.b;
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
            RectF rectF2 = pl.P;
            float f = width / 2.0f;
            rectF2.set(rectF.centerX() - f, rectF.centerY() - f, rectF.centerX() + f, rectF.centerY() + f);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, pl.M(2.33f), pl.M(2.33f), this.c);
            canvas.restore();
        }
        float d = this.n.d(this.m);
        if (d > 0.0f) {
            paint.setStrokeWidth(pl.O(2.0f));
            paint.setColor(wtb.v0(wtb.d6, d98Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (pl.T1(0.5f, -2.0f, d) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (d98Var.e) {
                if (this.k == null) {
                    Drawable drawable = d98Var.getContext().getResources().getDrawable(R.drawable.msg_mini_lock3);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) ep9.w(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) ep9.w(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) a10.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) a10.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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
                this.j.setStrokeWidth(pl.M(2.0f));
                this.i.rewind();
                float W1 = pl.W1(d, pl.M(5.0f), pl.M(4.0f));
                this.i.moveTo(rectF.centerX() - W1, rectF.centerY() - W1);
                this.i.lineTo(rectF.centerX() + W1, rectF.centerY() + W1);
                this.i.moveTo(rectF.centerX() + W1, rectF.centerY() - W1);
                this.i.lineTo(rectF.centerX() - W1, rectF.centerY() + W1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(qg7 qg7Var) {
        d98 d98Var = this.r;
        stb stbVar = d98Var.a;
        if (qg7Var == null) {
            return;
        }
        int[] iArr = qg7Var.g;
        int[] iArr2 = qg7Var.h;
        boolean o = stbVar == null ? wtb.I.o() : stbVar.b();
        byte b = d98Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        if (b != 1) {
            paint2.setColor(qg7Var.e(0, stbVar));
            paint.setColor(qg7Var.o(o) ? qg7Var.e(1, stbVar) : qg7Var.e(0, stbVar));
            this.f = qg7Var.o(o);
            this.g = false;
            return;
        }
        if (o && qg7Var.g() != qg7Var.f() && qg7Var.i() == qg7Var.f()) {
            paint2.setColor(qg7Var.e(1, stbVar));
            paint.setColor(qg7Var.e(0, stbVar));
        } else {
            paint2.setColor(qg7Var.e(0, stbVar));
            paint.setColor(qg7Var.e(1, stbVar));
        }
        this.c.setColor(qg7Var.e(2, stbVar));
        this.f = qg7Var.h(o) != (o ? iArr2 : iArr)[0];
        int j = qg7Var.j(o);
        if (o) {
            iArr = iArr2;
        }
        this.g = j != iArr[0];
    }
}
