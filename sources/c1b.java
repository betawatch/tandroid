// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class c1b extends View implements ptb {
    public final cf0 a;
    public final a1b b;
    public final tm c;
    public boolean d;
    public b1b e;
    public boolean f;
    public boolean h;

    public c1b(Context context) {
        super(context);
        a1b a1bVar = new a1b();
        a1bVar.c = -16777216;
        a1bVar.d = -1;
        this.b = a1bVar;
        tm tmVar = new tm(new z0b(this, (byte) 0), 380L, j63.h);
        this.c = tmVar;
        cf0 cf0Var = new cf0(context);
        this.a = cf0Var;
        cf0Var.setCallback(this);
        this.d = false;
        tmVar.e(false, 0.0f);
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
        int D = op8.D(24.0f, getMeasuredWidth(), 2);
        int measuredHeight = (getMeasuredHeight() - ol.M(24.0f)) / 2;
        canvas.save();
        canvas.translate(D, measuredHeight);
        canvas.scale(d, d, 0.0f, ol.M(12.0f));
        int M = ol.M(24.0f);
        int M2 = ol.M(24.0f);
        cf0 cf0Var = this.a;
        cf0Var.setBounds(0, 0, M, M2);
        a1b a1bVar = this.b;
        int i = a1bVar.c;
        if (cf0Var.f != i) {
            cf0Var.f = i;
            if (cf0Var.c != null) {
                cf0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                cf0Var.invalidateSelf();
            }
        }
        int i2 = a1bVar.d;
        if (cf0Var.e != i2) {
            cf0Var.e = i2;
            Drawable drawable = cf0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                cf0Var.invalidateSelf();
            }
        }
        int i3 = a1bVar.c | (-16777216);
        if (cf0Var.h != i3) {
            cf0Var.h = i3;
            cf0Var.b.v(i3, false);
            cf0Var.invalidateSelf();
        }
        cf0Var.draw(canvas);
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
        cf0 cf0Var = this.a;
        if (cf0Var.r != i || cf0Var.c == null || cf0Var.d == null) {
            cf0Var.b.t(i >= 0 ? Integer.toString(i) : "!", true, true);
            cf0Var.r = i;
            if (i < 0) {
                b = 18;
            } else {
                b = zze.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
            }
            Context context = cf0Var.a;
            if (cf0Var.n != b || cf0Var.c == null || cf0Var.d == null) {
                int i2 = b << 1;
                Drawable mutate = context.getResources().getDrawable(cf0.s[i2]).mutate();
                cf0Var.c = mutate;
                int i3 = cf0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i3, mode);
                Drawable mutate2 = context.getResources().getDrawable(cf0.s[i2 + 1]).mutate();
                cf0Var.d = mutate2;
                mutate2.setColorFilter(cf0Var.f, mode);
                cf0Var.n = b;
                Drawable drawable = cf0Var.c;
                if (drawable != null) {
                    drawable.setBounds(cf0Var.getBounds());
                }
                Drawable drawable2 = cf0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(cf0Var.getBounds());
                }
            }
            cf0Var.invalidateSelf();
        }
        setContentDescription(pf6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(b1b b1bVar) {
        this.e = b1bVar;
    }

    public void setParentExpanded(float f) {
        a1b a1bVar = this.b;
        a1bVar.e = f;
        a1bVar.a(a1bVar.a);
        invalidate();
    }

    public void setResourcesProvider(stb stbVar) {
        this.b.b = stbVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override // ptb
    public final void updateColors() {
        try {
            a1b a1bVar = this.b;
            a1bVar.a(a1bVar.a);
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
