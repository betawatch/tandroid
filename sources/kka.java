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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class kka extends FrameLayout implements ls3, as7, ptb {
    public int E;
    public lm F;
    public float G;
    public float H;
    public StaticLayout I;
    public int J;
    public lm K;
    public float L;
    public float M;
    public StaticLayout N;
    public u87 O;
    public boolean P;
    public final int Q;
    public final int R;
    public byte S;
    public int T;
    public final RadialProgress2 U;
    public final boolean V;
    public StaticLayout W;
    public final SpannableStringBuilder a;
    public int a0;
    public final ei2 b;
    public final TextPaint b0;
    public boolean c;
    public final TextPaint c0;
    public boolean d;
    public final stb d0;
    public boolean e;
    public boolean e0;
    public byte f;
    public float f0;
    public boolean g0;
    public int h;
    public float h0;
    public final TextPaint i0;
    public ric j0;
    public float k0;
    public mn4 l0;
    public int n;
    public final int r;
    public StaticLayout s;
    public float w;
    public float x;
    public lm y;

    /* JADX WARN: Multi-variable type inference failed */
    public kka(int i, stb stbVar, Context context) {
        super(context);
        this.r = pl.M(9.0f);
        this.E = pl.M(29.0f);
        this.J = pl.M(29.0f);
        int i2 = ygc.t0;
        this.Q = i2;
        this.g0 = true;
        this.h0 = 0.0f;
        this.k0 = 1.0f;
        this.d0 = stbVar;
        this.V = i;
        setFocusable(true);
        setImportantForAccessibility(1);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, stbVar);
        this.U = radialProgress2;
        radialProgress2.g(wtb.Ze, wtb.af, wtb.ld, wtb.md);
        this.R = ns3.q(i2).k();
        setWillNotDraw(false);
        ei2 ei2Var = new ei2(22, stbVar, context);
        this.b = ei2Var;
        ei2Var.setVisibility(4);
        ei2Var.b(-1, wtb.d6, wtb.k7);
        ei2Var.setDrawUnchecked(false);
        ei2Var.setDrawBackgroundAsArc(3);
        boolean z = qf6.a0;
        addView(ei2Var, sye.d(24, 24.0f, (z ? 5 : 3) | 48, z ? 0.0f : 38.1f, 32.1f, z ? 6.0f : 0.0f, 0.0f));
        if (i == 1) {
            TextPaint textPaint = new TextPaint(1);
            this.b0 = textPaint;
            textPaint.setTextSize(pl.M(13.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.a = spannableStringBuilder;
            spannableStringBuilder.setSpan(new pr3(), 0, 1, 0);
        }
        TextPaint textPaint2 = new TextPaint(1);
        this.c0 = textPaint2;
        textPaint2.setTextSize(pl.M(13.0f));
        if (stbVar != null) {
            TextPaint textPaint3 = new TextPaint(1);
            this.i0 = textPaint3;
            textPaint3.setTypeface(pl.o());
            textPaint3.setTextSize(pl.M(15.0f));
            textPaint3.setColor(wtb.v0(wtb.G6, stbVar));
        }
    }

    private int getIconForCurrentState() {
        byte b = this.S;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        return b == 4 ? 3 : 0;
    }

    private int getMiniIconForCurrentState() {
        int i = this.T;
        if (i < 0) {
            return 4;
        }
        return i == 0 ? 2 : 3;
    }

    @Override // ls3
    public final void B(boolean z) {
        g(true, z);
    }

    @Override // ls3
    public final void O(String str) {
        this.U.o(true, 1.0f);
        g(false, true);
    }

    public void a() {
        byte b = this.S;
        int i = this.Q;
        RadialProgress2 radialProgress2 = this.U;
        if (b == 0) {
            if (this.T == 0) {
                this.O.P = true;
                qe4.H(i).Z(this.O.F0(), this.O, 1, 0);
            }
            if (d(this.O)) {
                if (this.f == 2 && this.T != 1) {
                    this.T = 1;
                    radialProgress2.o(false, 0.0f);
                    radialProgress2.k(getMiniIconForCurrentState(), false, true);
                }
                this.S = (byte) 1;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
                return;
            }
            return;
        }
        if (b == 1) {
            if (MediaController.z().U(this.O, true)) {
                this.S = (byte) 0;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
                return;
            }
            return;
        }
        if (b == 2) {
            radialProgress2.o(false, 0.0f);
            this.O.P = true;
            qe4.H(i).Z(this.O.F0(), this.O, 1, 0);
            this.S = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
            return;
        }
        if (b == 4) {
            qe4.H(i).g(this.O.F0());
            this.S = (byte) 2;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void b(Canvas canvas) {
        StaticLayout staticLayout;
        stb stbVar = this.d0;
        if (this.V) {
            this.b0.setColor(wtb.v0(wtb.A6, stbVar));
        }
        StaticLayout staticLayout2 = this.W;
        int i = this.r;
        int i2 = 0;
        if (staticLayout2 != null) {
            canvas.save();
            canvas.translate(pl.M(qf6.a0 ? 24.0f : pl.C) + (qf6.a0 ? 0 : this.a0), i);
            this.W.draw(canvas);
            canvas.restore();
        }
        if (this.s != null) {
            int alpha = wtb.f3.getAlpha();
            float f = this.h0;
            if (f != 1.0f) {
                wtb.f3.setAlpha((int) (alpha * f));
            }
            canvas.save();
            int M = pl.M(qf6.a0 ? 24.0f : pl.C);
            if (qf6.a0 && (staticLayout = this.W) != null) {
                i2 = staticLayout.getWidth() + pl.M(qf6.a0 ? 12.0f : 4.0f);
            }
            canvas.translate(((M + i2) + (qf6.a0 ? this.s.getWidth() - this.x : 0.0f)) - this.w, i);
            this.s.draw(canvas);
            pm.drawAnimatedEmojis(canvas, this.s, this.y, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.h0 != 1.0f) {
                wtb.f3.setAlpha(alpha);
            }
        }
        if (this.N != null) {
            this.c0.setColor(wtb.v0(wtb.G6, stbVar));
            canvas.save();
            canvas.translate((pl.M(qf6.a0 ? 24.0f : pl.C) + (qf6.a0 ? this.N.getWidth() - this.M : 0.0f)) - this.L, this.J);
            this.N.draw(canvas);
            canvas.restore();
        }
        if (this.I != null) {
            wtb.g3.setColor(wtb.v0(wtb.z6, stbVar));
            int alpha2 = wtb.g3.getAlpha();
            float f2 = this.h0;
            if (f2 != 1.0f) {
                wtb.g3.setAlpha((int) (alpha2 * f2));
            }
            canvas.save();
            canvas.translate((pl.M(qf6.a0 ? 24.0f : pl.C) + (qf6.a0 ? this.I.getWidth() - this.H : 0.0f)) - this.G, this.E);
            this.I.draw(canvas);
            pm.drawAnimatedEmojis(canvas, this.I, this.F, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.h0 != 1.0f) {
                wtb.g3.setAlpha(alpha2);
            }
        }
        int v0 = wtb.v0(this.d ? wtb.ae : wtb.Zd, stbVar);
        RadialProgress2 radialProgress2 = this.U;
        radialProgress2.d = v0;
        radialProgress2.H = this.h0;
        radialProgress2.draw(canvas);
        if (this.c) {
            if (qf6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, (getWidth() - pl.M(72.0f)) - getPaddingRight(), getHeight() - 1, wtb.U0("paintDivider", stbVar));
            } else {
                canvas.drawLine(pl.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, wtb.U0("paintDivider", stbVar));
            }
        }
    }

    public final void c(Canvas canvas) {
        boolean z = this.e0;
        float f = this.f0;
        if (z) {
            if (f != 1.0f) {
                this.f0 = f + 0.10666667f;
                invalidate();
            }
        } else {
            if (f == 0.0f) {
                return;
            }
            if (f != 0.0f) {
                this.f0 = f - 0.10666667f;
                invalidate();
            }
        }
        this.f0 = Utilities.i(this.f0, 1.0f, 0.0f);
        int measuredWidth = (getMeasuredWidth() - pl.M(12.0f)) - wtb.Y0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - wtb.Y0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.f0;
        canvas.scale(f2, f2, (wtb.Y0.getIntrinsicWidth() / 2.0f) + measuredWidth, (wtb.Y0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = wtb.Y0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, wtb.Y0.getIntrinsicHeight() + measuredHeight);
        wtb.Y0.draw(canvas);
        canvas.restore();
    }

    public boolean d(u87 u87Var) {
        ric ricVar = this.j0;
        return ricVar != null && ((Boolean) ricVar.a(u87Var)).booleanValue();
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        g(false, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.g0;
        if (z) {
            float f = this.h0;
            if (f != 1.0f) {
                this.h0 = f + 0.10666667f;
                invalidate();
                this.h0 = Utilities.i(this.h0, 1.0f, 0.0f);
                if (this.k0 != 1.0f || this.l0 == null) {
                    b(canvas);
                    c(canvas);
                    super.dispatchDraw(canvas);
                }
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.k0) * 255.0f), 31);
                this.l0.setViewType(4);
                this.l0.updateColors();
                this.l0.f();
                this.l0.draw(canvas);
                canvas.restore();
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (this.k0 * 255.0f), 31);
                b(canvas);
                super.dispatchDraw(canvas);
                c(canvas);
                canvas.restore();
                return;
            }
        }
        if (!z) {
            float f2 = this.h0;
            if (f2 != 0.0f) {
                this.h0 = f2 - 0.10666667f;
                invalidate();
            }
        }
        this.h0 = Utilities.i(this.h0, 1.0f, 0.0f);
        if (this.k0 != 1.0f) {
        }
        b(canvas);
        c(canvas);
        super.dispatchDraw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        ei2 ei2Var = this.b;
        if (ei2Var.getVisibility() != 0) {
            ei2Var.setVisibility(0);
        }
        ei2Var.a(z, z2);
    }

    public final void f(u87 u87Var, boolean z) {
        this.c = z;
        this.O = u87Var;
        TLRPC.Document F0 = u87Var.F0();
        TLRPC.PhotoSize x = F0 != null ? qe4.x(F0.thumbs, 360, false, null, false) : null;
        boolean z2 = x instanceof TLRPC.TL_photoSize;
        RadialProgress2 radialProgress2 = this.U;
        if (z2 || (x instanceof TLRPC.TL_photoSizeProgressive)) {
            radialProgress2.i(x, F0, u87Var);
        } else {
            Bitmap bitmap = u87Var.J1;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap != null) {
                radialProgress2.w.f0(bitmap);
            } else {
                String u0 = u87Var.u0(true);
                if (TextUtils.isEmpty(u0)) {
                    radialProgress2.i(null, null, null);
                } else {
                    radialProgress2.h(u0);
                }
            }
        }
        g(false, false);
        requestLayout();
    }

    public final void g(boolean z, boolean z2) {
        byte b;
        String T0 = this.O.T0();
        if (TextUtils.isEmpty(T0)) {
            return;
        }
        u87 u87Var = this.O;
        boolean z3 = u87Var.y0 || u87Var.z0;
        if (mka.w0 && u87Var.J3() && ((int) u87.B0(this.O.k)) != 0) {
            b = z3 ? (byte) 1 : (byte) 2;
            this.f = b;
            z3 = true;
        } else {
            this.f = (byte) 0;
            this.T = -1;
            b = 0;
        }
        int i = this.Q;
        RadialProgress2 radialProgress2 = this.U;
        if (b == 0) {
            if (z3) {
                ns3.q(i).v(this);
                boolean H = MediaController.z().H(this.O);
                if (!H || (H && MediaController.z().G())) {
                    this.S = (byte) 0;
                } else {
                    this.S = (byte) 1;
                }
                radialProgress2.o(z2, 1.0f);
                radialProgress2.setIcon(getIconForCurrentState(), z, z2);
                invalidate();
                return;
            }
            ns3.q(i).a(T0, this.O, this);
            if (qe4.H(i).U(T0)) {
                this.S = (byte) 4;
                Float s = dr5.z().s(T0);
                if (s != null) {
                    radialProgress2.o(z2, s.floatValue());
                } else {
                    radialProgress2.o(z2, 0.0f);
                }
            } else {
                this.S = (byte) 2;
                radialProgress2.o(z2, 0.0f);
            }
            radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            invalidate();
            return;
        }
        radialProgress2.l(wtb.v0(this.O.P3() ? wtb.Ec : wtb.Ze, this.d0));
        boolean H2 = MediaController.z().H(this.O);
        if (!H2 || (H2 && MediaController.z().G())) {
            this.S = (byte) 0;
        } else {
            this.S = (byte) 1;
        }
        radialProgress2.setIcon(getIconForCurrentState(), z, z2);
        if (this.f == 1) {
            ns3.q(i).v(this);
            this.T = -1;
            radialProgress2.k(getMiniIconForCurrentState(), z, z2);
            return;
        }
        ns3.q(i).a(T0, this.O, this);
        if (!qe4.H(i).U(T0)) {
            this.T = 0;
            radialProgress2.k(getMiniIconForCurrentState(), z, z2);
            return;
        }
        this.T = 1;
        radialProgress2.k(getMiniIconForCurrentState(), z, z2);
        Float s2 = dr5.z().s(T0);
        if (s2 != null) {
            radialProgress2.o(z2, s2.floatValue());
        } else {
            radialProgress2.o(z2, 0.0f);
        }
    }

    public u87 getMessage() {
        return this.O;
    }

    @Override // ls3
    public int getObserverTag() {
        return this.R;
    }

    @Override // ls3
    public final void h(long j, long j2) {
        this.U.o(true, Math.min(1.0f, j / j2));
        if (this.f != 0) {
            if (this.T != 1) {
                g(false, true);
            }
        } else if (this.S != 4) {
            g(false, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.U.e();
        g(false, false);
        int i = this.Q;
        es7.f(i).b(this, es7.f2);
        es7.f(i).b(this, es7.g2);
        es7.f(i).b(this, es7.h2);
        this.y = pm.update(0, this, this.y, this.s);
        this.F = pm.update(0, this, this.F, this.I);
        this.K = pm.update(0, this, this.K, this.N);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.Q;
        ns3.q(i).v(this);
        this.U.f();
        es7.f(i).n(this, es7.f2);
        es7.f(i).n(this, es7.g2);
        es7.f(i).n(this, es7.h2);
        pm.release(this, this.y);
        pm.release(this, this.F);
        pm.release(this, this.K);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        if (this.O.J3()) {
            accessibilityNodeInfo.setText(qf6.a0("AccDescrMusicInfo", null, 2131754827, this.O.x1(true), this.O.z1(true)));
        } else if (this.s != null && this.I != null) {
            accessibilityNodeInfo.setText(((Object) this.s.getText()) + ", " + ((Object) this.I.getText()));
        }
        if (this.b.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
        int iconForCurrentState = getIconForCurrentState();
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState != 1 ? iconForCurrentState != 2 ? iconForCurrentState != 3 ? qf6.M0(2131754925, "AccActionPlay") : qf6.M0(2131754937, "AccActionCancelDownload") : qf6.M0(2131754934, "AccActionDownload") : qf6.M0(2131754926, "AccActionPause")));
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
        CharSequence x1;
        CharSequence x12;
        TextPaint textPaint;
        this.I = null;
        this.s = null;
        this.N = null;
        int size = (View.MeasureSpec.getSize(i) - pl.M(pl.C)) - pl.M(28.0f);
        TextPaint textPaint2 = this.b0;
        boolean z = this.V;
        if (z) {
            String e1 = qf6.e1(this.O.k.date);
            int ceil = (int) Math.ceil(textPaint2.measureText(e1));
            this.W = md2.K1(e1, textPaint2, ceil, ceil, 0, 1);
            this.a0 = pl.M(20.0f) + ((size - ceil) - pl.M(8.0f));
            i3 = pl.M(12.0f) + ceil;
        } else {
            i3 = 0;
        }
        stb stbVar = this.d0;
        if (z) {
            try {
            } catch (Exception e) {
                e = e;
                f = 4.0f;
                ve4.g(e, true);
                if (this.O.s2()) {
                }
                if (z) {
                }
                CharSequence replace = this.O.x1(true).replace('\n', ' ');
                x1 = pl.x1(replace, this.O.a2, stbVar);
                if (x1 != null) {
                }
                if (z) {
                }
                if (!z) {
                }
                if (this.O.M0() > 0.0d) {
                }
                staticLayout = new StaticLayout(SpannableStringBuilder.valueOf(TextUtils.ellipsize(replace, textPaint2, size - textPaint2.measureText(r5), TextUtils.TruncateAt.END)).append((CharSequence) r5), textPaint2, size + pl.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.I = staticLayout;
                this.G = staticLayout.getLineCount() > 0 ? this.I.getLineLeft(0) : 0.0f;
                this.H = this.I.getLineCount() > 0 ? this.I.getLineWidth(0) : 0.0f;
                this.F = pm.update(0, this, this.F, this.I);
                setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(56.0f) + (this.N != null ? pl.M(18.0f) : 0) + (this.c ? 1 : 0));
                if (qf6.a0) {
                }
                int M = pl.M(f) + r0;
                this.h = M;
                int M2 = pl.M(6.0f);
                this.n = M2;
                this.U.p(M, M2, pl.M(48.0f) + r0, pl.M(50.0f));
                measureChildWithMargins(this.b, i, 0, i2, 0);
                if (this.N == null) {
                }
            }
            if (u87.R4(this.O.k) || this.O.h4()) {
                c = uj4.c(this.O, true, 1, null);
                f = 4.0f;
                x12 = pl.x1(c, this.O.a2, stbVar);
                if (x12 != null) {
                    c = x12;
                }
                textPaint = this.i0;
                if (textPaint == null) {
                    textPaint = wtb.f3;
                }
                StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(c, textPaint, size - i3, TextUtils.TruncateAt.END), textPaint, (pl.M(4.0f) + size) - i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.s = staticLayout2;
                this.w = staticLayout2.getLineCount() <= 0 ? this.s.getLineLeft(0) : 0.0f;
                this.x = this.s.getLineCount() <= 0 ? this.s.getLineWidth(0) : 0.0f;
                this.y = pm.update(0, this, this.y, this.s);
                if (this.O.s2()) {
                    CharSequence x13 = pl.x1(TextUtils.isEmpty(this.O.k.message) ? "" : tx3.m(this.O.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), wtb.o2.getFontMetricsInt(), false, null, 0), this.O.a2, stbVar);
                    if (x13 != null) {
                        String str = (String) this.O.a2.get(0);
                        TextPaint textPaint3 = this.c0;
                        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(pl.R(x13, str, size, textPaint3), textPaint3, size, TextUtils.TruncateAt.END), textPaint3, pl.M(f) + size, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        this.N = staticLayout3;
                        this.L = staticLayout3.getLineCount() > 0 ? this.N.getLineLeft(0) : 0.0f;
                        this.M = this.N.getLineCount() > 0 ? this.N.getLineWidth(0) : 0.0f;
                    }
                    this.K = pm.update(0, this, this.K, this.N);
                }
                if (z) {
                    try {
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                    }
                    if (u87.R4(this.O.k) || this.O.h4()) {
                        String h0 = pl.h0((int) this.O.M0(), false, false);
                        if (!z) {
                            textPaint2 = wtb.g3;
                        }
                        staticLayout = new StaticLayout(TextUtils.ellipsize(h0, textPaint2, size, TextUtils.TruncateAt.END), textPaint2, size + pl.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        this.I = staticLayout;
                        this.G = staticLayout.getLineCount() > 0 ? this.I.getLineLeft(0) : 0.0f;
                        this.H = this.I.getLineCount() > 0 ? this.I.getLineWidth(0) : 0.0f;
                        this.F = pm.update(0, this, this.F, this.I);
                        setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(56.0f) + (this.N != null ? pl.M(18.0f) : 0) + (this.c ? 1 : 0));
                        int x = qf6.a0 ? x07.x(8.0f, View.MeasureSpec.getSize(i), pl.M(52.0f)) : pl.M(8.0f);
                        int M3 = pl.M(f) + x;
                        this.h = M3;
                        int M22 = pl.M(6.0f);
                        this.n = M22;
                        this.U.p(M3, M22, pl.M(48.0f) + x, pl.M(50.0f));
                        measureChildWithMargins(this.b, i, 0, i2, 0);
                        if (this.N == null) {
                            this.E = pl.M(29.0f);
                            return;
                        } else {
                            this.J = pl.M(29.0f);
                            this.E = pl.M(18.0f) + pl.M(29.0f);
                            return;
                        }
                    }
                }
                CharSequence replace2 = this.O.x1(true).replace('\n', ' ');
                x1 = pl.x1(replace2, this.O.a2, stbVar);
                if (x1 != null) {
                    replace2 = x1;
                }
                if (z) {
                    replace2 = new SpannableStringBuilder(replace2).append(' ').append((CharSequence) this.a).append(' ').append(uj4.c(this.O, true, 1, null));
                }
                if (!z) {
                    textPaint2 = wtb.g3;
                }
                String concat = this.O.M0() > 0.0d ? " • ".concat(qf6.R((int) Math.ceil(this.O.M0()))) : "";
                staticLayout = new StaticLayout(SpannableStringBuilder.valueOf(TextUtils.ellipsize(replace2, textPaint2, size - textPaint2.measureText(concat), TextUtils.TruncateAt.END)).append((CharSequence) concat), textPaint2, size + pl.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.I = staticLayout;
                this.G = staticLayout.getLineCount() > 0 ? this.I.getLineLeft(0) : 0.0f;
                this.H = this.I.getLineCount() > 0 ? this.I.getLineWidth(0) : 0.0f;
                this.F = pm.update(0, this, this.F, this.I);
                setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(56.0f) + (this.N != null ? pl.M(18.0f) : 0) + (this.c ? 1 : 0));
                if (qf6.a0) {
                }
                int M32 = pl.M(f) + x;
                this.h = M32;
                int M222 = pl.M(6.0f);
                this.n = M222;
                this.U.p(M32, M222, pl.M(48.0f) + x, pl.M(50.0f));
                measureChildWithMargins(this.b, i, 0, i2, 0);
                if (this.N == null) {
                }
            }
        }
        c = this.O.z1(true).replace('\n', ' ');
        f = 4.0f;
        x12 = pl.x1(c, this.O.a2, stbVar);
        if (x12 != null) {
        }
        textPaint = this.i0;
        if (textPaint == null) {
        }
        StaticLayout staticLayout22 = new StaticLayout(TextUtils.ellipsize(c, textPaint, size - i3, TextUtils.TruncateAt.END), textPaint, (pl.M(4.0f) + size) - i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.s = staticLayout22;
        this.w = staticLayout22.getLineCount() <= 0 ? this.s.getLineLeft(0) : 0.0f;
        this.x = this.s.getLineCount() <= 0 ? this.s.getLineWidth(0) : 0.0f;
        this.y = pm.update(0, this, this.y, this.s);
        if (this.O.s2()) {
        }
        if (z) {
        }
        CharSequence replace22 = this.O.x1(true).replace('\n', ' ');
        x1 = pl.x1(replace22, this.O.a2, stbVar);
        if (x1 != null) {
        }
        if (z) {
        }
        if (!z) {
        }
        if (this.O.M0() > 0.0d) {
        }
        staticLayout = new StaticLayout(SpannableStringBuilder.valueOf(TextUtils.ellipsize(replace22, textPaint2, size - textPaint2.measureText(concat), TextUtils.TruncateAt.END)).append((CharSequence) concat), textPaint2, size + pl.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.I = staticLayout;
        this.G = staticLayout.getLineCount() > 0 ? this.I.getLineLeft(0) : 0.0f;
        this.H = this.I.getLineCount() > 0 ? this.I.getLineWidth(0) : 0.0f;
        this.F = pm.update(0, this, this.F, this.I);
        setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(56.0f) + (this.N != null ? pl.M(18.0f) : 0) + (this.c ? 1 : 0));
        if (qf6.a0) {
        }
        int M322 = pl.M(f) + x;
        this.h = M322;
        int M2222 = pl.M(6.0f);
        this.n = M2222;
        this.U.p(M322, M2222, pl.M(48.0f) + x, pl.M(50.0f));
        measureChildWithMargins(this.b, i, 0, i2, 0);
        if (this.N == null) {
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
        if (this.O == null) {
            return super.onTouchEvent(motionEvent);
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int M3 = pl.M(36.0f);
        boolean z2 = this.T >= 0 && x >= (M2 = this.h + (M = pl.M(27.0f))) && x <= M2 + M3 && y >= (i = this.n + M) && y <= i + M3;
        int action = motionEvent.getAction();
        RadialProgress2 radialProgress2 = this.U;
        if (action == 0) {
            if (z2) {
                this.e = true;
                radialProgress2.n(true, true);
                invalidate();
            } else if (this.P && radialProgress2.a.contains(x, y)) {
                requestDisallowInterceptTouchEvent(true);
                this.d = true;
                radialProgress2.n(true, false);
                invalidate();
            }
            z = true;
            radialProgress2.n(this.e, true);
            boolean z3 = !z || this.d;
            if (motionEvent.getAction() == 3) {
                return z3;
            }
            this.e = false;
            this.d = false;
            radialProgress2.n(false, false);
            radialProgress2.n(this.e, true);
            return false;
        }
        if (motionEvent.getAction() == 1) {
            if (this.e) {
                this.e = false;
                playSoundEffect(0);
                int i2 = this.T;
                int i3 = this.Q;
                if (i2 == 0) {
                    this.T = 1;
                    radialProgress2.o(false, 0.0f);
                    qe4.H(i3).Z(this.O.F0(), this.O, 1, 0);
                    radialProgress2.k(getMiniIconForCurrentState(), false, true);
                    invalidate();
                } else if (i2 == 1) {
                    if (MediaController.z().H(this.O)) {
                        MediaController.z().m(true, true, false, false);
                    }
                    this.T = 0;
                    qe4.H(i3).g(this.O.F0());
                    radialProgress2.k(getMiniIconForCurrentState(), false, true);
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
        radialProgress2.n(this.e, true);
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
        this.P = z;
    }

    public void setEnterAnimationAlpha(float f) {
        if (this.k0 != f) {
            this.k0 = f;
            invalidate();
        }
    }

    public void setGlobalGradientView(mn4 mn4Var) {
        this.l0 = mn4Var;
    }

    public void setNeedPlayMessageListener(ric ricVar) {
        this.j0 = ricVar;
    }

    @Override // ptb
    public final void updateColors() {
        u87 u87Var;
        try {
            TextPaint textPaint = this.i0;
            stb stbVar = this.d0;
            if (textPaint != null) {
                textPaint.setColor(wtb.v0(wtb.G6, stbVar));
            }
            RadialProgress2 radialProgress2 = this.U;
            if (radialProgress2 != null && this.f != 0 && (u87Var = this.O) != null) {
                radialProgress2.l(wtb.v0(u87Var.P3() ? wtb.Ec : wtb.Ze, stbVar));
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ls3
    public final void m(long j, long j2) {
    }

    public kka(Context context) {
        this(0, null, context);
    }
}
