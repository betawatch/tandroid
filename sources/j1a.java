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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class j1a extends i1a {
    public z63 i0;
    public t71 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public float o0;
    public int p0;
    public final Drawable q0;
    public int r0;

    public j1a(s1a s1aVar, Rect rect, int i, TL_iv.pageBlockBlockquote pageblockblockquote, SpannableStringBuilder spannableStringBuilder) {
        super(s1aVar, rect, i, spannableStringBuilder);
        this.q0 = y50.e(a.b, R.drawable.arrow_more);
        boolean z = pageblockblockquote.collapsed;
        this.m0 = z;
        this.n0 = z;
    }

    @Override // o0a
    public final float A() {
        t71 t71Var = this.j0;
        if (t71Var != null) {
            return t71Var.a(0.01f);
        }
        return 1.0f;
    }

    @Override // i1a, o0a
    public final int J() {
        if (!this.m0) {
            return super.J();
        }
        Rect rect = this.b;
        return (int) Math.min((this.c0.b.getPaint().getTextSize() * 1.4f * 3.0f) + rect.top + this.f0 + rect.bottom, super.J());
    }

    @Override // i1a, o0a
    public final void X(Canvas canvas) {
        t71 t71Var = this.j0;
        float a = t71Var != null ? t71Var.a(0.01f) : 1.0f;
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
                this.i0 = new z63((byte) 13);
            }
            RectF rectF = cn.P;
            rectF.set(0.0f, i2 - cn.M(24.0f), i, i2 + 1);
            this.i0.l(canvas, rectF, 3, this.o0);
            canvas.restore();
        }
        canvas.restore();
        s1a s1aVar = this.a;
        int h = s1aVar.y.h();
        int i3 = this.r0;
        Drawable drawable = this.q0;
        if (h != i3) {
            int h2 = s1aVar.y.h();
            this.r0 = h2;
            drawable.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
        }
        wx3.e(this.q0, s1aVar.C - cn.M(24.0f), cn.M(8.0f) + ((i2 - cn.M(16.0f)) - cn.M(2.0f)), cn.M(16.0f), cn.M(16.0f), 17);
        canvas.save();
        canvas.rotate(cn.Y1(this.o0, v28.J2, 0), drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
        drawable.draw(canvas);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
    }

    @Override // i1a, o0a
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        if (this.l0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.l0 = false;
            }
            return super.Z(motionEvent);
        }
        s1a s1aVar = this.a;
        if (actionMasked == 0) {
            boolean Z = super.Z(motionEvent);
            this.l0 = Z;
            if (!Z) {
                this.k0 = true;
                t71 t71Var = this.j0;
                if (t71Var == null && (view = s1aVar.Q) != null) {
                    t71Var = new t71(view);
                    this.j0 = t71Var;
                }
                if (t71Var != null) {
                    t71Var.c(true);
                    return true;
                }
            }
        } else {
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    this.k0 = false;
                    t71 t71Var2 = this.j0;
                    if (t71Var2 != null) {
                        t71Var2.c(false);
                    }
                }
                return this.k0;
            }
            if (!this.k0) {
                return false;
            }
            this.k0 = false;
            t71 t71Var3 = this.j0;
            if (t71Var3 != null) {
                t71Var3.c(false);
            }
            View view2 = s1aVar.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            s1aVar.W();
            this.m0 = !this.m0;
            s1aVar.u = true;
            s1aVar.P();
            View view3 = s1aVar.Q;
            if (view3 != null) {
                view3.invalidate();
            }
            dg2 dg2Var = s1aVar.E;
            wf2 wf2Var = s1aVar.F;
            if (dg2Var != null && wf2Var != null) {
                wf2Var.o1(dg2Var, true, true);
            }
        }
        return true;
    }

    @Override // o0a
    public final void e0() {
        super.e0();
        this.n0 = this.m0;
    }
}
