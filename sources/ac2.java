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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class ac2 extends bc2 {
    public final View H0;
    public s71 I0;
    public final ImageReceiver J0;
    public final je0 K0;
    public final aqb L0;

    public ac2(krd krdVar, Context context, boolean z) {
        super(krdVar, context, z);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.J0 = imageReceiver;
        this.K0 = new je0((krd) null);
        aqb aqbVar = new aqb(null, false);
        this.L0 = aqbVar;
        imageReceiver.p0(an.u / 2);
        aqbVar.a = false;
        View view = new View(context);
        this.H0 = view;
        view.setBackground(ord.d0(ord.q1(0.1f, -16777216), 7, an.M(16.0f)));
        view.setVisibility(8);
        addView(view);
    }

    @Override // zn1
    public final void G(Canvas canvas) {
        super.G(canvas);
        s71 m0 = m0();
        if (m0 != null) {
            k0();
            canvas.save();
            canvas.translate((this.M / 2.0f) + this.C0, getPaddingTop() + this.D0);
            m0.o(canvas);
            canvas.restore();
        }
    }

    @Override // zn1
    public final boolean R() {
        s71 m0 = m0();
        return (m0 == null || m0.M == null) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0203  */
    @Override // bc2, zn1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int W() {
        float M;
        float f;
        float f2;
        float M2;
        float f3;
        s71 m0 = m0();
        if (m0 != null) {
            int textY = getTextY();
            int textHeight = getTextHeight();
            ac2 ac2Var = m0.a;
            RectF rectF = m0.t;
            m0.m = textY;
            vh7 vh7Var = m0.i;
            boolean z = vh7Var.D == 25;
            int t = m0.t(vh7Var);
            int i = textY + textHeight;
            float f4 = m0.f(i);
            if (m0.j) {
                int M3 = an.M(4.0f) + i;
                int M4 = an.M(16.0f);
                if (t > 0) {
                    M4 = (M4 << 1) + t;
                }
                int i2 = M3 + M4;
                r71 r71Var = m0.H;
                M = i2 + (r71Var == null ? 0 : an.M(4.0f) + r71Var.d.getHeight());
            } else {
                M = (m0.H == null ? 0 : an.M(4.0f) + r1.d.getHeight()) + (m0.n * 0.075f) + i + t + an.M(4.0f);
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
                M2 = height + an.M(z ? 6.0f : 0.0f);
                if (m0.B != null) {
                    M2 += an.M(9.0f) + r11.getHeight();
                }
                if (m0.A != null) {
                    M2 += an.M(24.0f);
                }
            } else {
                f = 16.0f;
                f2 = 4.0f;
                M2 = M - an.M(12.0f);
                m0.r -= an.M(30.0f);
            }
            r71 r71Var2 = m0.H;
            int height2 = r71Var2 == null ? 0 : r71Var2.d.getHeight();
            if (m0.H == null) {
                m0.r = 0;
            } else if (m0.B != null) {
                m0.r = de9.v(10.0f, height2, m0.r);
            } else {
                if (vh7Var.D == 18 || vh7Var.D4()) {
                    f3 = 12.0f;
                    m0.r = xr1.h(m0.M == null ? 0.0f : 10.0f, height2, m0.r);
                } else {
                    if (vh7Var.D == 30) {
                        m0.r = xr1.h(20.0f, height2, m0.r);
                    } else if (m0.D) {
                        m0.r += height2;
                    } else if (m0.H.d.getLineCount() > 2) {
                        f3 = 12.0f;
                        m0.r = ((m0.H.d.getLineCount() * (m0.H.d.getLineBottom(0) - m0.H.d.getLineTop(0))) - 2) + m0.r;
                    }
                    f3 = 12.0f;
                }
                if (m0.A != null) {
                    m0.r = an.M(24.0f) + m0.r;
                }
                m0.r -= an.M(z ? 14.0f : 0.0f);
                int M5 = an.M(14.0f) + an.M(f3) + textHeight + m0.n + m0.r;
                if (m0.M == null) {
                    float x = xr1.x((M5 - M2) - r6.getHeight(), an.M(8.0f), 2.0f, M2);
                    if (vh7Var.D4()) {
                        x += an.M(f2);
                    }
                    float f5 = (m0.n - m0.N) / 2.0f;
                    rectF.set(f5 - an.M(18.0f), (x - an.M(8.0f)) - f4, f5 + m0.N + an.M(18.0f), ((x + m0.M.getHeight()) + an.M(8.0f)) - f4);
                } else {
                    int M6 = m0.r - an.M(40.0f);
                    m0.r = M6;
                    TLRPC.Message message = vh7Var.k;
                    if (message != null && (message.action instanceof TLRPC.TL_messageActionStarGift)) {
                        m0.r = M6 - an.M(8.0f);
                    }
                }
                if (m0.W != null) {
                    int measuredWidth = ac2Var.getMeasuredWidth() << (ac2Var.getMeasuredHeight() + 16);
                    m0.W.a.set(rectF);
                    m0.W.b.set(rectF);
                    if (m0.X != measuredWidth) {
                        m0.X = measuredWidth;
                        m0.W.f();
                    }
                }
                if (m0.j) {
                    m0.p = 0;
                    int M7 = an.M(f);
                    if (t > 0) {
                        M7 = (M7 << 1) + t;
                    }
                    m0.p = M7;
                    StaticLayout staticLayout = m0.B;
                    if (staticLayout != null) {
                        M7 = de9.v(10.0f, staticLayout.getHeight(), M7);
                        m0.p = M7;
                    }
                    if (m0.A != null) {
                        M7 += an.M(15.0f);
                        m0.p = M7;
                    }
                    int i3 = M7 + height2;
                    m0.p = i3;
                    float f6 = (m0.n - m0.N) / 2.0f;
                    if (m0.M != null) {
                        m0.q = an.M(7.0f) + i3;
                        rectF.set(f6 - an.M(18.0f), m0.q, f6 + m0.N + an.M(18.0f), m0.M.getHeight() + m0.q + (an.M(8.0f) << 1));
                        m0.p = (int) (rectF.height() + an.M(f2) + m0.p);
                    } else if (m0.L()) {
                        rectF.set(f6 - an.M(18.0f), m0.q, f6 + m0.N + an.M(18.0f), an.M(17.0f) + m0.q + (an.M(8.0f) << 1));
                        m0.p = an.M(17.0f) + m0.p;
                    }
                    m0.p = an.M(15.0f) + m0.p;
                }
                rectF.inset(an.M(5.0f), an.M(1.0f));
            }
            f3 = 12.0f;
            if (m0.A != null) {
            }
            m0.r -= an.M(z ? 14.0f : 0.0f);
            int M52 = an.M(14.0f) + an.M(f3) + textHeight + m0.n + m0.r;
            if (m0.M == null) {
            }
            if (m0.W != null) {
            }
            if (m0.j) {
            }
            rectF.inset(an.M(5.0f), an.M(1.0f));
        }
        return super.W();
    }

    @Override // bc2, zn1
    public final boolean X(MotionEvent motionEvent, boolean z) {
        s71 m0 = m0();
        if (!z || m0 == null) {
            return false;
        }
        return m0.g((((float) this.M) / 2.0f) + this.C0, this.D0 + ((float) getPaddingTop()), motionEvent);
    }

    @Override // zn1
    public final void a0() {
        s71 m0 = m0();
        if (m0 != null) {
            vh7 vh7Var = m0.i;
            int z = w50.z(64.0f, (an.q.y - a.getCurrentActionBarHeight()) - an.m, (int) (an.S1() ? an.S0() * 0.6f : (an.q.x * 0.62f) - an.M(34.0f)));
            m0.n = z;
            int w = (int) (m0.w(vh7Var) * z);
            m0.n = w;
            m0.o = w - an.M(106.0f);
            m0.T(vh7Var);
            m0.e.p0(m0.u());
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

    @Override // bc2, zn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    public p71 getBounce() {
        return this.e;
    }

    @Override // bc2, zn1, rw5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // bc2, zn1
    public nh7 getCurrentPosition() {
        return null;
    }

    public Paint getDimPaint() {
        if (this.q0 > 0.0f) {
            return this.r0;
        }
        return null;
    }

    @Override // bc2, zn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // zn1
    public ImageReceiver getPhotoImage() {
        return this.J0;
    }

    @Override // bc2, zn1, rw5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // zn1
    public final boolean h0() {
        s71 m0 = m0();
        return m0 != null && m0.S();
    }

    @Override // bc2
    public final q8 j0(vh7 vh7Var, boolean z) {
        s71 s71Var = this.I0;
        if (s71Var != null) {
            return s71Var;
        }
        s71 l0 = l0();
        this.I0 = l0;
        return l0;
    }

    @Override // bc2
    public final void k0() {
        super.k0();
        s71 m0 = m0();
        if (m0 != null) {
            float f = this.C0;
            float f2 = this.D0;
            m0.k = f;
            m0.l = f2;
        }
    }

    public abstract s71 l0();

    public final s71 m0() {
        if (this.B0 != null) {
            return this.I0;
        }
        return null;
    }

    @Override // bc2, zn1, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J0.H();
    }

    @Override // bc2, zn1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J0.J();
        this.L0.g();
    }

    @Override // zn1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        s71 m0 = m0();
        if (m0 != null) {
            k0();
            RectF rectF = m0.t;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = getPaddingTop() + this.D0;
            this.H0.layout((int) (rectF.left + f), (int) (rectF.top + paddingTop), (int) (rectF.right + f), (int) (rectF.bottom + paddingTop));
        }
    }

    @Override // bc2, zn1
    public final void r(vh7 vh7Var, boolean z, boolean z2) {
        ImageReceiver imageReceiver = this.J0;
        imageReceiver.M(0);
        imageReceiver.e();
        super.r(vh7Var, z, z2);
        s71 m0 = m0();
        this.H0.setVisibility(m0 != null ? 0 : 8);
        if (m0 == null) {
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            imageReceiver.f0(null);
            return;
        }
        if (m0.i != vh7Var) {
            m0.a0 = null;
        }
        m0.i = vh7Var;
        m0.j = m0.F(vh7Var);
        m0.f0 = false;
        r71 r71Var = m0.H;
        if (r71Var != null && z2) {
            ao.release(r71Var.i.a, r71Var.h);
            m0.H = null;
            m0.C = false;
        }
        m0.P(vh7Var, z2);
    }

    @Override // zn1
    public final void s(CharSequence charSequence) {
        s71 m0 = m0();
        if (m0 != null) {
            m0.l(charSequence);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        s71 s71Var = this.I0;
        return (s71Var != null && s71Var.U(drawable)) || super.verifyDrawable(drawable);
    }
}
