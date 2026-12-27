// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class mr2 extends FrameLayout {
    public final ImageView a;
    public final hp b;
    public final Paint c;
    public final Paint d;
    public boolean e;
    public int f;
    public float h;
    public ValueAnimator n;

    public mr2(Context context, xn0 xn0Var) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.h = 1.0f;
        y4h.a(this);
        hp hpVar = new hp(false, true, true);
        this.b = hpVar;
        hpVar.u(-9866632);
        hpVar.w(an.M(9.0f));
        hpVar.setCallback(this);
        hpVar.x(an.r1("fonts/num.otf"));
        hpVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        FrameLayout frameLayout = new FrameLayout(context);
        nwb nwbVar = new nwb();
        nwbVar.a = xn0Var;
        nwbVar.a();
        nwbVar.g.setColor(-14670806);
        nwbVar.invalidateSelf();
        nwbVar.f = an.M(1.0f);
        frameLayout.setBackground(nwbVar);
        addView(frameLayout, hyg.e(40, 40, 17));
        ImageView l = jl4.l(context, R.drawable.menu_comments);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        l.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(l, hyg.e(20, 20, 17));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(R.drawable.menu_comments_arrow);
        imageView.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(imageView, hyg.e(20, 20, 17));
        imageView.setPivotX(an.M(10.27f));
        imageView.setPivotY(an.M(9.58f));
    }

    public final void a(boolean z, boolean z2) {
        if (z2 && this.e == z) {
            return;
        }
        this.e = z;
        ImageView imageView = this.a;
        if (z2) {
            g09.u(imageView.animate().rotation(z ? 0.0f : 180.0f), c93.h, 420L);
        } else {
            imageView.setRotation(z ? 0.0f : 180.0f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), q28.d4, 31);
        super.dispatchDraw(canvas);
        float f = this.h;
        hp hpVar = this.b;
        float i = hpVar.i() * f;
        float max = Math.max(an.M(12.0f), hpVar.c() + an.M(6.0f));
        canvas.save();
        RectF rectF = an.P;
        rectF.set(getWidth() - max, 0.0f, getWidth(), an.M(13.0f));
        canvas.scale(i, i, rectF.centerX(), rectF.centerY());
        rectF.inset(-an.M(2.0f), -an.M(2.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.d);
        rectF.set(getWidth() - max, 0.0f, getWidth(), an.M(13.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.c);
        canvas.translate(((max - hpVar.c()) / 2.0f) + rectF.left, an.M(7.0f));
        hpVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    public void setCount(int i) {
        this.b.t(i <= 0 ? "" : oo6.E(i, ','), true, true);
        if (this.f != i) {
            ValueAnimator valueAnimator = this.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.n = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.n = ofFloat;
            ofFloat.addUpdateListener(new uu1(this, (byte) 18));
            this.n.addListener(new pi2((Object) this, (byte) 5));
            w50.p(2.5f, this.n);
            this.n.setDuration(200L);
            this.n.start();
            this.f = i;
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }
}
