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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class hb2 extends ib2 {
    public final View H0;
    public y61 I0;
    public final ImageReceiver J0;
    public final ld0 K0;
    public final job L0;

    public hb2(f6c f6cVar, Context context, boolean z) {
        super(f6cVar, context, z);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.J0 = imageReceiver;
        this.K0 = new ld0((f6c) null);
        job jobVar = new job(null, false);
        this.L0 = jobVar;
        imageReceiver.p0(cm.u / 2);
        jobVar.a = false;
        View view = new View(context);
        this.H0 = view;
        view.setBackground(j6c.c0(j6c.p1(0.1f, -16777216), 7, cm.M(16.0f)));
        view.setVisibility(8);
        addView(view);
    }

    @Override // hn1
    public final void J(Canvas canvas) {
        super.J(canvas);
        y61 m0 = m0();
        if (m0 != null) {
            k0();
            canvas.save();
            canvas.translate((this.M / 2.0f) + this.C0, getPaddingTop() + this.D0);
            m0.o(canvas);
            canvas.restore();
        }
    }

    @Override // hn1
    public final boolean U() {
        y61 m0 = m0();
        return (m0 == null || m0.M == null) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0203  */
    @Override // ib2, hn1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int Y() {
        float M;
        float f;
        float f2;
        float M2;
        float f3;
        y61 m0 = m0();
        if (m0 != null) {
            int textY = getTextY();
            int textHeight = getTextHeight();
            hb2 hb2Var = m0.a;
            RectF rectF = m0.t;
            m0.m = textY;
            ug7 ug7Var = m0.i;
            boolean z = ug7Var.D == 25;
            int t = m0.t(ug7Var);
            int i = textY + textHeight;
            float f4 = m0.f(i);
            if (m0.j) {
                int M3 = cm.M(4.0f) + i;
                int M4 = cm.M(16.0f);
                if (t > 0) {
                    M4 = (M4 << 1) + t;
                }
                int i2 = M3 + M4;
                x61 x61Var = m0.H;
                M = i2 + (x61Var == null ? 0 : cm.M(4.0f) + x61Var.d.getHeight());
            } else {
                M = (m0.H == null ? 0 : cm.M(4.0f) + r1.d.getHeight()) + (m0.n * 0.075f) + i + t + cm.M(4.0f);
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
                M2 = height + cm.M(z ? 6.0f : 0.0f);
                if (m0.B != null) {
                    M2 += cm.M(9.0f) + r11.getHeight();
                }
                if (m0.A != null) {
                    M2 += cm.M(24.0f);
                }
            } else {
                f = 16.0f;
                f2 = 4.0f;
                M2 = M - cm.M(12.0f);
                m0.r -= cm.M(30.0f);
            }
            x61 x61Var2 = m0.H;
            int height2 = x61Var2 == null ? 0 : x61Var2.d.getHeight();
            if (m0.H == null) {
                m0.r = 0;
            } else if (m0.B != null) {
                m0.r = le9.w(10.0f, height2, m0.r);
            } else {
                if (ug7Var.D == 18 || ug7Var.w4()) {
                    f3 = 12.0f;
                    m0.r = fr1.h(m0.M == null ? 0.0f : 10.0f, height2, m0.r);
                } else {
                    if (ug7Var.D == 30) {
                        m0.r = fr1.h(20.0f, height2, m0.r);
                    } else if (m0.D) {
                        m0.r += height2;
                    } else if (m0.H.d.getLineCount() > 2) {
                        f3 = 12.0f;
                        m0.r = ((m0.H.d.getLineCount() * (m0.H.d.getLineBottom(0) - m0.H.d.getLineTop(0))) - 2) + m0.r;
                    }
                    f3 = 12.0f;
                }
                if (m0.A != null) {
                    m0.r = cm.M(24.0f) + m0.r;
                }
                m0.r -= cm.M(z ? 14.0f : 0.0f);
                int M5 = cm.M(14.0f) + cm.M(f3) + textHeight + m0.n + m0.r;
                if (m0.M == null) {
                    float x = fr1.x((M5 - M2) - r6.getHeight(), cm.M(8.0f), 2.0f, M2);
                    if (ug7Var.w4()) {
                        x += cm.M(f2);
                    }
                    float f5 = (m0.n - m0.N) / 2.0f;
                    rectF.set(f5 - cm.M(18.0f), (x - cm.M(8.0f)) - f4, f5 + m0.N + cm.M(18.0f), ((x + m0.M.getHeight()) + cm.M(8.0f)) - f4);
                } else {
                    int M6 = m0.r - cm.M(40.0f);
                    m0.r = M6;
                    TLRPC.Message message = ug7Var.k;
                    if (message != null && (message.action instanceof TLRPC.TL_messageActionStarGift)) {
                        m0.r = M6 - cm.M(8.0f);
                    }
                }
                if (m0.W != null) {
                    int measuredWidth = hb2Var.getMeasuredWidth() << (hb2Var.getMeasuredHeight() + 16);
                    m0.W.a.set(rectF);
                    m0.W.b.set(rectF);
                    if (m0.X != measuredWidth) {
                        m0.X = measuredWidth;
                        m0.W.f();
                    }
                }
                if (m0.j) {
                    m0.p = 0;
                    int M7 = cm.M(f);
                    if (t > 0) {
                        M7 = (M7 << 1) + t;
                    }
                    m0.p = M7;
                    StaticLayout staticLayout = m0.B;
                    if (staticLayout != null) {
                        M7 = le9.w(10.0f, staticLayout.getHeight(), M7);
                        m0.p = M7;
                    }
                    if (m0.A != null) {
                        M7 += cm.M(15.0f);
                        m0.p = M7;
                    }
                    int i3 = M7 + height2;
                    m0.p = i3;
                    float f6 = (m0.n - m0.N) / 2.0f;
                    if (m0.M != null) {
                        m0.q = cm.M(7.0f) + i3;
                        rectF.set(f6 - cm.M(18.0f), m0.q, f6 + m0.N + cm.M(18.0f), m0.M.getHeight() + m0.q + (cm.M(8.0f) << 1));
                        m0.p = (int) (rectF.height() + cm.M(f2) + m0.p);
                    } else if (m0.L()) {
                        rectF.set(f6 - cm.M(18.0f), m0.q, f6 + m0.N + cm.M(18.0f), cm.M(17.0f) + m0.q + (cm.M(8.0f) << 1));
                        m0.p = cm.M(17.0f) + m0.p;
                    }
                    m0.p = cm.M(15.0f) + m0.p;
                }
                rectF.inset(cm.M(5.0f), cm.M(1.0f));
            }
            f3 = 12.0f;
            if (m0.A != null) {
            }
            m0.r -= cm.M(z ? 14.0f : 0.0f);
            int M52 = cm.M(14.0f) + cm.M(f3) + textHeight + m0.n + m0.r;
            if (m0.M == null) {
            }
            if (m0.W != null) {
            }
            if (m0.j) {
            }
            rectF.inset(cm.M(5.0f), cm.M(1.0f));
        }
        return super.Y();
    }

    @Override // ib2, hn1
    public final boolean Z(MotionEvent motionEvent, boolean z) {
        y61 m0 = m0();
        if (!z || m0 == null) {
            return false;
        }
        return m0.g((((float) this.M) / 2.0f) + this.C0, this.D0 + ((float) getPaddingTop()), motionEvent);
    }

    @Override // hn1
    public final void b0() {
        y61 m0 = m0();
        if (m0 != null) {
            ug7 ug7Var = m0.i;
            int z = y40.z(64.0f, (cm.q.y - a.getCurrentActionBarHeight()) - cm.m, (int) (cm.R1() ? cm.R0() * 0.6f : (cm.q.x * 0.62f) - cm.M(34.0f)));
            m0.n = z;
            int w = (int) (m0.w(ug7Var) * z);
            m0.n = w;
            m0.o = w - cm.M(106.0f);
            m0.T(ug7Var);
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

    @Override // ib2, hn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    public v61 getBounce() {
        return this.e;
    }

    @Override // ib2, hn1, tv5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // ib2, hn1
    public mg7 getCurrentPosition() {
        return null;
    }

    public Paint getDimPaint() {
        if (this.q0 > 0.0f) {
            return this.r0;
        }
        return null;
    }

    @Override // ib2, hn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // hn1
    public ImageReceiver getPhotoImage() {
        return this.J0;
    }

    @Override // ib2, hn1, tv5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // hn1
    public final boolean h0() {
        y61 m0 = m0();
        return m0 != null && m0.S();
    }

    @Override // ib2
    public final q8 j0(ug7 ug7Var, boolean z) {
        y61 y61Var = this.I0;
        if (y61Var != null) {
            return y61Var;
        }
        y61 l0 = l0();
        this.I0 = l0;
        return l0;
    }

    @Override // ib2
    public final void k0() {
        super.k0();
        y61 m0 = m0();
        if (m0 != null) {
            float f = this.C0;
            float f2 = this.D0;
            m0.k = f;
            m0.l = f2;
        }
    }

    public abstract y61 l0();

    public final y61 m0() {
        if (this.B0 != null) {
            return this.I0;
        }
        return null;
    }

    @Override // ib2, hn1, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J0.H();
    }

    @Override // ib2, hn1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J0.J();
        this.L0.g();
    }

    @Override // hn1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        y61 m0 = m0();
        if (m0 != null) {
            k0();
            RectF rectF = m0.t;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = getPaddingTop() + this.D0;
            this.H0.layout((int) (rectF.left + f), (int) (rectF.top + paddingTop), (int) (rectF.right + f), (int) (rectF.bottom + paddingTop));
        }
    }

    @Override // ib2, hn1
    public final void v(ug7 ug7Var, boolean z, boolean z2) {
        ImageReceiver imageReceiver = this.J0;
        imageReceiver.M(0);
        imageReceiver.e();
        super.v(ug7Var, z, z2);
        y61 m0 = m0();
        this.H0.setVisibility(m0 != null ? 0 : 8);
        if (m0 == null) {
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            imageReceiver.f0(null);
            return;
        }
        if (m0.i != ug7Var) {
            m0.a0 = null;
        }
        m0.i = ug7Var;
        m0.j = m0.F(ug7Var);
        m0.f0 = false;
        x61 x61Var = m0.H;
        if (x61Var != null && z2) {
            cn.release(x61Var.i.a, x61Var.h);
            m0.H = null;
            m0.C = false;
        }
        m0.P(ug7Var, z2);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        y61 y61Var = this.I0;
        return (y61Var != null && y61Var.U(drawable)) || super.verifyDrawable(drawable);
    }

    @Override // hn1
    public final void w(CharSequence charSequence) {
        y61 m0 = m0();
        if (m0 != null) {
            m0.l(charSequence);
        }
    }
}
