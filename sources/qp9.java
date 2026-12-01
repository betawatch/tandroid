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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qp9 extends pp9 {
    public vn3 f0;
    public h51 g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public float l0;
    public int m0;
    public final Drawable n0;
    public int o0;

    public qp9(zp9 zp9Var, Rect rect, int i, TL_iv.pageBlockBlockquote pageblockblockquote, SpannableStringBuilder spannableStringBuilder) {
        super(zp9Var, rect, i, spannableStringBuilder);
        this.n0 = m00.e(a.b, R.drawable.arrow_more);
        boolean z = pageblockblockquote.collapsed;
        this.j0 = z;
        this.k0 = z;
    }

    @Override // vo9
    public final float A() {
        h51 h51Var = this.g0;
        if (h51Var != null) {
            return h51Var.a(0.01f);
        }
        return 1.0f;
    }

    @Override // pp9, vo9
    public final int J() {
        if (!this.j0) {
            return super.J();
        }
        Rect rect = this.b;
        return (int) Math.min((this.Z.b.getPaint().getTextSize() * 1.4f * 3.0f) + rect.top + this.c0 + rect.bottom, super.J());
    }

    @Override // pp9, vo9
    public final void X(Canvas canvas) {
        h51 h51Var = this.g0;
        float a = h51Var != null ? h51Var.a(0.01f) : 1.0f;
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
                this.f0 = new vn3((byte) 8);
            }
            RectF rectF = gl.P;
            rectF.set(0.0f, i2 - gl.M(24.0f), i, i2 + 1);
            this.f0.s(canvas, rectF, 3, this.l0);
            canvas.restore();
        }
        canvas.restore();
        zp9 zp9Var = this.a;
        int h = zp9Var.y.h();
        int i3 = this.o0;
        Drawable drawable = this.n0;
        if (h != i3) {
            int h2 = zp9Var.y.h();
            this.o0 = h2;
            drawable.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
        }
        js3.e(this.n0, zp9Var.C - gl.M(24.0f), gl.M(8.0f) + ((i2 - gl.M(16.0f)) - gl.M(2.0f)), gl.M(16.0f), gl.M(16.0f), 17);
        canvas.save();
        canvas.rotate(gl.V1(this.l0, nr7.J2, 0), drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
        drawable.draw(canvas);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
    }

    @Override // pp9, vo9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        if (this.i0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.i0 = false;
            }
            return super.Z(motionEvent);
        }
        zp9 zp9Var = this.a;
        if (actionMasked == 0) {
            boolean Z = super.Z(motionEvent);
            this.i0 = Z;
            if (!Z) {
                this.h0 = true;
                h51 h51Var = this.g0;
                if (h51Var == null && (view = zp9Var.Q) != null) {
                    h51Var = new h51(view);
                    this.g0 = h51Var;
                }
                if (h51Var != null) {
                    h51Var.c(true);
                    return true;
                }
            }
        } else {
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    this.h0 = false;
                    h51 h51Var2 = this.g0;
                    if (h51Var2 != null) {
                        h51Var2.c(false);
                    }
                }
                return this.h0;
            }
            if (!this.h0) {
                return false;
            }
            this.h0 = false;
            h51 h51Var3 = this.g0;
            if (h51Var3 != null) {
                h51Var3.c(false);
            }
            View view2 = zp9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            zp9Var.W();
            this.j0 = !this.j0;
            zp9Var.u = true;
            zp9Var.P();
            View view3 = zp9Var.Q;
            if (view3 != null) {
                view3.invalidate();
            }
            yc2 yc2Var = zp9Var.E;
            sc2 sc2Var = zp9Var.F;
            if (yc2Var != null && sc2Var != null) {
                sc2Var.u1(yc2Var, true, true);
            }
        }
        return true;
    }

    @Override // vo9
    public final void e0() {
        super.e0();
        this.k0 = this.j0;
    }
}
