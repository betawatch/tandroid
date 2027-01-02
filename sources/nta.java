// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nta extends View implements xue {
    public final xf0 a;
    public final lta b;
    public final un c;
    public boolean d;
    public mta e;
    public boolean f;
    public boolean h;

    public nta(Context context) {
        super(context);
        lta ltaVar = new lta();
        ltaVar.c = -16777216;
        ltaVar.d = -1;
        this.b = ltaVar;
        un unVar = new un(new kta(this, (byte) 0), 380L, q33.h);
        this.c = unVar;
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.setCallback(this);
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
        int E = qm8.E(24.0f, getMeasuredWidth(), 2);
        int measuredHeight = (getMeasuredHeight() - pm.M(24.0f)) / 2;
        canvas.save();
        canvas.translate(E, measuredHeight);
        canvas.scale(e, e, 0.0f, pm.M(12.0f));
        int M = pm.M(24.0f);
        int M2 = pm.M(24.0f);
        xf0 xf0Var = this.a;
        xf0Var.setBounds(0, 0, M, M2);
        lta ltaVar = this.b;
        int i = ltaVar.c;
        if (xf0Var.f != i) {
            xf0Var.f = i;
            if (xf0Var.c != null) {
                xf0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                xf0Var.invalidateSelf();
            }
        }
        int i2 = ltaVar.d;
        if (xf0Var.e != i2) {
            xf0Var.e = i2;
            Drawable drawable = xf0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                xf0Var.invalidateSelf();
            }
        }
        int i3 = ltaVar.c | (-16777216);
        if (xf0Var.h != i3) {
            xf0Var.h = i3;
            xf0Var.b.v(i3, false);
            xf0Var.invalidateSelf();
        }
        xf0Var.draw(canvas);
        canvas.restore();
    }

    public void set(gyc gycVar) {
        int b;
        this.f = gycVar != null;
        a();
        if (gycVar == null) {
            return;
        }
        int i = gycVar.level;
        xf0 xf0Var = this.a;
        if (xf0Var.r != i || xf0Var.c == null || xf0Var.d == null) {
            xf0Var.b.t(i >= 0 ? Integer.toString(i) : "!", true, true);
            xf0Var.r = i;
            if (i < 0) {
                b = 18;
            } else {
                b = s3i.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
            }
            Context context = xf0Var.a;
            if (xf0Var.n != b || xf0Var.c == null || xf0Var.d == null) {
                int i2 = b << 1;
                Drawable mutate = context.getResources().getDrawable(xf0.s[i2]).mutate();
                xf0Var.c = mutate;
                int i3 = xf0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i3, mode);
                Drawable mutate2 = context.getResources().getDrawable(xf0.s[i2 + 1]).mutate();
                xf0Var.d = mutate2;
                mutate2.setColorFilter(xf0Var.f, mode);
                xf0Var.n = b;
                Drawable drawable = xf0Var.c;
                if (drawable != null) {
                    drawable.setBounds(xf0Var.getBounds());
                }
                Drawable drawable2 = xf0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(xf0Var.getBounds());
                }
            }
            xf0Var.invalidateSelf();
        }
        setContentDescription(md6.M0(2131754792, null) + " " + gycVar.level);
        invalidate();
    }

    public void setDelegate(mta mtaVar) {
        this.e = mtaVar;
    }

    public void setParentExpanded(float f) {
        lta ltaVar = this.b;
        ltaVar.e = f;
        ltaVar.a(ltaVar.a);
        invalidate();
    }

    public void setResourcesProvider(ave aveVar) {
        this.b.b = aveVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override // xue
    public final void updateColors() {
        try {
            lta ltaVar = this.b;
            ltaVar.a(ltaVar.a);
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
