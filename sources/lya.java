// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lya extends View implements tue {
    public final yf0 a;
    public final jya b;
    public final un c;
    public boolean d;
    public kya e;
    public boolean f;
    public boolean h;

    public lya(Context context) {
        super(context);
        jya jyaVar = new jya();
        jyaVar.c = -16777216;
        jyaVar.d = -1;
        this.b = jyaVar;
        un unVar = new un(new iya(this, (byte) 0), 380L, t43.h);
        this.c = unVar;
        yf0 yf0Var = new yf0(context);
        this.a = yf0Var;
        yf0Var.setCallback(this);
        this.d = false;
        unVar.f(false, 0.0f);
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
        int E = qp8.E(24.0f, getMeasuredWidth(), 2);
        int measuredHeight = (getMeasuredHeight() - pm.M(24.0f)) / 2;
        canvas.save();
        canvas.translate(E, measuredHeight);
        canvas.scale(e, e, 0.0f, pm.M(12.0f));
        int M = pm.M(24.0f);
        int M2 = pm.M(24.0f);
        yf0 yf0Var = this.a;
        yf0Var.setBounds(0, 0, M, M2);
        jya jyaVar = this.b;
        int i = jyaVar.c;
        if (yf0Var.f != i) {
            yf0Var.f = i;
            if (yf0Var.c != null) {
                yf0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                yf0Var.invalidateSelf();
            }
        }
        int i2 = jyaVar.d;
        if (yf0Var.e != i2) {
            yf0Var.e = i2;
            Drawable drawable = yf0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                yf0Var.invalidateSelf();
            }
        }
        int i3 = jyaVar.c | (-16777216);
        if (yf0Var.h != i3) {
            yf0Var.h = i3;
            yf0Var.b.v(i3, false);
            yf0Var.invalidateSelf();
        }
        yf0Var.draw(canvas);
        canvas.restore();
    }

    public void set(dyc dycVar) {
        int b;
        this.f = dycVar != null;
        a();
        if (dycVar == null) {
            return;
        }
        int i = dycVar.level;
        yf0 yf0Var = this.a;
        if (yf0Var.r != i || yf0Var.c == null || yf0Var.d == null) {
            yf0Var.b.t(i >= 0 ? Integer.toString(i) : "!", true, true);
            yf0Var.r = i;
            if (i < 0) {
                b = 18;
            } else {
                b = o3i.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
            }
            Context context = yf0Var.a;
            if (yf0Var.n != b || yf0Var.c == null || yf0Var.d == null) {
                int i2 = b << 1;
                Drawable mutate = context.getResources().getDrawable(yf0.s[i2]).mutate();
                yf0Var.c = mutate;
                int i3 = yf0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i3, mode);
                Drawable mutate2 = context.getResources().getDrawable(yf0.s[i2 + 1]).mutate();
                yf0Var.d = mutate2;
                mutate2.setColorFilter(yf0Var.f, mode);
                yf0Var.n = b;
                Drawable drawable = yf0Var.c;
                if (drawable != null) {
                    drawable.setBounds(yf0Var.getBounds());
                }
                Drawable drawable2 = yf0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(yf0Var.getBounds());
                }
            }
            yf0Var.invalidateSelf();
        }
        setContentDescription(rf6.M0(2131754792, null) + " " + dycVar.level);
        invalidate();
    }

    public void setDelegate(kya kyaVar) {
        this.e = kyaVar;
    }

    public void setParentExpanded(float f) {
        jya jyaVar = this.b;
        jyaVar.e = f;
        jyaVar.a(jyaVar.a);
        invalidate();
    }

    public void setResourcesProvider(wue wueVar) {
        this.b.b = wueVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override // tue
    public final void updateColors() {
        try {
            jya jyaVar = this.b;
            jyaVar.a(jyaVar.a);
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
