// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class je8 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final b61 l;
    public boolean m;
    public final gn n;
    public int o;
    public final /* synthetic */ ke8 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public je8(ke8 ke8Var) {
        this.r = ke8Var;
        this.l = new b61(ke8Var);
        this.n = new gn(ke8Var, 0L, 320L, a73.h);
    }

    public final void a(Canvas canvas) {
        ke8 ke8Var = this.r;
        Paint paint = ke8Var.b;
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
            RectF rectF2 = bm.P;
            float f = width / 2.0f;
            rectF2.set(rectF.centerX() - f, rectF.centerY() - f, rectF.centerX() + f, rectF.centerY() + f);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, bm.M(2.33f), bm.M(2.33f), this.c);
            canvas.restore();
        }
        float e = this.n.e(this.m);
        if (e > 0.0f) {
            paint.setStrokeWidth(bm.O(2.0f));
            paint.setColor(p0c.u0(p0c.X5, ke8Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (bm.V1(0.5f, -2.0f, e) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (ke8Var.e) {
                if (this.k == null) {
                    Drawable drawable = ke8Var.getContext().getResources().getDrawable(R.drawable.msg_mini_lock3);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) nu9.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) nu9.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) o40.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) o40.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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
                this.j.setStrokeWidth(bm.M(2.0f));
                this.i.rewind();
                float Y1 = bm.Y1(e, bm.M(5.0f), bm.M(4.0f));
                this.i.moveTo(rectF.centerX() - Y1, rectF.centerY() - Y1);
                this.i.lineTo(rectF.centerX() + Y1, rectF.centerY() + Y1);
                this.i.moveTo(rectF.centerX() + Y1, rectF.centerY() - Y1);
                this.i.lineTo(rectF.centerX() - Y1, rectF.centerY() + Y1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(fk7 fk7Var) {
        ke8 ke8Var = this.r;
        k0c k0cVar = ke8Var.a;
        if (fk7Var == null) {
            return;
        }
        int[] iArr = fk7Var.g;
        int[] iArr2 = fk7Var.h;
        boolean o = k0cVar == null ? p0c.I.o() : k0cVar.a();
        byte b = ke8Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        if (b != 1) {
            paint2.setColor(fk7Var.e(0, k0cVar));
            paint.setColor(fk7Var.o(o) ? fk7Var.e(1, k0cVar) : fk7Var.e(0, k0cVar));
            this.f = fk7Var.o(o);
            this.g = false;
            return;
        }
        if (o && fk7Var.g() != fk7Var.f() && fk7Var.i() == fk7Var.f()) {
            paint2.setColor(fk7Var.e(1, k0cVar));
            paint.setColor(fk7Var.e(0, k0cVar));
        } else {
            paint2.setColor(fk7Var.e(0, k0cVar));
            paint.setColor(fk7Var.e(1, k0cVar));
        }
        this.c.setColor(fk7Var.e(2, k0cVar));
        this.f = fk7Var.h(o) != (o ? iArr2 : iArr)[0];
        int j = fk7Var.j(o);
        if (o) {
            iArr = iArr2;
        }
        this.g = j != iArr[0];
    }
}
