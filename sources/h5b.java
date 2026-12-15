// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h5b extends View implements zxb {
    public final of0 a;
    public final f5b b;
    public final gn c;
    public boolean d;
    public g5b e;
    public boolean f;
    public boolean h;

    public h5b(Context context) {
        super(context);
        f5b f5bVar = new f5b();
        f5bVar.c = -16777216;
        f5bVar.d = -1;
        this.b = f5bVar;
        gn gnVar = new gn(new e5b(this, (byte) 0), 380L, f73.h);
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
        int E = ft8.E(24.0f, getMeasuredWidth(), 2);
        int measuredHeight = (getMeasuredHeight() - bm.M(24.0f)) / 2;
        canvas.save();
        canvas.translate(E, measuredHeight);
        canvas.scale(d, d, 0.0f, bm.M(12.0f));
        int M = bm.M(24.0f);
        int M2 = bm.M(24.0f);
        of0 of0Var = this.a;
        of0Var.setBounds(0, 0, M, M2);
        f5b f5bVar = this.b;
        int i = f5bVar.c;
        if (of0Var.f != i) {
            of0Var.f = i;
            if (of0Var.c != null) {
                of0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                of0Var.invalidateSelf();
            }
        }
        int i2 = f5bVar.d;
        if (of0Var.e != i2) {
            of0Var.e = i2;
            Drawable drawable = of0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                of0Var.invalidateSelf();
            }
        }
        int i3 = f5bVar.c | (-16777216);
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
                b = q4f.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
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
        setContentDescription(ki6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(g5b g5bVar) {
        this.e = g5bVar;
    }

    public void setParentExpanded(float f) {
        f5b f5bVar = this.b;
        f5bVar.e = f;
        f5bVar.a(f5bVar.a);
        invalidate();
    }

    public void setResourcesProvider(cyb cybVar) {
        this.b.b = cybVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override // zxb
    public final void updateColors() {
        try {
            f5b f5bVar = this.b;
            f5bVar.a(f5bVar.a);
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
