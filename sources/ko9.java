// default package

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ko9 extends bo9 implements js3 {
    public final TLRPC.Document c0;
    public final RadialProgress2 d0;
    public final ImageReceiver e0;
    public final Paint f0;
    public final TextPaint g0;
    public final TextPaint h0;
    public StaticLayout i0;
    public StaticLayout j0;
    public final int k0;
    public final int l0;
    public final int m0;
    public final int n0;
    public final RectF o0;
    public final boolean p0;
    public byte q0;
    public boolean r0;
    public boolean s0;
    public int t0;
    public final int u0;

    public ko9(fp9 fp9Var, Rect rect, int i, okc okcVar) {
        super(fp9Var, rect, i);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.e0 = imageReceiver;
        this.f0 = new Paint(1);
        this.g0 = new TextPaint(1);
        this.h0 = new TextPaint(1);
        int M = pm.M(16.0f);
        this.k0 = M;
        int M2 = pm.M(9.0f);
        int M3 = pm.M(42.0f);
        this.m0 = M3;
        this.n0 = pm.M(14.0f);
        this.o0 = new RectF();
        this.t0 = -1;
        TLRPC.Document s = fp9Var.s(okcVar.document_id);
        this.c0 = s;
        int M4 = pm.M(10.0f) + fp9Var.S;
        this.l0 = M4;
        boolean k3 = z77.k3(s);
        this.p0 = k3;
        this.u0 = ls3.q(fp9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.d0 = radialProgress2;
        radialProgress2.setCircleRadius(M3 / 2);
        if (k3) {
            M = ((pm.M(86.0f) - M3) / 2) + M4;
            M2 = pm.M(10.0f) + ((pm.M(86.0f) - M3) / 2);
        }
        radialProgress2.o(M, M2, M + M3, M3 + M2);
        imageReceiver.o0(pm.M(6.0f));
        imageReceiver.C1 = true;
        if (k3) {
            TLRPC.PhotoSize y = le4.y(s.thumbs, ws7.q5, false, null, true);
            imageReceiver.g0(M4, pm.M(10.0f), pm.M(86.0f), pm.M(86.0f));
            imageReceiver.b0(y != null ? tq5.d(y, s) : null, "86_86", sq5.i(s.thumbs), null, fp9Var.b, 1);
        }
        l0();
        m0(false);
    }

    @Override // js3
    public final void G(boolean z) {
        m0(true);
    }

    @Override // bo9
    public final int J() {
        Rect rect = this.b;
        return pm.M(this.p0 ? 106.0f : 60.0f) + rect.top + rect.bottom;
    }

    @Override // bo9
    public final int K() {
        int i;
        int i2;
        boolean z = this.p0;
        fp9 fp9Var = this.a;
        if (z) {
            i2 = pm.M(86.0f) + (this.l0 - fp9Var.S);
        } else {
            StaticLayout staticLayout = this.j0;
            if (staticLayout == null || staticLayout.getLineCount() <= 0) {
                i = 0;
            } else {
                StaticLayout staticLayout2 = this.j0;
                i = (int) Math.ceil(staticLayout2.getLineWidth(staticLayout2.getLineCount() - 1));
            }
            i2 = (this.k0 - fp9Var.S) + this.m0 + this.n0 + i;
        }
        Rect rect = this.b;
        return rect.left + i2 + rect.right;
    }

    @Override // bo9
    public final int L() {
        String D;
        String j0;
        TLRPC.Document document = this.c0;
        if (document == null) {
            j0 = "";
            D = "";
        } else {
            D = le4.D(document);
            j0 = pm.j0(document.size, false, false);
        }
        int min = Math.min(this.c, Math.max(pm.M(220.0f), pm.M(48.0f) + (this.p0 ? pm.M(107.0f) : this.k0 + this.m0 + this.n0) + ((int) Math.ceil(Math.max(this.g0.measureText(D), this.h0.measureText(j0))))));
        Rect rect = this.b;
        return rect.left + min + rect.right;
    }

    @Override // js3
    public final void S(String str) {
        this.d0.n(true, 1.0f);
        m0(true);
    }

    @Override // bo9
    public final void U() {
        View view = this.b0;
        ImageReceiver imageReceiver = this.e0;
        if (view != null) {
            this.d0.l(view);
            imageReceiver.n0(this.b0);
        }
        imageReceiver.H();
        m0(false);
    }

    @Override // bo9
    public final void W() {
        this.e0.J();
        ls3.q(this.a.a).v(this);
    }

    @Override // bo9
    public final void X(Canvas canvas) {
        Canvas canvas2;
        hc2 hc2Var;
        ac2 ac2Var;
        Drawable drawable;
        TLRPC.Document document = this.c0;
        if (document == null) {
            return;
        }
        if (this.t0 != j0()) {
            l0();
        }
        canvas.save();
        fp9 fp9Var = this.a;
        canvas.translate(-fp9Var.S, 0.0f);
        boolean z = this.p0;
        int i = this.l0;
        if (!z || this.e0.g(canvas)) {
            canvas2 = canvas;
        } else {
            int u0 = ave.u0(fp9Var.D() ? ave.tc : ave.re, fp9Var.D);
            Paint paint = this.f0;
            paint.setColor(u0);
            canvas2 = canvas;
            canvas2.drawRoundRect(i, pm.M(10.0f), pm.M(86.0f) + i, pm.M(96.0f), pm.M(6.0f), pm.M(6.0f), paint);
        }
        this.d0.draw(canvas2);
        this.g0.setColor(ave.u0(fp9Var.D() ? ave.qc : ave.oe, fp9Var.D));
        this.h0.setColor(ave.u0(fp9Var.D() ? ave.dc : ave.Yd, fp9Var.D));
        int M = z ? pm.M(97.0f) + i : this.k0 + this.m0 + this.n0;
        int M2 = pm.M(11.0f);
        int M3 = pm.M(2.0f) + this.i0.getHeight() + M2;
        canvas2.save();
        float f = M;
        canvas2.translate(f, M2);
        this.i0.draw(canvas2);
        canvas2.restore();
        canvas2.save();
        canvas2.translate(f, M3);
        this.j0.draw(canvas2);
        canvas2.restore();
        RectF rectF = this.o0;
        if (document == null || (hc2Var = fp9Var.E) == null || (ac2Var = fp9Var.F) == null || !ac2Var.U1(hc2Var)) {
            rectF.setEmpty();
        } else {
            if (fp9Var.D()) {
                wue wueVar = fp9Var.D;
                drawable = wueVar != null ? wueVar.getDrawable("drawableMsgOutMenu") : null;
                if (drawable == null) {
                    drawable = ave.R0("drawableMsgOutMenu");
                }
            } else {
                drawable = ave.W3;
            }
            int M4 = (this.t0 + this.b.right) - pm.M(32.0f);
            int M5 = pm.M(7.0f);
            drawable.setBounds(M4, M5, drawable.getIntrinsicWidth() + M4, drawable.getIntrinsicHeight() + M5);
            drawable.draw(canvas2);
            rectF.set(M4 - pm.M(8.0f), 0.0f, pm.M(8.0f) + drawable.getIntrinsicWidth() + M4, pm.M(54.0f));
        }
        canvas2.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0145  */
    @Override // bo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(MotionEvent motionEvent) {
        boolean z;
        hc2 hc2Var;
        ac2 ac2Var;
        float x = motionEvent.getX();
        fp9 fp9Var = this.a;
        int i = fp9Var.S;
        int i2 = fp9Var.a;
        float f = x + i;
        float y = motionEvent.getY();
        boolean contains = this.o0.contains(f, y);
        if (motionEvent.getActionMasked() == 0 && contains) {
            this.s0 = true;
            return true;
        }
        boolean z2 = this.s0;
        TLRPC.Document document = this.c0;
        if (z2) {
            if (motionEvent.getActionMasked() == 2 && !contains) {
                this.s0 = false;
                return true;
            }
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                boolean z3 = motionEvent.getActionMasked() == 1 && contains;
                this.s0 = false;
                if (z3 && document != null && document != null && (hc2Var = fp9Var.E) != null && (ac2Var = fp9Var.F) != null && ac2Var.U1(hc2Var)) {
                    View view = this.b0;
                    if (view != null) {
                        view.playSoundEffect(0);
                    }
                    fp9Var.F.B(fp9Var.E, document, F());
                }
                return true;
            }
        }
        boolean z4 = this.p0;
        if (f >= (z4 ? this.l0 : this.k0) && f <= this.t0 - pm.M(12.0f) && y >= pm.M(10.0f)) {
            if (y <= pm.M(z4 ? 96.0f : 53.0f)) {
                z = true;
                if (motionEvent.getActionMasked() != 0 && z) {
                    this.r0 = true;
                    return true;
                }
                if (motionEvent.getActionMasked() == 1 || !this.r0) {
                    if (motionEvent.getActionMasked() == 3) {
                        this.r0 = false;
                    }
                    return this.r0;
                }
                this.r0 = false;
                if (z) {
                    View view2 = this.b0;
                    if (view2 != null) {
                        view2.playSoundEffect(0);
                    }
                    byte b = this.q0;
                    if (b == 0) {
                        View view3 = this.b0;
                        Activity activity = null;
                        Context context = view3 == null ? null : view3.getContext();
                        while (true) {
                            if (context instanceof ContextWrapper) {
                                if (context instanceof Activity) {
                                    activity = (Activity) context;
                                    break;
                                }
                                context = ((ContextWrapper) context).getBaseContext();
                            } else if (context instanceof Activity) {
                                activity = (Activity) context;
                            }
                        }
                        Activity activity2 = activity;
                        File k0 = k0();
                        if (activity2 != null && k0 != null) {
                            pm.w2(k0, le4.D(document), document.mime_type, activity2, fp9Var.D, false);
                        }
                    } else {
                        RadialProgress2 radialProgress2 = this.d0;
                        if (b == 1 && document != null) {
                            le4.I(i2).a0(document, fp9Var.b, 1, 1);
                            this.q0 = (byte) 2;
                            radialProgress2.setIcon(3, true, true);
                        } else if (b == 2 && document != null) {
                            le4.I(i2).g(document);
                            this.q0 = (byte) 1;
                            radialProgress2.setIcon(2, false, true);
                        }
                    }
                    View view4 = this.b0;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
                return true;
            }
        }
        z = false;
        if (motionEvent.getActionMasked() != 0) {
        }
        if (motionEvent.getActionMasked() == 1) {
        }
        if (motionEvent.getActionMasked() == 3) {
        }
        return this.r0;
    }

    @Override // js3
    public final int getObserverTag() {
        return this.u0;
    }

    @Override // js3
    public final void i(long j, long j2) {
        this.d0.n(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
        if (this.q0 != 2) {
            m0(true);
        }
    }

    public final int j0() {
        fp9 fp9Var = this.a;
        int i = fp9Var.C;
        int i2 = this.c;
        if (i > 0) {
            Rect rect = this.b;
            i2 = Math.min(i2, Math.max(0, (i - rect.left) - rect.right));
        }
        return i2 + fp9Var.S + fp9Var.T;
    }

    public final File k0() {
        TLRPC.Document document = this.c0;
        if (document == null) {
            return null;
        }
        fp9 fp9Var = this.a;
        le4.I(fp9Var.a);
        File M = le4.M(document, null, false, true);
        if (M != null && M.exists()) {
            return M;
        }
        le4.I(fp9Var.a);
        return le4.M(document, null, true, true);
    }

    public final void l0() {
        int i;
        int i2;
        this.t0 = j0();
        if (this.p0) {
            i = pm.M(97.0f);
            i2 = this.l0;
        } else {
            i = this.k0 + this.m0;
            i2 = this.n0;
        }
        int d = c50.d(48.0f, this.t0 - (i + i2), pm.M(40.0f));
        fp9 fp9Var = this.a;
        float M = pm.M(fp9Var.M - 1);
        TextPaint textPaint = this.g0;
        dd8.n(textPaint, M);
        this.h0.setTextSize(pm.M(fp9Var.M - 3));
        TLRPC.Document document = this.c0;
        CharSequence ellipsize = TextUtils.ellipsize(document == null ? "" : le4.D(document), textPaint, d, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.i0 = new StaticLayout(ellipsize, this.g0, d, alignment, 1.0f, 0.0f, false);
        this.j0 = new StaticLayout(document != null ? pm.j0(document.size, false, false) : "", this.h0, d, alignment, 1.0f, 0.0f, false);
    }

    public final void m0(boolean z) {
        fp9 fp9Var = this.a;
        boolean z2 = this.p0;
        RadialProgress2 radialProgress2 = this.d0;
        if (z2) {
            radialProgress2.f(ave.We, ave.Xe, ave.Ye, ave.Ze);
            radialProgress2.d = ave.u0(ave.Sd, fp9Var.D);
        } else {
            radialProgress2.f(fp9Var.D() ? ave.yc : ave.Te, fp9Var.D() ? ave.zc : ave.Ue, fp9Var.D() ? ave.Ab : ave.fd, fp9Var.D() ? ave.Bb : ave.gd);
            radialProgress2.d = ave.u0(fp9Var.D() ? ave.oc : ave.me, fp9Var.D);
        }
        String t = le4.t(null, this.c0);
        File k0 = k0();
        if (k0 != null && k0.exists()) {
            ls3.q(fp9Var.a).v(this);
            this.q0 = (byte) 0;
            radialProgress2.setIcon(z2 ? 4 : 5, false, z);
        } else if (TextUtils.isEmpty(t)) {
            radialProgress2.setIcon(4, false, z);
        } else {
            ls3.q(fp9Var.a).a(t, null, this);
            if (le4.I(fp9Var.a).V(t)) {
                this.q0 = (byte) 2;
                Float s = sq5.z().s(t);
                radialProgress2.n(z, s != null ? s.floatValue() : 0.0f);
                radialProgress2.setIcon(3, true, z);
            } else {
                this.q0 = (byte) 1;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            }
        }
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // js3
    public final void m(long j, long j2) {
    }
}
