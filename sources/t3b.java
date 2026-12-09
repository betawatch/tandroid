// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class t3b extends View implements fwb {
    public final nf0 a;
    public final r3b b;
    public final gn c;
    public boolean d;
    public s3b e;
    public boolean f;
    public boolean h;

    public t3b(Context context) {
        super(context);
        r3b r3bVar = new r3b();
        r3bVar.c = -16777216;
        r3bVar.d = -1;
        this.b = r3bVar;
        gn gnVar = new gn(new q3b(this, (byte) 0), 380L, t63.h);
        this.c = gnVar;
        nf0 nf0Var = new nf0(context);
        this.a = nf0Var;
        nf0Var.setCallback(this);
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
        int E = js8.E(24.0f, getMeasuredWidth(), 2);
        int measuredHeight = (getMeasuredHeight() - bm.M(24.0f)) / 2;
        canvas.save();
        canvas.translate(E, measuredHeight);
        canvas.scale(d, d, 0.0f, bm.M(12.0f));
        int M = bm.M(24.0f);
        int M2 = bm.M(24.0f);
        nf0 nf0Var = this.a;
        nf0Var.setBounds(0, 0, M, M2);
        r3b r3bVar = this.b;
        int i = r3bVar.c;
        if (nf0Var.f != i) {
            nf0Var.f = i;
            if (nf0Var.c != null) {
                nf0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                nf0Var.invalidateSelf();
            }
        }
        int i2 = r3bVar.d;
        if (nf0Var.e != i2) {
            nf0Var.e = i2;
            Drawable drawable = nf0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                nf0Var.invalidateSelf();
            }
        }
        int i3 = r3bVar.c | (-16777216);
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
                b = r2f.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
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
        setContentDescription(kh6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(s3b s3bVar) {
        this.e = s3bVar;
    }

    public void setParentExpanded(float f) {
        r3b r3bVar = this.b;
        r3bVar.e = f;
        r3bVar.a(r3bVar.a);
        invalidate();
    }

    public void setResourcesProvider(iwb iwbVar) {
        this.b.b = iwbVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override // fwb
    public final void updateColors() {
        try {
            r3b r3bVar = this.b;
            r3bVar.a(r3bVar.a);
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
