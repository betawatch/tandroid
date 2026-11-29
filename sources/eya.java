// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class eya extends View implements tqb {
    public final ff0 a;
    public final cya b;
    public final mn c;
    public boolean d;
    public dya e;
    public boolean f;
    public boolean h;

    public eya(Context context) {
        super(context);
        cya cyaVar = new cya();
        cyaVar.c = -16777216;
        cyaVar.d = -1;
        this.b = cyaVar;
        mn mnVar = new mn(new bya(this, (byte) 0), 380L, r53.h);
        this.c = mnVar;
        ff0 ff0Var = new ff0(context);
        this.a = ff0Var;
        ff0Var.setCallback(this);
        this.d = false;
        mnVar.e(false, 0.0f);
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
        int D = um8.D(24.0f, getMeasuredWidth(), 2);
        int measuredHeight = (getMeasuredHeight() - hm.L(24.0f)) / 2;
        canvas.save();
        canvas.translate(D, measuredHeight);
        canvas.scale(d, d, 0.0f, hm.L(12.0f));
        int L = hm.L(24.0f);
        int L2 = hm.L(24.0f);
        ff0 ff0Var = this.a;
        ff0Var.setBounds(0, 0, L, L2);
        cya cyaVar = this.b;
        int i = cyaVar.c;
        if (ff0Var.f != i) {
            ff0Var.f = i;
            if (ff0Var.c != null) {
                ff0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                ff0Var.invalidateSelf();
            }
        }
        int i2 = cyaVar.d;
        if (ff0Var.e != i2) {
            ff0Var.e = i2;
            Drawable drawable = ff0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                ff0Var.invalidateSelf();
            }
        }
        int i3 = cyaVar.c | (-16777216);
        if (ff0Var.h != i3) {
            ff0Var.h = i3;
            ff0Var.b.v(i3, false);
            ff0Var.invalidateSelf();
        }
        ff0Var.draw(canvas);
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
        ff0 ff0Var = this.a;
        if (ff0Var.r != i || ff0Var.c == null || ff0Var.d == null) {
            ff0Var.b.t(i >= 0 ? Integer.toString(i) : "!", true, true);
            ff0Var.r = i;
            if (i < 0) {
                b = 18;
            } else {
                b = owe.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
            }
            Context context = ff0Var.a;
            if (ff0Var.n != b || ff0Var.c == null || ff0Var.d == null) {
                int i2 = b << 1;
                Drawable mutate = context.getResources().getDrawable(ff0.s[i2]).mutate();
                ff0Var.c = mutate;
                int i3 = ff0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i3, mode);
                Drawable mutate2 = context.getResources().getDrawable(ff0.s[i2 + 1]).mutate();
                ff0Var.d = mutate2;
                mutate2.setColorFilter(ff0Var.f, mode);
                ff0Var.n = b;
                Drawable drawable = ff0Var.c;
                if (drawable != null) {
                    drawable.setBounds(ff0Var.getBounds());
                }
                Drawable drawable2 = ff0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(ff0Var.getBounds());
                }
            }
            ff0Var.invalidateSelf();
        }
        setContentDescription(nd6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(dya dyaVar) {
        this.e = dyaVar;
    }

    public void setParentExpanded(float f) {
        cya cyaVar = this.b;
        cyaVar.e = f;
        cyaVar.a(cyaVar.a);
        invalidate();
    }

    public void setResourcesProvider(wqb wqbVar) {
        this.b.b = wqbVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override // tqb
    public final void updateColors() {
        try {
            cya cyaVar = this.b;
            cyaVar.a(cyaVar.a);
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
