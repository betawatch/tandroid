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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class a08 extends View {
    public long E;
    public float F;
    public final int[] G;
    public final float H;
    public final zz7 a;
    public final RectF b;
    private final Path c;
    public final q5b d;
    public final tm e;
    public final tm f;
    public final tn h;
    public final Paint n;
    public final Paint r;
    public final Drawable s;
    public final pjb w;
    public int x;
    public boolean y;

    public a08(Context context, zz7 zz7Var, zl0 zl0Var) {
        super(context);
        this.b = new RectF();
        this.c = new Path();
        j63 j63Var = j63.h;
        this.e = new tm(320L, this, j63Var);
        this.f = new tm(320L, this, j63Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.G = new int[2];
        this.H = 1.0f;
        this.a = zz7Var;
        e5f.a(this);
        this.s = context.getResources().getDrawable(R.drawable.star).mutate();
        pjb pjbVar = new pjb();
        this.w = pjbVar;
        pjbVar.a = zl0Var;
        pjbVar.a();
        tn tnVar = new tn(false, true, true);
        this.h = tnVar;
        tnVar.u(-9866632);
        tnVar.w(ol.M(9.0f));
        tnVar.setCallback(this);
        tnVar.x(ol.o1("fonts/num.otf"));
        tnVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        mo2 mo2Var = new mo2(R.drawable.star, 0);
        mo2Var.I = 1.8f;
        mo2Var.J = 1.8f;
        setCount(0);
        this.d = new q5b(1, 50);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = ol.M(38.0f);
        float d = this.e.d(this.y);
        float d2 = this.f.d(this.x > 0);
        float width = (getWidth() - M) / 2.0f;
        float height = (getHeight() - M) / 2.0f;
        float width2 = (getWidth() + M) / 2.0f;
        float height2 = (getHeight() + M) / 2.0f;
        RectF rectF = this.b;
        rectF.set(width, height, width2, height2);
        int f = lo2.f(d, -14670806, -548067);
        Paint paint = this.n;
        paint.setColor(f);
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int i3 = (int) rectF.right;
        int i4 = (int) rectF.bottom;
        pjb pjbVar = this.w;
        pjbVar.setBounds(i, i2, i3, i4);
        pjbVar.g.setColor(f);
        pjbVar.invalidateSelf();
        pjbVar.draw(canvas);
        int M2 = ol.M(20.0f);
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
        float S1 = ol.S1(5.0f, 15.0f, d);
        q5b q5bVar = this.d;
        q5bVar.h = S1;
        q5bVar.g(rectF);
        q5bVar.d();
        q5bVar.b(canvas, -1, ol.S1(0.5f, 1.0f, d));
        invalidate();
        canvas.restore();
        if (d2 > 0.0f) {
            float M3 = ol.M(12.0f);
            float M4 = ol.M(6.0f);
            tn tnVar = this.h;
            float max = Math.max(M3, tnVar.c() + M4);
            float i5 = tnVar.i() * this.H * d2;
            canvas.save();
            RectF rectF2 = ol.P;
            rectF2.set(getWidth() - max, 0.0f, getWidth(), ol.M(13.0f));
            canvas.scale(i5, i5, rectF2.centerX(), rectF2.centerY());
            rectF2.inset(-ol.M(2.0f), -ol.M(2.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.r);
            rectF2.set(getWidth() - max, 0.0f, getWidth(), ol.M(13.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.translate(((max - tnVar.c()) / 2.0f) + rectF2.left, ol.M(6.33f));
            tnVar.u(lo2.f(d, -9866632, -1));
            tnVar.draw(canvas);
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
        tn tnVar = this.h;
        if (i > 50000) {
            tnVar.t(ol.p0(i, 0), true, true);
        } else {
            tnVar.t(pf6.E(i, ','), true, true);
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
