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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ea8 extends View {
    public long H;
    public float I;
    public final int[] J;
    public final float K;
    public final da8 a;
    public final RectF b;
    private final Path c;
    public final qhb d;
    public final hn e;
    public final hn f;
    public final jo h;
    public final Paint n;
    public final Paint r;
    public final Drawable s;
    public final rvb w;
    public int x;
    public boolean y;

    public ea8(Context context, da8 da8Var, an0 an0Var) {
        super(context);
        this.b = new RectF();
        this.c = new Path();
        i83 i83Var = i83.h;
        this.e = new hn(320L, this, i83Var);
        this.f = new hn(320L, this, i83Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.J = new int[2];
        this.K = 1.0f;
        this.a = da8Var;
        nkf.a(this);
        this.s = context.getResources().getDrawable(R.drawable.star).mutate();
        rvb rvbVar = new rvb();
        this.w = rvbVar;
        rvbVar.a = an0Var;
        rvbVar.a();
        jo joVar = new jo(false, true, true);
        this.h = joVar;
        joVar.u(-9866632);
        joVar.w(cm.M(9.0f));
        joVar.setCallback(this);
        joVar.x(cm.q1("fonts/num.otf"));
        joVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        mq2 mq2Var = new mq2(R.drawable.star, 0);
        mq2Var.L = 1.8f;
        mq2Var.M = 1.8f;
        setCount(0);
        this.d = new qhb(1, 50);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = cm.M(38.0f);
        float d = this.e.d(this.y);
        float d2 = this.f.d(this.x > 0);
        float width = (getWidth() - M) / 2.0f;
        float height = (getHeight() - M) / 2.0f;
        float width2 = (getWidth() + M) / 2.0f;
        float height2 = (getHeight() + M) / 2.0f;
        RectF rectF = this.b;
        rectF.set(width, height, width2, height2);
        int f = lq2.f(d, -14670806, -548067);
        Paint paint = this.n;
        paint.setColor(f);
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int i3 = (int) rectF.right;
        int i4 = (int) rectF.bottom;
        rvb rvbVar = this.w;
        rvbVar.setBounds(i, i2, i3, i4);
        rvbVar.g.setColor(f);
        rvbVar.invalidateSelf();
        rvbVar.draw(canvas);
        int M2 = cm.M(20.0f);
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
        float U1 = cm.U1(5.0f, 15.0f, d);
        qhb qhbVar = this.d;
        qhbVar.h = U1;
        qhbVar.g(rectF);
        qhbVar.d();
        qhbVar.b(canvas, -1, cm.U1(0.5f, 1.0f, d));
        invalidate();
        canvas.restore();
        if (d2 > 0.0f) {
            float M3 = cm.M(12.0f);
            float M4 = cm.M(6.0f);
            jo joVar = this.h;
            float max = Math.max(M3, joVar.c() + M4);
            float i5 = joVar.i() * this.K * d2;
            canvas.save();
            RectF rectF2 = cm.P;
            rectF2.set(getWidth() - max, 0.0f, getWidth(), cm.M(13.0f));
            canvas.scale(i5, i5, rectF2.centerX(), rectF2.centerY());
            rectF2.inset(-cm.M(2.0f), -cm.M(2.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.r);
            rectF2.set(getWidth() - max, 0.0f, getWidth(), cm.M(13.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.translate(((max - joVar.c()) / 2.0f) + rectF2.left, cm.M(6.33f));
            joVar.u(lq2.f(d, -9866632, -1));
            joVar.draw(canvas);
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
        jo joVar = this.h;
        if (i > 50000) {
            joVar.t(cm.p0(i, 0), true, true);
        } else {
            joVar.t(on6.E(i, ','), true, true);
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
