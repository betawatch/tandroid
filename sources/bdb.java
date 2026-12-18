// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bdb extends View implements c6c {
    public final zf0 a;
    public final zcb b;
    public final hn c;
    public boolean d;
    public adb e;
    public boolean f;
    public boolean h;

    public bdb(Context context) {
        super(context);
        zcb zcbVar = new zcb();
        zcbVar.c = -16777216;
        zcbVar.d = -1;
        this.b = zcbVar;
        hn hnVar = new hn(new ycb(this, (byte) 0), 380L, i83.h);
        this.c = hnVar;
        zf0 zf0Var = new zf0(context);
        this.a = zf0Var;
        zf0Var.setCallback(this);
        this.d = false;
        hnVar.e(false, 0.0f);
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
        int E = wz8.E(24.0f, getMeasuredWidth(), 2);
        int measuredHeight = (getMeasuredHeight() - cm.M(24.0f)) / 2;
        canvas.save();
        canvas.translate(E, measuredHeight);
        canvas.scale(d, d, 0.0f, cm.M(12.0f));
        int M = cm.M(24.0f);
        int M2 = cm.M(24.0f);
        zf0 zf0Var = this.a;
        zf0Var.setBounds(0, 0, M, M2);
        zcb zcbVar = this.b;
        int i = zcbVar.c;
        if (zf0Var.f != i) {
            zf0Var.f = i;
            if (zf0Var.c != null) {
                zf0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                zf0Var.invalidateSelf();
            }
        }
        int i2 = zcbVar.d;
        if (zf0Var.e != i2) {
            zf0Var.e = i2;
            Drawable drawable = zf0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                zf0Var.invalidateSelf();
            }
        }
        int i3 = zcbVar.c | (-16777216);
        if (zf0Var.h != i3) {
            zf0Var.h = i3;
            zf0Var.b.v(i3, false);
            zf0Var.invalidateSelf();
        }
        zf0Var.draw(canvas);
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
        zf0 zf0Var = this.a;
        if (zf0Var.r != i || zf0Var.c == null || zf0Var.d == null) {
            zf0Var.b.t(i >= 0 ? Integer.toString(i) : "!", true, true);
            zf0Var.r = i;
            if (i < 0) {
                b = 18;
            } else {
                b = dff.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
            }
            Context context = zf0Var.a;
            if (zf0Var.n != b || zf0Var.c == null || zf0Var.d == null) {
                int i2 = b << 1;
                Drawable mutate = context.getResources().getDrawable(zf0.s[i2]).mutate();
                zf0Var.c = mutate;
                int i3 = zf0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i3, mode);
                Drawable mutate2 = context.getResources().getDrawable(zf0.s[i2 + 1]).mutate();
                zf0Var.d = mutate2;
                mutate2.setColorFilter(zf0Var.f, mode);
                zf0Var.n = b;
                Drawable drawable = zf0Var.c;
                if (drawable != null) {
                    drawable.setBounds(zf0Var.getBounds());
                }
                Drawable drawable2 = zf0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(zf0Var.getBounds());
                }
            }
            zf0Var.invalidateSelf();
        }
        setContentDescription(on6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(adb adbVar) {
        this.e = adbVar;
    }

    public void setParentExpanded(float f) {
        zcb zcbVar = this.b;
        zcbVar.e = f;
        zcbVar.a(zcbVar.a);
        invalidate();
    }

    public void setResourcesProvider(f6c f6cVar) {
        this.b.b = f6cVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override // c6c
    public final void updateColors() {
        try {
            zcb zcbVar = this.b;
            zcbVar.a(zcbVar.a);
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
