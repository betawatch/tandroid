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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class fwa extends FrameLayout implements zv3, r18, c6c {
    public int H;
    public ym I;
    public float J;
    public float K;
    public StaticLayout L;
    public int M;
    public ym N;
    public float O;
    public float P;
    public StaticLayout Q;
    public ug7 R;
    public boolean S;
    public final int T;
    public final int U;
    public byte V;
    public int W;
    public final SpannableStringBuilder a;
    public final RadialProgress2 a0;
    public final ck2 b;
    public final boolean b0;
    public boolean c;
    public StaticLayout c0;
    public boolean d;
    public int d0;
    public boolean e;
    public final TextPaint e0;
    public byte f;
    public final TextPaint f0;
    public final f6c g0;
    public int h;
    public boolean h0;
    public float i0;
    public boolean j0;
    public float k0;
    public final TextPaint l0;
    public zvc m0;
    public int n;
    public float n0;
    public js4 o0;
    public final int r;
    public StaticLayout s;
    public float w;
    public float x;
    public ym y;

    /* JADX WARN: Multi-variable type inference failed */
    public fwa(int i, f6c f6cVar, Context context) {
        super(context);
        this.r = cm.M(9.0f);
        this.H = cm.M(29.0f);
        this.M = cm.M(29.0f);
        int i2 = ztc.w0;
        this.T = i2;
        this.j0 = true;
        this.k0 = 0.0f;
        this.n0 = 1.0f;
        this.g0 = f6cVar;
        this.b0 = i;
        setFocusable(true);
        setImportantForAccessibility(1);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, f6cVar);
        this.a0 = radialProgress2;
        radialProgress2.f(j6c.Te, j6c.Ue, j6c.fd, j6c.gd);
        this.U = bw3.q(i2).k();
        setWillNotDraw(false);
        ck2 ck2Var = new ck2(22, f6cVar, context);
        this.b = ck2Var;
        ck2Var.setVisibility(4);
        ck2Var.b(-1, j6c.X5, j6c.e7);
        ck2Var.setDrawUnchecked(false);
        ck2Var.setDrawBackgroundAsArc(3);
        boolean z = on6.a0;
        addView(ck2Var, zdf.d(24, 24.0f, (z ? 5 : 3) | 48, z ? 0.0f : 38.1f, 32.1f, z ? 6.0f : 0.0f, 0.0f));
        if (i == 1) {
            TextPaint textPaint = new TextPaint(1);
            this.e0 = textPaint;
            textPaint.setTextSize(cm.M(13.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.a = spannableStringBuilder;
            spannableStringBuilder.setSpan(new dv3(), 0, 1, 0);
        }
        TextPaint textPaint2 = new TextPaint(1);
        this.f0 = textPaint2;
        textPaint2.setTextSize(cm.M(13.0f));
        if (f6cVar != null) {
            TextPaint textPaint3 = new TextPaint(1);
            this.l0 = textPaint3;
            textPaint3.setTypeface(cm.o());
            textPaint3.setTextSize(cm.M(15.0f));
            textPaint3.setColor(j6c.u0(j6c.A6, f6cVar));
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

    @Override // zv3
    public final void F(boolean z) {
        g(true, z);
    }

    @Override // zv3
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
                kj4.H(i).Z(this.R.F0(), this.R, 1, 0);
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
            kj4.H(i).Z(this.R.F0(), this.R, 1, 0);
            this.V = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
            return;
        }
        if (b == 4) {
            kj4.H(i).g(this.R.F0());
            this.V = (byte) 2;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void b(Canvas canvas) {
        StaticLayout staticLayout;
        f6c f6cVar = this.g0;
        if (this.b0) {
            this.e0.setColor(j6c.u0(j6c.u6, f6cVar));
        }
        StaticLayout staticLayout2 = this.c0;
        int i = this.r;
        int i2 = 0;
        if (staticLayout2 != null) {
            canvas.save();
            canvas.translate(cm.M(on6.a0 ? 24.0f : cm.C) + (on6.a0 ? 0 : this.d0), i);
            this.c0.draw(canvas);
            canvas.restore();
        }
        if (this.s != null) {
            int alpha = j6c.Z2.getAlpha();
            float f = this.k0;
            if (f != 1.0f) {
                j6c.Z2.setAlpha((int) (alpha * f));
            }
            canvas.save();
            int M = cm.M(on6.a0 ? 24.0f : cm.C);
            if (on6.a0 && (staticLayout = this.c0) != null) {
                i2 = staticLayout.getWidth() + cm.M(on6.a0 ? 12.0f : 4.0f);
            }
            canvas.translate(((M + i2) + (on6.a0 ? this.s.getWidth() - this.x : 0.0f)) - this.w, i);
            this.s.draw(canvas);
            cn.drawAnimatedEmojis(canvas, this.s, this.y, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.k0 != 1.0f) {
                j6c.Z2.setAlpha(alpha);
            }
        }
        if (this.Q != null) {
            this.f0.setColor(j6c.u0(j6c.A6, f6cVar));
            canvas.save();
            canvas.translate((cm.M(on6.a0 ? 24.0f : cm.C) + (on6.a0 ? this.Q.getWidth() - this.P : 0.0f)) - this.O, this.M);
            this.Q.draw(canvas);
            canvas.restore();
        }
        if (this.L != null) {
            j6c.a3.setColor(j6c.u0(j6c.t6, f6cVar));
            int alpha2 = j6c.a3.getAlpha();
            float f2 = this.k0;
            if (f2 != 1.0f) {
                j6c.a3.setAlpha((int) (alpha2 * f2));
            }
            canvas.save();
            canvas.translate((cm.M(on6.a0 ? 24.0f : cm.C) + (on6.a0 ? this.L.getWidth() - this.K : 0.0f)) - this.J, this.H);
            this.L.draw(canvas);
            cn.drawAnimatedEmojis(canvas, this.L, this.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.k0 != 1.0f) {
                j6c.a3.setAlpha(alpha2);
            }
        }
        int u0 = j6c.u0(this.d ? j6c.Ud : j6c.Td, f6cVar);
        RadialProgress2 radialProgress2 = this.a0;
        radialProgress2.d = u0;
        radialProgress2.H = this.k0;
        radialProgress2.draw(canvas);
        if (this.c) {
            if (on6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, (getWidth() - cm.M(72.0f)) - getPaddingRight(), getHeight() - 1, j6c.T0(f6cVar));
            } else {
                canvas.drawLine(cm.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, j6c.T0(f6cVar));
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
        int measuredWidth = (getMeasuredWidth() - cm.M(12.0f)) - j6c.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - j6c.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.i0;
        canvas.scale(f2, f2, (j6c.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (j6c.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = j6c.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, j6c.W0.getIntrinsicHeight() + measuredHeight);
        j6c.W0.draw(canvas);
        canvas.restore();
    }

    public boolean d(ug7 ug7Var) {
        zvc zvcVar = this.m0;
        return zvcVar != null && ((Boolean) zvcVar.a(ug7Var)).booleanValue();
    }

    @Override // r18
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
        ck2 ck2Var = this.b;
        if (ck2Var.getVisibility() != 0) {
            ck2Var.setVisibility(0);
        }
        ck2Var.a(z, z2);
    }

    public final void f(ug7 ug7Var, boolean z) {
        this.c = z;
        this.R = ug7Var;
        TLRPC.Document F0 = ug7Var.F0();
        TLRPC.PhotoSize x = F0 != null ? kj4.x(F0.thumbs, 360, false, null, false) : null;
        boolean z2 = x instanceof TLRPC.TL_photoSize;
        RadialProgress2 radialProgress2 = this.a0;
        if (z2 || (x instanceof TLRPC.TL_photoSizeProgressive)) {
            radialProgress2.h(x, F0, ug7Var);
        } else {
            Bitmap bitmap = ug7Var.J1;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap != null) {
                radialProgress2.w.e0(bitmap);
            } else {
                String u0 = ug7Var.u0(true);
                if (TextUtils.isEmpty(u0)) {
                    radialProgress2.h(null, null, null);
                } else {
                    radialProgress2.g(u0);
                }
            }
        }
        g(false, false);
        requestLayout();
    }

    public final void g(boolean z, boolean z2) {
        byte b;
        String T0 = this.R.T0();
        if (TextUtils.isEmpty(T0)) {
            return;
        }
        ug7 ug7Var = this.R;
        boolean z3 = ug7Var.y0 || ug7Var.z0;
        if (hwa.w0 && ug7Var.N3() && ((int) ug7.B0(this.R.k)) != 0) {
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
                bw3.q(i).v(this);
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
            bw3.q(i).a(T0, this.R, this);
            if (kj4.H(i).U(T0)) {
                this.V = (byte) 4;
                Float s = py5.z().s(T0);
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
        radialProgress2.k(j6c.u0(this.R.T3() ? j6c.yc : j6c.Te, this.g0));
        boolean H2 = MediaController.x().H(this.R);
        if (!H2 || (H2 && MediaController.x().G())) {
            this.V = (byte) 0;
        } else {
            this.V = (byte) 1;
        }
        radialProgress2.setIcon(getIconForCurrentState(), z, z2);
        if (this.f == 1) {
            bw3.q(i).v(this);
            this.W = -1;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            return;
        }
        bw3.q(i).a(T0, this.R, this);
        if (!kj4.H(i).U(T0)) {
            this.W = 0;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            return;
        }
        this.W = 1;
        radialProgress2.j(getMiniIconForCurrentState(), z, z2);
        Float s2 = py5.z().s(T0);
        if (s2 != null) {
            radialProgress2.n(z2, s2.floatValue());
        } else {
            radialProgress2.n(z2, 0.0f);
        }
    }

    public ug7 getMessage() {
        return this.R;
    }

    @Override // zv3
    public int getObserverTag() {
        return this.U;
    }

    @Override // zv3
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
        v18.f(i).b(this, v18.h2);
        v18.f(i).b(this, v18.i2);
        v18.f(i).b(this, v18.j2);
        this.y = cn.update(0, this, this.y, this.s);
        this.I = cn.update(0, this, this.I, this.L);
        this.N = cn.update(0, this, this.N, this.Q);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.T;
        bw3.q(i).v(this);
        this.a0.e();
        v18.f(i).n(this, v18.h2);
        v18.f(i).n(this, v18.i2);
        v18.f(i).n(this, v18.j2);
        cn.release(this, this.y);
        cn.release(this, this.I);
        cn.release(this, this.N);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        if (this.R.N3()) {
            accessibilityNodeInfo.setText(on6.a0("AccDescrMusicInfo", null, 2131754827, this.R.x1(true), this.R.z1(true)));
        } else if (this.s != null && this.L != null) {
            accessibilityNodeInfo.setText(((Object) this.s.getText()) + ", " + ((Object) this.L.getText()));
        }
        if (this.b.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
        int iconForCurrentState = getIconForCurrentState();
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState != 1 ? iconForCurrentState != 2 ? iconForCurrentState != 3 ? on6.M0(2131754925, "AccActionPlay") : on6.M0(2131754937, "AccActionCancelDownload") : on6.M0(2131754934, "AccActionDownload") : on6.M0(2131754926, "AccActionPause")));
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
        CharSequence y1;
        CharSequence y12;
        TextPaint textPaint;
        this.L = null;
        this.s = null;
        this.Q = null;
        int size = (View.MeasureSpec.getSize(i) - cm.M(cm.C)) - cm.M(28.0f);
        TextPaint textPaint2 = this.e0;
        boolean z = this.b0;
        if (z) {
            String e1 = on6.e1(this.R.k.date);
            int ceil = (int) Math.ceil(textPaint2.measureText(e1));
            this.c0 = bf2.K1(e1, textPaint2, ceil, ceil, 0, 1);
            this.d0 = cm.M(20.0f) + ((size - ceil) - cm.M(8.0f));
            i3 = cm.M(12.0f) + ceil;
        } else {
            i3 = 0;
        }
        f6c f6cVar = this.g0;
        if (z) {
            try {
            } catch (Exception e) {
                e = e;
                f = 4.0f;
                pj4.g(e, true);
                if (this.R.v2()) {
                }
                if (z) {
                }
                CharSequence replace = this.R.x1(true).replace('\n', ' ');
                y1 = cm.y1(replace, this.R.a2, f6cVar);
                if (y1 != null) {
                }
                if (z) {
                }
                if (!z) {
                }
                if (this.R.M0() > 0.0d) {
                }
                staticLayout = new StaticLayout(SpannableStringBuilder.valueOf(TextUtils.ellipsize(replace, textPaint2, size - textPaint2.measureText(r5), TextUtils.TruncateAt.END)).append((CharSequence) r5), textPaint2, size + cm.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.L = staticLayout;
                this.J = staticLayout.getLineCount() > 0 ? this.L.getLineLeft(0) : 0.0f;
                this.K = this.L.getLineCount() > 0 ? this.L.getLineWidth(0) : 0.0f;
                this.I = cn.update(0, this, this.I, this.L);
                setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(56.0f) + (this.Q != null ? cm.M(18.0f) : 0) + (this.c ? 1 : 0));
                if (on6.a0) {
                }
                int M = cm.M(f) + r0;
                this.h = M;
                int M2 = cm.M(6.0f);
                this.n = M2;
                this.a0.o(M, M2, cm.M(48.0f) + r0, cm.M(50.0f));
                measureChildWithMargins(this.b, i, 0, i2, 0);
                if (this.Q == null) {
                }
            }
            if (ug7.W4(this.R.k) || this.R.l4()) {
                c = po4.c(this.R, true, 1, null);
                f = 4.0f;
                y12 = cm.y1(c, this.R.a2, f6cVar);
                if (y12 != null) {
                    c = y12;
                }
                textPaint = this.l0;
                if (textPaint == null) {
                    textPaint = j6c.Z2;
                }
                StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(c, textPaint, size - i3, TextUtils.TruncateAt.END), textPaint, (cm.M(4.0f) + size) - i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.s = staticLayout2;
                this.w = staticLayout2.getLineCount() <= 0 ? this.s.getLineLeft(0) : 0.0f;
                this.x = this.s.getLineCount() <= 0 ? this.s.getLineWidth(0) : 0.0f;
                this.y = cn.update(0, this, this.y, this.s);
                if (this.R.v2()) {
                    CharSequence y13 = cm.y1(TextUtils.isEmpty(this.R.k.message) ? "" : m14.m(this.R.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), j6c.i2.getFontMetricsInt(), false, null, 0), this.R.a2, f6cVar);
                    if (y13 != null) {
                        String str = (String) this.R.a2.get(0);
                        TextPaint textPaint3 = this.f0;
                        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(cm.R(y13, str, size, textPaint3), textPaint3, size, TextUtils.TruncateAt.END), textPaint3, cm.M(f) + size, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        this.Q = staticLayout3;
                        this.O = staticLayout3.getLineCount() > 0 ? this.Q.getLineLeft(0) : 0.0f;
                        this.P = this.Q.getLineCount() > 0 ? this.Q.getLineWidth(0) : 0.0f;
                    }
                    this.N = cn.update(0, this, this.N, this.Q);
                }
                if (z) {
                    try {
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                    }
                    if (ug7.W4(this.R.k) || this.R.l4()) {
                        String h0 = cm.h0((int) this.R.M0(), false, false);
                        if (!z) {
                            textPaint2 = j6c.a3;
                        }
                        staticLayout = new StaticLayout(TextUtils.ellipsize(h0, textPaint2, size, TextUtils.TruncateAt.END), textPaint2, size + cm.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        this.L = staticLayout;
                        this.J = staticLayout.getLineCount() > 0 ? this.L.getLineLeft(0) : 0.0f;
                        this.K = this.L.getLineCount() > 0 ? this.L.getLineWidth(0) : 0.0f;
                        this.I = cn.update(0, this, this.I, this.L);
                        setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(56.0f) + (this.Q != null ? cm.M(18.0f) : 0) + (this.c ? 1 : 0));
                        int y = on6.a0 ? ny6.y(8.0f, View.MeasureSpec.getSize(i), cm.M(52.0f)) : cm.M(8.0f);
                        int M3 = cm.M(f) + y;
                        this.h = M3;
                        int M22 = cm.M(6.0f);
                        this.n = M22;
                        this.a0.o(M3, M22, cm.M(48.0f) + y, cm.M(50.0f));
                        measureChildWithMargins(this.b, i, 0, i2, 0);
                        if (this.Q == null) {
                            this.H = cm.M(29.0f);
                            return;
                        } else {
                            this.M = cm.M(29.0f);
                            this.H = cm.M(18.0f) + cm.M(29.0f);
                            return;
                        }
                    }
                }
                CharSequence replace2 = this.R.x1(true).replace('\n', ' ');
                y1 = cm.y1(replace2, this.R.a2, f6cVar);
                if (y1 != null) {
                    replace2 = y1;
                }
                if (z) {
                    replace2 = new SpannableStringBuilder(replace2).append(' ').append((CharSequence) this.a).append(' ').append(po4.c(this.R, true, 1, null));
                }
                if (!z) {
                    textPaint2 = j6c.a3;
                }
                String concat = this.R.M0() > 0.0d ? " • ".concat(on6.R((int) Math.ceil(this.R.M0()))) : "";
                staticLayout = new StaticLayout(SpannableStringBuilder.valueOf(TextUtils.ellipsize(replace2, textPaint2, size - textPaint2.measureText(concat), TextUtils.TruncateAt.END)).append((CharSequence) concat), textPaint2, size + cm.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.L = staticLayout;
                this.J = staticLayout.getLineCount() > 0 ? this.L.getLineLeft(0) : 0.0f;
                this.K = this.L.getLineCount() > 0 ? this.L.getLineWidth(0) : 0.0f;
                this.I = cn.update(0, this, this.I, this.L);
                setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(56.0f) + (this.Q != null ? cm.M(18.0f) : 0) + (this.c ? 1 : 0));
                if (on6.a0) {
                }
                int M32 = cm.M(f) + y;
                this.h = M32;
                int M222 = cm.M(6.0f);
                this.n = M222;
                this.a0.o(M32, M222, cm.M(48.0f) + y, cm.M(50.0f));
                measureChildWithMargins(this.b, i, 0, i2, 0);
                if (this.Q == null) {
                }
            }
        }
        c = this.R.z1(true).replace('\n', ' ');
        f = 4.0f;
        y12 = cm.y1(c, this.R.a2, f6cVar);
        if (y12 != null) {
        }
        textPaint = this.l0;
        if (textPaint == null) {
        }
        StaticLayout staticLayout22 = new StaticLayout(TextUtils.ellipsize(c, textPaint, size - i3, TextUtils.TruncateAt.END), textPaint, (cm.M(4.0f) + size) - i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.s = staticLayout22;
        this.w = staticLayout22.getLineCount() <= 0 ? this.s.getLineLeft(0) : 0.0f;
        this.x = this.s.getLineCount() <= 0 ? this.s.getLineWidth(0) : 0.0f;
        this.y = cn.update(0, this, this.y, this.s);
        if (this.R.v2()) {
        }
        if (z) {
        }
        CharSequence replace22 = this.R.x1(true).replace('\n', ' ');
        y1 = cm.y1(replace22, this.R.a2, f6cVar);
        if (y1 != null) {
        }
        if (z) {
        }
        if (!z) {
        }
        if (this.R.M0() > 0.0d) {
        }
        staticLayout = new StaticLayout(SpannableStringBuilder.valueOf(TextUtils.ellipsize(replace22, textPaint2, size - textPaint2.measureText(concat), TextUtils.TruncateAt.END)).append((CharSequence) concat), textPaint2, size + cm.M(f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.L = staticLayout;
        this.J = staticLayout.getLineCount() > 0 ? this.L.getLineLeft(0) : 0.0f;
        this.K = this.L.getLineCount() > 0 ? this.L.getLineWidth(0) : 0.0f;
        this.I = cn.update(0, this, this.I, this.L);
        setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(56.0f) + (this.Q != null ? cm.M(18.0f) : 0) + (this.c ? 1 : 0));
        if (on6.a0) {
        }
        int M322 = cm.M(f) + y;
        this.h = M322;
        int M2222 = cm.M(6.0f);
        this.n = M2222;
        this.a0.o(M322, M2222, cm.M(48.0f) + y, cm.M(50.0f));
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
        int M3 = cm.M(36.0f);
        boolean z2 = this.W >= 0 && x >= (M2 = this.h + (M = cm.M(27.0f))) && x <= M2 + M3 && y >= (i = this.n + M) && y <= i + M3;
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
                    kj4.H(i3).Z(this.R.F0(), this.R, 1, 0);
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                    invalidate();
                } else if (i2 == 1) {
                    if (MediaController.x().H(this.R)) {
                        MediaController.x().l(true, true, false, false);
                    }
                    this.W = 0;
                    kj4.H(i3).g(this.R.F0());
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

    public void setGlobalGradientView(js4 js4Var) {
        this.o0 = js4Var;
    }

    public void setNeedPlayMessageListener(zvc zvcVar) {
        this.m0 = zvcVar;
    }

    @Override // c6c
    public final void updateColors() {
        ug7 ug7Var;
        try {
            TextPaint textPaint = this.l0;
            f6c f6cVar = this.g0;
            if (textPaint != null) {
                textPaint.setColor(j6c.u0(j6c.A6, f6cVar));
            }
            RadialProgress2 radialProgress2 = this.a0;
            if (radialProgress2 != null && this.f != 0 && (ug7Var = this.R) != null) {
                radialProgress2.k(j6c.u0(ug7Var.T3() ? j6c.yc : j6c.Te, f6cVar));
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // zv3
    public final void n(long j, long j2) {
    }
}
