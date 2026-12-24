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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class fqa extends FrameLayout implements mt3, tw7, h0c {
    public int E;
    public xm F;
    public float G;
    public float H;
    public StaticLayout I;
    public int J;
    public xm K;
    public float L;
    public float M;
    public StaticLayout N;
    public fc7 O;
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
    public final yi2 b;
    public final TextPaint b0;
    public boolean c;
    public final TextPaint c0;
    public boolean d;
    public final k0c d0;
    public boolean e;
    public boolean e0;
    public byte f;
    public float f0;
    public boolean g0;
    public int h;
    public float h0;
    public final TextPaint i0;
    public dqc j0;
    public float k0;
    public po4 l0;
    public int n;
    public final int r;
    public StaticLayout s;
    public float w;
    public float x;
    public xm y;

    /* JADX WARN: Multi-variable type inference failed */
    public fqa(int i, k0c k0cVar, Context context) {
        super(context);
        this.r = bm.M(9.0f);
        this.E = bm.M(29.0f);
        this.J = bm.M(29.0f);
        int i2 = znc.t0;
        this.Q = i2;
        this.g0 = true;
        this.h0 = 0.0f;
        this.k0 = 1.0f;
        this.d0 = k0cVar;
        this.V = i;
        setFocusable(true);
        setImportantForAccessibility(1);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, k0cVar);
        this.U = radialProgress2;
        radialProgress2.f(p0c.Te, p0c.Ue, p0c.fd, p0c.gd);
        this.R = ot3.q(i2).k();
        setWillNotDraw(false);
        yi2 yi2Var = new yi2(22, k0cVar, context);
        this.b = yi2Var;
        yi2Var.setVisibility(4);
        yi2Var.b(-1, p0c.X5, p0c.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(3);
        boolean z = wi6.a0;
        addView(yi2Var, o6f.d(24, 24.0f, (z ? 5 : 3) | 48, z ? 0.0f : 38.1f, 32.1f, z ? 6.0f : 0.0f, 0.0f));
        if (i == 1) {
            TextPaint textPaint = new TextPaint(1);
            this.b0 = textPaint;
            textPaint.setTextSize(bm.M(13.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.a = spannableStringBuilder;
            spannableStringBuilder.setSpan(new qs3(), 0, 1, 0);
        }
        TextPaint textPaint2 = new TextPaint(1);
        this.c0 = textPaint2;
        textPaint2.setTextSize(bm.M(13.0f));
        if (k0cVar != null) {
            TextPaint textPaint3 = new TextPaint(1);
            this.i0 = textPaint3;
            textPaint3.setTypeface(bm.o());
            textPaint3.setTextSize(bm.M(15.0f));
            textPaint3.setColor(p0c.u0(p0c.A6, k0cVar));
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

    @Override // mt3
    public final void C(boolean z) {
        g(true, z);
    }

    @Override // mt3
    public final void N(String str) {
        this.U.n(true, 1.0f);
        g(false, true);
    }

    public void a() {
        byte b = this.S;
        int i = this.Q;
        RadialProgress2 radialProgress2 = this.U;
        if (b == 0) {
            if (this.T == 0) {
                this.O.P = true;
                uf4.I(i).a0(this.O.I0(), this.O, 1, 0);
            }
            if (d(this.O)) {
                if (this.f == 2 && this.T != 1) {
                    this.T = 1;
                    radialProgress2.n(false, 0.0f);
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                }
                this.S = (byte) 1;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
                return;
            }
            return;
        }
        if (b == 1) {
            if (MediaController.y().P(this.O, true)) {
                this.S = (byte) 0;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
                return;
            }
            return;
        }
        if (b == 2) {
            radialProgress2.n(false, 0.0f);
            this.O.P = true;
            uf4.I(i).a0(this.O.I0(), this.O, 1, 0);
            this.S = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
            return;
        }
        if (b == 4) {
            uf4.I(i).g(this.O.I0());
            this.S = (byte) 2;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void b(Canvas canvas) {
        StaticLayout staticLayout;
        k0c k0cVar = this.d0;
        if (this.V) {
            this.b0.setColor(p0c.u0(p0c.u6, k0cVar));
        }
        StaticLayout staticLayout2 = this.W;
        int i = this.r;
        int i2 = 0;
        if (staticLayout2 != null) {
            canvas.save();
            canvas.translate(bm.M(wi6.a0 ? 24.0f : bm.C) + (wi6.a0 ? 0 : this.a0), i);
            this.W.draw(canvas);
            canvas.restore();
        }
        if (this.s != null) {
            int alpha = p0c.Z2.getAlpha();
            float f = this.h0;
            if (f != 1.0f) {
                p0c.Z2.setAlpha((int) (alpha * f));
            }
            canvas.save();
            int M = bm.M(wi6.a0 ? 24.0f : bm.C);
            if (wi6.a0 && (staticLayout = this.W) != null) {
                i2 = staticLayout.getWidth() + bm.M(wi6.a0 ? 12.0f : 4.0f);
            }
            canvas.translate(((M + i2) + (wi6.a0 ? this.s.getWidth() - this.x : 0.0f)) - this.w, i);
            this.s.draw(canvas);
            bn.drawAnimatedEmojis(canvas, this.s, this.y, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.h0 != 1.0f) {
                p0c.Z2.setAlpha(alpha);
            }
        }
        if (this.N != null) {
            this.c0.setColor(p0c.u0(p0c.A6, k0cVar));
            canvas.save();
            canvas.translate((bm.M(wi6.a0 ? 24.0f : bm.C) + (wi6.a0 ? this.N.getWidth() - this.M : 0.0f)) - this.L, this.J);
            this.N.draw(canvas);
            canvas.restore();
        }
        if (this.I != null) {
            p0c.a3.setColor(p0c.u0(p0c.t6, k0cVar));
            int alpha2 = p0c.a3.getAlpha();
            float f2 = this.h0;
            if (f2 != 1.0f) {
                p0c.a3.setAlpha((int) (alpha2 * f2));
            }
            canvas.save();
            canvas.translate((bm.M(wi6.a0 ? 24.0f : bm.C) + (wi6.a0 ? this.I.getWidth() - this.H : 0.0f)) - this.G, this.E);
            this.I.draw(canvas);
            bn.drawAnimatedEmojis(canvas, this.I, this.F, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.h0 != 1.0f) {
                p0c.a3.setAlpha(alpha2);
            }
        }
        int u0 = p0c.u0(this.d ? p0c.Ud : p0c.Td, k0cVar);
        RadialProgress2 radialProgress2 = this.U;
        radialProgress2.d = u0;
        radialProgress2.H = this.h0;
        radialProgress2.draw(canvas);
        if (this.c) {
            if (wi6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, (getWidth() - bm.M(72.0f)) - getPaddingRight(), getHeight() - 1, p0c.U0(k0cVar));
            } else {
                canvas.drawLine(bm.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, p0c.U0(k0cVar));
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
        int measuredWidth = (getMeasuredWidth() - bm.M(12.0f)) - p0c.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - p0c.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.f0;
        canvas.scale(f2, f2, (p0c.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (p0c.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = p0c.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, p0c.W0.getIntrinsicHeight() + measuredHeight);
        p0c.W0.draw(canvas);
        canvas.restore();
    }

    public boolean d(fc7 fc7Var) {
        dqc dqcVar = this.j0;
        return dqcVar != null && ((Boolean) dqcVar.a(fc7Var)).booleanValue();
    }

    @Override // tw7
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
        yi2 yi2Var = this.b;
        if (yi2Var.getVisibility() != 0) {
            yi2Var.setVisibility(0);
        }
        yi2Var.a(z, z2);
    }

    public final void f(fc7 fc7Var, boolean z) {
        this.c = z;
        this.O = fc7Var;
        TLRPC.Document I0 = fc7Var.I0();
        TLRPC.PhotoSize y = I0 != null ? uf4.y(I0.thumbs, 360, false, null, false) : null;
        boolean z2 = y instanceof TLRPC.TL_photoSize;
        RadialProgress2 radialProgress2 = this.U;
        if (z2 || (y instanceof TLRPC.TL_photoSizeProgressive)) {
            radialProgress2.h(y, I0, fc7Var);
        } else {
            Bitmap bitmap = fc7Var.J1;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap != null) {
                radialProgress2.w.d0(bitmap);
            } else {
                String v0 = fc7Var.v0(true);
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
        String W0 = this.O.W0();
        if (TextUtils.isEmpty(W0)) {
            return;
        }
        fc7 fc7Var = this.O;
        boolean z3 = fc7Var.y0 || fc7Var.z0;
        if (hqa.v0 && fc7Var.S3() && ((int) fc7.E0(this.O.k)) != 0) {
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
                ot3.q(i).v(this);
                boolean H = MediaController.y().H(this.O);
                if (!H || (H && MediaController.y().G())) {
                    this.S = (byte) 0;
                } else {
                    this.S = (byte) 1;
                }
                radialProgress2.n(z2, 1.0f);
                radialProgress2.setIcon(getIconForCurrentState(), z, z2);
                invalidate();
                return;
            }
            ot3.q(i).a(W0, this.O, this);
            if (uf4.I(i).V(W0)) {
                this.S = (byte) 4;
                Float s = fu5.z().s(W0);
                if (s != null) {
                    radialProgress2.n(z2, s.floatValue());
                } else {
                    radialProgress2.n(z2, 0.0f);
                }
            } else {
                this.S = (byte) 2;
                radialProgress2.n(z2, 0.0f);
            }
            radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            invalidate();
            return;
        }
        radialProgress2.k(p0c.u0(this.O.Y3() ? p0c.yc : p0c.Te, this.d0));
        boolean H2 = MediaController.y().H(this.O);
        if (!H2 || (H2 && MediaController.y().G())) {
            this.S = (byte) 0;
        } else {
            this.S = (byte) 1;
        }
        radialProgress2.setIcon(getIconForCurrentState(), z, z2);
        if (this.f == 1) {
            ot3.q(i).v(this);
            this.T = -1;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            return;
        }
        ot3.q(i).a(W0, this.O, this);
        if (!uf4.I(i).V(W0)) {
            this.T = 0;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            return;
        }
        this.T = 1;
        radialProgress2.j(getMiniIconForCurrentState(), z, z2);
        Float s2 = fu5.z().s(W0);
        if (s2 != null) {
            radialProgress2.n(z2, s2.floatValue());
        } else {
            radialProgress2.n(z2, 0.0f);
        }
    }

    public fc7 getMessage() {
        return this.O;
    }

    @Override // mt3
    public int getObserverTag() {
        return this.R;
    }

    @Override // mt3
    public final void h(long j, long j2) {
        this.U.n(true, Math.min(1.0f, j / j2));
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
        this.U.d();
        g(false, false);
        int i = this.Q;
        xw7.f(i).b(this, xw7.h2);
        xw7.f(i).b(this, xw7.i2);
        xw7.f(i).b(this, xw7.j2);
        this.y = bn.update(0, this, this.y, this.s);
        this.F = bn.update(0, this, this.F, this.I);
        this.K = bn.update(0, this, this.K, this.N);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.Q;
        ot3.q(i).v(this);
        this.U.e();
        xw7.f(i).n(this, xw7.h2);
        xw7.f(i).n(this, xw7.i2);
        xw7.f(i).n(this, xw7.j2);
        bn.release(this, this.y);
        bn.release(this, this.F);
        bn.release(this, this.K);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        if (this.O.S3()) {
            accessibilityNodeInfo.setText(wi6.a0("AccDescrMusicInfo", null, 2131754827, this.O.A1(true), this.O.C1(true)));
        } else if (this.s != null && this.I != null) {
            accessibilityNodeInfo.setText(((Object) this.s.getText()) + ", " + ((Object) this.I.getText()));
        }
        if (this.b.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
        int iconForCurrentState = getIconForCurrentState();
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState != 1 ? iconForCurrentState != 2 ? iconForCurrentState != 3 ? wi6.M0(2131754925, "AccActionPlay") : wi6.M0(2131754937, "AccActionCancelDownload") : wi6.M0(2131754934, "AccActionDownload") : wi6.M0(2131754926, "AccActionPause")));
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
        this.I = null;
        this.s = null;
        this.N = null;
        int size = (View.MeasureSpec.getSize(i) - bm.M(bm.C)) - bm.M(28.0f);
        TextPaint textPaint2 = this.b0;
        boolean z = this.V;
        if (z) {
            String e1 = wi6.e1(this.O.k.date);
            int ceil = (int) Math.ceil(textPaint2.measureText(e1));
            this.W = yd2.L1(e1, textPaint2, ceil, ceil, 0, 1);
            this.a0 = bm.M(20.0f) + ((size - ceil) - bm.M(8.0f));
            i3 = bm.M(12.0f) + ceil;
        } else {
            i3 = 0;
        }
        k0c k0cVar = this.d0;
        if (z) {
            try {
            } catch (Exception e) {
                e = e;
                f = 4.0f;
                zf4.g(e, true);
                if (this.O.w2()) {
                }
                if (z) {
                }
                CharSequence replace = this.O.A1(true).replace('\n', ' ');
                z1 = bm.z1(replace, this.O.b2, k0cVar);
                if (z1 != null) {
                }
                if (z) {
                }
                if (!z) {
                }
                if (this.O.P0() > 0.0d) {
                }
                staticLayout = new StaticLayout(SpannableStringBuilder.valueOf(TextUtils.ellipsize(replace, textPaint2, size - textPaint2.measureText(r5), TextUtils.TruncateAt.END)).append((CharSequence) r5), textPaint2, size + bm.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.I = staticLayout;
                this.G = staticLayout.getLineCount() > 0 ? this.I.getLineLeft(0) : 0.0f;
                this.H = this.I.getLineCount() > 0 ? this.I.getLineWidth(0) : 0.0f;
                this.F = bn.update(0, this, this.F, this.I);
                setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(56.0f) + (this.N != null ? bm.M(18.0f) : 0) + (this.c ? 1 : 0));
                if (wi6.a0) {
                }
                int M = bm.M(f) + r0;
                this.h = M;
                int M2 = bm.M(6.0f);
                this.n = M2;
                this.U.o(M, M2, bm.M(48.0f) + r0, bm.M(50.0f));
                measureChildWithMargins(this.b, i, 0, i2, 0);
                if (this.N == null) {
                }
            }
            if (fc7.b5(this.O.k) || this.O.q4()) {
                c = vk4.c(this.O, true, 1, null);
                f = 4.0f;
                z12 = bm.z1(c, this.O.b2, k0cVar);
                if (z12 != null) {
                    c = z12;
                }
                textPaint = this.i0;
                if (textPaint == null) {
                    textPaint = p0c.Z2;
                }
                StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(c, textPaint, size - i3, TextUtils.TruncateAt.END), textPaint, (bm.M(4.0f) + size) - i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.s = staticLayout2;
                this.w = staticLayout2.getLineCount() <= 0 ? this.s.getLineLeft(0) : 0.0f;
                this.x = this.s.getLineCount() <= 0 ? this.s.getLineWidth(0) : 0.0f;
                this.y = bn.update(0, this, this.y, this.s);
                if (this.O.w2()) {
                    CharSequence z13 = bm.z1(TextUtils.isEmpty(this.O.k.message) ? "" : sy3.m(this.O.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), p0c.i2.getFontMetricsInt(), false, null, 0), this.O.b2, k0cVar);
                    if (z13 != null) {
                        String str = (String) this.O.b2.get(0);
                        TextPaint textPaint3 = this.c0;
                        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(bm.R(z13, str, size, textPaint3), textPaint3, size, TextUtils.TruncateAt.END), textPaint3, bm.M(f) + size, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        this.N = staticLayout3;
                        this.L = staticLayout3.getLineCount() > 0 ? this.N.getLineLeft(0) : 0.0f;
                        this.M = this.N.getLineCount() > 0 ? this.N.getLineWidth(0) : 0.0f;
                    }
                    this.K = bn.update(0, this, this.K, this.N);
                }
                if (z) {
                    try {
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                    }
                    if (fc7.b5(this.O.k) || this.O.q4()) {
                        String h0 = bm.h0((int) this.O.P0(), false, false);
                        if (!z) {
                            textPaint2 = p0c.a3;
                        }
                        staticLayout = new StaticLayout(TextUtils.ellipsize(h0, textPaint2, size, TextUtils.TruncateAt.END), textPaint2, size + bm.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        this.I = staticLayout;
                        this.G = staticLayout.getLineCount() > 0 ? this.I.getLineLeft(0) : 0.0f;
                        this.H = this.I.getLineCount() > 0 ? this.I.getLineWidth(0) : 0.0f;
                        this.F = bn.update(0, this, this.F, this.I);
                        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(56.0f) + (this.N != null ? bm.M(18.0f) : 0) + (this.c ? 1 : 0));
                        int x = wi6.a0 ? j47.x(8.0f, View.MeasureSpec.getSize(i), bm.M(52.0f)) : bm.M(8.0f);
                        int M3 = bm.M(f) + x;
                        this.h = M3;
                        int M22 = bm.M(6.0f);
                        this.n = M22;
                        this.U.o(M3, M22, bm.M(48.0f) + x, bm.M(50.0f));
                        measureChildWithMargins(this.b, i, 0, i2, 0);
                        if (this.N == null) {
                            this.E = bm.M(29.0f);
                            return;
                        } else {
                            this.J = bm.M(29.0f);
                            this.E = bm.M(18.0f) + bm.M(29.0f);
                            return;
                        }
                    }
                }
                CharSequence replace2 = this.O.A1(true).replace('\n', ' ');
                z1 = bm.z1(replace2, this.O.b2, k0cVar);
                if (z1 != null) {
                    replace2 = z1;
                }
                if (z) {
                    replace2 = new SpannableStringBuilder(replace2).append(' ').append((CharSequence) this.a).append(' ').append(vk4.c(this.O, true, 1, null));
                }
                if (!z) {
                    textPaint2 = p0c.a3;
                }
                String concat = this.O.P0() > 0.0d ? " • ".concat(wi6.R((int) Math.ceil(this.O.P0()))) : "";
                staticLayout = new StaticLayout(SpannableStringBuilder.valueOf(TextUtils.ellipsize(replace2, textPaint2, size - textPaint2.measureText(concat), TextUtils.TruncateAt.END)).append((CharSequence) concat), textPaint2, size + bm.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.I = staticLayout;
                this.G = staticLayout.getLineCount() > 0 ? this.I.getLineLeft(0) : 0.0f;
                this.H = this.I.getLineCount() > 0 ? this.I.getLineWidth(0) : 0.0f;
                this.F = bn.update(0, this, this.F, this.I);
                setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(56.0f) + (this.N != null ? bm.M(18.0f) : 0) + (this.c ? 1 : 0));
                if (wi6.a0) {
                }
                int M32 = bm.M(f) + x;
                this.h = M32;
                int M222 = bm.M(6.0f);
                this.n = M222;
                this.U.o(M32, M222, bm.M(48.0f) + x, bm.M(50.0f));
                measureChildWithMargins(this.b, i, 0, i2, 0);
                if (this.N == null) {
                }
            }
        }
        c = this.O.C1(true).replace('\n', ' ');
        f = 4.0f;
        z12 = bm.z1(c, this.O.b2, k0cVar);
        if (z12 != null) {
        }
        textPaint = this.i0;
        if (textPaint == null) {
        }
        StaticLayout staticLayout22 = new StaticLayout(TextUtils.ellipsize(c, textPaint, size - i3, TextUtils.TruncateAt.END), textPaint, (bm.M(4.0f) + size) - i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.s = staticLayout22;
        this.w = staticLayout22.getLineCount() <= 0 ? this.s.getLineLeft(0) : 0.0f;
        this.x = this.s.getLineCount() <= 0 ? this.s.getLineWidth(0) : 0.0f;
        this.y = bn.update(0, this, this.y, this.s);
        if (this.O.w2()) {
        }
        if (z) {
        }
        CharSequence replace22 = this.O.A1(true).replace('\n', ' ');
        z1 = bm.z1(replace22, this.O.b2, k0cVar);
        if (z1 != null) {
        }
        if (z) {
        }
        if (!z) {
        }
        if (this.O.P0() > 0.0d) {
        }
        staticLayout = new StaticLayout(SpannableStringBuilder.valueOf(TextUtils.ellipsize(replace22, textPaint2, size - textPaint2.measureText(concat), TextUtils.TruncateAt.END)).append((CharSequence) concat), textPaint2, size + bm.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.I = staticLayout;
        this.G = staticLayout.getLineCount() > 0 ? this.I.getLineLeft(0) : 0.0f;
        this.H = this.I.getLineCount() > 0 ? this.I.getLineWidth(0) : 0.0f;
        this.F = bn.update(0, this, this.F, this.I);
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(56.0f) + (this.N != null ? bm.M(18.0f) : 0) + (this.c ? 1 : 0));
        if (wi6.a0) {
        }
        int M322 = bm.M(f) + x;
        this.h = M322;
        int M2222 = bm.M(6.0f);
        this.n = M2222;
        this.U.o(M322, M2222, bm.M(48.0f) + x, bm.M(50.0f));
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
        int M3 = bm.M(36.0f);
        boolean z2 = this.T >= 0 && x >= (M2 = this.h + (M = bm.M(27.0f))) && x <= M2 + M3 && y >= (i = this.n + M) && y <= i + M3;
        int action = motionEvent.getAction();
        RadialProgress2 radialProgress2 = this.U;
        if (action == 0) {
            if (z2) {
                this.e = true;
                radialProgress2.m(true, true);
                invalidate();
            } else if (this.P && radialProgress2.a.contains(x, y)) {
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
                int i2 = this.T;
                int i3 = this.Q;
                if (i2 == 0) {
                    this.T = 1;
                    radialProgress2.n(false, 0.0f);
                    uf4.I(i3).a0(this.O.I0(), this.O, 1, 0);
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                    invalidate();
                } else if (i2 == 1) {
                    if (MediaController.y().H(this.O)) {
                        MediaController.y().l(true, true, false, false);
                    }
                    this.T = 0;
                    uf4.I(i3).g(this.O.I0());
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
        this.P = z;
    }

    public void setEnterAnimationAlpha(float f) {
        if (this.k0 != f) {
            this.k0 = f;
            invalidate();
        }
    }

    public void setGlobalGradientView(po4 po4Var) {
        this.l0 = po4Var;
    }

    public void setNeedPlayMessageListener(dqc dqcVar) {
        this.j0 = dqcVar;
    }

    @Override // h0c
    public final void updateColors() {
        fc7 fc7Var;
        try {
            TextPaint textPaint = this.i0;
            k0c k0cVar = this.d0;
            if (textPaint != null) {
                textPaint.setColor(p0c.u0(p0c.A6, k0cVar));
            }
            RadialProgress2 radialProgress2 = this.U;
            if (radialProgress2 != null && this.f != 0 && (fc7Var = this.O) != null) {
                radialProgress2.k(p0c.u0(fc7Var.Y3() ? p0c.yc : p0c.Te, k0cVar));
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // mt3
    public final void m(long j, long j2) {
    }
}
