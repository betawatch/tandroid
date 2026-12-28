// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class o3b extends View implements tie {
    public final eg0 a;
    public final m3b b;
    public final sn c;
    public boolean d;
    public n3b e;
    public boolean f;
    public boolean h;

    public o3b(Context context) {
        super(context);
        m3b m3bVar = new m3b();
        m3bVar.c = -16777216;
        m3bVar.d = -1;
        this.b = m3bVar;
        sn snVar = new sn(new l3b(this, (byte) 0), 380L, h63.h);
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
        int E = vs8.E(24.0f, getMeasuredWidth(), 2);
        int measuredHeight = (getMeasuredHeight() - nm.M(24.0f)) / 2;
        canvas.save();
        canvas.translate(E, measuredHeight);
        canvas.scale(e, e, 0.0f, nm.M(12.0f));
        int M = nm.M(24.0f);
        int M2 = nm.M(24.0f);
        eg0 eg0Var = this.a;
        eg0Var.setBounds(0, 0, M, M2);
        m3b m3bVar = this.b;
        int i = m3bVar.c;
        if (eg0Var.f != i) {
            eg0Var.f = i;
            if (eg0Var.c != null) {
                eg0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                eg0Var.invalidateSelf();
            }
        }
        int i2 = m3bVar.d;
        if (eg0Var.e != i2) {
            eg0Var.e = i2;
            Drawable drawable = eg0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                eg0Var.invalidateSelf();
            }
        }
        int i3 = m3bVar.c | (-16777216);
        if (eg0Var.h != i3) {
            eg0Var.h = i3;
            eg0Var.b.v(i3, false);
            eg0Var.invalidateSelf();
        }
        eg0Var.draw(canvas);
        canvas.restore();
    }

    public void set(oqc oqcVar) {
        int b;
        this.f = oqcVar != null;
        a();
        if (oqcVar == null) {
            return;
        }
        int i = oqcVar.level;
        eg0 eg0Var = this.a;
        if (eg0Var.r != i || eg0Var.c == null || eg0Var.d == null) {
            eg0Var.b.t(i >= 0 ? Integer.toString(i) : "!", true, true);
            eg0Var.r = i;
            if (i < 0) {
                b = 18;
            } else {
                b = trh.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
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
        setContentDescription(ki6.M0(2131754792, null) + " " + oqcVar.level);
        invalidate();
    }

    public void setDelegate(n3b n3bVar) {
        this.e = n3bVar;
    }

    public void setParentExpanded(float f) {
        m3b m3bVar = this.b;
        m3bVar.e = f;
        m3bVar.a(m3bVar.a);
        invalidate();
    }

    public void setResourcesProvider(wie wieVar) {
        this.b.b = wieVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override // tie
    public final void updateColors() {
        try {
            m3b m3bVar = this.b;
            m3bVar.a(m3bVar.a);
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
