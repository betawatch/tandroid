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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class kz7 extends View {
    public long E;
    public float F;
    public final int[] G;
    public final float H;
    public final jz7 a;
    public final RectF b;
    private final Path c;
    public final x4b d;
    public final lm e;
    public final lm f;
    public final gn h;
    public final Paint n;
    public final Paint r;
    public final Drawable s;
    public final wib w;
    public int x;
    public boolean y;

    public kz7(Context context, jz7 jz7Var, nl0 nl0Var) {
        super(context);
        this.b = new RectF();
        this.c = new Path();
        q53 q53Var = q53.h;
        this.e = new lm(320L, this, q53Var);
        this.f = new lm(320L, this, q53Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.G = new int[2];
        this.H = 1.0f;
        this.a = jz7Var;
        g4f.a(this);
        this.s = context.getResources().getDrawable(R.drawable.star).mutate();
        wib wibVar = new wib();
        this.w = wibVar;
        wibVar.a = nl0Var;
        wibVar.a();
        gn gnVar = new gn(false, true, true);
        this.h = gnVar;
        gnVar.u(-9866632);
        gnVar.w(gl.M(9.0f));
        gnVar.setCallback(this);
        gnVar.x(gl.o1("fonts/num.otf"));
        gnVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        zn2 zn2Var = new zn2(R.drawable.star, 0);
        zn2Var.I = 1.8f;
        zn2Var.J = 1.8f;
        setCount(0);
        this.d = new x4b(1, 50);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = gl.M(38.0f);
        float d = this.e.d(this.y);
        float d2 = this.f.d(this.x > 0);
        float width = (getWidth() - M) / 2.0f;
        float height = (getHeight() - M) / 2.0f;
        float width2 = (getWidth() + M) / 2.0f;
        float height2 = (getHeight() + M) / 2.0f;
        RectF rectF = this.b;
        rectF.set(width, height, width2, height2);
        int f = yn2.f(d, -14670806, -548067);
        Paint paint = this.n;
        paint.setColor(f);
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int i3 = (int) rectF.right;
        int i4 = (int) rectF.bottom;
        wib wibVar = this.w;
        wibVar.setBounds(i, i2, i3, i4);
        wibVar.g.setColor(f);
        wibVar.invalidateSelf();
        wibVar.draw(canvas);
        int M2 = gl.M(20.0f);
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
        float S1 = gl.S1(5.0f, 15.0f, d);
        x4b x4bVar = this.d;
        x4bVar.h = S1;
        x4bVar.g(rectF);
        x4bVar.d();
        x4bVar.b(canvas, -1, gl.S1(0.5f, 1.0f, d));
        invalidate();
        canvas.restore();
        if (d2 > 0.0f) {
            float M3 = gl.M(12.0f);
            float M4 = gl.M(6.0f);
            gn gnVar = this.h;
            float max = Math.max(M3, gnVar.c() + M4);
            float i5 = gnVar.i() * this.H * d2;
            canvas.save();
            RectF rectF2 = gl.P;
            rectF2.set(getWidth() - max, 0.0f, getWidth(), gl.M(13.0f));
            canvas.scale(i5, i5, rectF2.centerX(), rectF2.centerY());
            rectF2.inset(-gl.M(2.0f), -gl.M(2.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.r);
            rectF2.set(getWidth() - max, 0.0f, getWidth(), gl.M(13.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.translate(((max - gnVar.c()) / 2.0f) + rectF2.left, gl.M(6.33f));
            gnVar.u(yn2.f(d, -9866632, -1));
            gnVar.draw(canvas);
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
        gn gnVar = this.h;
        if (i > 50000) {
            gnVar.t(gl.p0(i, 0), true, true);
        } else {
            gnVar.t(ue6.E(i, ','), true, true);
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
