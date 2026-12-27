// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class nwa extends FrameLayout implements zw3, m28, ypd {
    public int H;
    public wn I;
    public float J;
    public float K;
    public StaticLayout L;
    public int M;
    public wn N;
    public float O;
    public float P;
    public StaticLayout Q;
    public hh7 R;
    public boolean S;
    public final int T;
    public final int U;
    public byte V;
    public int W;
    public final SpannableStringBuilder a;
    public final RadialProgress2 a0;
    public final vk2 b;
    public final boolean b0;
    public boolean c;
    public StaticLayout c0;
    public boolean d;
    public int d0;
    public boolean e;
    public final TextPaint e0;
    public byte f;
    public final TextPaint f0;
    public final bqd g0;
    public int h;
    public boolean h0;
    public float i0;
    public boolean j0;
    public float k0;
    public final TextPaint l0;
    public fge m0;
    public int n;
    public float n0;
    public ht4 o0;
    public final int r;
    public StaticLayout s;
    public float w;
    public float x;
    public wn y;

    /* JADX WARN: Multi-variable type inference failed */
    public nwa(int i, bqd bqdVar, Context context) {
        super(context);
        this.r = an.M(9.0f);
        this.H = an.M(29.0f);
        this.M = an.M(29.0f);
        int i2 = aee.w0;
        this.T = i2;
        this.j0 = true;
        this.k0 = 0.0f;
        this.n0 = 1.0f;
        this.g0 = bqdVar;
        this.b0 = i;
        setFocusable(true);
        setImportantForAccessibility(1);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, bqdVar);
        this.a0 = radialProgress2;
        radialProgress2.f(fqd.Te, fqd.Ue, fqd.fd, fqd.gd);
        this.U = bx3.q(i2).k();
        setWillNotDraw(false);
        vk2 vk2Var = new vk2(22, bqdVar, context);
        this.b = vk2Var;
        vk2Var.setVisibility(4);
        vk2Var.b(-1, fqd.X5, fqd.e7);
        vk2Var.setDrawUnchecked(false);
        vk2Var.setDrawBackgroundAsArc(3);
        boolean z = oo6.a0;
        addView(vk2Var, hyg.d(24, 24.0f, (z ? 5 : 3) | 48, z ? 0.0f : 38.1f, 32.1f, z ? 6.0f : 0.0f, 0.0f));
        if (i == 1) {
            TextPaint textPaint = new TextPaint(1);
            this.e0 = textPaint;
            textPaint.setTextSize(an.M(13.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.a = spannableStringBuilder;
            spannableStringBuilder.setSpan(new dw3(), 0, 1, 0);
        }
        TextPaint textPaint2 = new TextPaint(1);
        this.f0 = textPaint2;
        textPaint2.setTextSize(an.M(13.0f));
        if (bqdVar != null) {
            TextPaint textPaint3 = new TextPaint(1);
            this.l0 = textPaint3;
            textPaint3.setTypeface(an.o());
            textPaint3.setTextSize(an.M(15.0f));
            textPaint3.setColor(fqd.u0(fqd.A6, bqdVar));
        }
    }

    private int getIconForCurrentState() {
        byte b = this.V;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        return b == 4 ? 3 : 0;
    }

    private int getMiniIconForCurrentState() {
        int i = this.W;
        if (i < 0) {
            return 4;
        }
        return i == 0 ? 2 : 3;
    }

    @Override // zw3
    public final void F(boolean z) {
        g(true, z);
    }

    @Override // zw3
    public final void S(String str) {
        this.a0.n(true, 1.0f);
        g(false, true);
    }

    public void a() {
        byte b = this.V;
        int i = this.T;
        RadialProgress2 radialProgress2 = this.a0;
        if (b == 0) {
            if (this.W == 0) {
                this.R.P = true;
                gk4.I(i).a0(this.R.I0(), this.R, 1, 0);
            }
            if (d(this.R)) {
                if (this.f == 2 && this.W != 1) {
                    this.W = 1;
                    radialProgress2.n(false, 0.0f);
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                }
                this.V = (byte) 1;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
                return;
            }
            return;
        }
        if (b == 1) {
            if (MediaController.x().P(this.R, true)) {
                this.V = (byte) 0;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
                return;
            }
            return;
        }
        if (b == 2) {
            radialProgress2.n(false, 0.0f);
            this.R.P = true;
            gk4.I(i).a0(this.R.I0(), this.R, 1, 0);
            this.V = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
            return;
        }
        if (b == 4) {
            gk4.I(i).g(this.R.I0());
            this.V = (byte) 2;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void b(Canvas canvas) {
        StaticLayout staticLayout;
        bqd bqdVar = this.g0;
        if (this.b0) {
            this.e0.setColor(fqd.u0(fqd.u6, bqdVar));
        }
        StaticLayout staticLayout2 = this.c0;
        int i = this.r;
        int i2 = 0;
        if (staticLayout2 != null) {
            canvas.save();
            canvas.translate(an.M(oo6.a0 ? 24.0f : an.C) + (oo6.a0 ? 0 : this.d0), i);
            this.c0.draw(canvas);
            canvas.restore();
        }
        if (this.s != null) {
            int alpha = fqd.Z2.getAlpha();
            float f = this.k0;
            if (f != 1.0f) {
                fqd.Z2.setAlpha((int) (alpha * f));
            }
            canvas.save();
            int M = an.M(oo6.a0 ? 24.0f : an.C);
            if (oo6.a0 && (staticLayout = this.c0) != null) {
                i2 = staticLayout.getWidth() + an.M(oo6.a0 ? 12.0f : 4.0f);
            }
            canvas.translate(((M + i2) + (oo6.a0 ? this.s.getWidth() - this.x : 0.0f)) - this.w, i);
            this.s.draw(canvas);
            ao.drawAnimatedEmojis(canvas, this.s, this.y, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.k0 != 1.0f) {
                fqd.Z2.setAlpha(alpha);
            }
        }
        if (this.Q != null) {
            this.f0.setColor(fqd.u0(fqd.A6, bqdVar));
            canvas.save();
            canvas.translate((an.M(oo6.a0 ? 24.0f : an.C) + (oo6.a0 ? this.Q.getWidth() - this.P : 0.0f)) - this.O, this.M);
            this.Q.draw(canvas);
            canvas.restore();
        }
        if (this.L != null) {
            fqd.a3.setColor(fqd.u0(fqd.t6, bqdVar));
            int alpha2 = fqd.a3.getAlpha();
            float f2 = this.k0;
            if (f2 != 1.0f) {
                fqd.a3.setAlpha((int) (alpha2 * f2));
            }
            canvas.save();
            canvas.translate((an.M(oo6.a0 ? 24.0f : an.C) + (oo6.a0 ? this.L.getWidth() - this.K : 0.0f)) - this.J, this.H);
            this.L.draw(canvas);
            ao.drawAnimatedEmojis(canvas, this.L, this.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.k0 != 1.0f) {
                fqd.a3.setAlpha(alpha2);
            }
        }
        int u0 = fqd.u0(this.d ? fqd.Ud : fqd.Td, bqdVar);
        RadialProgress2 radialProgress2 = this.a0;
        radialProgress2.d = u0;
        radialProgress2.H = this.k0;
        radialProgress2.draw(canvas);
        if (this.c) {
            if (oo6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, (getWidth() - an.M(72.0f)) - getPaddingRight(), getHeight() - 1, fqd.V0(bqdVar));
            } else {
                canvas.drawLine(an.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, fqd.V0(bqdVar));
            }
        }
    }

    public final void c(Canvas canvas) {
        boolean z = this.h0;
        float f = this.i0;
        if (z) {
            if (f != 1.0f) {
                this.i0 = f + 0.10666667f;
                invalidate();
            }
        } else {
            if (f == 0.0f) {
                return;
            }
            if (f != 0.0f) {
                this.i0 = f - 0.10666667f;
                invalidate();
            }
        }
        this.i0 = Utilities.i(this.i0, 1.0f, 0.0f);
        int measuredWidth = (getMeasuredWidth() - an.M(12.0f)) - fqd.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - fqd.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.i0;
        canvas.scale(f2, f2, (fqd.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (fqd.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = fqd.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, fqd.W0.getIntrinsicHeight() + measuredHeight);
        fqd.W0.draw(canvas);
        canvas.restore();
    }

    public boolean d(hh7 hh7Var) {
        fge fgeVar = this.m0;
        return fgeVar != null && ((Boolean) fgeVar.a(hh7Var)).booleanValue();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        g(false, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.j0;
        if (z) {
            float f = this.k0;
            if (f != 1.0f) {
                this.k0 = f + 0.10666667f;
                invalidate();
                this.k0 = Utilities.i(this.k0, 1.0f, 0.0f);
                if (this.n0 != 1.0f || this.o0 == null) {
                    b(canvas);
                    c(canvas);
                    super.dispatchDraw(canvas);
                }
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.n0) * 255.0f), 31);
                this.o0.setViewType(4);
                this.o0.updateColors();
                this.o0.f();
                this.o0.draw(canvas);
                canvas.restore();
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (this.n0 * 255.0f), 31);
                b(canvas);
                super.dispatchDraw(canvas);
                c(canvas);
                canvas.restore();
                return;
            }
        }
        if (!z) {
            float f2 = this.k0;
            if (f2 != 0.0f) {
                this.k0 = f2 - 0.10666667f;
                invalidate();
            }
        }
        this.k0 = Utilities.i(this.k0, 1.0f, 0.0f);
        if (this.n0 != 1.0f) {
        }
        b(canvas);
        c(canvas);
        super.dispatchDraw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        vk2 vk2Var = this.b;
        if (vk2Var.getVisibility() != 0) {
            vk2Var.setVisibility(0);
        }
        vk2Var.a(z, z2);
    }

    public final void f(hh7 hh7Var, boolean z) {
        this.c = z;
        this.R = hh7Var;
        TLRPC.Document I0 = hh7Var.I0();
        TLRPC.PhotoSize y = I0 != null ? gk4.y(I0.thumbs, 360, false, null, false) : null;
        boolean z2 = y instanceof TLRPC.TL_photoSize;
        RadialProgress2 radialProgress2 = this.a0;
        if (z2 || (y instanceof TLRPC.TL_photoSizeProgressive)) {
            radialProgress2.h(y, I0, hh7Var);
        } else {
            Bitmap bitmap = hh7Var.J1;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap != null) {
                radialProgress2.w.e0(bitmap);
            } else {
                String v0 = hh7Var.v0(true);
                if (TextUtils.isEmpty(v0)) {
                    radialProgress2.h(null, null, null);
                } else {
                    radialProgress2.g(v0);
                }
            }
        }
        g(false, false);
        requestLayout();
    }

    public final void g(boolean z, boolean z2) {
        byte b;
        String W0 = this.R.W0();
        if (TextUtils.isEmpty(W0)) {
            return;
        }
        hh7 hh7Var = this.R;
        boolean z3 = hh7Var.y0 || hh7Var.z0;
        if (pwa.v0 && hh7Var.U3() && ((int) hh7.E0(this.R.k)) != 0) {
            b = z3 ? (byte) 1 : (byte) 2;
            this.f = b;
            z3 = true;
        } else {
            this.f = (byte) 0;
            this.W = -1;
            b = 0;
        }
        int i = this.T;
        RadialProgress2 radialProgress2 = this.a0;
        if (b == 0) {
            if (z3) {
                bx3.q(i).v(this);
                boolean H = MediaController.x().H(this.R);
                if (!H || (H && MediaController.x().G())) {
                    this.V = (byte) 0;
                } else {
                    this.V = (byte) 1;
                }
                radialProgress2.n(z2, 1.0f);
                radialProgress2.setIcon(getIconForCurrentState(), z, z2);
                invalidate();
                return;
            }
            bx3.q(i).a(W0, this.R, this);
            if (gk4.I(i).V(W0)) {
                this.V = (byte) 4;
                Float s = lz5.z().s(W0);
                if (s != null) {
                    radialProgress2.n(z2, s.floatValue());
                } else {
                    radialProgress2.n(z2, 0.0f);
                }
            } else {
                this.V = (byte) 2;
                radialProgress2.n(z2, 0.0f);
            }
            radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            invalidate();
            return;
        }
        radialProgress2.k(fqd.u0(this.R.a4() ? fqd.yc : fqd.Te, this.g0));
        boolean H2 = MediaController.x().H(this.R);
        if (!H2 || (H2 && MediaController.x().G())) {
            this.V = (byte) 0;
        } else {
            this.V = (byte) 1;
        }
        radialProgress2.setIcon(getIconForCurrentState(), z, z2);
        if (this.f == 1) {
            bx3.q(i).v(this);
            this.W = -1;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            return;
        }
        bx3.q(i).a(W0, this.R, this);
        if (!gk4.I(i).V(W0)) {
            this.W = 0;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            return;
        }
        this.W = 1;
        radialProgress2.j(getMiniIconForCurrentState(), z, z2);
        Float s2 = lz5.z().s(W0);
        if (s2 != null) {
            radialProgress2.n(z2, s2.floatValue());
        } else {
            radialProgress2.n(z2, 0.0f);
        }
    }

    public hh7 getMessage() {
        return this.R;
    }

    @Override // zw3
    public int getObserverTag() {
        return this.U;
    }

    @Override // zw3
    public final void i(long j, long j2) {
        this.a0.n(true, Math.min(1.0f, j / j2));
        if (this.f != 0) {
            if (this.W != 1) {
                g(false, true);
            }
        } else if (this.V != 4) {
            g(false, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a0.d();
        g(false, false);
        int i = this.T;
        q28.f(i).b(this, q28.h2);
        q28.f(i).b(this, q28.i2);
        q28.f(i).b(this, q28.j2);
        this.y = ao.update(0, this, this.y, this.s);
        this.I = ao.update(0, this, this.I, this.L);
        this.N = ao.update(0, this, this.N, this.Q);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.T;
        bx3.q(i).v(this);
        this.a0.e();
        q28.f(i).n(this, q28.h2);
        q28.f(i).n(this, q28.i2);
        q28.f(i).n(this, q28.j2);
        ao.release(this, this.y);
        ao.release(this, this.I);
        ao.release(this, this.N);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        if (this.R.U3()) {
            accessibilityNodeInfo.setText(oo6.a0("AccDescrMusicInfo", null, 2131754827, this.R.A1(true), this.R.C1(true)));
        } else if (this.s != null && this.L != null) {
            accessibilityNodeInfo.setText(((Object) this.s.getText()) + ", " + ((Object) this.L.getText()));
        }
        if (this.b.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
        int iconForCurrentState = getIconForCurrentState();
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState != 1 ? iconForCurrentState != 2 ? iconForCurrentState != 3 ? oo6.M0(2131754925, "AccActionPlay") : oo6.M0(2131754937, "AccActionCancelDownload") : oo6.M0(2131754934, "AccActionDownload") : oo6.M0(2131754926, "AccActionPause")));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(38:0|1|(1:3)(1:100)|4|(3:92|93|(33:97|7|8|9|(1:11)|12|(1:14)|15|(1:17)(1:89)|18|(1:20)(1:88)|21|22|(5:24|(1:26)(1:39)|27|(5:29|(1:31)(1:37)|32|(1:34)(1:36)|35)|38)|(3:78|79|(14:83|(1:85)|86|52|(1:54)(1:77)|55|(1:57)(1:76)|58|59|(1:61)|62|(1:64)(1:72)|65|(2:67|68)(2:70|71)))|41|(1:43)|(1:45)|(1:47)|48|(1:50)|51|52|(0)(0)|55|(0)(0)|58|59|(0)|62|(0)(0)|65|(0)(0)))|6|7|8|9|(0)|12|(0)|15|(0)(0)|18|(0)(0)|21|22|(0)|(0)|41|(0)|(0)|(0)|48|(0)|51|52|(0)(0)|55|(0)(0)|58|59|(0)|62|(0)(0)|65|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00f6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a0 A[Catch: Exception -> 0x00f6, TryCatch #2 {Exception -> 0x00f6, blocks: (B:9:0x0091, B:12:0x009c, B:14:0x00a0, B:15:0x00a2, B:17:0x00cb, B:18:0x00d3, B:20:0x00dd, B:21:0x00e5), top: B:8:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00cb A[Catch: Exception -> 0x00f6, TryCatch #2 {Exception -> 0x00f6, blocks: (B:9:0x0091, B:12:0x009c, B:14:0x00a0, B:15:0x00a2, B:17:0x00cb, B:18:0x00d3, B:20:0x00dd, B:21:0x00e5), top: B:8:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00dd A[Catch: Exception -> 0x00f6, TryCatch #2 {Exception -> 0x00f6, blocks: (B:9:0x0091, B:12:0x009c, B:14:0x00a0, B:15:0x00a2, B:17:0x00cb, B:18:0x00d3, B:20:0x00dd, B:21:0x00e5), top: B:8:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01fd A[Catch: Exception -> 0x029d, TryCatch #0 {Exception -> 0x029d, blocks: (B:79:0x01a3, B:81:0x01ad, B:83:0x01b5, B:85:0x01c2, B:86:0x01c4, B:52:0x026a, B:54:0x0272, B:55:0x027a, B:57:0x0284, B:58:0x028c, B:41:0x01e6, B:45:0x01fd, B:47:0x021c, B:48:0x021e, B:50:0x022a, B:51:0x023d), top: B:78:0x01a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x021c A[Catch: Exception -> 0x029d, TryCatch #0 {Exception -> 0x029d, blocks: (B:79:0x01a3, B:81:0x01ad, B:83:0x01b5, B:85:0x01c2, B:86:0x01c4, B:52:0x026a, B:54:0x0272, B:55:0x027a, B:57:0x0284, B:58:0x028c, B:41:0x01e6, B:45:0x01fd, B:47:0x021c, B:48:0x021e, B:50:0x022a, B:51:0x023d), top: B:78:0x01a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x022a A[Catch: Exception -> 0x029d, TryCatch #0 {Exception -> 0x029d, blocks: (B:79:0x01a3, B:81:0x01ad, B:83:0x01b5, B:85:0x01c2, B:86:0x01c4, B:52:0x026a, B:54:0x0272, B:55:0x027a, B:57:0x0284, B:58:0x028c, B:41:0x01e6, B:45:0x01fd, B:47:0x021c, B:48:0x021e, B:50:0x022a, B:51:0x023d), top: B:78:0x01a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0272 A[Catch: Exception -> 0x029d, TryCatch #0 {Exception -> 0x029d, blocks: (B:79:0x01a3, B:81:0x01ad, B:83:0x01b5, B:85:0x01c2, B:86:0x01c4, B:52:0x026a, B:54:0x0272, B:55:0x027a, B:57:0x0284, B:58:0x028c, B:41:0x01e6, B:45:0x01fd, B:47:0x021c, B:48:0x021e, B:50:0x022a, B:51:0x023d), top: B:78:0x01a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0284 A[Catch: Exception -> 0x029d, TryCatch #0 {Exception -> 0x029d, blocks: (B:79:0x01a3, B:81:0x01ad, B:83:0x01b5, B:85:0x01c2, B:86:0x01c4, B:52:0x026a, B:54:0x0272, B:55:0x027a, B:57:0x0284, B:58:0x028c, B:41:0x01e6, B:45:0x01fd, B:47:0x021c, B:48:0x021e, B:50:0x022a, B:51:0x023d), top: B:78:0x01a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00d2  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        CharSequence c;
        StaticLayout staticLayout;
        CharSequence z1;
        CharSequence z12;
        TextPaint textPaint;
        this.L = null;
        this.s = null;
        this.Q = null;
        int size = (View.MeasureSpec.getSize(i) - an.M(an.C)) - an.M(28.0f);
        TextPaint textPaint2 = this.e0;
        boolean z = this.b0;
        if (z) {
            String e1 = oo6.e1(this.R.k.date);
            int ceil = (int) Math.ceil(textPaint2.measureText(e1));
            this.c0 = vf2.O1(e1, textPaint2, ceil, ceil, 0, 1);
            this.d0 = an.M(20.0f) + ((size - ceil) - an.M(8.0f));
            i3 = an.M(12.0f) + ceil;
        } else {
            i3 = 0;
        }
        bqd bqdVar = this.g0;
        if (z) {
            try {
            } catch (Exception e) {
                e = e;
                f = 4.0f;
                lk4.g(e, true);
                if (this.R.A2()) {
                }
                if (z) {
                }
                CharSequence replace = this.R.A1(true).replace('\n', ' ');
                z1 = an.z1(replace, this.R.b2, bqdVar);
                if (z1 != null) {
                }
                if (z) {
                }
                if (!z) {
                }
                if (this.R.P0() > 0.0d) {
                }
                staticLayout = new StaticLayout(SpannableStringBuilder.valueOf(TextUtils.ellipsize(replace, textPaint2, size - textPaint2.measureText(r5), TextUtils.TruncateAt.END)).append((CharSequence) r5), textPaint2, size + an.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.L = staticLayout;
                this.J = staticLayout.getLineCount() > 0 ? this.L.getLineLeft(0) : 0.0f;
                this.K = this.L.getLineCount() > 0 ? this.L.getLineWidth(0) : 0.0f;
                this.I = ao.update(0, this, this.I, this.L);
                setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(56.0f) + (this.Q != null ? an.M(18.0f) : 0) + (this.c ? 1 : 0));
                if (oo6.a0) {
                }
                int M = an.M(f) + r0;
                this.h = M;
                int M2 = an.M(6.0f);
                this.n = M2;
                this.a0.o(M, M2, an.M(48.0f) + r0, an.M(50.0f));
                measureChildWithMargins(this.b, i, 0, i2, 0);
                if (this.Q == null) {
                }
            }
            if (hh7.d5(this.R.k) || this.R.s4()) {
                c = np4.c(this.R, true, 1, null);
                f = 4.0f;
                z12 = an.z1(c, this.R.b2, bqdVar);
                if (z12 != null) {
                    c = z12;
                }
                textPaint = this.l0;
                if (textPaint == null) {
                    textPaint = fqd.Z2;
                }
                StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(c, textPaint, size - i3, TextUtils.TruncateAt.END), textPaint, (an.M(4.0f) + size) - i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.s = staticLayout2;
                this.w = staticLayout2.getLineCount() <= 0 ? this.s.getLineLeft(0) : 0.0f;
                this.x = this.s.getLineCount() <= 0 ? this.s.getLineWidth(0) : 0.0f;
                this.y = ao.update(0, this, this.y, this.s);
                if (this.R.A2()) {
                    CharSequence z13 = an.z1(TextUtils.isEmpty(this.R.k.message) ? "" : o24.m(this.R.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), fqd.i2.getFontMetricsInt(), false, null, 0), this.R.b2, bqdVar);
                    if (z13 != null) {
                        String str = (String) this.R.b2.get(0);
                        TextPaint textPaint3 = this.f0;
                        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(an.R(z13, str, size, textPaint3), textPaint3, size, TextUtils.TruncateAt.END), textPaint3, an.M(f) + size, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        this.Q = staticLayout3;
                        this.O = staticLayout3.getLineCount() > 0 ? this.Q.getLineLeft(0) : 0.0f;
                        this.P = this.Q.getLineCount() > 0 ? this.Q.getLineWidth(0) : 0.0f;
                    }
                    this.N = ao.update(0, this, this.N, this.Q);
                }
                if (z) {
                    try {
                    } catch (Exception e2) {
                        lk4.g(e2, true);
                    }
                    if (hh7.d5(this.R.k) || this.R.s4()) {
                        String h0 = an.h0((int) this.R.P0(), false, false);
                        if (!z) {
                            textPaint2 = fqd.a3;
                        }
                        staticLayout = new StaticLayout(TextUtils.ellipsize(h0, textPaint2, size, TextUtils.TruncateAt.END), textPaint2, size + an.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        this.L = staticLayout;
                        this.J = staticLayout.getLineCount() > 0 ? this.L.getLineLeft(0) : 0.0f;
                        this.K = this.L.getLineCount() > 0 ? this.L.getLineWidth(0) : 0.0f;
                        this.I = ao.update(0, this, this.I, this.L);
                        setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(56.0f) + (this.Q != null ? an.M(18.0f) : 0) + (this.c ? 1 : 0));
                        int z2 = oo6.a0 ? cz6.z(8.0f, View.MeasureSpec.getSize(i), an.M(52.0f)) : an.M(8.0f);
                        int M3 = an.M(f) + z2;
                        this.h = M3;
                        int M22 = an.M(6.0f);
                        this.n = M22;
                        this.a0.o(M3, M22, an.M(48.0f) + z2, an.M(50.0f));
                        measureChildWithMargins(this.b, i, 0, i2, 0);
                        if (this.Q == null) {
                            this.H = an.M(29.0f);
                            return;
                        } else {
                            this.M = an.M(29.0f);
                            this.H = an.M(18.0f) + an.M(29.0f);
                            return;
                        }
                    }
                }
                CharSequence replace2 = this.R.A1(true).replace('\n', ' ');
                z1 = an.z1(replace2, this.R.b2, bqdVar);
                if (z1 != null) {
                    replace2 = z1;
                }
                if (z) {
                    replace2 = new SpannableStringBuilder(replace2).append(' ').append((CharSequence) this.a).append(' ').append(np4.c(this.R, true, 1, null));
                }
                if (!z) {
                    textPaint2 = fqd.a3;
                }
                String concat = this.R.P0() > 0.0d ? " • ".concat(oo6.R((int) Math.ceil(this.R.P0()))) : "";
                staticLayout = new StaticLayout(SpannableStringBuilder.valueOf(TextUtils.ellipsize(replace2, textPaint2, size - textPaint2.measureText(concat), TextUtils.TruncateAt.END)).append((CharSequence) concat), textPaint2, size + an.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.L = staticLayout;
                this.J = staticLayout.getLineCount() > 0 ? this.L.getLineLeft(0) : 0.0f;
                this.K = this.L.getLineCount() > 0 ? this.L.getLineWidth(0) : 0.0f;
                this.I = ao.update(0, this, this.I, this.L);
                setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(56.0f) + (this.Q != null ? an.M(18.0f) : 0) + (this.c ? 1 : 0));
                if (oo6.a0) {
                }
                int M32 = an.M(f) + z2;
                this.h = M32;
                int M222 = an.M(6.0f);
                this.n = M222;
                this.a0.o(M32, M222, an.M(48.0f) + z2, an.M(50.0f));
                measureChildWithMargins(this.b, i, 0, i2, 0);
                if (this.Q == null) {
                }
            }
        }
        c = this.R.C1(true).replace('\n', ' ');
        f = 4.0f;
        z12 = an.z1(c, this.R.b2, bqdVar);
        if (z12 != null) {
        }
        textPaint = this.l0;
        if (textPaint == null) {
        }
        StaticLayout staticLayout22 = new StaticLayout(TextUtils.ellipsize(c, textPaint, size - i3, TextUtils.TruncateAt.END), textPaint, (an.M(4.0f) + size) - i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.s = staticLayout22;
        this.w = staticLayout22.getLineCount() <= 0 ? this.s.getLineLeft(0) : 0.0f;
        this.x = this.s.getLineCount() <= 0 ? this.s.getLineWidth(0) : 0.0f;
        this.y = ao.update(0, this, this.y, this.s);
        if (this.R.A2()) {
        }
        if (z) {
        }
        CharSequence replace22 = this.R.A1(true).replace('\n', ' ');
        z1 = an.z1(replace22, this.R.b2, bqdVar);
        if (z1 != null) {
        }
        if (z) {
        }
        if (!z) {
        }
        if (this.R.P0() > 0.0d) {
        }
        staticLayout = new StaticLayout(SpannableStringBuilder.valueOf(TextUtils.ellipsize(replace22, textPaint2, size - textPaint2.measureText(concat), TextUtils.TruncateAt.END)).append((CharSequence) concat), textPaint2, size + an.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.L = staticLayout;
        this.J = staticLayout.getLineCount() > 0 ? this.L.getLineLeft(0) : 0.0f;
        this.K = this.L.getLineCount() > 0 ? this.L.getLineWidth(0) : 0.0f;
        this.I = ao.update(0, this, this.I, this.L);
        setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(56.0f) + (this.Q != null ? an.M(18.0f) : 0) + (this.c ? 1 : 0));
        if (oo6.a0) {
        }
        int M322 = an.M(f) + z2;
        this.h = M322;
        int M2222 = an.M(6.0f);
        this.n = M2222;
        this.a0.o(M322, M2222, an.M(48.0f) + z2, an.M(50.0f));
        measureChildWithMargins(this.b, i, 0, i2, 0);
        if (this.Q == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0127 A[RETURN] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int M;
        int M2;
        int i;
        if (this.R == null) {
            return super.onTouchEvent(motionEvent);
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int M3 = an.M(36.0f);
        boolean z2 = this.W >= 0 && x >= (M2 = this.h + (M = an.M(27.0f))) && x <= M2 + M3 && y >= (i = this.n + M) && y <= i + M3;
        int action = motionEvent.getAction();
        RadialProgress2 radialProgress2 = this.a0;
        if (action == 0) {
            if (z2) {
                this.e = true;
                radialProgress2.m(true, true);
                invalidate();
            } else if (this.S && radialProgress2.a.contains(x, y)) {
                requestDisallowInterceptTouchEvent(true);
                this.d = true;
                radialProgress2.m(true, false);
                invalidate();
            }
            z = true;
            radialProgress2.m(this.e, true);
            boolean z3 = !z || this.d;
            if (motionEvent.getAction() == 3) {
                return z3;
            }
            this.e = false;
            this.d = false;
            radialProgress2.m(false, false);
            radialProgress2.m(this.e, true);
            return false;
        }
        if (motionEvent.getAction() == 1) {
            if (this.e) {
                this.e = false;
                playSoundEffect(0);
                int i2 = this.W;
                int i3 = this.T;
                if (i2 == 0) {
                    this.W = 1;
                    radialProgress2.n(false, 0.0f);
                    gk4.I(i3).a0(this.R.I0(), this.R, 1, 0);
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                    invalidate();
                } else if (i2 == 1) {
                    if (MediaController.x().H(this.R)) {
                        MediaController.x().l(true, true, false, false);
                    }
                    this.W = 0;
                    gk4.I(i3).g(this.R.I0());
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                    invalidate();
                }
                invalidate();
            } else if (this.d) {
                this.d = false;
                playSoundEffect(0);
                a();
                invalidate();
            }
            requestDisallowInterceptTouchEvent(false);
        } else if (motionEvent.getAction() == 3) {
            requestDisallowInterceptTouchEvent(false);
            this.e = false;
            this.d = false;
            invalidate();
        } else if (motionEvent.getAction() == 2 && !z2 && this.e) {
            this.e = false;
            invalidate();
        }
        z = false;
        radialProgress2.m(this.e, true);
        if (z) {
        }
        if (motionEvent.getAction() == 3) {
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(i, bundle);
        }
        a();
        return true;
    }

    public void setCheckForButtonPress(boolean z) {
        this.S = z;
    }

    public void setEnterAnimationAlpha(float f) {
        if (this.n0 != f) {
            this.n0 = f;
            invalidate();
        }
    }

    public void setGlobalGradientView(ht4 ht4Var) {
        this.o0 = ht4Var;
    }

    public void setNeedPlayMessageListener(fge fgeVar) {
        this.m0 = fgeVar;
    }

    @Override // ypd
    public final void updateColors() {
        hh7 hh7Var;
        try {
            TextPaint textPaint = this.l0;
            bqd bqdVar = this.g0;
            if (textPaint != null) {
                textPaint.setColor(fqd.u0(fqd.A6, bqdVar));
            }
            RadialProgress2 radialProgress2 = this.a0;
            if (radialProgress2 != null && this.f != 0 && (hh7Var = this.R) != null) {
                radialProgress2.k(fqd.u0(hh7Var.a4() ? fqd.yc : fqd.Te, bqdVar));
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // zw3
    public final void n(long j, long j2) {
    }
}
