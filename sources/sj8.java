// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sj8 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final o71 l;
    public boolean m;
    public final go n;
    public int o;
    public final /* synthetic */ tj8 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public sj8(tj8 tj8Var) {
        this.r = tj8Var;
        this.l = new o71(tj8Var);
        this.n = new go(tj8Var, 0L, 320L, c93.h);
    }

    public final void a(Canvas canvas) {
        tj8 tj8Var = this.r;
        Paint paint = tj8Var.b;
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
            RectF rectF2 = an.P;
            float f = width / 2.0f;
            rectF2.set(rectF.centerX() - f, rectF.centerY() - f, rectF.centerX() + f, rectF.centerY() + f);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, an.M(2.33f), an.M(2.33f), this.c);
            canvas.restore();
        }
        float e = this.n.e(this.m);
        if (e > 0.0f) {
            paint.setStrokeWidth(an.O(2.0f));
            paint.setColor(fqd.u0(fqd.X5, tj8Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (an.V1(0.5f, -2.0f, e) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (tj8Var.e) {
                if (this.k == null) {
                    Drawable drawable = tj8Var.getContext().getResources().getDrawable(R.drawable.msg_mini_lock3);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) uwb.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) uwb.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) w50.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) w50.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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
                this.j.setStrokeWidth(an.M(2.0f));
                this.i.rewind();
                float Y1 = an.Y1(e, an.M(5.0f), an.M(4.0f));
                this.i.moveTo(rectF.centerX() - Y1, rectF.centerY() - Y1);
                this.i.lineTo(rectF.centerX() + Y1, rectF.centerY() + Y1);
                this.i.moveTo(rectF.centerX() + Y1, rectF.centerY() - Y1);
                this.i.lineTo(rectF.centerX() - Y1, rectF.centerY() + Y1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(mp7 mp7Var) {
        tj8 tj8Var = this.r;
        bqd bqdVar = tj8Var.a;
        if (mp7Var == null) {
            return;
        }
        int[] iArr = mp7Var.g;
        int[] iArr2 = mp7Var.h;
        boolean o = bqdVar == null ? fqd.I.o() : bqdVar.a();
        byte b = tj8Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        if (b != 1) {
            paint2.setColor(mp7Var.e(0, bqdVar));
            paint.setColor(mp7Var.o(o) ? mp7Var.e(1, bqdVar) : mp7Var.e(0, bqdVar));
            this.f = mp7Var.o(o);
            this.g = false;
            return;
        }
        if (o && mp7Var.g() != mp7Var.f() && mp7Var.i() == mp7Var.f()) {
            paint2.setColor(mp7Var.e(1, bqdVar));
            paint.setColor(mp7Var.e(0, bqdVar));
        } else {
            paint2.setColor(mp7Var.e(0, bqdVar));
            paint.setColor(mp7Var.e(1, bqdVar));
        }
        this.c.setColor(mp7Var.e(2, bqdVar));
        this.f = mp7Var.h(o) != (o ? iArr2 : iArr)[0];
        int j = mp7Var.j(o);
        if (o) {
            iArr = iArr2;
        }
        this.g = j != iArr[0];
    }
}
