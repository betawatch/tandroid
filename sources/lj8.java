// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lj8 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final v61 l;
    public boolean m;
    public final hn n;
    public int o;
    public final /* synthetic */ mj8 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public lj8(mj8 mj8Var) {
        this.r = mj8Var;
        this.l = new v61(mj8Var);
        this.n = new hn(mj8Var, 0L, 320L, i83.h);
    }

    public final void a(Canvas canvas) {
        mj8 mj8Var = this.r;
        Paint paint = mj8Var.b;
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
            RectF rectF2 = cm.P;
            float f = width / 2.0f;
            rectF2.set(rectF.centerX() - f, rectF.centerY() - f, rectF.centerX() + f, rectF.centerY() + f);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, cm.M(2.33f), cm.M(2.33f), this.c);
            canvas.restore();
        }
        float d = this.n.d(this.m);
        if (d > 0.0f) {
            paint.setStrokeWidth(cm.O(2.0f));
            paint.setColor(j6c.u0(j6c.X5, mj8Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (cm.U1(0.5f, -2.0f, d) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (mj8Var.e) {
                if (this.k == null) {
                    Drawable drawable = mj8Var.getContext().getResources().getDrawable(R.drawable.msg_mini_lock3);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) cyb.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) cyb.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) y40.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) y40.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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
                this.j.setStrokeWidth(cm.M(2.0f));
                this.i.rewind();
                float X1 = cm.X1(d, cm.M(5.0f), cm.M(4.0f));
                this.i.moveTo(rectF.centerX() - X1, rectF.centerY() - X1);
                this.i.lineTo(rectF.centerX() + X1, rectF.centerY() + X1);
                this.i.moveTo(rectF.centerX() + X1, rectF.centerY() - X1);
                this.i.lineTo(rectF.centerX() - X1, rectF.centerY() + X1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(uo7 uo7Var) {
        mj8 mj8Var = this.r;
        f6c f6cVar = mj8Var.a;
        if (uo7Var == null) {
            return;
        }
        int[] iArr = uo7Var.g;
        int[] iArr2 = uo7Var.h;
        boolean o = f6cVar == null ? j6c.I.o() : f6cVar.a();
        byte b = mj8Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        if (b != 1) {
            paint2.setColor(uo7Var.e(0, f6cVar));
            paint.setColor(uo7Var.o(o) ? uo7Var.e(1, f6cVar) : uo7Var.e(0, f6cVar));
            this.f = uo7Var.o(o);
            this.g = false;
            return;
        }
        if (o && uo7Var.g() != uo7Var.f() && uo7Var.i() == uo7Var.f()) {
            paint2.setColor(uo7Var.e(1, f6cVar));
            paint.setColor(uo7Var.e(0, f6cVar));
        } else {
            paint2.setColor(uo7Var.e(0, f6cVar));
            paint.setColor(uo7Var.e(1, f6cVar));
        }
        this.c.setColor(uo7Var.e(2, f6cVar));
        this.f = uo7Var.h(o) != (o ? iArr2 : iArr)[0];
        int j = uo7Var.j(o);
        if (o) {
            iArr = iArr2;
        }
        this.g = j != iArr[0];
    }
}
