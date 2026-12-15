// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class f5b extends View implements xxb {
    public final of0 a;
    public final d5b b;
    public final gn c;
    public boolean d;
    public e5b e;
    public boolean f;
    public boolean h;

    public f5b(Context context) {
        super(context);
        d5b d5bVar = new d5b();
        d5bVar.c = -16777216;
        d5bVar.d = -1;
        this.b = d5bVar;
        gn gnVar = new gn(new c5b(this, (byte) 0), 380L, f73.h);
        this.c = gnVar;
        of0 of0Var = new of0(context);
        this.a = of0Var;
        of0Var.setCallback(this);
        this.d = false;
        gnVar.e(false, 0.0f);
        a();
    }

    public final void a() {
        boolean z = this.h && this.f;
        this.d = z;
        this.c.d(z);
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
        float d = this.c.d(this.d);
        int E = dt8.E(24.0f, getMeasuredWidth(), 2);
        int measuredHeight = (getMeasuredHeight() - bm.M(24.0f)) / 2;
        canvas.save();
        canvas.translate(E, measuredHeight);
        canvas.scale(d, d, 0.0f, bm.M(12.0f));
        int M = bm.M(24.0f);
        int M2 = bm.M(24.0f);
        of0 of0Var = this.a;
        of0Var.setBounds(0, 0, M, M2);
        d5b d5bVar = this.b;
        int i = d5bVar.c;
        if (of0Var.f != i) {
            of0Var.f = i;
            if (of0Var.c != null) {
                of0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                of0Var.invalidateSelf();
            }
        }
        int i2 = d5bVar.d;
        if (of0Var.e != i2) {
            of0Var.e = i2;
            Drawable drawable = of0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                of0Var.invalidateSelf();
            }
        }
        int i3 = d5bVar.c | (-16777216);
        if (of0Var.h != i3) {
            of0Var.h = i3;
            of0Var.b.v(i3, false);
            of0Var.invalidateSelf();
        }
        of0Var.draw(canvas);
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
        of0 of0Var = this.a;
        if (of0Var.r != i || of0Var.c == null || of0Var.d == null) {
            of0Var.b.t(i >= 0 ? Integer.toString(i) : "!", true, true);
            of0Var.r = i;
            if (i < 0) {
                b = 18;
            } else {
                b = o4f.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
            }
            Context context = of0Var.a;
            if (of0Var.n != b || of0Var.c == null || of0Var.d == null) {
                int i2 = b << 1;
                Drawable mutate = context.getResources().getDrawable(of0.s[i2]).mutate();
                of0Var.c = mutate;
                int i3 = of0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i3, mode);
                Drawable mutate2 = context.getResources().getDrawable(of0.s[i2 + 1]).mutate();
                of0Var.d = mutate2;
                mutate2.setColorFilter(of0Var.f, mode);
                of0Var.n = b;
                Drawable drawable = of0Var.c;
                if (drawable != null) {
                    drawable.setBounds(of0Var.getBounds());
                }
                Drawable drawable2 = of0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(of0Var.getBounds());
                }
            }
            of0Var.invalidateSelf();
        }
        setContentDescription(ii6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(e5b e5bVar) {
        this.e = e5bVar;
    }

    public void setParentExpanded(float f) {
        d5b d5bVar = this.b;
        d5bVar.e = f;
        d5bVar.a(d5bVar.a);
        invalidate();
    }

    public void setResourcesProvider(ayb aybVar) {
        this.b.b = aybVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override // xxb
    public final void updateColors() {
        try {
            d5b d5bVar = this.b;
            d5bVar.a(d5bVar.a);
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
