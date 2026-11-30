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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class fy7 extends View {
    public long E;
    public float F;
    public final int[] G;
    public final float H;
    public final ey7 a;
    public final RectF b;
    private final Path c;
    public final s3b d;
    public final mm e;
    public final mm f;
    public final hn h;
    public final Paint n;
    public final Paint r;
    public final Drawable s;
    public final qhb w;
    public int x;
    public boolean y;

    public fy7(Context context, ey7 ey7Var, cl0 cl0Var) {
        super(context);
        this.b = new RectF();
        this.c = new Path();
        v43 v43Var = v43.h;
        this.e = new mm(320L, this, v43Var);
        this.f = new mm(320L, this, v43Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.G = new int[2];
        this.H = 1.0f;
        this.a = ey7Var;
        c3f.a(this);
        this.s = context.getResources().getDrawable(R.drawable.star).mutate();
        qhb qhbVar = new qhb();
        this.w = qhbVar;
        qhbVar.a = cl0Var;
        qhbVar.a();
        hn hnVar = new hn(false, true, true);
        this.h = hnVar;
        hnVar.u(-9866632);
        hnVar.w(hl.M(9.0f));
        hnVar.setCallback(this);
        hnVar.x(hl.o1("fonts/num.otf"));
        hnVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        gn2 gn2Var = new gn2(R.drawable.star, 0);
        gn2Var.I = 1.8f;
        gn2Var.J = 1.8f;
        setCount(0);
        this.d = new s3b(1, 50);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = hl.M(38.0f);
        float d = this.e.d(this.y);
        float d2 = this.f.d(this.x > 0);
        float width = (getWidth() - M) / 2.0f;
        float height = (getHeight() - M) / 2.0f;
        float width2 = (getWidth() + M) / 2.0f;
        float height2 = (getHeight() + M) / 2.0f;
        RectF rectF = this.b;
        rectF.set(width, height, width2, height2);
        int f = fn2.f(d, -14670806, -548067);
        Paint paint = this.n;
        paint.setColor(f);
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int i3 = (int) rectF.right;
        int i4 = (int) rectF.bottom;
        qhb qhbVar = this.w;
        qhbVar.setBounds(i, i2, i3, i4);
        qhbVar.g.setColor(f);
        qhbVar.invalidateSelf();
        qhbVar.draw(canvas);
        int M2 = hl.M(20.0f);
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
        float S1 = hl.S1(5.0f, 15.0f, d);
        s3b s3bVar = this.d;
        s3bVar.h = S1;
        s3bVar.g(rectF);
        s3bVar.d();
        s3bVar.b(canvas, -1, hl.S1(0.5f, 1.0f, d));
        invalidate();
        canvas.restore();
        if (d2 > 0.0f) {
            float M3 = hl.M(12.0f);
            float M4 = hl.M(6.0f);
            hn hnVar = this.h;
            float max = Math.max(M3, hnVar.c() + M4);
            float i5 = hnVar.i() * this.H * d2;
            canvas.save();
            RectF rectF2 = hl.P;
            rectF2.set(getWidth() - max, 0.0f, getWidth(), hl.M(13.0f));
            canvas.scale(i5, i5, rectF2.centerX(), rectF2.centerY());
            rectF2.inset(-hl.M(2.0f), -hl.M(2.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.r);
            rectF2.set(getWidth() - max, 0.0f, getWidth(), hl.M(13.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.translate(((max - hnVar.c()) / 2.0f) + rectF2.left, hl.M(6.33f));
            hnVar.u(fn2.f(d, -9866632, -1));
            hnVar.draw(canvas);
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
        hn hnVar = this.h;
        if (i > 50000) {
            hnVar.t(hl.p0(i, 0), true, true);
        } else {
            hnVar.t(xd6.E(i, ','), true, true);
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
