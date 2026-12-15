// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tc8 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final e61 l;
    public boolean m;
    public final gn n;
    public int o;
    public final /* synthetic */ uc8 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public tc8(uc8 uc8Var) {
        this.r = uc8Var;
        this.l = new e61(uc8Var);
        this.n = new gn(uc8Var, 0L, 320L, f73.h);
    }

    public final void a(Canvas canvas) {
        uc8 uc8Var = this.r;
        Paint paint = uc8Var.b;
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
        float d = this.n.d(this.m);
        if (d > 0.0f) {
            paint.setStrokeWidth(bm.O(2.0f));
            paint.setColor(eyb.u0(eyb.X5, uc8Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (bm.U1(0.5f, -2.0f, d) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (uc8Var.e) {
                if (this.k == null) {
                    Drawable drawable = uc8Var.getContext().getResources().getDrawable(R.drawable.msg_mini_lock3);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) qs9.w(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) qs9.w(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) o40.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) o40.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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
                float X1 = bm.X1(d, bm.M(5.0f), bm.M(4.0f));
                this.i.moveTo(rectF.centerX() - X1, rectF.centerY() - X1);
                this.i.lineTo(rectF.centerX() + X1, rectF.centerY() + X1);
                this.i.moveTo(rectF.centerX() + X1, rectF.centerY() - X1);
                this.i.lineTo(rectF.centerX() - X1, rectF.centerY() + X1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(bj7 bj7Var) {
        uc8 uc8Var = this.r;
        ayb aybVar = uc8Var.a;
        if (bj7Var == null) {
            return;
        }
        int[] iArr = bj7Var.g;
        int[] iArr2 = bj7Var.h;
        boolean o = aybVar == null ? eyb.I.o() : aybVar.a();
        byte b = uc8Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        if (b != 1) {
            paint2.setColor(bj7Var.e(0, aybVar));
            paint.setColor(bj7Var.o(o) ? bj7Var.e(1, aybVar) : bj7Var.e(0, aybVar));
            this.f = bj7Var.o(o);
            this.g = false;
            return;
        }
        if (o && bj7Var.g() != bj7Var.f() && bj7Var.i() == bj7Var.f()) {
            paint2.setColor(bj7Var.e(1, aybVar));
            paint.setColor(bj7Var.e(0, aybVar));
        } else {
            paint2.setColor(bj7Var.e(0, aybVar));
            paint.setColor(bj7Var.e(1, aybVar));
        }
        this.c.setColor(bj7Var.e(2, aybVar));
        this.f = bj7Var.h(o) != (o ? iArr2 : iArr)[0];
        int j = bj7Var.j(o);
        if (o) {
            iArr = iArr2;
        }
        this.g = j != iArr[0];
    }
}
