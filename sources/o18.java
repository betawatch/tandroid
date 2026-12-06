// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class o18 extends View {
    public long E;
    public float F;
    public final int[] G;
    public final float H;
    public final n18 a;
    public final RectF b;
    private final Path c;
    public final n7b d;
    public final zm e;
    public final zm f;
    public final zn h;
    public final Paint n;
    public final Paint r;
    public final Drawable s;
    public final klb w;
    public int x;
    public boolean y;

    public o18(Context context, n18 n18Var, em0 em0Var) {
        super(context);
        this.b = new RectF();
        this.c = new Path();
        n63 n63Var = n63.h;
        this.e = new zm(320L, this, n63Var);
        this.f = new zm(320L, this, n63Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.G = new int[2];
        this.H = 1.0f;
        this.a = n18Var;
        b7f.a(this);
        this.s = context.getResources().getDrawable(R.drawable.star).mutate();
        klb klbVar = new klb();
        this.w = klbVar;
        klbVar.a = em0Var;
        klbVar.a();
        zn znVar = new zn(false, true, true);
        this.h = znVar;
        znVar.u(-9866632);
        znVar.w(ul.M(9.0f));
        znVar.setCallback(this);
        znVar.x(ul.p1("fonts/num.otf"));
        znVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        ro2 ro2Var = new ro2(R.drawable.star, 0);
        ro2Var.I = 1.8f;
        ro2Var.J = 1.8f;
        setCount(0);
        this.d = new n7b(1, 50);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = ul.M(38.0f);
        float d = this.e.d(this.y);
        float d2 = this.f.d(this.x > 0);
        float width = (getWidth() - M) / 2.0f;
        float height = (getHeight() - M) / 2.0f;
        float width2 = (getWidth() + M) / 2.0f;
        float height2 = (getHeight() + M) / 2.0f;
        RectF rectF = this.b;
        rectF.set(width, height, width2, height2);
        int f = qo2.f(d, -14670806, -548067);
        Paint paint = this.n;
        paint.setColor(f);
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int i3 = (int) rectF.right;
        int i4 = (int) rectF.bottom;
        klb klbVar = this.w;
        klbVar.setBounds(i, i2, i3, i4);
        klbVar.g.setColor(f);
        klbVar.invalidateSelf();
        klbVar.draw(canvas);
        int M2 = ul.M(20.0f);
        int width3 = (getWidth() - M2) / 2;
        int height3 = (getHeight() - M2) / 2;
        int width4 = (getWidth() + M2) / 2;
        int height4 = (getHeight() + M2) / 2;
        Drawable drawable = this.s;
        drawable.setBounds(width3, height3, width4, height4);
        drawable.draw(canvas);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.c);
        float T1 = ul.T1(5.0f, 15.0f, d);
        n7b n7bVar = this.d;
        n7bVar.h = T1;
        n7bVar.g(rectF);
        n7bVar.d();
        n7bVar.b(canvas, -1, ul.T1(0.5f, 1.0f, d));
        invalidate();
        canvas.restore();
        if (d2 > 0.0f) {
            float M3 = ul.M(12.0f);
            float M4 = ul.M(6.0f);
            zn znVar = this.h;
            float max = Math.max(M3, znVar.c() + M4);
            float i5 = znVar.i() * this.H * d2;
            canvas.save();
            RectF rectF2 = ul.P;
            rectF2.set(getWidth() - max, 0.0f, getWidth(), ul.M(13.0f));
            canvas.scale(i5, i5, rectF2.centerX(), rectF2.centerY());
            rectF2.inset(-ul.M(2.0f), -ul.M(2.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.r);
            rectF2.set(getWidth() - max, 0.0f, getWidth(), ul.M(13.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.translate(((max - znVar.c()) / 2.0f) + rectF2.left, ul.M(6.33f));
            znVar.u(qo2.f(d, -9866632, -1));
            znVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.c(this);
    }

    public void setCount(int i) {
        this.x = i;
        zn znVar = this.h;
        if (i > 50000) {
            znVar.t(ul.p0(i, 0), true, true);
        } else {
            znVar.t(fg6.E(i, ','), true, true);
        }
        invalidate();
        requestLayout();
    }

    public void setFilled(boolean z) {
        if (this.y == z) {
            return;
        }
        this.y = z;
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.h == drawable || super.verifyDrawable(drawable);
    }
}
