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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class cp2 extends FrameLayout {
    public final ImageView a;
    public final ho b;
    public final Paint c;
    public final Paint d;
    public boolean e;
    public int f;
    public float h;
    public ValueAnimator n;

    public cp2(Context context, jm0 jm0Var) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.h = 1.0f;
        w7f.a(this);
        ho hoVar = new ho(false, true, true);
        this.b = hoVar;
        hoVar.u(-9866632);
        hoVar.w(bm.M(9.0f));
        hoVar.setCallback(this);
        hoVar.x(bm.q1("fonts/num.otf"));
        hoVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        FrameLayout frameLayout = new FrameLayout(context);
        gmb gmbVar = new gmb();
        gmbVar.a = jm0Var;
        gmbVar.a();
        gmbVar.g.setColor(-14670806);
        gmbVar.invalidateSelf();
        gmbVar.f = bm.M(1.0f);
        frameLayout.setBackground(gmbVar);
        addView(frameLayout, k1f.e(40, 40, 17));
        ImageView k = bh4.k(context, R.drawable.menu_comments);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        k.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(k, k1f.e(20, 20, 17));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(R.drawable.menu_comments_arrow);
        imageView.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(imageView, k1f.e(20, 20, 17));
        imageView.setPivotX(bm.M(10.27f));
        imageView.setPivotY(bm.M(9.58f));
    }

    public final void a(boolean z, boolean z2) {
        if (z2 && this.e == z) {
            return;
        }
        this.e = z;
        ImageView imageView = this.a;
        if (z2) {
            js8.t(imageView.animate().rotation(z ? 0.0f : 180.0f), t63.h, 420L);
        } else {
            imageView.setRotation(z ? 0.0f : 180.0f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), dv7.d4, 31);
        super.dispatchDraw(canvas);
        float f = this.h;
        ho hoVar = this.b;
        float i = hoVar.i() * f;
        float max = Math.max(bm.M(12.0f), hoVar.c() + bm.M(6.0f));
        canvas.save();
        RectF rectF = bm.P;
        rectF.set(getWidth() - max, 0.0f, getWidth(), bm.M(13.0f));
        canvas.scale(i, i, rectF.centerX(), rectF.centerY());
        rectF.inset(-bm.M(2.0f), -bm.M(2.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.d);
        rectF.set(getWidth() - max, 0.0f, getWidth(), bm.M(13.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.c);
        canvas.translate(((max - hoVar.c()) / 2.0f) + rectF.left, bm.M(7.0f));
        hoVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    public void setCount(int i) {
        this.b.t(i <= 0 ? "" : kh6.E(i, ','), true, true);
        if (this.f != i) {
            ValueAnimator valueAnimator = this.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.n = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.n = ofFloat;
            ofFloat.addUpdateListener(new eq1(this, (byte) 18));
            this.n.addListener(new ni2(this, (byte) 2));
            k10.o(2.5f, this.n);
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
