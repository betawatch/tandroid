// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k68 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final v51 l;
    public boolean m;
    public final mn n;
    public int o;
    public final /* synthetic */ l68 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public k68(l68 l68Var) {
        this.r = l68Var;
        this.l = new v51(l68Var);
        this.n = new mn(l68Var, 0L, 320L, r53.h);
    }

    public final void a(Canvas canvas) {
        l68 l68Var = this.r;
        Paint paint = l68Var.b;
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
            RectF rectF2 = hm.P;
            float f = width / 2.0f;
            rectF2.set(rectF.centerX() - f, rectF.centerY() - f, rectF.centerX() + f, rectF.centerY() + f);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, hm.L(2.33f), hm.L(2.33f), this.c);
            canvas.restore();
        }
        float d = this.n.d(this.m);
        if (d > 0.0f) {
            paint.setStrokeWidth(hm.N(2.0f));
            paint.setColor(brb.v0(brb.d6, l68Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (hm.R1(0.5f, -2.0f, d) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (l68Var.e) {
                if (this.k == null) {
                    Drawable drawable = l68Var.getContext().getResources().getDrawable(R.drawable.msg_mini_lock3);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) mk9.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) mk9.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) b10.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) b10.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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
                this.j.setStrokeWidth(hm.L(2.0f));
                this.i.rewind();
                float U1 = hm.U1(d, hm.L(5.0f), hm.L(4.0f));
                this.i.moveTo(rectF.centerX() - U1, rectF.centerY() - U1);
                this.i.lineTo(rectF.centerX() + U1, rectF.centerY() + U1);
                this.i.moveTo(rectF.centerX() + U1, rectF.centerY() - U1);
                this.i.lineTo(rectF.centerX() - U1, rectF.centerY() + U1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(oe7 oe7Var) {
        l68 l68Var = this.r;
        wqb wqbVar = l68Var.a;
        if (oe7Var == null) {
            return;
        }
        int[] iArr = oe7Var.g;
        int[] iArr2 = oe7Var.h;
        boolean o = wqbVar == null ? brb.I.o() : wqbVar.a();
        byte b = l68Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        if (b != 1) {
            paint2.setColor(oe7Var.e(0, wqbVar));
            paint.setColor(oe7Var.o(o) ? oe7Var.e(1, wqbVar) : oe7Var.e(0, wqbVar));
            this.f = oe7Var.o(o);
            this.g = false;
            return;
        }
        if (o && oe7Var.g() != oe7Var.f() && oe7Var.i() == oe7Var.f()) {
            paint2.setColor(oe7Var.e(1, wqbVar));
            paint.setColor(oe7Var.e(0, wqbVar));
        } else {
            paint2.setColor(oe7Var.e(0, wqbVar));
            paint.setColor(oe7Var.e(1, wqbVar));
        }
        this.c.setColor(oe7Var.e(2, wqbVar));
        this.f = oe7Var.h(o) != (o ? iArr2 : iArr)[0];
        int j = oe7Var.j(o);
        if (o) {
            iArr = iArr2;
        }
        this.g = j != iArr[0];
    }
}
