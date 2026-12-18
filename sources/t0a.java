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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class t0a extends s0a {
    public re3 i0;
    public v61 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public float o0;
    public int p0;
    public final Drawable q0;
    public int r0;

    public t0a(d1a d1aVar, Rect rect, int i, TL_iv.pageBlockBlockquote pageblockblockquote, SpannableStringBuilder spannableStringBuilder) {
        super(d1aVar, rect, i, spannableStringBuilder);
        this.q0 = y40.e(a.b, R.drawable.arrow_more);
        boolean z = pageblockblockquote.collapsed;
        this.m0 = z;
        this.n0 = z;
    }

    @Override // yz9
    public final float A() {
        v61 v61Var = this.j0;
        if (v61Var != null) {
            return v61Var.a(0.01f);
        }
        return 1.0f;
    }

    @Override // s0a, yz9
    public final int J() {
        if (!this.m0) {
            return super.J();
        }
        Rect rect = this.b;
        return (int) Math.min((this.c0.b.getPaint().getTextSize() * 1.4f * 3.0f) + rect.top + this.f0 + rect.bottom, super.J());
    }

    @Override // s0a, yz9
    public final void X(Canvas canvas) {
        v61 v61Var = this.j0;
        float a = v61Var != null ? v61Var.a(0.01f) : 1.0f;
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
                this.i0 = new re3((byte) 12);
            }
            RectF rectF = cm.P;
            rectF.set(0.0f, i2 - cm.M(24.0f), i, i2 + 1);
            this.i0.n(canvas, rectF, 3, this.o0);
            canvas.restore();
        }
        canvas.restore();
        d1a d1aVar = this.a;
        int h = d1aVar.y.h();
        int i3 = this.r0;
        Drawable drawable = this.q0;
        if (h != i3) {
            int h2 = d1aVar.y.h();
            this.r0 = h2;
            drawable.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
        }
        rw3.e(this.q0, d1aVar.C - cm.M(24.0f), cm.M(8.0f) + ((i2 - cm.M(16.0f)) - cm.M(2.0f)), cm.M(16.0f), cm.M(16.0f), 17);
        canvas.save();
        canvas.rotate(cm.X1(this.o0, v18.J2, 0), drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
        drawable.draw(canvas);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
    }

    @Override // s0a, yz9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        if (this.l0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.l0 = false;
            }
            return super.Z(motionEvent);
        }
        d1a d1aVar = this.a;
        if (actionMasked == 0) {
            boolean Z = super.Z(motionEvent);
            this.l0 = Z;
            if (!Z) {
                this.k0 = true;
                v61 v61Var = this.j0;
                if (v61Var == null && (view = d1aVar.Q) != null) {
                    v61Var = new v61(view);
                    this.j0 = v61Var;
                }
                if (v61Var != null) {
                    v61Var.c(true);
                    return true;
                }
            }
        } else {
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    this.k0 = false;
                    v61 v61Var2 = this.j0;
                    if (v61Var2 != null) {
                        v61Var2.c(false);
                    }
                }
                return this.k0;
            }
            if (!this.k0) {
                return false;
            }
            this.k0 = false;
            v61 v61Var3 = this.j0;
            if (v61Var3 != null) {
                v61Var3.c(false);
            }
            View view2 = d1aVar.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            d1aVar.W();
            this.m0 = !this.m0;
            d1aVar.u = true;
            d1aVar.P();
            View view3 = d1aVar.Q;
            if (view3 != null) {
                view3.invalidate();
            }
            bf2 bf2Var = d1aVar.E;
            ve2 ve2Var = d1aVar.F;
            if (bf2Var != null && ve2Var != null) {
                ve2Var.q1(bf2Var, true, true);
            }
        }
        return true;
    }

    @Override // yz9
    public final void e0() {
        super.e0();
        this.n0 = this.m0;
    }
}
