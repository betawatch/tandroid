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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class u28 extends View {
    public long E;
    public float F;
    public final int[] G;
    public final float H;
    public final t28 a;
    public final RectF b;
    private final Path c;
    public final j8b d;
    public final gn e;
    public final gn f;
    public final ho h;
    public final Paint n;
    public final Paint r;
    public final Drawable s;
    public final gmb w;
    public int x;
    public boolean y;

    public u28(Context context, t28 t28Var, jm0 jm0Var) {
        super(context);
        this.b = new RectF();
        this.c = new Path();
        t63 t63Var = t63.h;
        this.e = new gn(320L, this, t63Var);
        this.f = new gn(320L, this, t63Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.G = new int[2];
        this.H = 1.0f;
        this.a = t28Var;
        w7f.a(this);
        this.s = context.getResources().getDrawable(R.drawable.star).mutate();
        gmb gmbVar = new gmb();
        this.w = gmbVar;
        gmbVar.a = jm0Var;
        gmbVar.a();
        ho hoVar = new ho(false, true, true);
        this.h = hoVar;
        hoVar.u(-9866632);
        hoVar.w(bm.M(9.0f));
        hoVar.setCallback(this);
        hoVar.x(bm.q1("fonts/num.otf"));
        hoVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        wo2 wo2Var = new wo2(R.drawable.star, 0);
        wo2Var.I = 1.8f;
        wo2Var.J = 1.8f;
        setCount(0);
        this.d = new j8b(1, 50);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = bm.M(38.0f);
        float d = this.e.d(this.y);
        float d2 = this.f.d(this.x > 0);
        float width = (getWidth() - M) / 2.0f;
        float height = (getHeight() - M) / 2.0f;
        float width2 = (getWidth() + M) / 2.0f;
        float height2 = (getHeight() + M) / 2.0f;
        RectF rectF = this.b;
        rectF.set(width, height, width2, height2);
        int f = vo2.f(d, -14670806, -548067);
        Paint paint = this.n;
        paint.setColor(f);
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int i3 = (int) rectF.right;
        int i4 = (int) rectF.bottom;
        gmb gmbVar = this.w;
        gmbVar.setBounds(i, i2, i3, i4);
        gmbVar.g.setColor(f);
        gmbVar.invalidateSelf();
        gmbVar.draw(canvas);
        int M2 = bm.M(20.0f);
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
        float U1 = bm.U1(5.0f, 15.0f, d);
        j8b j8bVar = this.d;
        j8bVar.h = U1;
        j8bVar.g(rectF);
        j8bVar.d();
        j8bVar.b(canvas, -1, bm.U1(0.5f, 1.0f, d));
        invalidate();
        canvas.restore();
        if (d2 > 0.0f) {
            float M3 = bm.M(12.0f);
            float M4 = bm.M(6.0f);
            ho hoVar = this.h;
            float max = Math.max(M3, hoVar.c() + M4);
            float i5 = hoVar.i() * this.H * d2;
            canvas.save();
            RectF rectF2 = bm.P;
            rectF2.set(getWidth() - max, 0.0f, getWidth(), bm.M(13.0f));
            canvas.scale(i5, i5, rectF2.centerX(), rectF2.centerY());
            rectF2.inset(-bm.M(2.0f), -bm.M(2.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.r);
            rectF2.set(getWidth() - max, 0.0f, getWidth(), bm.M(13.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.translate(((max - hoVar.c()) / 2.0f) + rectF2.left, bm.M(6.33f));
            hoVar.u(vo2.f(d, -9866632, -1));
            hoVar.draw(canvas);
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
        ho hoVar = this.h;
        if (i > 50000) {
            hoVar.t(bm.p0(i, 0), true, true);
        } else {
            hoVar.t(kh6.E(i, ','), true, true);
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
