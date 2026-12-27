// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class seb extends View implements hrd {
    public final xg0 a;
    public final qeb b;
    public final go c;
    public boolean d;
    public reb e;
    public boolean f;
    public boolean h;

    public seb(Context context) {
        super(context);
        qeb qebVar = new qeb();
        qebVar.c = -16777216;
        qebVar.d = -1;
        this.b = qebVar;
        go goVar = new go(new peb(this, (byte) 0), 380L, d93.h);
        this.c = goVar;
        xg0 xg0Var = new xg0(context);
        this.a = xg0Var;
        xg0Var.setCallback(this);
        this.d = false;
        goVar.f(false, 0.0f);
        a();
    }

    public final void a() {
        boolean z = this.h && this.f;
        this.d = z;
        this.c.e(z);
        setEnabled(this.d);
        setClickable(this.d);
        invalidate();
    }

    public float getVisibilityFactor() {
        return this.c.c;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.getClass();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.getClass();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float e = this.c.e(this.d);
        int E = g19.E(24.0f, getMeasuredWidth(), 2);
        int measuredHeight = (getMeasuredHeight() - an.M(24.0f)) / 2;
        canvas.save();
        canvas.translate(E, measuredHeight);
        canvas.scale(e, e, 0.0f, an.M(12.0f));
        int M = an.M(24.0f);
        int M2 = an.M(24.0f);
        xg0 xg0Var = this.a;
        xg0Var.setBounds(0, 0, M, M2);
        qeb qebVar = this.b;
        int i = qebVar.c;
        if (xg0Var.f != i) {
            xg0Var.f = i;
            if (xg0Var.c != null) {
                xg0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                xg0Var.invalidateSelf();
            }
        }
        int i2 = qebVar.d;
        if (xg0Var.e != i2) {
            xg0Var.e = i2;
            Drawable drawable = xg0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                xg0Var.invalidateSelf();
            }
        }
        int i3 = qebVar.c | (-16777216);
        if (xg0Var.h != i3) {
            xg0Var.h = i3;
            xg0Var.b.v(i3, false);
            xg0Var.invalidateSelf();
        }
        xg0Var.draw(canvas);
        canvas.restore();
    }

    public void set(TL_stars.Tl_starsRating tl_starsRating) {
        int b;
        this.f = tl_starsRating != null;
        a();
        if (tl_starsRating == null) {
            return;
        }
        int i = tl_starsRating.level;
        xg0 xg0Var = this.a;
        if (xg0Var.r != i || xg0Var.c == null || xg0Var.d == null) {
            xg0Var.b.t(i >= 0 ? Integer.toString(i) : "!", true, true);
            xg0Var.r = i;
            if (i < 0) {
                b = 18;
            } else {
                b = x0h.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
            }
            Context context = xg0Var.a;
            if (xg0Var.n != b || xg0Var.c == null || xg0Var.d == null) {
                int i2 = b << 1;
                Drawable mutate = context.getResources().getDrawable(xg0.s[i2]).mutate();
                xg0Var.c = mutate;
                int i3 = xg0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i3, mode);
                Drawable mutate2 = context.getResources().getDrawable(xg0.s[i2 + 1]).mutate();
                xg0Var.d = mutate2;
                mutate2.setColorFilter(xg0Var.f, mode);
                xg0Var.n = b;
                Drawable drawable = xg0Var.c;
                if (drawable != null) {
                    drawable.setBounds(xg0Var.getBounds());
                }
                Drawable drawable2 = xg0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(xg0Var.getBounds());
                }
            }
            xg0Var.invalidateSelf();
        }
        setContentDescription(qo6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(reb rebVar) {
        this.e = rebVar;
    }

    public void setParentExpanded(float f) {
        qeb qebVar = this.b;
        qebVar.e = f;
        qebVar.a(qebVar.a);
        invalidate();
    }

    public void setResourcesProvider(krd krdVar) {
        this.b.b = krdVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override // hrd
    public final void updateColors() {
        try {
            qeb qebVar = this.b;
            qebVar.a(qebVar.a);
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
