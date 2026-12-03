// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class c1b extends View implements ptb {
    public final df0 a;
    public final a1b b;
    public final um c;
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
        um umVar = new um(new z0b(this, (byte) 0), 380L, k63.h);
        this.c = umVar;
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setCallback(this);
        this.d = false;
        umVar.e(false, 0.0f);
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
        int measuredHeight = (getMeasuredHeight() - pl.M(24.0f)) / 2;
        canvas.save();
        canvas.translate(D, measuredHeight);
        canvas.scale(d, d, 0.0f, pl.M(12.0f));
        int M = pl.M(24.0f);
        int M2 = pl.M(24.0f);
        df0 df0Var = this.a;
        df0Var.setBounds(0, 0, M, M2);
        a1b a1bVar = this.b;
        int i = a1bVar.c;
        if (df0Var.f != i) {
            df0Var.f = i;
            if (df0Var.c != null) {
                df0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                df0Var.invalidateSelf();
            }
        }
        int i2 = a1bVar.d;
        if (df0Var.e != i2) {
            df0Var.e = i2;
            Drawable drawable = df0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                df0Var.invalidateSelf();
            }
        }
        int i3 = a1bVar.c | (-16777216);
        if (df0Var.h != i3) {
            df0Var.h = i3;
            df0Var.b.v(i3, false);
            df0Var.invalidateSelf();
        }
        df0Var.draw(canvas);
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
        df0 df0Var = this.a;
        if (df0Var.r != i || df0Var.c == null || df0Var.d == null) {
            df0Var.b.t(i >= 0 ? Integer.toString(i) : "!", true, true);
            df0Var.r = i;
            if (i < 0) {
                b = 18;
            } else {
                b = yze.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
            }
            Context context = df0Var.a;
            if (df0Var.n != b || df0Var.c == null || df0Var.d == null) {
                int i2 = b << 1;
                Drawable mutate = context.getResources().getDrawable(df0.s[i2]).mutate();
                df0Var.c = mutate;
                int i3 = df0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i3, mode);
                Drawable mutate2 = context.getResources().getDrawable(df0.s[i2 + 1]).mutate();
                df0Var.d = mutate2;
                mutate2.setColorFilter(df0Var.f, mode);
                df0Var.n = b;
                Drawable drawable = df0Var.c;
                if (drawable != null) {
                    drawable.setBounds(df0Var.getBounds());
                }
                Drawable drawable2 = df0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(df0Var.getBounds());
                }
            }
            df0Var.invalidateSelf();
        }
        setContentDescription(qf6.M0(2131754792, null) + " " + tl_starsRating.level);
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
