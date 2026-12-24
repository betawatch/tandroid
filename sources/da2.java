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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class da2 extends ea2 {
    public final View E0;
    public e61 F0;
    public final ImageReceiver G0;
    public final ad0 H0;
    public final lib I0;

    public da2(k0c k0cVar, Context context, boolean z) {
        super(k0cVar, context, z);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.G0 = imageReceiver;
        this.H0 = new ad0((k0c) null);
        lib libVar = new lib(null, false);
        this.I0 = libVar;
        imageReceiver.o0(bm.u / 2);
        libVar.a = false;
        View view = new View(context);
        this.E0 = view;
        view.setBackground(p0c.d0(p0c.p1(0.1f, -16777216), 7, bm.M(16.0f)));
        view.setVisibility(8);
        addView(view);
    }

    @Override // im1
    public final void K(Canvas canvas) {
        super.K(canvas);
        e61 m0 = m0();
        if (m0 != null) {
            k0();
            canvas.save();
            canvas.translate((this.J / 2.0f) + this.z0, getPaddingTop() + this.A0);
            m0.o(canvas);
            canvas.restore();
        }
    }

    @Override // im1
    public final boolean U() {
        e61 m0 = m0();
        return (m0 == null || m0.M == null) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0203  */
    @Override // ea2, im1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int Y() {
        float M;
        float f;
        float f2;
        float M2;
        float f3;
        e61 m0 = m0();
        if (m0 != null) {
            int textY = getTextY();
            int textHeight = getTextHeight();
            da2 da2Var = m0.a;
            RectF rectF = m0.t;
            m0.m = textY;
            fc7 fc7Var = m0.i;
            boolean z = fc7Var.D == 25;
            int t = m0.t(fc7Var);
            int i = textY + textHeight;
            float f4 = m0.f(i);
            if (m0.j) {
                int M3 = bm.M(4.0f) + i;
                int M4 = bm.M(16.0f);
                if (t > 0) {
                    M4 = (M4 << 1) + t;
                }
                int i2 = M3 + M4;
                d61 d61Var = m0.H;
                M = i2 + (d61Var == null ? 0 : bm.M(4.0f) + d61Var.d.getHeight());
            } else {
                M = (m0.H == null ? 0 : bm.M(4.0f) + r1.d.getHeight()) + (m0.n * 0.075f) + i + t + bm.M(4.0f);
            }
            m0.r = 0;
            if (m0.y != null) {
                float height = M + r11.getHeight();
                if (m0.y.getLineCount() > 1) {
                    f = 16.0f;
                    f2 = 4.0f;
                    m0.r = (m0.y.getHeight() - m0.y.getLineTop(1)) + m0.r;
                } else {
                    f = 16.0f;
                    f2 = 4.0f;
                }
                M2 = height + bm.M(z ? 6.0f : 0.0f);
                if (m0.B != null) {
                    M2 += bm.M(9.0f) + r11.getHeight();
                }
                if (m0.A != null) {
                    M2 += bm.M(24.0f);
                }
            } else {
                f = 16.0f;
                f2 = 4.0f;
                M2 = M - bm.M(12.0f);
                m0.r -= bm.M(30.0f);
            }
            d61 d61Var2 = m0.H;
            int height2 = d61Var2 == null ? 0 : d61Var2.d.getHeight();
            if (m0.H == null) {
                m0.r = 0;
            } else if (m0.B != null) {
                m0.r = nu9.w(10.0f, height2, m0.r);
            } else {
                if (fc7Var.D == 18 || fc7Var.B4()) {
                    f3 = 12.0f;
                    m0.r = xr1.k(m0.M == null ? 0.0f : 10.0f, height2, m0.r);
                } else {
                    if (fc7Var.D == 30) {
                        m0.r = xr1.k(20.0f, height2, m0.r);
                    } else if (m0.D) {
                        m0.r += height2;
                    } else if (m0.H.d.getLineCount() > 2) {
                        f3 = 12.0f;
                        m0.r = ((m0.H.d.getLineCount() * (m0.H.d.getLineBottom(0) - m0.H.d.getLineTop(0))) - 2) + m0.r;
                    }
                    f3 = 12.0f;
                }
                if (m0.A != null) {
                    m0.r = bm.M(24.0f) + m0.r;
                }
                m0.r -= bm.M(z ? 14.0f : 0.0f);
                int M5 = bm.M(14.0f) + bm.M(f3) + textHeight + m0.n + m0.r;
                if (m0.M == null) {
                    float y = xr1.y((M5 - M2) - r6.getHeight(), bm.M(8.0f), 2.0f, M2);
                    if (fc7Var.B4()) {
                        y += bm.M(f2);
                    }
                    float f5 = (m0.n - m0.N) / 2.0f;
                    rectF.set(f5 - bm.M(18.0f), (y - bm.M(8.0f)) - f4, f5 + m0.N + bm.M(18.0f), ((y + m0.M.getHeight()) + bm.M(8.0f)) - f4);
                } else {
                    int M6 = m0.r - bm.M(40.0f);
                    m0.r = M6;
                    TLRPC.Message message = fc7Var.k;
                    if (message != null && (message.action instanceof TLRPC.TL_messageActionStarGift)) {
                        m0.r = M6 - bm.M(8.0f);
                    }
                }
                if (m0.W != null) {
                    int measuredWidth = da2Var.getMeasuredWidth() << (da2Var.getMeasuredHeight() + 16);
                    m0.W.a.set(rectF);
                    m0.W.b.set(rectF);
                    if (m0.X != measuredWidth) {
                        m0.X = measuredWidth;
                        m0.W.f();
                    }
                }
                if (m0.j) {
                    m0.p = 0;
                    int M7 = bm.M(f);
                    if (t > 0) {
                        M7 = (M7 << 1) + t;
                    }
                    m0.p = M7;
                    StaticLayout staticLayout = m0.B;
                    if (staticLayout != null) {
                        M7 = nu9.w(10.0f, staticLayout.getHeight(), M7);
                        m0.p = M7;
                    }
                    if (m0.A != null) {
                        M7 += bm.M(15.0f);
                        m0.p = M7;
                    }
                    int i3 = M7 + height2;
                    m0.p = i3;
                    float f6 = (m0.n - m0.N) / 2.0f;
                    if (m0.M != null) {
                        m0.q = bm.M(7.0f) + i3;
                        rectF.set(f6 - bm.M(18.0f), m0.q, f6 + m0.N + bm.M(18.0f), m0.M.getHeight() + m0.q + (bm.M(8.0f) << 1));
                        m0.p = (int) (rectF.height() + bm.M(f2) + m0.p);
                    } else if (m0.L()) {
                        rectF.set(f6 - bm.M(18.0f), m0.q, f6 + m0.N + bm.M(18.0f), bm.M(17.0f) + m0.q + (bm.M(8.0f) << 1));
                        m0.p = bm.M(17.0f) + m0.p;
                    }
                    m0.p = bm.M(15.0f) + m0.p;
                }
                rectF.inset(bm.M(5.0f), bm.M(1.0f));
            }
            f3 = 12.0f;
            if (m0.A != null) {
            }
            m0.r -= bm.M(z ? 14.0f : 0.0f);
            int M52 = bm.M(14.0f) + bm.M(f3) + textHeight + m0.n + m0.r;
            if (m0.M == null) {
            }
            if (m0.W != null) {
            }
            if (m0.j) {
            }
            rectF.inset(bm.M(5.0f), bm.M(1.0f));
        }
        return super.Y();
    }

    @Override // ea2, im1
    public final boolean Z(MotionEvent motionEvent, boolean z) {
        e61 m0 = m0();
        if (!z || m0 == null) {
            return false;
        }
        return m0.g((((float) this.J) / 2.0f) + this.z0, this.A0 + ((float) getPaddingTop()), motionEvent);
    }

    @Override // im1
    public final void b0() {
        e61 m0 = m0();
        if (m0 != null) {
            fc7 fc7Var = m0.i;
            int z = o40.z(64.0f, (bm.q.y - a.getCurrentActionBarHeight()) - bm.m, (int) (bm.S1() ? bm.S0() * 0.6f : (bm.q.x * 0.62f) - bm.M(34.0f)));
            m0.n = z;
            int w = (int) (m0.w(fc7Var) * z);
            m0.n = w;
            m0.o = w - bm.M(106.0f);
            m0.T(fc7Var);
            m0.e.o0(m0.u());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.E0) {
            return super.drawChild(canvas, view, j);
        }
        float a = this.e.a(0.02f);
        canvas.save();
        canvas.scale(a, a, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // ea2, im1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    public b61 getBounce() {
        return this.e;
    }

    @Override // ea2, im1, mr5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // ea2, im1
    public xb7 getCurrentPosition() {
        return null;
    }

    public Paint getDimPaint() {
        if (this.n0 > 0.0f) {
            return this.o0;
        }
        return null;
    }

    @Override // ea2, im1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // im1
    public ImageReceiver getPhotoImage() {
        return this.G0;
    }

    @Override // ea2, im1, mr5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // im1
    public final boolean h0() {
        e61 m0 = m0();
        return m0 != null && m0.S();
    }

    @Override // ea2
    public final q8 j0(fc7 fc7Var, boolean z) {
        e61 e61Var = this.F0;
        if (e61Var != null) {
            return e61Var;
        }
        e61 l0 = l0();
        this.F0 = l0;
        return l0;
    }

    @Override // ea2
    public final void k0() {
        super.k0();
        e61 m0 = m0();
        if (m0 != null) {
            float f = this.z0;
            float f2 = this.A0;
            m0.k = f;
            m0.l = f2;
        }
    }

    public abstract e61 l0();

    public final e61 m0() {
        if (this.y0 != null) {
            return this.F0;
        }
        return null;
    }

    @Override // ea2, im1, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G0.H();
    }

    @Override // ea2, im1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G0.J();
        this.I0.g();
    }

    @Override // im1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        e61 m0 = m0();
        if (m0 != null) {
            k0();
            RectF rectF = m0.t;
            float f = (this.J / 2.0f) + this.z0;
            float paddingTop = getPaddingTop() + this.A0;
            this.E0.layout((int) (rectF.left + f), (int) (rectF.top + paddingTop), (int) (rectF.right + f), (int) (rectF.bottom + paddingTop));
        }
    }

    @Override // ea2, im1
    public final void u(fc7 fc7Var, boolean z, boolean z2) {
        ImageReceiver imageReceiver = this.G0;
        imageReceiver.M(0);
        imageReceiver.e();
        super.u(fc7Var, z, z2);
        e61 m0 = m0();
        this.E0.setVisibility(m0 != null ? 0 : 8);
        if (m0 == null) {
            imageReceiver.v0 = true;
            imageReceiver.h1 = null;
            imageReceiver.e0(null);
            return;
        }
        if (m0.i != fc7Var) {
            m0.a0 = null;
        }
        m0.i = fc7Var;
        m0.j = m0.F(fc7Var);
        m0.f0 = false;
        d61 d61Var = m0.H;
        if (d61Var != null && z2) {
            bn.release(d61Var.i.a, d61Var.h);
            m0.H = null;
            m0.C = false;
        }
        m0.P(fc7Var, z2);
    }

    @Override // im1
    public final void v(CharSequence charSequence) {
        e61 m0 = m0();
        if (m0 != null) {
            m0.l(charSequence);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        e61 e61Var = this.F0;
        return (e61Var != null && e61Var.U(drawable)) || super.verifyDrawable(drawable);
    }
}
