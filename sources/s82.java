// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class s82 extends t82 {
    public final View H0;
    public d61 I0;
    public final ImageReceiver J0;
    public final nd0 K0;
    public final f9b L0;

    public s82(wue wueVar, Context context, boolean z) {
        super(wueVar, context, z);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.J0 = imageReceiver;
        this.K0 = new nd0((wue) null);
        f9b f9bVar = new f9b(null, false);
        this.L0 = f9bVar;
        imageReceiver.o0(pm.u / 2);
        f9bVar.a = false;
        View view = new View(context);
        this.H0 = view;
        view.setBackground(ave.d0(ave.q1(0.1f, -16777216), 7, pm.M(16.0f)));
        view.setVisibility(8);
        addView(view);
    }

    @Override // wl1
    public final void F(Canvas canvas) {
        super.F(canvas);
        d61 l0 = l0();
        if (l0 != null) {
            j0();
            canvas.save();
            canvas.translate((this.M / 2.0f) + this.C0, getPaddingTop() + this.D0);
            l0.o(canvas);
            canvas.restore();
        }
    }

    @Override // wl1
    public final boolean R() {
        d61 l0 = l0();
        return (l0 == null || l0.M == null) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0203  */
    @Override // t82, wl1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int X() {
        float M;
        float f;
        float f2;
        float M2;
        float f3;
        d61 l0 = l0();
        if (l0 != null) {
            int textY = getTextY();
            int textHeight = getTextHeight();
            s82 s82Var = l0.a;
            RectF rectF = l0.t;
            l0.m = textY;
            z77 z77Var = l0.i;
            boolean z = z77Var.D == 25;
            int t = l0.t(z77Var);
            int i = textY + textHeight;
            float f4 = l0.f(i);
            if (l0.j) {
                int M3 = pm.M(4.0f) + i;
                int M4 = pm.M(16.0f);
                if (t > 0) {
                    M4 = (M4 << 1) + t;
                }
                int i2 = M3 + M4;
                c61 c61Var = l0.H;
                M = i2 + (c61Var == null ? 0 : pm.M(4.0f) + c61Var.d.getHeight());
            } else {
                M = (l0.H == null ? 0 : pm.M(4.0f) + r1.d.getHeight()) + (l0.n * 0.075f) + i + t + pm.M(4.0f);
            }
            l0.r = 0;
            if (l0.y != null) {
                float height = M + r11.getHeight();
                if (l0.y.getLineCount() > 1) {
                    f = 16.0f;
                    f2 = 4.0f;
                    l0.r = (l0.y.getHeight() - l0.y.getLineTop(1)) + l0.r;
                } else {
                    f = 16.0f;
                    f2 = 4.0f;
                }
                M2 = height + pm.M(z ? 6.0f : 0.0f);
                if (l0.B != null) {
                    M2 += pm.M(9.0f) + r11.getHeight();
                }
                if (l0.A != null) {
                    M2 += pm.M(24.0f);
                }
            } else {
                f = 16.0f;
                f2 = 4.0f;
                M2 = M - pm.M(12.0f);
                l0.r -= pm.M(30.0f);
            }
            c61 c61Var2 = l0.H;
            int height2 = c61Var2 == null ? 0 : c61Var2.d.getHeight();
            if (l0.H == null) {
                l0.r = 0;
            } else if (l0.B != null) {
                l0.r = dd8.v(10.0f, height2, l0.r);
            } else {
                if (z77Var.D == 18 || z77Var.F4()) {
                    f3 = 12.0f;
                    l0.r = vp1.h(l0.M == null ? 0.0f : 10.0f, height2, l0.r);
                } else {
                    if (z77Var.D == 30) {
                        l0.r = vp1.h(20.0f, height2, l0.r);
                    } else if (l0.D) {
                        l0.r += height2;
                    } else if (l0.H.d.getLineCount() > 2) {
                        f3 = 12.0f;
                        l0.r = ((l0.H.d.getLineCount() * (l0.H.d.getLineBottom(0) - l0.H.d.getLineTop(0))) - 2) + l0.r;
                    }
                    f3 = 12.0f;
                }
                if (l0.A != null) {
                    l0.r = pm.M(24.0f) + l0.r;
                }
                l0.r -= pm.M(z ? 14.0f : 0.0f);
                int M5 = pm.M(14.0f) + pm.M(f3) + textHeight + l0.n + l0.r;
                if (l0.M == null) {
                    float x = vp1.x((M5 - M2) - r6.getHeight(), pm.M(8.0f), 2.0f, M2);
                    if (z77Var.F4()) {
                        x += pm.M(f2);
                    }
                    float f5 = (l0.n - l0.N) / 2.0f;
                    rectF.set(f5 - pm.M(18.0f), (x - pm.M(8.0f)) - f4, f5 + l0.N + pm.M(18.0f), ((x + l0.M.getHeight()) + pm.M(8.0f)) - f4);
                } else {
                    int M6 = l0.r - pm.M(40.0f);
                    l0.r = M6;
                    fac facVar = z77Var.k;
                    if (facVar != null && (facVar.action instanceof hdc)) {
                        l0.r = M6 - pm.M(8.0f);
                    }
                }
                if (l0.W != null) {
                    int measuredWidth = s82Var.getMeasuredWidth() << (s82Var.getMeasuredHeight() + 16);
                    l0.W.a.set(rectF);
                    l0.W.b.set(rectF);
                    if (l0.X != measuredWidth) {
                        l0.X = measuredWidth;
                        l0.W.f();
                    }
                }
                if (l0.j) {
                    l0.p = 0;
                    int M7 = pm.M(f);
                    if (t > 0) {
                        M7 = (M7 << 1) + t;
                    }
                    l0.p = M7;
                    StaticLayout staticLayout = l0.B;
                    if (staticLayout != null) {
                        M7 = dd8.v(10.0f, staticLayout.getHeight(), M7);
                        l0.p = M7;
                    }
                    if (l0.A != null) {
                        M7 += pm.M(15.0f);
                        l0.p = M7;
                    }
                    int i3 = M7 + height2;
                    l0.p = i3;
                    float f6 = (l0.n - l0.N) / 2.0f;
                    if (l0.M != null) {
                        l0.q = pm.M(7.0f) + i3;
                        rectF.set(f6 - pm.M(18.0f), l0.q, f6 + l0.N + pm.M(18.0f), l0.M.getHeight() + l0.q + (pm.M(8.0f) << 1));
                        l0.p = (int) (rectF.height() + pm.M(f2) + l0.p);
                    } else if (l0.L()) {
                        rectF.set(f6 - pm.M(18.0f), l0.q, f6 + l0.N + pm.M(18.0f), pm.M(17.0f) + l0.q + (pm.M(8.0f) << 1));
                        l0.p = pm.M(17.0f) + l0.p;
                    }
                    l0.p = pm.M(15.0f) + l0.p;
                }
                rectF.inset(pm.M(5.0f), pm.M(1.0f));
            }
            f3 = 12.0f;
            if (l0.A != null) {
            }
            l0.r -= pm.M(z ? 14.0f : 0.0f);
            int M52 = pm.M(14.0f) + pm.M(f3) + textHeight + l0.n + l0.r;
            if (l0.M == null) {
            }
            if (l0.W != null) {
            }
            if (l0.j) {
            }
            rectF.inset(pm.M(5.0f), pm.M(1.0f));
        }
        return super.X();
    }

    @Override // t82, wl1
    public final boolean Y(MotionEvent motionEvent, boolean z) {
        d61 l0 = l0();
        if (!z || l0 == null) {
            return false;
        }
        return l0.g((((float) this.M) / 2.0f) + this.C0, this.D0 + ((float) getPaddingTop()), motionEvent);
    }

    @Override // wl1
    public final void a0() {
        d61 l0 = l0();
        if (l0 != null) {
            z77 z77Var = l0.i;
            int z = c50.z(64.0f, (pm.q.y - a.getCurrentActionBarHeight()) - pm.m, (int) (pm.S1() ? pm.S0() * 0.6f : (pm.q.x * 0.62f) - pm.M(34.0f)));
            l0.n = z;
            int w = (int) (l0.w(z77Var) * z);
            l0.n = w;
            l0.o = w - pm.M(106.0f);
            l0.T(z77Var);
            l0.e.o0(l0.u());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.H0) {
            return super.drawChild(canvas, view, j);
        }
        float a = this.e.a(0.02f);
        canvas.save();
        canvas.scale(a, a, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // wl1
    public final boolean g0() {
        d61 l0 = l0();
        return l0 != null && l0.S();
    }

    @Override // t82, wl1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    public a61 getBounce() {
        return this.e;
    }

    @Override // t82, wl1, yn5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // t82, wl1
    public r77 getCurrentPosition() {
        return null;
    }

    public Paint getDimPaint() {
        if (this.q0 > 0.0f) {
            return this.r0;
        }
        return null;
    }

    @Override // t82, wl1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // wl1
    public ImageReceiver getPhotoImage() {
        return this.J0;
    }

    @Override // t82, wl1, yn5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // t82
    public final q8 i0(z77 z77Var, boolean z) {
        d61 d61Var = this.I0;
        if (d61Var != null) {
            return d61Var;
        }
        d61 k0 = k0();
        this.I0 = k0;
        return k0;
    }

    @Override // t82
    public final void j0() {
        super.j0();
        d61 l0 = l0();
        if (l0 != null) {
            float f = this.C0;
            float f2 = this.D0;
            l0.k = f;
            l0.l = f2;
        }
    }

    public abstract d61 k0();

    public final d61 l0() {
        if (this.B0 != null) {
            return this.I0;
        }
        return null;
    }

    @Override // t82, wl1, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J0.H();
    }

    @Override // t82, wl1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J0.J();
        this.L0.g();
    }

    @Override // wl1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        d61 l0 = l0();
        if (l0 != null) {
            j0();
            RectF rectF = l0.t;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = getPaddingTop() + this.D0;
            this.H0.layout((int) (rectF.left + f), (int) (rectF.top + paddingTop), (int) (rectF.right + f), (int) (rectF.bottom + paddingTop));
        }
    }

    @Override // t82, wl1
    public final void t(z77 z77Var, boolean z, boolean z2) {
        ImageReceiver imageReceiver = this.J0;
        imageReceiver.M(0);
        imageReceiver.e();
        super.t(z77Var, z, z2);
        d61 l0 = l0();
        this.H0.setVisibility(l0 != null ? 0 : 8);
        if (l0 == null) {
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            imageReceiver.e0(null);
            return;
        }
        if (l0.i != z77Var) {
            l0.a0 = null;
        }
        l0.i = z77Var;
        l0.j = l0.F(z77Var);
        l0.f0 = false;
        c61 c61Var = l0.H;
        if (c61Var != null && z2) {
            pn.release(c61Var.i.a, c61Var.h);
            l0.H = null;
            l0.C = false;
        }
        l0.P(z77Var, z2);
    }

    @Override // wl1
    public final void u(CharSequence charSequence) {
        d61 l0 = l0();
        if (l0 != null) {
            l0.l(charSequence);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        d61 d61Var = this.I0;
        return (d61Var != null && d61Var.U(drawable)) || super.verifyDrawable(drawable);
    }
}
