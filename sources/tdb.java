// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tdb extends View implements ypd {
    public final xg0 a;
    public final rdb b;
    public final go c;
    public boolean d;
    public sdb e;
    public boolean f;
    public boolean h;

    public tdb(Context context) {
        super(context);
        rdb rdbVar = new rdb();
        rdbVar.c = -16777216;
        rdbVar.d = -1;
        this.b = rdbVar;
        go goVar = new go(new qdb(this, (byte) 0), 380L, c93.h);
        this.c = goVar;
        xg0 xg0Var = new xg0(context);
        this.a = xg0Var;
        xg0Var.setCallback(this);
        this.d = false;
        goVar.f(false, 0.0f);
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
        int E = g09.E(24.0f, getMeasuredWidth(), 2);
        int measuredHeight = (getMeasuredHeight() - an.M(24.0f)) / 2;
        canvas.save();
        canvas.translate(E, measuredHeight);
        canvas.scale(e, e, 0.0f, an.M(12.0f));
        int M = an.M(24.0f);
        int M2 = an.M(24.0f);
        xg0 xg0Var = this.a;
        xg0Var.setBounds(0, 0, M, M2);
        rdb rdbVar = this.b;
        int i = rdbVar.c;
        if (xg0Var.f != i) {
            xg0Var.f = i;
            if (xg0Var.c != null) {
                xg0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                xg0Var.invalidateSelf();
            }
        }
        int i2 = rdbVar.d;
        if (xg0Var.e != i2) {
            xg0Var.e = i2;
            Drawable drawable = xg0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                xg0Var.invalidateSelf();
            }
        }
        int i3 = rdbVar.c | (-16777216);
        if (xg0Var.h != i3) {
            xg0Var.h = i3;
            xg0Var.b.v(i3, false);
            xg0Var.invalidateSelf();
        }
        xg0Var.draw(canvas);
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
        xg0 xg0Var = this.a;
        if (xg0Var.r != i || xg0Var.c == null || xg0Var.d == null) {
            xg0Var.b.t(i >= 0 ? Integer.toString(i) : "!", true, true);
            xg0Var.r = i;
            if (i < 0) {
                b = 18;
            } else {
                b = lzg.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
            }
            Context context = xg0Var.a;
            if (xg0Var.n != b || xg0Var.c == null || xg0Var.d == null) {
                int i2 = b << 1;
                Drawable mutate = context.getResources().getDrawable(xg0.s[i2]).mutate();
                xg0Var.c = mutate;
                int i3 = xg0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i3, mode);
                Drawable mutate2 = context.getResources().getDrawable(xg0.s[i2 + 1]).mutate();
                xg0Var.d = mutate2;
                mutate2.setColorFilter(xg0Var.f, mode);
                xg0Var.n = b;
                Drawable drawable = xg0Var.c;
                if (drawable != null) {
                    drawable.setBounds(xg0Var.getBounds());
                }
                Drawable drawable2 = xg0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(xg0Var.getBounds());
                }
            }
            xg0Var.invalidateSelf();
        }
        setContentDescription(oo6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(sdb sdbVar) {
        this.e = sdbVar;
    }

    public void setParentExpanded(float f) {
        rdb rdbVar = this.b;
        rdbVar.e = f;
        rdbVar.a(rdbVar.a);
        invalidate();
    }

    public void setResourcesProvider(bqd bqdVar) {
        this.b.b = bqdVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override // ypd
    public final void updateColors() {
        try {
            rdb rdbVar = this.b;
            rdbVar.a(rdbVar.a);
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
