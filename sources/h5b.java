// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h5b extends View implements rle {
    public final eg0 a;
    public final f5b b;
    public final sn c;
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
        sn snVar = new sn(new e5b(this, (byte) 0), 380L, i63.h);
        this.c = snVar;
        eg0 eg0Var = new eg0(context);
        this.a = eg0Var;
        eg0Var.setCallback(this);
        this.d = false;
        snVar.f(false, 0.0f);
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
        int E = nu8.E(24.0f, getMeasuredWidth(), 2);
        int measuredHeight = (getMeasuredHeight() - nm.M(24.0f)) / 2;
        canvas.save();
        canvas.translate(E, measuredHeight);
        canvas.scale(e, e, 0.0f, nm.M(12.0f));
        int M = nm.M(24.0f);
        int M2 = nm.M(24.0f);
        eg0 eg0Var = this.a;
        eg0Var.setBounds(0, 0, M, M2);
        f5b f5bVar = this.b;
        int i = f5bVar.c;
        if (eg0Var.f != i) {
            eg0Var.f = i;
            if (eg0Var.c != null) {
                eg0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                eg0Var.invalidateSelf();
            }
        }
        int i2 = f5bVar.d;
        if (eg0Var.e != i2) {
            eg0Var.e = i2;
            Drawable drawable = eg0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                eg0Var.invalidateSelf();
            }
        }
        int i3 = f5bVar.c | (-16777216);
        if (eg0Var.h != i3) {
            eg0Var.h = i3;
            eg0Var.b.v(i3, false);
            eg0Var.invalidateSelf();
        }
        eg0Var.draw(canvas);
        canvas.restore();
    }

    public void set(gtc gtcVar) {
        int b;
        this.f = gtcVar != null;
        a();
        if (gtcVar == null) {
            return;
        }
        int i = gtcVar.level;
        eg0 eg0Var = this.a;
        if (eg0Var.r != i || eg0Var.c == null || eg0Var.d == null) {
            eg0Var.b.t(i >= 0 ? Integer.toString(i) : "!", true, true);
            eg0Var.r = i;
            if (i < 0) {
                b = 18;
            } else {
                b = mvh.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
            }
            Context context = eg0Var.a;
            if (eg0Var.n != b || eg0Var.c == null || eg0Var.d == null) {
                int i2 = b << 1;
                Drawable mutate = context.getResources().getDrawable(eg0.s[i2]).mutate();
                eg0Var.c = mutate;
                int i3 = eg0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i3, mode);
                Drawable mutate2 = context.getResources().getDrawable(eg0.s[i2 + 1]).mutate();
                eg0Var.d = mutate2;
                mutate2.setColorFilter(eg0Var.f, mode);
                eg0Var.n = b;
                Drawable drawable = eg0Var.c;
                if (drawable != null) {
                    drawable.setBounds(eg0Var.getBounds());
                }
                Drawable drawable2 = eg0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(eg0Var.getBounds());
                }
            }
            eg0Var.invalidateSelf();
        }
        setContentDescription(fj6.M0(2131754792, null) + " " + gtcVar.level);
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

    public void setResourcesProvider(ule uleVar) {
        this.b.b = uleVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override // rle
    public final void updateColors() {
        try {
            f5b f5bVar = this.b;
            f5bVar.a(f5bVar.a);
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
