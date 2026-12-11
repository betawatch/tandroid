// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class p3b extends View implements bwb {
    public final nf0 a;
    public final n3b b;
    public final fn c;
    public boolean d;
    public o3b e;
    public boolean f;
    public boolean h;

    public p3b(Context context) {
        super(context);
        n3b n3bVar = new n3b();
        n3bVar.c = -16777216;
        n3bVar.d = -1;
        this.b = n3bVar;
        fn fnVar = new fn(new m3b(this, (byte) 0), 380L, r63.h);
        this.c = fnVar;
        nf0 nf0Var = new nf0(context);
        this.a = nf0Var;
        nf0Var.setCallback(this);
        this.d = false;
        fnVar.e(false, 0.0f);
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
        int E = zr8.E(24.0f, getMeasuredWidth(), 2);
        int measuredHeight = (getMeasuredHeight() - am.M(24.0f)) / 2;
        canvas.save();
        canvas.translate(E, measuredHeight);
        canvas.scale(d, d, 0.0f, am.M(12.0f));
        int M = am.M(24.0f);
        int M2 = am.M(24.0f);
        nf0 nf0Var = this.a;
        nf0Var.setBounds(0, 0, M, M2);
        n3b n3bVar = this.b;
        int i = n3bVar.c;
        if (nf0Var.f != i) {
            nf0Var.f = i;
            if (nf0Var.c != null) {
                nf0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                nf0Var.invalidateSelf();
            }
        }
        int i2 = n3bVar.d;
        if (nf0Var.e != i2) {
            nf0Var.e = i2;
            Drawable drawable = nf0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                nf0Var.invalidateSelf();
            }
        }
        int i3 = n3bVar.c | (-16777216);
        if (nf0Var.h != i3) {
            nf0Var.h = i3;
            nf0Var.b.v(i3, false);
            nf0Var.invalidateSelf();
        }
        nf0Var.draw(canvas);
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
        nf0 nf0Var = this.a;
        if (nf0Var.r != i || nf0Var.c == null || nf0Var.d == null) {
            nf0Var.b.t(i >= 0 ? Integer.toString(i) : "!", true, true);
            nf0Var.r = i;
            if (i < 0) {
                b = 18;
            } else {
                b = i2f.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
            }
            Context context = nf0Var.a;
            if (nf0Var.n != b || nf0Var.c == null || nf0Var.d == null) {
                int i2 = b << 1;
                Drawable mutate = context.getResources().getDrawable(nf0.s[i2]).mutate();
                nf0Var.c = mutate;
                int i3 = nf0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i3, mode);
                Drawable mutate2 = context.getResources().getDrawable(nf0.s[i2 + 1]).mutate();
                nf0Var.d = mutate2;
                mutate2.setColorFilter(nf0Var.f, mode);
                nf0Var.n = b;
                Drawable drawable = nf0Var.c;
                if (drawable != null) {
                    drawable.setBounds(nf0Var.getBounds());
                }
                Drawable drawable2 = nf0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(nf0Var.getBounds());
                }
            }
            nf0Var.invalidateSelf();
        }
        setContentDescription(jh6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(o3b o3bVar) {
        this.e = o3bVar;
    }

    public void setParentExpanded(float f) {
        n3b n3bVar = this.b;
        n3bVar.e = f;
        n3bVar.a(n3bVar.a);
        invalidate();
    }

    public void setResourcesProvider(ewb ewbVar) {
        this.b.b = ewbVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override // bwb
    public final void updateColors() {
        try {
            n3b n3bVar = this.b;
            n3bVar.a(n3bVar.a);
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
