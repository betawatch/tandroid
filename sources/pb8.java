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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class pb8 extends View {
    public long H;
    public float I;
    public final int[] J;
    public final float K;
    public final ob8 a;
    public final RectF b;
    private final Path c;
    public final hjb d;
    public final go e;
    public final go f;
    public final hp h;
    public final Paint n;
    public final Paint r;
    public final Drawable s;
    public final lxb w;
    public int x;
    public boolean y;

    public pb8(Context context, ob8 ob8Var, xn0 xn0Var) {
        super(context);
        this.b = new RectF();
        this.c = new Path();
        d93 d93Var = d93.h;
        this.e = new go(320L, this, d93Var);
        this.f = new go(320L, this, d93Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.J = new int[2];
        this.K = 1.0f;
        this.a = ob8Var;
        m6h.a(this);
        this.s = context.getResources().getDrawable(R.drawable.star).mutate();
        lxb lxbVar = new lxb();
        this.w = lxbVar;
        lxbVar.a = xn0Var;
        lxbVar.a();
        hp hpVar = new hp(false, true, true);
        this.h = hpVar;
        hpVar.u(-9866632);
        hpVar.w(an.M(9.0f));
        hpVar.setCallback(this);
        hpVar.x(an.r1("fonts/num.otf"));
        hpVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        hr2 hr2Var = new hr2(R.drawable.star, 0);
        hr2Var.L = 1.8f;
        hr2Var.M = 1.8f;
        setCount(0);
        this.d = new hjb(1, 50);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = an.M(38.0f);
        float e = this.e.e(this.y);
        float e2 = this.f.e(this.x > 0);
        float width = (getWidth() - M) / 2.0f;
        float height = (getHeight() - M) / 2.0f;
        float width2 = (getWidth() + M) / 2.0f;
        float height2 = (getHeight() + M) / 2.0f;
        RectF rectF = this.b;
        rectF.set(width, height, width2, height2);
        int f = gr2.f(e, -14670806, -548067);
        Paint paint = this.n;
        paint.setColor(f);
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int i3 = (int) rectF.right;
        int i4 = (int) rectF.bottom;
        lxb lxbVar = this.w;
        lxbVar.setBounds(i, i2, i3, i4);
        lxbVar.g.setColor(f);
        lxbVar.invalidateSelf();
        lxbVar.draw(canvas);
        int M2 = an.M(20.0f);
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
        float V1 = an.V1(5.0f, 15.0f, e);
        hjb hjbVar = this.d;
        hjbVar.h = V1;
        hjbVar.g(rectF);
        hjbVar.d();
        hjbVar.b(canvas, -1, an.V1(0.5f, 1.0f, e));
        invalidate();
        canvas.restore();
        if (e2 > 0.0f) {
            float M3 = an.M(12.0f);
            float M4 = an.M(6.0f);
            hp hpVar = this.h;
            float max = Math.max(M3, hpVar.c() + M4);
            float i5 = hpVar.i() * this.K * e2;
            canvas.save();
            RectF rectF2 = an.P;
            rectF2.set(getWidth() - max, 0.0f, getWidth(), an.M(13.0f));
            canvas.scale(i5, i5, rectF2.centerX(), rectF2.centerY());
            rectF2.inset(-an.M(2.0f), -an.M(2.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.r);
            rectF2.set(getWidth() - max, 0.0f, getWidth(), an.M(13.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.translate(((max - hpVar.c()) / 2.0f) + rectF2.left, an.M(6.33f));
            hpVar.u(gr2.f(e, -9866632, -1));
            hpVar.draw(canvas);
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
        hp hpVar = this.h;
        if (i > 50000) {
            hpVar.t(an.p0(i, 0), true, true);
        } else {
            hpVar.t(qo6.E(i, ','), true, true);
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
