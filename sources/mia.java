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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class mia extends FrameLayout implements js3, ss7, tue {
    public int H;
    public ln I;
    public float J;
    public float K;
    public StaticLayout L;
    public int M;
    public ln N;
    public float O;
    public float P;
    public StaticLayout Q;
    public z77 R;
    public boolean S;
    public final int T;
    public final int U;
    public byte V;
    public int W;
    public final SpannableStringBuilder a;
    public final RadialProgress2 a0;
    public final xg2 b;
    public final boolean b0;
    public boolean c;
    public StaticLayout c0;
    public boolean d;
    public int d0;
    public boolean e;
    public final TextPaint e0;
    public byte f;
    public final TextPaint f0;
    public final wue g0;
    public int h;
    public boolean h0;
    public float i0;
    public boolean j0;
    public float k0;
    public final TextPaint l0;
    public zjf m0;
    public int n;
    public float n0;
    public zm4 o0;
    public final int r;
    public StaticLayout s;
    public float w;
    public float x;
    public ln y;

    /* JADX WARN: Multi-variable type inference failed */
    public mia(int i, wue wueVar, Context context) {
        super(context);
        this.r = pm.M(9.0f);
        this.H = pm.M(29.0f);
        this.M = pm.M(29.0f);
        int i2 = zhf.w0;
        this.T = i2;
        this.j0 = true;
        this.k0 = 0.0f;
        this.n0 = 1.0f;
        this.g0 = wueVar;
        this.b0 = i;
        setFocusable(true);
        setImportantForAccessibility(1);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, wueVar);
        this.a0 = radialProgress2;
        radialProgress2.f(ave.Te, ave.Ue, ave.fd, ave.gd);
        this.U = ls3.q(i2).k();
        setWillNotDraw(false);
        xg2 xg2Var = new xg2(22, wueVar, context);
        this.b = xg2Var;
        xg2Var.setVisibility(4);
        xg2Var.b(-1, ave.X5, ave.e7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(3);
        boolean z = rf6.a0;
        addView(xg2Var, g2i.d(24, 24.0f, (z ? 5 : 3) | 48, z ? 0.0f : 38.1f, 32.1f, z ? 6.0f : 0.0f, 0.0f));
        if (i == 1) {
            TextPaint textPaint = new TextPaint(1);
            this.e0 = textPaint;
            textPaint.setTextSize(pm.M(13.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.a = spannableStringBuilder;
            spannableStringBuilder.setSpan(new nr3(), 0, 1, 0);
        }
        TextPaint textPaint2 = new TextPaint(1);
        this.f0 = textPaint2;
        textPaint2.setTextSize(pm.M(13.0f));
        if (wueVar != null) {
            TextPaint textPaint3 = new TextPaint(1);
            this.l0 = textPaint3;
            textPaint3.setTypeface(pm.o());
            textPaint3.setTextSize(pm.M(15.0f));
            textPaint3.setColor(ave.u0(ave.A6, wueVar));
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

    @Override // js3
    public final void G(boolean z) {
        g(true, z);
    }

    @Override // js3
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
                le4.I(i).a0(this.R.I0(), this.R, 1, 0);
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
            le4.I(i).a0(this.R.I0(), this.R, 1, 0);
            this.V = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
            return;
        }
        if (b == 4) {
            le4.I(i).g(this.R.I0());
            this.V = (byte) 2;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void b(Canvas canvas) {
        StaticLayout staticLayout;
        wue wueVar = this.g0;
        if (this.b0) {
            this.e0.setColor(ave.u0(ave.u6, wueVar));
        }
        StaticLayout staticLayout2 = this.c0;
        int i = this.r;
        int i2 = 0;
        if (staticLayout2 != null) {
            canvas.save();
            canvas.translate(pm.M(rf6.a0 ? 24.0f : pm.C) + (rf6.a0 ? 0 : this.d0), i);
            this.c0.draw(canvas);
            canvas.restore();
        }
        if (this.s != null) {
            int alpha = ave.Z2.getAlpha();
            float f = this.k0;
            if (f != 1.0f) {
                ave.Z2.setAlpha((int) (alpha * f));
            }
            canvas.save();
            int M = pm.M(rf6.a0 ? 24.0f : pm.C);
            if (rf6.a0 && (staticLayout = this.c0) != null) {
                i2 = staticLayout.getWidth() + pm.M(rf6.a0 ? 12.0f : 4.0f);
            }
            canvas.translate(((M + i2) + (rf6.a0 ? this.s.getWidth() - this.x : 0.0f)) - this.w, i);
            this.s.draw(canvas);
            pn.drawAnimatedEmojis(canvas, this.s, this.y, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.k0 != 1.0f) {
                ave.Z2.setAlpha(alpha);
            }
        }
        if (this.Q != null) {
            this.f0.setColor(ave.u0(ave.A6, wueVar));
            canvas.save();
            canvas.translate((pm.M(rf6.a0 ? 24.0f : pm.C) + (rf6.a0 ? this.Q.getWidth() - this.P : 0.0f)) - this.O, this.M);
            this.Q.draw(canvas);
            canvas.restore();
        }
        if (this.L != null) {
            ave.a3.setColor(ave.u0(ave.t6, wueVar));
            int alpha2 = ave.a3.getAlpha();
            float f2 = this.k0;
            if (f2 != 1.0f) {
                ave.a3.setAlpha((int) (alpha2 * f2));
            }
            canvas.save();
            canvas.translate((pm.M(rf6.a0 ? 24.0f : pm.C) + (rf6.a0 ? this.L.getWidth() - this.K : 0.0f)) - this.J, this.H);
            this.L.draw(canvas);
            pn.drawAnimatedEmojis(canvas, this.L, this.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.k0 != 1.0f) {
                ave.a3.setAlpha(alpha2);
            }
        }
        int u0 = ave.u0(this.d ? ave.Ud : ave.Td, wueVar);
        RadialProgress2 radialProgress2 = this.a0;
        radialProgress2.d = u0;
        radialProgress2.H = this.k0;
        radialProgress2.draw(canvas);
        if (this.c) {
            if (rf6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, (getWidth() - pm.M(72.0f)) - getPaddingRight(), getHeight() - 1, ave.V0(wueVar));
            } else {
                canvas.drawLine(pm.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, ave.V0(wueVar));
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
        int measuredWidth = (getMeasuredWidth() - pm.M(12.0f)) - ave.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - ave.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.i0;
        canvas.scale(f2, f2, (ave.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (ave.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = ave.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, ave.W0.getIntrinsicHeight() + measuredHeight);
        ave.W0.draw(canvas);
        canvas.restore();
    }

    public boolean d(z77 z77Var) {
        zjf zjfVar = this.m0;
        return zjfVar != null && ((Boolean) zjfVar.a(z77Var)).booleanValue();
    }

    @Override // ss7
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
        xg2 xg2Var = this.b;
        if (xg2Var.getVisibility() != 0) {
            xg2Var.setVisibility(0);
        }
        xg2Var.a(z, z2);
    }

    public final void f(z77 z77Var, boolean z) {
        this.c = z;
        this.R = z77Var;
        TLRPC.Document I0 = z77Var.I0();
        TLRPC.PhotoSize y = I0 != null ? le4.y(I0.thumbs, 360, false, null, false) : null;
        boolean z2 = y instanceof TLRPC.TL_photoSize;
        RadialProgress2 radialProgress2 = this.a0;
        if (z2 || (y instanceof TLRPC.TL_photoSizeProgressive)) {
            radialProgress2.h(y, I0, z77Var);
        } else {
            Bitmap bitmap = z77Var.J1;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap != null) {
                radialProgress2.w.d0(bitmap);
            } else {
                String v0 = z77Var.v0(true);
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
        z77 z77Var = this.R;
        boolean z3 = z77Var.y0 || z77Var.z0;
        if (oia.v0 && z77Var.W3() && ((int) z77.E0(this.R.k)) != 0) {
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
                ls3.q(i).v(this);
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
            ls3.q(i).a(W0, this.R, this);
            if (le4.I(i).V(W0)) {
                this.V = (byte) 4;
                Float s = sq5.z().s(W0);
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
        radialProgress2.k(ave.u0(this.R.c4() ? ave.yc : ave.Te, this.g0));
        boolean H2 = MediaController.x().H(this.R);
        if (!H2 || (H2 && MediaController.x().G())) {
            this.V = (byte) 0;
        } else {
            this.V = (byte) 1;
        }
        radialProgress2.setIcon(getIconForCurrentState(), z, z2);
        if (this.f == 1) {
            ls3.q(i).v(this);
            this.W = -1;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            return;
        }
        ls3.q(i).a(W0, this.R, this);
        if (!le4.I(i).V(W0)) {
            this.W = 0;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            return;
        }
        this.W = 1;
        radialProgress2.j(getMiniIconForCurrentState(), z, z2);
        Float s2 = sq5.z().s(W0);
        if (s2 != null) {
            radialProgress2.n(z2, s2.floatValue());
        } else {
            radialProgress2.n(z2, 0.0f);
        }
    }

    public z77 getMessage() {
        return this.R;
    }

    @Override // js3
    public int getObserverTag() {
        return this.U;
    }

    @Override // js3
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
        ws7.f(i).b(this, ws7.h2);
        ws7.f(i).b(this, ws7.i2);
        ws7.f(i).b(this, ws7.j2);
        this.y = pn.update(0, this, this.y, this.s);
        this.I = pn.update(0, this, this.I, this.L);
        this.N = pn.update(0, this, this.N, this.Q);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.T;
        ls3.q(i).v(this);
        this.a0.e();
        ws7.f(i).n(this, ws7.h2);
        ws7.f(i).n(this, ws7.i2);
        ws7.f(i).n(this, ws7.j2);
        pn.release(this, this.y);
        pn.release(this, this.I);
        pn.release(this, this.N);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        if (this.R.W3()) {
            accessibilityNodeInfo.setText(rf6.a0("AccDescrMusicInfo", null, 2131754827, this.R.B1(true), this.R.D1(true)));
        } else if (this.s != null && this.L != null) {
            accessibilityNodeInfo.setText(((Object) this.s.getText()) + ", " + ((Object) this.L.getText()));
        }
        if (this.b.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
        int iconForCurrentState = getIconForCurrentState();
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState != 1 ? iconForCurrentState != 2 ? iconForCurrentState != 3 ? rf6.M0(2131754925, "AccActionPlay") : rf6.M0(2131754937, "AccActionCancelDownload") : rf6.M0(2131754934, "AccActionDownload") : rf6.M0(2131754926, "AccActionPause")));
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
        int size = (View.MeasureSpec.getSize(i) - pm.M(pm.C)) - pm.M(28.0f);
        TextPaint textPaint2 = this.e0;
        boolean z = this.b0;
        if (z) {
            String e1 = rf6.e1(this.R.k.date);
            int ceil = (int) Math.ceil(textPaint2.measureText(e1));
            this.c0 = hc2.Q1(e1, textPaint2, ceil, ceil, 0, 1);
            this.d0 = pm.M(20.0f) + ((size - ceil) - pm.M(8.0f));
            i3 = pm.M(12.0f) + ceil;
        } else {
            i3 = 0;
        }
        wue wueVar = this.g0;
        if (z) {
            try {
            } catch (Exception e) {
                e = e;
                f = 4.0f;
                qe4.g(e, true);
                if (this.R.C2()) {
                }
                if (z) {
                }
                CharSequence replace = this.R.B1(true).replace('\n', ' ');
                z1 = pm.z1(replace, this.R.b2, wueVar);
                if (z1 != null) {
                }
                if (z) {
                }
                if (!z) {
                }
                if (this.R.P0() > 0.0d) {
                }
                staticLayout = new StaticLayout(SpannableStringBuilder.valueOf(TextUtils.ellipsize(replace, textPaint2, size - textPaint2.measureText(r5), TextUtils.TruncateAt.END)).append((CharSequence) r5), textPaint2, size + pm.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.L = staticLayout;
                this.J = staticLayout.getLineCount() > 0 ? this.L.getLineLeft(0) : 0.0f;
                this.K = this.L.getLineCount() > 0 ? this.L.getLineWidth(0) : 0.0f;
                this.I = pn.update(0, this, this.I, this.L);
                setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(56.0f) + (this.Q != null ? pm.M(18.0f) : 0) + (this.c ? 1 : 0));
                if (rf6.a0) {
                }
                int M = pm.M(f) + r0;
                this.h = M;
                int M2 = pm.M(6.0f);
                this.n = M2;
                this.a0.o(M, M2, pm.M(48.0f) + r0, pm.M(50.0f));
                measureChildWithMargins(this.b, i, 0, i2, 0);
                if (this.Q == null) {
                }
            }
            if (z77.f5(this.R.k) || this.R.u4()) {
                c = hj4.c(this.R, true, 1, null);
                f = 4.0f;
                z12 = pm.z1(c, this.R.b2, wueVar);
                if (z12 != null) {
                    c = z12;
                }
                textPaint = this.l0;
                if (textPaint == null) {
                    textPaint = ave.Z2;
                }
                StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(c, textPaint, size - i3, TextUtils.TruncateAt.END), textPaint, (pm.M(4.0f) + size) - i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.s = staticLayout2;
                this.w = staticLayout2.getLineCount() <= 0 ? this.s.getLineLeft(0) : 0.0f;
                this.x = this.s.getLineCount() <= 0 ? this.s.getLineWidth(0) : 0.0f;
                this.y = pn.update(0, this, this.y, this.s);
                if (this.R.C2()) {
                    CharSequence z13 = pm.z1(TextUtils.isEmpty(this.R.k.message) ? "" : wx3.m(this.R.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), ave.i2.getFontMetricsInt(), false, null, 0), this.R.b2, wueVar);
                    if (z13 != null) {
                        String str = (String) this.R.b2.get(0);
                        TextPaint textPaint3 = this.f0;
                        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(pm.R(z13, str, size, textPaint3), textPaint3, size, TextUtils.TruncateAt.END), textPaint3, pm.M(f) + size, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        this.Q = staticLayout3;
                        this.O = staticLayout3.getLineCount() > 0 ? this.Q.getLineLeft(0) : 0.0f;
                        this.P = this.Q.getLineCount() > 0 ? this.Q.getLineWidth(0) : 0.0f;
                    }
                    this.N = pn.update(0, this, this.N, this.Q);
                }
                if (z) {
                    try {
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                    }
                    if (z77.f5(this.R.k) || this.R.u4()) {
                        String h0 = pm.h0((int) this.R.P0(), false, false);
                        if (!z) {
                            textPaint2 = ave.a3;
                        }
                        staticLayout = new StaticLayout(TextUtils.ellipsize(h0, textPaint2, size, TextUtils.TruncateAt.END), textPaint2, size + pm.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        this.L = staticLayout;
                        this.J = staticLayout.getLineCount() > 0 ? this.L.getLineLeft(0) : 0.0f;
                        this.K = this.L.getLineCount() > 0 ? this.L.getLineWidth(0) : 0.0f;
                        this.I = pn.update(0, this, this.I, this.L);
                        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(56.0f) + (this.Q != null ? pm.M(18.0f) : 0) + (this.c ? 1 : 0));
                        int A = rf6.a0 ? zo6.A(8.0f, View.MeasureSpec.getSize(i), pm.M(52.0f)) : pm.M(8.0f);
                        int M3 = pm.M(f) + A;
                        this.h = M3;
                        int M22 = pm.M(6.0f);
                        this.n = M22;
                        this.a0.o(M3, M22, pm.M(48.0f) + A, pm.M(50.0f));
                        measureChildWithMargins(this.b, i, 0, i2, 0);
                        if (this.Q == null) {
                            this.H = pm.M(29.0f);
                            return;
                        } else {
                            this.M = pm.M(29.0f);
                            this.H = pm.M(18.0f) + pm.M(29.0f);
                            return;
                        }
                    }
                }
                CharSequence replace2 = this.R.B1(true).replace('\n', ' ');
                z1 = pm.z1(replace2, this.R.b2, wueVar);
                if (z1 != null) {
                    replace2 = z1;
                }
                if (z) {
                    replace2 = new SpannableStringBuilder(replace2).append(' ').append((CharSequence) this.a).append(' ').append(hj4.c(this.R, true, 1, null));
                }
                if (!z) {
                    textPaint2 = ave.a3;
                }
                String concat = this.R.P0() > 0.0d ? " • ".concat(rf6.R((int) Math.ceil(this.R.P0()))) : "";
                staticLayout = new StaticLayout(SpannableStringBuilder.valueOf(TextUtils.ellipsize(replace2, textPaint2, size - textPaint2.measureText(concat), TextUtils.TruncateAt.END)).append((CharSequence) concat), textPaint2, size + pm.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.L = staticLayout;
                this.J = staticLayout.getLineCount() > 0 ? this.L.getLineLeft(0) : 0.0f;
                this.K = this.L.getLineCount() > 0 ? this.L.getLineWidth(0) : 0.0f;
                this.I = pn.update(0, this, this.I, this.L);
                setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(56.0f) + (this.Q != null ? pm.M(18.0f) : 0) + (this.c ? 1 : 0));
                if (rf6.a0) {
                }
                int M32 = pm.M(f) + A;
                this.h = M32;
                int M222 = pm.M(6.0f);
                this.n = M222;
                this.a0.o(M32, M222, pm.M(48.0f) + A, pm.M(50.0f));
                measureChildWithMargins(this.b, i, 0, i2, 0);
                if (this.Q == null) {
                }
            }
        }
        c = this.R.D1(true).replace('\n', ' ');
        f = 4.0f;
        z12 = pm.z1(c, this.R.b2, wueVar);
        if (z12 != null) {
        }
        textPaint = this.l0;
        if (textPaint == null) {
        }
        StaticLayout staticLayout22 = new StaticLayout(TextUtils.ellipsize(c, textPaint, size - i3, TextUtils.TruncateAt.END), textPaint, (pm.M(4.0f) + size) - i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.s = staticLayout22;
        this.w = staticLayout22.getLineCount() <= 0 ? this.s.getLineLeft(0) : 0.0f;
        this.x = this.s.getLineCount() <= 0 ? this.s.getLineWidth(0) : 0.0f;
        this.y = pn.update(0, this, this.y, this.s);
        if (this.R.C2()) {
        }
        if (z) {
        }
        CharSequence replace22 = this.R.B1(true).replace('\n', ' ');
        z1 = pm.z1(replace22, this.R.b2, wueVar);
        if (z1 != null) {
        }
        if (z) {
        }
        if (!z) {
        }
        if (this.R.P0() > 0.0d) {
        }
        staticLayout = new StaticLayout(SpannableStringBuilder.valueOf(TextUtils.ellipsize(replace22, textPaint2, size - textPaint2.measureText(concat), TextUtils.TruncateAt.END)).append((CharSequence) concat), textPaint2, size + pm.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.L = staticLayout;
        this.J = staticLayout.getLineCount() > 0 ? this.L.getLineLeft(0) : 0.0f;
        this.K = this.L.getLineCount() > 0 ? this.L.getLineWidth(0) : 0.0f;
        this.I = pn.update(0, this, this.I, this.L);
        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(56.0f) + (this.Q != null ? pm.M(18.0f) : 0) + (this.c ? 1 : 0));
        if (rf6.a0) {
        }
        int M322 = pm.M(f) + A;
        this.h = M322;
        int M2222 = pm.M(6.0f);
        this.n = M2222;
        this.a0.o(M322, M2222, pm.M(48.0f) + A, pm.M(50.0f));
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
        int M3 = pm.M(36.0f);
        boolean z2 = this.W >= 0 && x >= (M2 = this.h + (M = pm.M(27.0f))) && x <= M2 + M3 && y >= (i = this.n + M) && y <= i + M3;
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
                    le4.I(i3).a0(this.R.I0(), this.R, 1, 0);
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                    invalidate();
                } else if (i2 == 1) {
                    if (MediaController.x().H(this.R)) {
                        MediaController.x().l(true, true, false, false);
                    }
                    this.W = 0;
                    le4.I(i3).g(this.R.I0());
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

    public void setGlobalGradientView(zm4 zm4Var) {
        this.o0 = zm4Var;
    }

    public void setNeedPlayMessageListener(zjf zjfVar) {
        this.m0 = zjfVar;
    }

    @Override // tue
    public final void updateColors() {
        z77 z77Var;
        try {
            TextPaint textPaint = this.l0;
            wue wueVar = this.g0;
            if (textPaint != null) {
                textPaint.setColor(ave.u0(ave.A6, wueVar));
            }
            RadialProgress2 radialProgress2 = this.a0;
            if (radialProgress2 != null && this.f != 0 && (z77Var = this.R) != null) {
                radialProgress2.k(ave.u0(z77Var.c4() ? ave.yc : ave.Te, wueVar));
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // js3
    public final void m(long j, long j2) {
    }
}
