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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class fo2 extends FrameLayout {
    public final ImageView a;
    public final gn b;
    public final Paint c;
    public final Paint d;
    public boolean e;
    public int f;
    public float h;
    public ValueAnimator n;

    public fo2(Context context, nl0 nl0Var) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.h = 1.0f;
        g4f.a(this);
        gn gnVar = new gn(false, true, true);
        this.b = gnVar;
        gnVar.u(-9866632);
        gnVar.w(gl.M(9.0f));
        gnVar.setCallback(this);
        gnVar.x(gl.o1("fonts/num.otf"));
        gnVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        FrameLayout frameLayout = new FrameLayout(context);
        wib wibVar = new wib();
        wibVar.a = nl0Var;
        wibVar.a();
        wibVar.g.setColor(-14670806);
        wibVar.invalidateSelf();
        wibVar.f = gl.M(1.0f);
        frameLayout.setBackground(wibVar);
        addView(frameLayout, vxe.e(40, 40, 17));
        ImageView k = nf4.k(context, R.drawable.menu_comments);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        k.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(k, vxe.e(20, 20, 17));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(R.drawable.menu_comments_arrow);
        imageView.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(imageView, vxe.e(20, 20, 17));
        imageView.setPivotX(gl.M(10.27f));
        imageView.setPivotY(gl.M(9.58f));
    }

    public final void a(boolean z, boolean z2) {
        if (z2 && this.e == z) {
            return;
        }
        this.e = z;
        ImageView imageView = this.a;
        if (z2) {
            zo8.t(imageView.animate().rotation(z ? 0.0f : 180.0f), q53.h, 420L);
        } else {
            imageView.setRotation(z ? 0.0f : 180.0f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), or7.d4, 31);
        super.dispatchDraw(canvas);
        float f = this.h;
        gn gnVar = this.b;
        float i = gnVar.i() * f;
        float max = Math.max(gl.M(12.0f), gnVar.c() + gl.M(6.0f));
        canvas.save();
        RectF rectF = gl.P;
        rectF.set(getWidth() - max, 0.0f, getWidth(), gl.M(13.0f));
        canvas.scale(i, i, rectF.centerX(), rectF.centerY());
        rectF.inset(-gl.M(2.0f), -gl.M(2.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.d);
        rectF.set(getWidth() - max, 0.0f, getWidth(), gl.M(13.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.c);
        canvas.translate(((max - gnVar.c()) / 2.0f) + rectF.left, gl.M(7.0f));
        gnVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    public void setCount(int i) {
        this.b.t(i <= 0 ? "" : ue6.E(i, ','), true, true);
        if (this.f != i) {
            ValueAnimator valueAnimator = this.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.n = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.n = ofFloat;
            ofFloat.addUpdateListener(new ts1(this, (byte) 17));
            this.n.addListener(new rh2(this, (byte) 2));
            m00.o(2.5f, this.n);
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
