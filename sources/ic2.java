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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class ic2 extends jc2 {
    public final View H0;
    public y71 I0;
    public final ImageReceiver J0;
    public final le0 K0;
    public final hqb L0;

    public ic2(h8c h8cVar, Context context, boolean z) {
        super(h8cVar, context, z);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.J0 = imageReceiver;
        this.K0 = new le0((h8c) null);
        hqb hqbVar = new hqb(null, false);
        this.L0 = hqbVar;
        imageReceiver.p0(cn.u / 2);
        hqbVar.a = false;
        View view = new View(context);
        this.H0 = view;
        view.setBackground(l8c.d0(l8c.q1(0.1f, -16777216), 7, cn.M(16.0f)));
        view.setVisibility(8);
        addView(view);
    }

    @Override // fo1
    public final void I(Canvas canvas) {
        super.I(canvas);
        y71 l0 = l0();
        if (l0 != null) {
            j0();
            canvas.save();
            canvas.translate((this.M / 2.0f) + this.C0, getPaddingTop() + this.D0);
            l0.o(canvas);
            canvas.restore();
        }
    }

    @Override // fo1
    public final boolean R() {
        y71 l0 = l0();
        return (l0 == null || l0.M == null) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0203  */
    @Override // jc2, fo1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int W() {
        float M;
        float f;
        float f2;
        float M2;
        float f3;
        y71 l0 = l0();
        if (l0 != null) {
            int textY = getTextY();
            int textHeight = getTextHeight();
            ic2 ic2Var = l0.a;
            RectF rectF = l0.t;
            l0.m = textY;
            fi7 fi7Var = l0.i;
            boolean z = fi7Var.D == 25;
            int t = l0.t(fi7Var);
            int i = textY + textHeight;
            float f4 = l0.f(i);
            if (l0.j) {
                int M3 = cn.M(4.0f) + i;
                int M4 = cn.M(16.0f);
                if (t > 0) {
                    M4 = (M4 << 1) + t;
                }
                int i2 = M3 + M4;
                x71 x71Var = l0.H;
                M = i2 + (x71Var == null ? 0 : cn.M(4.0f) + x71Var.d.getHeight());
            } else {
                M = (l0.H == null ? 0 : cn.M(4.0f) + r1.d.getHeight()) + (l0.n * 0.075f) + i + t + cn.M(4.0f);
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
                M2 = height + cn.M(z ? 6.0f : 0.0f);
                if (l0.B != null) {
                    M2 += cn.M(9.0f) + r11.getHeight();
                }
                if (l0.A != null) {
                    M2 += cn.M(24.0f);
                }
            } else {
                f = 16.0f;
                f2 = 4.0f;
                M2 = M - cn.M(12.0f);
                l0.r -= cn.M(30.0f);
            }
            x71 x71Var2 = l0.H;
            int height2 = x71Var2 == null ? 0 : x71Var2.d.getHeight();
            if (l0.H == null) {
                l0.r = 0;
            } else if (l0.B != null) {
                l0.r = dg9.w(10.0f, height2, l0.r);
            } else {
                if (fi7Var.D == 18 || fi7Var.D4()) {
                    f3 = 12.0f;
                    l0.r = ds1.h(l0.M == null ? 0.0f : 10.0f, height2, l0.r);
                } else {
                    if (fi7Var.D == 30) {
                        l0.r = ds1.h(20.0f, height2, l0.r);
                    } else if (l0.D) {
                        l0.r += height2;
                    } else if (l0.H.d.getLineCount() > 2) {
                        f3 = 12.0f;
                        l0.r = ((l0.H.d.getLineCount() * (l0.H.d.getLineBottom(0) - l0.H.d.getLineTop(0))) - 2) + l0.r;
                    }
                    f3 = 12.0f;
                }
                if (l0.A != null) {
                    l0.r = cn.M(24.0f) + l0.r;
                }
                l0.r -= cn.M(z ? 14.0f : 0.0f);
                int M5 = cn.M(14.0f) + cn.M(f3) + textHeight + l0.n + l0.r;
                if (l0.M == null) {
                    float x = ds1.x((M5 - M2) - r6.getHeight(), cn.M(8.0f), 2.0f, M2);
                    if (fi7Var.D4()) {
                        x += cn.M(f2);
                    }
                    float f5 = (l0.n - l0.N) / 2.0f;
                    rectF.set(f5 - cn.M(18.0f), (x - cn.M(8.0f)) - f4, f5 + l0.N + cn.M(18.0f), ((x + l0.M.getHeight()) + cn.M(8.0f)) - f4);
                } else {
                    int M6 = l0.r - cn.M(40.0f);
                    l0.r = M6;
                    TLRPC.Message message = fi7Var.k;
                    if (message != null && (message.action instanceof TLRPC.TL_messageActionStarGift)) {
                        l0.r = M6 - cn.M(8.0f);
                    }
                }
                if (l0.W != null) {
                    int measuredWidth = ic2Var.getMeasuredWidth() << (ic2Var.getMeasuredHeight() + 16);
                    l0.W.a.set(rectF);
                    l0.W.b.set(rectF);
                    if (l0.X != measuredWidth) {
                        l0.X = measuredWidth;
                        l0.W.f();
                    }
                }
                if (l0.j) {
                    l0.p = 0;
                    int M7 = cn.M(f);
                    if (t > 0) {
                        M7 = (M7 << 1) + t;
                    }
                    l0.p = M7;
                    StaticLayout staticLayout = l0.B;
                    if (staticLayout != null) {
                        M7 = dg9.w(10.0f, staticLayout.getHeight(), M7);
                        l0.p = M7;
                    }
                    if (l0.A != null) {
                        M7 += cn.M(15.0f);
                        l0.p = M7;
                    }
                    int i3 = M7 + height2;
                    l0.p = i3;
                    float f6 = (l0.n - l0.N) / 2.0f;
                    if (l0.M != null) {
                        l0.q = cn.M(7.0f) + i3;
                        rectF.set(f6 - cn.M(18.0f), l0.q, f6 + l0.N + cn.M(18.0f), l0.M.getHeight() + l0.q + (cn.M(8.0f) << 1));
                        l0.p = (int) (rectF.height() + cn.M(f2) + l0.p);
                    } else if (l0.L()) {
                        rectF.set(f6 - cn.M(18.0f), l0.q, f6 + l0.N + cn.M(18.0f), cn.M(17.0f) + l0.q + (cn.M(8.0f) << 1));
                        l0.p = cn.M(17.0f) + l0.p;
                    }
                    l0.p = cn.M(15.0f) + l0.p;
                }
                rectF.inset(cn.M(5.0f), cn.M(1.0f));
            }
            f3 = 12.0f;
            if (l0.A != null) {
            }
            l0.r -= cn.M(z ? 14.0f : 0.0f);
            int M52 = cn.M(14.0f) + cn.M(f3) + textHeight + l0.n + l0.r;
            if (l0.M == null) {
            }
            if (l0.W != null) {
            }
            if (l0.j) {
            }
            rectF.inset(cn.M(5.0f), cn.M(1.0f));
        }
        return super.W();
    }

    @Override // jc2, fo1
    public final boolean X(MotionEvent motionEvent, boolean z) {
        y71 l0 = l0();
        if (!z || l0 == null) {
            return false;
        }
        return l0.g((((float) this.M) / 2.0f) + this.C0, this.D0 + ((float) getPaddingTop()), motionEvent);
    }

    @Override // fo1
    public final void a0() {
        y71 l0 = l0();
        if (l0 != null) {
            fi7 fi7Var = l0.i;
            int z = y50.z(64.0f, (cn.q.y - a.getCurrentActionBarHeight()) - cn.m, (int) (cn.S1() ? cn.S0() * 0.6f : (cn.q.x * 0.62f) - cn.M(34.0f)));
            l0.n = z;
            int w = (int) (l0.w(fi7Var) * z);
            l0.n = w;
            l0.o = w - cn.M(106.0f);
            l0.T(fi7Var);
            l0.e.p0(l0.u());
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

    @Override // fo1
    public final boolean g0() {
        y71 l0 = l0();
        return l0 != null && l0.S();
    }

    @Override // jc2, fo1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    public v71 getBounce() {
        return this.e;
    }

    @Override // jc2, fo1, ax5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // jc2, fo1
    public xh7 getCurrentPosition() {
        return null;
    }

    public Paint getDimPaint() {
        if (this.q0 > 0.0f) {
            return this.r0;
        }
        return null;
    }

    @Override // jc2, fo1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // fo1
    public ImageReceiver getPhotoImage() {
        return this.J0;
    }

    @Override // jc2, fo1, ax5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // jc2
    public final q8 i0(fi7 fi7Var, boolean z) {
        y71 y71Var = this.I0;
        if (y71Var != null) {
            return y71Var;
        }
        y71 k0 = k0();
        this.I0 = k0;
        return k0;
    }

    @Override // jc2
    public final void j0() {
        super.j0();
        y71 l0 = l0();
        if (l0 != null) {
            float f = this.C0;
            float f2 = this.D0;
            l0.k = f;
            l0.l = f2;
        }
    }

    public abstract y71 k0();

    public final y71 l0() {
        if (this.B0 != null) {
            return this.I0;
        }
        return null;
    }

    @Override // jc2, fo1, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J0.H();
    }

    @Override // jc2, fo1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J0.J();
        this.L0.g();
    }

    @Override // fo1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        y71 l0 = l0();
        if (l0 != null) {
            j0();
            RectF rectF = l0.t;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = getPaddingTop() + this.D0;
            this.H0.layout((int) (rectF.left + f), (int) (rectF.top + paddingTop), (int) (rectF.right + f), (int) (rectF.bottom + paddingTop));
        }
    }

    @Override // jc2, fo1
    public final void t(fi7 fi7Var, boolean z, boolean z2) {
        ImageReceiver imageReceiver = this.J0;
        imageReceiver.M(0);
        imageReceiver.e();
        super.t(fi7Var, z, z2);
        y71 l0 = l0();
        this.H0.setVisibility(l0 != null ? 0 : 8);
        if (l0 == null) {
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            imageReceiver.f0(null);
            return;
        }
        if (l0.i != fi7Var) {
            l0.a0 = null;
        }
        l0.i = fi7Var;
        l0.j = l0.F(fi7Var);
        l0.f0 = false;
        x71 x71Var = l0.H;
        if (x71Var != null && z2) {
            co.release(x71Var.i.a, x71Var.h);
            l0.H = null;
            l0.C = false;
        }
        l0.P(fi7Var, z2);
    }

    @Override // fo1
    public final void u(CharSequence charSequence) {
        y71 l0 = l0();
        if (l0 != null) {
            l0.l(charSequence);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        y71 y71Var = this.I0;
        return (y71Var != null && y71Var.U(drawable)) || super.verifyDrawable(drawable);
    }
}
