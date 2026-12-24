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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class k2a extends j2a {
    public b73 i0;
    public v71 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public float o0;
    public int p0;
    public final Drawable q0;
    public int r0;

    public k2a(t2a t2aVar, Rect rect, int i, TL_iv.pageBlockBlockquote pageblockblockquote, SpannableStringBuilder spannableStringBuilder) {
        super(t2aVar, rect, i, spannableStringBuilder);
        this.q0 = y50.e(a.b, R.drawable.arrow_more);
        boolean z = pageblockblockquote.collapsed;
        this.m0 = z;
        this.n0 = z;
    }

    @Override // p1a
    public final float A() {
        v71 v71Var = this.j0;
        if (v71Var != null) {
            return v71Var.a(0.01f);
        }
        return 1.0f;
    }

    @Override // j2a, p1a
    public final int J() {
        if (!this.m0) {
            return super.J();
        }
        Rect rect = this.b;
        return (int) Math.min((this.c0.b.getPaint().getTextSize() * 1.4f * 3.0f) + rect.top + this.f0 + rect.bottom, super.J());
    }

    @Override // j2a, p1a
    public final void X(Canvas canvas) {
        v71 v71Var = this.j0;
        float a = v71Var != null ? v71Var.a(0.01f) : 1.0f;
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
                this.i0 = new b73((byte) 13);
            }
            RectF rectF = cn.P;
            rectF.set(0.0f, i2 - cn.M(24.0f), i, i2 + 1);
            this.i0.l(canvas, rectF, 3, this.o0);
            canvas.restore();
        }
        canvas.restore();
        t2a t2aVar = this.a;
        int h = t2aVar.y.h();
        int i3 = this.r0;
        Drawable drawable = this.q0;
        if (h != i3) {
            int h2 = t2aVar.y.h();
            this.r0 = h2;
            drawable.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
        }
        yx3.e(this.q0, t2aVar.C - cn.M(24.0f), cn.M(8.0f) + ((i2 - cn.M(16.0f)) - cn.M(2.0f)), cn.M(16.0f), cn.M(16.0f), 17);
        canvas.save();
        canvas.rotate(cn.Y1(this.o0, j38.J2, 0), drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
        drawable.draw(canvas);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
    }

    @Override // j2a, p1a
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        if (this.l0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.l0 = false;
            }
            return super.Z(motionEvent);
        }
        t2a t2aVar = this.a;
        if (actionMasked == 0) {
            boolean Z = super.Z(motionEvent);
            this.l0 = Z;
            if (!Z) {
                this.k0 = true;
                v71 v71Var = this.j0;
                if (v71Var == null && (view = t2aVar.Q) != null) {
                    v71Var = new v71(view);
                    this.j0 = v71Var;
                }
                if (v71Var != null) {
                    v71Var.c(true);
                    return true;
                }
            }
        } else {
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    this.k0 = false;
                    v71 v71Var2 = this.j0;
                    if (v71Var2 != null) {
                        v71Var2.c(false);
                    }
                }
                return this.k0;
            }
            if (!this.k0) {
                return false;
            }
            this.k0 = false;
            v71 v71Var3 = this.j0;
            if (v71Var3 != null) {
                v71Var3.c(false);
            }
            View view2 = t2aVar.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            t2aVar.W();
            this.m0 = !this.m0;
            t2aVar.u = true;
            t2aVar.P();
            View view3 = t2aVar.Q;
            if (view3 != null) {
                view3.invalidate();
            }
            eg2 eg2Var = t2aVar.E;
            xf2 xf2Var = t2aVar.F;
            if (eg2Var != null && xf2Var != null) {
                xf2Var.p1(eg2Var, true, true);
            }
        }
        return true;
    }

    @Override // p1a
    public final void e0() {
        super.e0();
        this.n0 = this.m0;
    }
}
