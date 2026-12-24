// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class a7b extends View implements h0c {
    public final of0 a;
    public final y6b b;
    public final gn c;
    public boolean d;
    public z6b e;
    public boolean f;
    public boolean h;

    public a7b(Context context) {
        super(context);
        y6b y6bVar = new y6b();
        y6bVar.c = -16777216;
        y6bVar.d = -1;
        this.b = y6bVar;
        gn gnVar = new gn(new x6b(this, (byte) 0), 380L, a73.h);
        this.c = gnVar;
        of0 of0Var = new of0(context);
        this.a = of0Var;
        of0Var.setCallback(this);
        this.d = false;
        gnVar.f(false, 0.0f);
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
        int E = vu8.E(24.0f, getMeasuredWidth(), 2);
        int measuredHeight = (getMeasuredHeight() - bm.M(24.0f)) / 2;
        canvas.save();
        canvas.translate(E, measuredHeight);
        canvas.scale(e, e, 0.0f, bm.M(12.0f));
        int M = bm.M(24.0f);
        int M2 = bm.M(24.0f);
        of0 of0Var = this.a;
        of0Var.setBounds(0, 0, M, M2);
        y6b y6bVar = this.b;
        int i = y6bVar.c;
        if (of0Var.f != i) {
            of0Var.f = i;
            if (of0Var.c != null) {
                of0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                of0Var.invalidateSelf();
            }
        }
        int i2 = y6bVar.d;
        if (of0Var.e != i2) {
            of0Var.e = i2;
            Drawable drawable = of0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                of0Var.invalidateSelf();
            }
        }
        int i3 = y6bVar.c | (-16777216);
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
                b = t7f.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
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
        setContentDescription(wi6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(z6b z6bVar) {
        this.e = z6bVar;
    }

    public void setParentExpanded(float f) {
        y6b y6bVar = this.b;
        y6bVar.e = f;
        y6bVar.a(y6bVar.a);
        invalidate();
    }

    public void setResourcesProvider(k0c k0cVar) {
        this.b.b = k0cVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override // h0c
    public final void updateColors() {
        try {
            y6b y6bVar = this.b;
            y6bVar.a(y6bVar.a);
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
