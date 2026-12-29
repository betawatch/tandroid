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
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ou9 extends nu9 {
    public cl2 i0;
    public m61 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public float o0;
    public int p0;
    public final Drawable q0;
    public int r0;

    public ou9(xu9 xu9Var, Rect rect, int i, TL_iv.pageBlockBlockquote pageblockblockquote, SpannableStringBuilder spannableStringBuilder) {
        super(xu9Var, rect, i, spannableStringBuilder);
        this.q0 = h50.e(a.b, R.drawable.arrow_more);
        boolean z = pageblockblockquote.collapsed;
        this.m0 = z;
        this.n0 = z;
    }

    @Override // tt9
    public final float A() {
        m61 m61Var = this.j0;
        if (m61Var != null) {
            return m61Var.a(0.01f);
        }
        return 1.0f;
    }

    @Override // nu9, tt9
    public final int J() {
        if (!this.m0) {
            return super.J();
        }
        Rect rect = this.b;
        return (int) Math.min((this.c0.b.getPaint().getTextSize() * 1.4f * 3.0f) + rect.top + this.f0 + rect.bottom, super.J());
    }

    @Override // nu9, tt9
    public final void X(Canvas canvas) {
        m61 m61Var = this.j0;
        float a = m61Var != null ? m61Var.a(0.01f) : 1.0f;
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
                this.i0 = new cl2((byte) 17);
            }
            RectF rectF = nm.P;
            rectF.set(0.0f, i2 - nm.M(24.0f), i, i2 + 1);
            this.i0.l(canvas, rectF, 3, this.o0);
            canvas.restore();
        }
        canvas.restore();
        xu9 xu9Var = this.a;
        int h = xu9Var.y.h();
        int i3 = this.r0;
        Drawable drawable = this.q0;
        if (h != i3) {
            int h2 = xu9Var.y.h();
            this.r0 = h2;
            drawable.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
        }
        su3.e(this.q0, xu9Var.C - nm.M(24.0f), nm.M(8.0f) + ((i2 - nm.M(16.0f)) - nm.M(2.0f)), nm.M(16.0f), nm.M(16.0f), 17);
        canvas.save();
        canvas.rotate(nm.Y1(this.o0, ex7.J2, 0), drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
        drawable.draw(canvas);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
    }

    @Override // nu9, tt9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        if (this.l0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.l0 = false;
            }
            return super.Z(motionEvent);
        }
        xu9 xu9Var = this.a;
        if (actionMasked == 0) {
            boolean Z = super.Z(motionEvent);
            this.l0 = Z;
            if (!Z) {
                this.k0 = true;
                m61 m61Var = this.j0;
                if (m61Var == null && (view = xu9Var.Q) != null) {
                    m61Var = new m61(view);
                    this.j0 = m61Var;
                }
                if (m61Var != null) {
                    m61Var.c(true);
                    return true;
                }
            }
        } else {
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    this.k0 = false;
                    m61 m61Var2 = this.j0;
                    if (m61Var2 != null) {
                        m61Var2.c(false);
                    }
                }
                return this.k0;
            }
            if (!this.k0) {
                return false;
            }
            this.k0 = false;
            m61 m61Var3 = this.j0;
            if (m61Var3 != null) {
                m61Var3.c(false);
            }
            View view2 = xu9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            xu9Var.W();
            this.m0 = !this.m0;
            xu9Var.u = true;
            xu9Var.P();
            View view3 = xu9Var.Q;
            if (view3 != null) {
                view3.invalidate();
            }
            pd2 pd2Var = xu9Var.E;
            id2 id2Var = xu9Var.F;
            if (pd2Var != null && id2Var != null) {
                id2Var.y1(pd2Var, true, true);
            }
        }
        return true;
    }

    @Override // tt9
    public final void e0() {
        super.e0();
        this.n0 = this.m0;
    }
}
