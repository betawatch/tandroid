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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class no9 extends mo9 {
    public cn3 f0;
    public w41 g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public float l0;
    public int m0;
    public final Drawable n0;
    public int o0;

    public no9(wo9 wo9Var, Rect rect, int i, TL_iv.pageBlockBlockquote pageblockblockquote, SpannableStringBuilder spannableStringBuilder) {
        super(wo9Var, rect, i, spannableStringBuilder);
        this.n0 = b00.e(a.b, R.drawable.arrow_more);
        boolean z = pageblockblockquote.collapsed;
        this.j0 = z;
        this.k0 = z;
    }

    @Override // sn9
    public final float B() {
        w41 w41Var = this.g0;
        if (w41Var != null) {
            return w41Var.a(0.01f);
        }
        return 1.0f;
    }

    @Override // mo9, sn9
    public final int J() {
        if (!this.j0) {
            return super.J();
        }
        Rect rect = this.b;
        return (int) Math.min((this.Z.b.getPaint().getTextSize() * 1.4f * 3.0f) + rect.top + this.c0 + rect.bottom, super.J());
    }

    @Override // mo9, sn9
    public final void X(Canvas canvas) {
        w41 w41Var = this.g0;
        float a = w41Var != null ? w41Var.a(0.01f) : 1.0f;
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
                this.f0 = new cn3((byte) 8);
            }
            RectF rectF = hl.P;
            rectF.set(0.0f, i2 - hl.M(24.0f), i, i2 + 1);
            this.f0.r(canvas, rectF, 3, this.l0);
            canvas.restore();
        }
        canvas.restore();
        wo9 wo9Var = this.a;
        int h = wo9Var.y.h();
        int i3 = this.o0;
        Drawable drawable = this.n0;
        if (h != i3) {
            int h2 = wo9Var.y.h();
            this.o0 = h2;
            drawable.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
        }
        or3.e(this.n0, wo9Var.C - hl.M(24.0f), hl.M(8.0f) + ((i2 - hl.M(16.0f)) - hl.M(2.0f)), hl.M(16.0f), hl.M(16.0f), 17);
        canvas.save();
        canvas.rotate(hl.V1(this.l0, lq7.J2, 0), drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
        drawable.draw(canvas);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
    }

    @Override // mo9, sn9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        if (this.i0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.i0 = false;
            }
            return super.Z(motionEvent);
        }
        wo9 wo9Var = this.a;
        if (actionMasked == 0) {
            boolean Z = super.Z(motionEvent);
            this.i0 = Z;
            if (!Z) {
                this.h0 = true;
                w41 w41Var = this.g0;
                if (w41Var == null && (view = wo9Var.Q) != null) {
                    w41Var = new w41(view);
                    this.g0 = w41Var;
                }
                if (w41Var != null) {
                    w41Var.c(true);
                    return true;
                }
            }
        } else {
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    this.h0 = false;
                    w41 w41Var2 = this.g0;
                    if (w41Var2 != null) {
                        w41Var2.c(false);
                    }
                }
                return this.h0;
            }
            if (!this.h0) {
                return false;
            }
            this.h0 = false;
            w41 w41Var3 = this.g0;
            if (w41Var3 != null) {
                w41Var3.c(false);
            }
            View view2 = wo9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            wo9Var.W();
            this.j0 = !this.j0;
            wo9Var.u = true;
            wo9Var.P();
            View view3 = wo9Var.Q;
            if (view3 != null) {
                view3.invalidate();
            }
            fc2 fc2Var = wo9Var.E;
            zb2 zb2Var = wo9Var.F;
            if (fc2Var != null && zb2Var != null) {
                zb2Var.r1(fc2Var, true, true);
            }
        }
        return true;
    }

    @Override // sn9
    public final void e0() {
        super.e0();
        this.k0 = this.j0;
    }
}
