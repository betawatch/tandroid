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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gn9 extends fn9 {
    public zm3 d0;
    public w41 e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public float j0;
    public int k0;
    public final Drawable l0;
    public int m0;

    public gn9(pn9 pn9Var, Rect rect, int i, TL_iv.pageBlockBlockquote pageblockblockquote, SpannableStringBuilder spannableStringBuilder) {
        super(pn9Var, rect, i, spannableStringBuilder);
        this.l0 = b00.e(a.b, R.drawable.arrow_more);
        boolean z = pageblockblockquote.collapsed;
        this.h0 = z;
        this.i0 = z;
    }

    @Override // fn9, lm9
    public final int H() {
        if (!this.h0) {
            return super.H();
        }
        Rect rect = this.b;
        return (int) Math.min((this.X.b.getPaint().getTextSize() * 1.4f * 3.0f) + rect.top + this.a0 + rect.bottom, super.H());
    }

    @Override // fn9, lm9
    public final void V(Canvas canvas) {
        w41 w41Var = this.e0;
        float a = w41Var != null ? w41Var.a(0.01f) : 1.0f;
        int i = this.c;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, i / 2.0f, H() / 2.0f);
        }
        boolean z = this.j0 > 0.0f;
        int i2 = (this.k0 - this.b.bottom) - this.b0;
        canvas.save();
        canvas.clipRect(0, 0, i, i2);
        if (z) {
            canvas.saveLayer(0.0f, 0.0f, i, i2, null);
        }
        super.V(canvas);
        if (z) {
            if (this.d0 == null) {
                this.d0 = new zm3((byte) 7);
            }
            RectF rectF = gl.P;
            rectF.set(0.0f, i2 - gl.M(24.0f), i, i2 + 1);
            this.d0.r(canvas, rectF, 3, this.j0);
            canvas.restore();
        }
        canvas.restore();
        pn9 pn9Var = this.a;
        int h = pn9Var.y.h();
        int i3 = this.m0;
        Drawable drawable = this.l0;
        if (h != i3) {
            int h2 = pn9Var.y.h();
            this.m0 = h2;
            drawable.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
        }
        lr3.e(this.l0, pn9Var.C - gl.M(24.0f), gl.M(8.0f) + ((i2 - gl.M(16.0f)) - gl.M(2.0f)), gl.M(16.0f), gl.M(16.0f), 17);
        canvas.save();
        canvas.rotate(gl.V1(this.j0, ep7.J2, 0), drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
        drawable.draw(canvas);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
    }

    @Override // fn9, lm9
    public final boolean X(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        if (this.g0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.g0 = false;
            }
            return super.X(motionEvent);
        }
        pn9 pn9Var = this.a;
        if (actionMasked == 0) {
            boolean X = super.X(motionEvent);
            this.g0 = X;
            if (!X) {
                this.f0 = true;
                w41 w41Var = this.e0;
                if (w41Var == null && (view = pn9Var.Q) != null) {
                    w41Var = new w41(view);
                    this.e0 = w41Var;
                }
                if (w41Var != null) {
                    w41Var.c(true);
                    return true;
                }
            }
        } else {
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    this.f0 = false;
                    w41 w41Var2 = this.e0;
                    if (w41Var2 != null) {
                        w41Var2.c(false);
                    }
                }
                return this.f0;
            }
            if (!this.f0) {
                return false;
            }
            this.f0 = false;
            w41 w41Var3 = this.e0;
            if (w41Var3 != null) {
                w41Var3.c(false);
            }
            View view2 = pn9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            pn9Var.W();
            this.h0 = !this.h0;
            pn9Var.u = true;
            pn9Var.P();
            View view3 = pn9Var.Q;
            if (view3 != null) {
                view3.invalidate();
            }
            ec2 ec2Var = pn9Var.E;
            yb2 yb2Var = pn9Var.F;
            if (ec2Var != null && yb2Var != null) {
                yb2Var.r1(ec2Var, true, true);
            }
        }
        return true;
    }

    @Override // lm9
    public final void c0() {
        super.c0();
        this.i0 = this.h0;
    }

    @Override // lm9
    public final float y() {
        w41 w41Var = this.e0;
        if (w41Var != null) {
            return w41Var.a(0.01f);
        }
        return 1.0f;
    }
}
