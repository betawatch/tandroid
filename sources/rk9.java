// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rk9 extends qk9 {
    public qg2 i0;
    public u51 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public float o0;
    public int p0;
    public final Drawable q0;
    public int r0;

    public rk9(al9 al9Var, Rect rect, int i, vic vicVar, SpannableStringBuilder spannableStringBuilder) {
        super(al9Var, rect, i, spannableStringBuilder);
        this.q0 = b50.e(a.b, R.drawable.arrow_more);
        boolean z = vicVar.collapsed;
        this.m0 = z;
        this.n0 = z;
    }

    @Override // wj9
    public final float A() {
        u51 u51Var = this.j0;
        if (u51Var != null) {
            return u51Var.a(0.01f);
        }
        return 1.0f;
    }

    @Override // qk9, wj9
    public final int J() {
        if (!this.m0) {
            return super.J();
        }
        Rect rect = this.b;
        return (int) Math.min((this.c0.b.getPaint().getTextSize() * 1.4f * 3.0f) + rect.top + this.f0 + rect.bottom, super.J());
    }

    @Override // qk9, wj9
    public final void X(Canvas canvas) {
        u51 u51Var = this.j0;
        float a = u51Var != null ? u51Var.a(0.01f) : 1.0f;
        int i = this.c;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, i / 2.0f, J() / 2.0f);
        }
        boolean z = this.o0 > 0.0f;
        int i2 = (this.p0 - this.b.bottom) - this.g0;
        canvas.save();
        canvas.clipRect(0, 0, i, i2);
        if (z) {
            canvas.saveLayer(0.0f, 0.0f, i, i2, null);
        }
        super.X(canvas);
        if (z) {
            if (this.i0 == null) {
                this.i0 = new qg2((byte) 21);
            }
            RectF rectF = pm.P;
            rectF.set(0.0f, i2 - pm.M(24.0f), i, i2 + 1);
            this.i0.l(canvas, rectF, 3, this.o0);
            canvas.restore();
        }
        canvas.restore();
        al9 al9Var = this.a;
        int h = al9Var.y.h();
        int i3 = this.r0;
        Drawable drawable = this.q0;
        if (h != i3) {
            int h2 = al9Var.y.h();
            this.r0 = h2;
            drawable.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
        }
        sr3.e(this.q0, al9Var.C - pm.M(24.0f), pm.M(8.0f) + ((i2 - pm.M(16.0f)) - pm.M(2.0f)), pm.M(16.0f), pm.M(16.0f), 17);
        canvas.save();
        canvas.rotate(pm.Y1(this.o0, jq7.J2, 0), drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
        drawable.draw(canvas);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
    }

    @Override // qk9, wj9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        if (this.l0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.l0 = false;
            }
            return super.Z(motionEvent);
        }
        al9 al9Var = this.a;
        if (actionMasked == 0) {
            boolean Z = super.Z(motionEvent);
            this.l0 = Z;
            if (!Z) {
                this.k0 = true;
                u51 u51Var = this.j0;
                if (u51Var == null && (view = al9Var.Q) != null) {
                    u51Var = new u51(view);
                    this.j0 = u51Var;
                }
                if (u51Var != null) {
                    u51Var.c(true);
                    return true;
                }
            }
        } else {
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    this.k0 = false;
                    u51 u51Var2 = this.j0;
                    if (u51Var2 != null) {
                        u51Var2.c(false);
                    }
                }
                return this.k0;
            }
            if (!this.k0) {
                return false;
            }
            this.k0 = false;
            u51 u51Var3 = this.j0;
            if (u51Var3 != null) {
                u51Var3.c(false);
            }
            View view2 = al9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            al9Var.W();
            this.m0 = !this.m0;
            al9Var.u = true;
            al9Var.P();
            View view3 = al9Var.Q;
            if (view3 != null) {
                view3.invalidate();
            }
            nb2 nb2Var = al9Var.E;
            gb2 gb2Var = al9Var.F;
            if (nb2Var != null && gb2Var != null) {
                gb2Var.b2(nb2Var, true, true);
            }
        }
        return true;
    }

    @Override // wj9
    public final void e0() {
        super.e0();
        this.n0 = this.m0;
    }
}
