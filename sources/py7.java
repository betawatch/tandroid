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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class py7 extends View {
    public long H;
    public float I;
    public final int[] J;
    public final float K;
    public final oy7 a;
    public final RectF b;
    private final Path c;
    public final zxa d;
    public final un e;
    public final un f;
    public final wo h;
    public final Paint n;
    public final Paint r;
    public final Drawable s;
    public final gbb w;
    public int x;
    public boolean y;

    public py7(Context context, oy7 oy7Var, sm0 sm0Var) {
        super(context);
        this.b = new RectF();
        this.c = new Path();
        q33 q33Var = q33.h;
        this.e = new un(320L, this, q33Var);
        this.f = new un(320L, this, q33Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.J = new int[2];
        this.K = 1.0f;
        this.a = oy7Var;
        bai.a(this);
        this.s = context.getResources().getDrawable(R.drawable.star).mutate();
        gbb gbbVar = new gbb();
        this.w = gbbVar;
        gbbVar.a = sm0Var;
        gbbVar.a();
        wo woVar = new wo(false, true, true);
        this.h = woVar;
        woVar.u(-9866632);
        woVar.w(pm.M(9.0f));
        woVar.setCallback(this);
        woVar.x(pm.r1("fonts/num.otf"));
        woVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        jm2 jm2Var = new jm2(R.drawable.star, 0);
        jm2Var.L = 1.8f;
        jm2Var.M = 1.8f;
        setCount(0);
        this.d = new zxa(1, 50);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = pm.M(38.0f);
        float e = this.e.e(this.y);
        float e2 = this.f.e(this.x > 0);
        float width = (getWidth() - M) / 2.0f;
        float height = (getHeight() - M) / 2.0f;
        float width2 = (getWidth() + M) / 2.0f;
        float height2 = (getHeight() + M) / 2.0f;
        RectF rectF = this.b;
        rectF.set(width, height, width2, height2);
        int f = im2.f(e, -14670806, -548067);
        Paint paint = this.n;
        paint.setColor(f);
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int i3 = (int) rectF.right;
        int i4 = (int) rectF.bottom;
        gbb gbbVar = this.w;
        gbbVar.setBounds(i, i2, i3, i4);
        gbbVar.g.setColor(f);
        gbbVar.invalidateSelf();
        gbbVar.draw(canvas);
        int M2 = pm.M(20.0f);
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
        float V1 = pm.V1(5.0f, 15.0f, e);
        zxa zxaVar = this.d;
        zxaVar.h = V1;
        zxaVar.g(rectF);
        zxaVar.d();
        zxaVar.b(canvas, -1, pm.V1(0.5f, 1.0f, e));
        invalidate();
        canvas.restore();
        if (e2 > 0.0f) {
            float M3 = pm.M(12.0f);
            float M4 = pm.M(6.0f);
            wo woVar = this.h;
            float max = Math.max(M3, woVar.c() + M4);
            float i5 = woVar.i() * this.K * e2;
            canvas.save();
            RectF rectF2 = pm.P;
            rectF2.set(getWidth() - max, 0.0f, getWidth(), pm.M(13.0f));
            canvas.scale(i5, i5, rectF2.centerX(), rectF2.centerY());
            rectF2.inset(-pm.M(2.0f), -pm.M(2.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.r);
            rectF2.set(getWidth() - max, 0.0f, getWidth(), pm.M(13.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.translate(((max - woVar.c()) / 2.0f) + rectF2.left, pm.M(6.33f));
            woVar.u(im2.f(e, -9866632, -1));
            woVar.draw(canvas);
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
        wo woVar = this.h;
        if (i > 50000) {
            woVar.t(pm.p0(i, 0), true, true);
        } else {
            woVar.t(md6.E(i, ','), true, true);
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
