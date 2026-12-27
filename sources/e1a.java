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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class e1a extends d1a {
    public s63 i0;
    public o71 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public float o0;
    public int p0;
    public final Drawable q0;
    public int r0;

    public e1a(n1a n1aVar, Rect rect, int i, TL_iv.pageBlockBlockquote pageblockblockquote, SpannableStringBuilder spannableStringBuilder) {
        super(n1aVar, rect, i, spannableStringBuilder);
        this.q0 = w50.e(a.b, R.drawable.arrow_more);
        boolean z = pageblockblockquote.collapsed;
        this.m0 = z;
        this.n0 = z;
    }

    @Override // j0a
    public final float A() {
        o71 o71Var = this.j0;
        if (o71Var != null) {
            return o71Var.a(0.01f);
        }
        return 1.0f;
    }

    @Override // d1a, j0a
    public final int J() {
        if (!this.m0) {
            return super.J();
        }
        Rect rect = this.b;
        return (int) Math.min((this.c0.b.getPaint().getTextSize() * 1.4f * 3.0f) + rect.top + this.f0 + rect.bottom, super.J());
    }

    @Override // d1a, j0a
    public final void X(Canvas canvas) {
        o71 o71Var = this.j0;
        float a = o71Var != null ? o71Var.a(0.01f) : 1.0f;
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
                this.i0 = new s63((byte) 13);
            }
            RectF rectF = an.P;
            rectF.set(0.0f, i2 - an.M(24.0f), i, i2 + 1);
            this.i0.l(canvas, rectF, 3, this.o0);
            canvas.restore();
        }
        canvas.restore();
        n1a n1aVar = this.a;
        int h = n1aVar.y.h();
        int i3 = this.r0;
        Drawable drawable = this.q0;
        if (h != i3) {
            int h2 = n1aVar.y.h();
            this.r0 = h2;
            drawable.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
        }
        rx3.e(this.q0, n1aVar.C - an.M(24.0f), an.M(8.0f) + ((i2 - an.M(16.0f)) - an.M(2.0f)), an.M(16.0f), an.M(16.0f), 17);
        canvas.save();
        canvas.rotate(an.Y1(this.o0, q28.J2, 0), drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
        drawable.draw(canvas);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
    }

    @Override // d1a, j0a
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        if (this.l0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.l0 = false;
            }
            return super.Z(motionEvent);
        }
        n1a n1aVar = this.a;
        if (actionMasked == 0) {
            boolean Z = super.Z(motionEvent);
            this.l0 = Z;
            if (!Z) {
                this.k0 = true;
                o71 o71Var = this.j0;
                if (o71Var == null && (view = n1aVar.Q) != null) {
                    o71Var = new o71(view);
                    this.j0 = o71Var;
                }
                if (o71Var != null) {
                    o71Var.c(true);
                    return true;
                }
            }
        } else {
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    this.k0 = false;
                    o71 o71Var2 = this.j0;
                    if (o71Var2 != null) {
                        o71Var2.c(false);
                    }
                }
                return this.k0;
            }
            if (!this.k0) {
                return false;
            }
            this.k0 = false;
            o71 o71Var3 = this.j0;
            if (o71Var3 != null) {
                o71Var3.c(false);
            }
            View view2 = n1aVar.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            n1aVar.W();
            this.m0 = !this.m0;
            n1aVar.u = true;
            n1aVar.P();
            View view3 = n1aVar.Q;
            if (view3 != null) {
                view3.invalidate();
            }
            vf2 vf2Var = n1aVar.E;
            of2 of2Var = n1aVar.F;
            if (vf2Var != null && of2Var != null) {
                of2Var.r1(vf2Var, true, true);
            }
        }
        return true;
    }

    @Override // j0a
    public final void e0() {
        super.e0();
        this.n0 = this.m0;
    }
}
