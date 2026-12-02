// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class j0b extends View implements xsb {
    public final pe0 a;
    public final h0b b;
    public final lm c;
    public boolean d;
    public i0b e;
    public boolean f;
    public boolean h;

    public j0b(Context context) {
        super(context);
        h0b h0bVar = new h0b();
        h0bVar.c = -16777216;
        h0bVar.d = -1;
        this.b = h0bVar;
        lm lmVar = new lm(new g0b(this, (byte) 0), 380L, q53.h);
        this.c = lmVar;
        pe0 pe0Var = new pe0(context);
        this.a = pe0Var;
        pe0Var.setCallback(this);
        this.d = false;
        lmVar.e(false, 0.0f);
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
        int D = zo8.D(24.0f, getMeasuredWidth(), 2);
        int measuredHeight = (getMeasuredHeight() - gl.M(24.0f)) / 2;
        canvas.save();
        canvas.translate(D, measuredHeight);
        canvas.scale(d, d, 0.0f, gl.M(12.0f));
        int M = gl.M(24.0f);
        int M2 = gl.M(24.0f);
        pe0 pe0Var = this.a;
        pe0Var.setBounds(0, 0, M, M2);
        h0b h0bVar = this.b;
        int i = h0bVar.c;
        if (pe0Var.f != i) {
            pe0Var.f = i;
            if (pe0Var.c != null) {
                pe0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                pe0Var.invalidateSelf();
            }
        }
        int i2 = h0bVar.d;
        if (pe0Var.e != i2) {
            pe0Var.e = i2;
            Drawable drawable = pe0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                pe0Var.invalidateSelf();
            }
        }
        int i3 = h0bVar.c | (-16777216);
        if (pe0Var.h != i3) {
            pe0Var.h = i3;
            pe0Var.b.v(i3, false);
            pe0Var.invalidateSelf();
        }
        pe0Var.draw(canvas);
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
        pe0 pe0Var = this.a;
        if (pe0Var.r != i || pe0Var.c == null || pe0Var.d == null) {
            pe0Var.b.t(i >= 0 ? Integer.toString(i) : "!", true, true);
            pe0Var.r = i;
            if (i < 0) {
                b = 18;
            } else {
                b = bze.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
            }
            Context context = pe0Var.a;
            if (pe0Var.n != b || pe0Var.c == null || pe0Var.d == null) {
                int i2 = b << 1;
                Drawable mutate = context.getResources().getDrawable(pe0.s[i2]).mutate();
                pe0Var.c = mutate;
                int i3 = pe0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i3, mode);
                Drawable mutate2 = context.getResources().getDrawable(pe0.s[i2 + 1]).mutate();
                pe0Var.d = mutate2;
                mutate2.setColorFilter(pe0Var.f, mode);
                pe0Var.n = b;
                Drawable drawable = pe0Var.c;
                if (drawable != null) {
                    drawable.setBounds(pe0Var.getBounds());
                }
                Drawable drawable2 = pe0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(pe0Var.getBounds());
                }
            }
            pe0Var.invalidateSelf();
        }
        setContentDescription(ue6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(i0b i0bVar) {
        this.e = i0bVar;
    }

    public void setParentExpanded(float f) {
        h0b h0bVar = this.b;
        h0bVar.e = f;
        h0bVar.a(h0bVar.a);
        invalidate();
    }

    public void setResourcesProvider(atb atbVar) {
        this.b.b = atbVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override // xsb
    public final void updateColors() {
        try {
            h0b h0bVar = this.b;
            h0bVar.a(h0bVar.a);
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
