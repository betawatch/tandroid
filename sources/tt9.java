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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class tt9 extends st9 {
    public lp3 f0;
    public e61 g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public float l0;
    public int m0;
    public final Drawable n0;
    public int o0;

    public tt9(cu9 cu9Var, Rect rect, int i, TL_iv.pageBlockBlockquote pageblockblockquote, SpannableStringBuilder spannableStringBuilder) {
        super(cu9Var, rect, i, spannableStringBuilder);
        this.n0 = o40.e(a.b, R.drawable.arrow_more);
        boolean z = pageblockblockquote.collapsed;
        this.j0 = z;
        this.k0 = z;
    }

    @Override // ys9
    public final float A() {
        e61 e61Var = this.g0;
        if (e61Var != null) {
            return e61Var.a(0.01f);
        }
        return 1.0f;
    }

    @Override // st9, ys9
    public final int J() {
        if (!this.j0) {
            return super.J();
        }
        Rect rect = this.b;
        return (int) Math.min((this.Z.b.getPaint().getTextSize() * 1.4f * 3.0f) + rect.top + this.c0 + rect.bottom, super.J());
    }

    @Override // st9, ys9
    public final void X(Canvas canvas) {
        e61 e61Var = this.g0;
        float a = e61Var != null ? e61Var.a(0.01f) : 1.0f;
        int i = this.c;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, i / 2.0f, J() / 2.0f);
        }
        boolean z = this.l0 > 0.0f;
        int i2 = (this.m0 - this.b.bottom) - this.d0;
        canvas.save();
        canvas.clipRect(0, 0, i, i2);
        if (z) {
            canvas.saveLayer(0.0f, 0.0f, i, i2, null);
        }
        super.X(canvas);
        if (z) {
            if (this.f0 == null) {
                this.f0 = new lp3((byte) 8);
            }
            RectF rectF = bm.P;
            rectF.set(0.0f, i2 - bm.M(24.0f), i, i2 + 1);
            this.f0.q(canvas, rectF, 3, this.l0);
            canvas.restore();
        }
        canvas.restore();
        cu9 cu9Var = this.a;
        int h = cu9Var.y.h();
        int i3 = this.o0;
        Drawable drawable = this.n0;
        if (h != i3) {
            int h2 = cu9Var.y.h();
            this.o0 = h2;
            drawable.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
        }
        au3.e(this.n0, cu9Var.C - bm.M(24.0f), bm.M(8.0f) + ((i2 - bm.M(16.0f)) - bm.M(2.0f)), bm.M(16.0f), bm.M(16.0f), 17);
        canvas.save();
        canvas.rotate(bm.X1(this.l0, rv7.J2, 0), drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
        drawable.draw(canvas);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
    }

    @Override // st9, ys9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        if (this.i0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.i0 = false;
            }
            return super.Z(motionEvent);
        }
        cu9 cu9Var = this.a;
        if (actionMasked == 0) {
            boolean Z = super.Z(motionEvent);
            this.i0 = Z;
            if (!Z) {
                this.h0 = true;
                e61 e61Var = this.g0;
                if (e61Var == null && (view = cu9Var.Q) != null) {
                    e61Var = new e61(view);
                    this.g0 = e61Var;
                }
                if (e61Var != null) {
                    e61Var.c(true);
                    return true;
                }
            }
        } else {
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    this.h0 = false;
                    e61 e61Var2 = this.g0;
                    if (e61Var2 != null) {
                        e61Var2.c(false);
                    }
                }
                return this.h0;
            }
            if (!this.h0) {
                return false;
            }
            this.h0 = false;
            e61 e61Var3 = this.g0;
            if (e61Var3 != null) {
                e61Var3.c(false);
            }
            View view2 = cu9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            cu9Var.W();
            this.j0 = !this.j0;
            cu9Var.u = true;
            cu9Var.P();
            View view3 = cu9Var.Q;
            if (view3 != null) {
                view3.invalidate();
            }
            yd2 yd2Var = cu9Var.E;
            sd2 sd2Var = cu9Var.F;
            if (yd2Var != null && sd2Var != null) {
                sd2Var.H1(yd2Var, true, true);
            }
        }
        return true;
    }

    @Override // ys9
    public final void e0() {
        super.e0();
        this.k0 = this.j0;
    }
}
