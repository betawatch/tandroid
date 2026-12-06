// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class br9 extends cr9 implements qs3, ut7 {
    public final k97 Z;
    public final TLRPC.Document a0;
    public final RadialProgress2 b0;
    public final u5a c0;
    public final TextPaint d0;
    public StaticLayout e0;
    public StaticLayout f0;
    public String g0;
    public final int h0;
    public final int i0;
    public final int j0;
    public int k0;
    public int l0;
    public int m0;
    public int n0;
    public boolean o0;
    public final RectF p0;
    public byte q0;
    public boolean r0;
    public boolean s0;
    public final int t0;

    public br9(gs9 gs9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(gs9Var, rect, i);
        this.d0 = new TextPaint(1);
        int M = ul.M(16.0f);
        this.h0 = M;
        int M2 = ul.M(9.0f);
        this.i0 = M2;
        int M3 = ul.M(44.0f);
        this.j0 = M3;
        this.n0 = -1;
        this.p0 = new RectF();
        k97 k97Var = (k97) gs9Var.m.get(pageblockaudio);
        this.Z = k97Var;
        this.a0 = k97Var != null ? k97Var.F0() : null;
        this.t0 = ss3.q(gs9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.b0 = radialProgress2;
        radialProgress2.setCircleRadius(ul.M(24.0f));
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        u5a u5aVar = new u5a(null);
        this.c0 = u5aVar;
        u5aVar.h = new am9(this, (byte) 6);
        l0();
        m0(false);
    }

    @Override // qs3
    public final void C(boolean z) {
        m0(true);
    }

    @Override // cr9
    public final int K() {
        return L();
    }

    @Override // qs3
    public final void O(String str) {
        this.b0.o(true, 1.0f);
        m0(true);
    }

    @Override // cr9
    public final boolean R() {
        return this.c0.e;
    }

    @Override // cr9
    public final void U() {
        View view = this.Y;
        if (view != null) {
            this.b0.m(view);
            this.c0.s = this.Y;
        }
        m0(false);
        gs9 gs9Var = this.a;
        int i = gs9Var.a;
        int i2 = gs9Var.a;
        yt7.f(i).b(this, yt7.j2);
        yt7.f(i2).b(this, yt7.h2);
        yt7.f(i2).b(this, yt7.i2);
        yt7.f(i2).b(this, yt7.g2);
    }

    @Override // cr9
    public final void W() {
        gs9 gs9Var = this.a;
        ss3.q(gs9Var.a).v(this);
        int i = gs9Var.a;
        yt7.f(i).n(this, yt7.j2);
        yt7.f(i).n(this, yt7.h2);
        yt7.f(i).n(this, yt7.i2);
        yt7.f(i).n(this, yt7.g2);
    }

    @Override // cr9
    public final void X(Canvas canvas) {
        Drawable drawable;
        if (this.Z == null || this.a0 == null) {
            return;
        }
        int i = this.n0;
        int i2 = this.c;
        gs9 gs9Var = this.a;
        if (i != i2 + gs9Var.S + gs9Var.T || this.o0 != j0()) {
            l0();
        }
        canvas.save();
        canvas.translate(-gs9Var.S, 0.0f);
        int i3 = gs9Var.D() ? svb.Ec : svb.Ze;
        int i4 = gs9Var.D() ? svb.Fc : svb.af;
        int i5 = gs9Var.D() ? svb.Gb : svb.ld;
        int i6 = gs9Var.D() ? svb.Hb : svb.md;
        RadialProgress2 radialProgress2 = this.b0;
        radialProgress2.g(i3, i4, i5, i6);
        radialProgress2.d = svb.w0(gs9Var.D() ? svb.uc : svb.se, gs9Var.D);
        radialProgress2.draw(canvas);
        int w0 = svb.w0(gs9Var.D() ? svb.nc : svb.le, gs9Var.D);
        int w02 = svb.w0(gs9Var.D() ? svb.oc : svb.me, gs9Var.D);
        int w03 = svb.w0(gs9Var.D() ? svb.qc : svb.oe, gs9Var.D);
        int w04 = svb.w0(gs9Var.D() ? svb.qc : svb.oe, gs9Var.D);
        int w05 = svb.w0(gs9Var.D() ? svb.pc : svb.ne, gs9Var.D);
        u5a u5aVar = this.c0;
        u5aVar.f(w0, w02, w03, w04, w05);
        canvas.save();
        canvas.translate(this.k0, this.l0);
        u5aVar.b(canvas);
        canvas.restore();
        StaticLayout staticLayout = this.f0;
        int i7 = this.h0;
        if (staticLayout != null) {
            canvas.save();
            canvas.translate(ul.M(54.0f) + i7, ul.M(6.0f) + this.l0);
            this.f0.draw(canvas);
            canvas.restore();
        }
        if (this.e0 != null) {
            canvas.save();
            canvas.translate(ul.M(54.0f) + i7, this.l0 - ul.M(16.0f));
            this.e0.draw(canvas);
            canvas.restore();
        }
        boolean z = this.o0;
        RectF rectF = this.p0;
        if (z) {
            if (gs9Var.D()) {
                nvb nvbVar = gs9Var.D;
                drawable = nvbVar != null ? nvbVar.getDrawable("drawableMsgOutMenu") : null;
                if (drawable == null) {
                    drawable = svb.Q0("drawableMsgOutMenu");
                }
            } else {
                drawable = svb.c4;
            }
            int M = (this.n0 + this.b.right) - ul.M(32.0f);
            int M2 = ul.M(7.0f);
            drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
            drawable.draw(canvas);
            rectF.set(M - ul.M(8.0f), 0.0f, ul.M(8.0f) + drawable.getIntrinsicWidth() + M, ul.M(54.0f));
        } else {
            rectF.setEmpty();
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (r1 == 3) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    @Override // cr9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(MotionEvent motionEvent) {
        boolean z;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        gs9 gs9Var = this.a;
        float f = x + gs9Var.S;
        float y = motionEvent.getY();
        boolean contains = this.p0.contains(f, y);
        if (actionMasked == 0 && contains) {
            this.s0 = true;
            return true;
        }
        boolean z2 = this.s0;
        TLRPC.Document document = this.a0;
        if (z2) {
            if (actionMasked == 2 && !contains) {
                this.s0 = false;
                return true;
            }
            if (actionMasked == 1) {
                if (contains) {
                    z = true;
                    this.s0 = false;
                    if (z && j0()) {
                        view = this.Y;
                        if (view != null) {
                            view.playSoundEffect(0);
                        }
                        gs9Var.F.F(gs9Var.E, document, G());
                        return true;
                    }
                    return true;
                }
            }
            z = false;
            this.s0 = false;
            if (z) {
                view = this.Y;
                if (view != null) {
                }
                gs9Var.F.F(gs9Var.E, document, G());
                return true;
            }
            return true;
        }
        if (!this.c0.e(f - this.k0, y - this.l0, actionMasked)) {
            if (actionMasked == 0) {
                if (this.q0 != -1) {
                    if (f >= this.h0 && f <= ul.M(48.0f) + r1) {
                        if (y >= this.i0 && y <= ul.M(48.0f) + r1) {
                            this.r0 = true;
                            View view2 = this.Y;
                            if (view2 != null) {
                                view2.invalidate();
                                return true;
                            }
                        }
                    }
                }
                return this.r0;
            }
            if (actionMasked == 1) {
                if (this.r0) {
                    this.r0 = false;
                    View view3 = this.Y;
                    if (view3 != null) {
                        view3.playSoundEffect(0);
                    }
                    int i = gs9Var.a;
                    byte b = this.q0;
                    RadialProgress2 radialProgress2 = this.b0;
                    if (b == 0) {
                        if (MediaController.z().q0(gs9Var.l, this.Z, 0L, false, null, 0L)) {
                            this.q0 = (byte) 1;
                            radialProgress2.setIcon(k0(), false, true);
                            View view4 = this.Y;
                            if (view4 != null) {
                                view4.invalidate();
                            }
                        }
                    } else if (b == 1) {
                        if (MediaController.z().U(this.Z, true)) {
                            this.q0 = (byte) 0;
                            radialProgress2.setIcon(k0(), false, true);
                            View view5 = this.Y;
                            if (view5 != null) {
                                view5.invalidate();
                            }
                        }
                    } else if (b == 2) {
                        radialProgress2.o(false, 0.0f);
                        df4.H(i).Z(document, gs9Var.b, 1, 1);
                        this.q0 = (byte) 3;
                        radialProgress2.setIcon(k0(), true, true);
                        View view6 = this.Y;
                        if (view6 != null) {
                            view6.invalidate();
                        }
                    } else if (b == 3) {
                        df4.H(i).g(document);
                        this.q0 = (byte) 2;
                        radialProgress2.setIcon(k0(), false, true);
                        View view7 = this.Y;
                        if (view7 != null) {
                            view7.invalidate();
                        }
                    }
                    View view8 = this.Y;
                    if (view8 != null) {
                        view8.invalidate();
                    }
                }
            } else if (actionMasked == 3) {
                this.r0 = false;
            }
            return this.r0;
        }
        if (actionMasked == 0) {
            b0(true);
        }
        if (actionMasked == 1 || actionMasked == 3) {
            b0(false);
        }
        View view9 = this.Y;
        if (view9 != null) {
            view9.invalidate();
            return true;
        }
        return true;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        k97 k97Var;
        k97 k97Var2 = this.Z;
        if (k97Var2 != null) {
            if (i == yt7.j2) {
                m0(true);
                return;
            }
            if (i == yt7.h2 || i == yt7.i2) {
                m0(true);
                return;
            }
            if (i == yt7.g2) {
                if (k97Var2.f1() != ((Integer) objArr[0]).intValue() || (k97Var = MediaController.z().v0) == null) {
                    return;
                }
                k97Var2.b0 = k97Var.b0;
                k97Var2.i0 = k97Var.i0;
                k97Var2.j0 = k97Var.j0;
                n0();
            }
        }
    }

    @Override // qs3
    public final int getObserverTag() {
        return this.t0;
    }

    @Override // qs3
    public final void h(long j, long j2) {
        this.b0.o(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        if (this.q0 != 3) {
            m0(true);
        }
    }

    public final boolean j0() {
        gs9 gs9Var;
        qd2 qd2Var;
        kd2 kd2Var;
        return (this.a0 == null || (qd2Var = (gs9Var = this.a).E) == null || (kd2Var = gs9Var.F) == null || !kd2Var.V1(qd2Var)) ? false : true;
    }

    public final int k0() {
        byte b = this.q0;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        return b == 3 ? 3 : 0;
    }

    public final void l0() {
        gs9 gs9Var = this.a;
        this.n0 = this.c + gs9Var.S + gs9Var.T;
        this.o0 = j0();
        int M = ul.M(50.0f) + this.h0;
        int i = this.j0;
        int i2 = M + i;
        this.k0 = i2;
        this.m0 = f10.d(this.o0 ? 42.0f : 18.0f, this.n0 - i2, 0);
        k97 k97Var = this.Z;
        String x1 = k97Var != null ? k97Var.x1(false) : null;
        String z1 = k97Var != null ? k97Var.z1(false) : null;
        boolean isEmpty = TextUtils.isEmpty(z1);
        int i3 = this.i0;
        if (isEmpty && TextUtils.isEmpty(x1)) {
            this.e0 = null;
            this.l0 = ((i - ul.M(30.0f)) / 2) + i3;
        } else {
            SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(z1) || TextUtils.isEmpty(x1)) ? !TextUtils.isEmpty(z1) ? new SpannableStringBuilder(z1) : new SpannableStringBuilder(x1) : new SpannableStringBuilder(xg4.p(x1, " - ", z1));
            if (!TextUtils.isEmpty(x1)) {
                spannableStringBuilder.setSpan(new vfc(ul.o()), 0, x1.length(), 18);
            }
            this.d0.setTextSize(ul.M(16.0f));
            int M2 = ul.M(50.0f) + this.m0;
            this.e0 = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, svb.O2, M2, TextUtils.TruncateAt.END), this.d0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.l0 = ul.M(11.0f) + ((i - ul.M(30.0f)) / 2) + i3;
        }
        this.c0.h(this.m0, ul.M(30.0f));
    }

    public final void m0(boolean z) {
        File L;
        int i = this.a.a;
        TLRPC.Document document = this.a0;
        String s = df4.s(null, document);
        if (document == null) {
            L = null;
        } else {
            df4.H(i);
            L = df4.L(document, null, true, true);
        }
        boolean z2 = L != null && L.exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.b0;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        k97 k97Var = this.Z;
        if (z2) {
            ss3.q(i).v(this);
            if (!MediaController.z().H(k97Var) || MediaController.z().G()) {
                this.q0 = (byte) 0;
            } else {
                this.q0 = (byte) 1;
            }
            radialProgress2.setIcon(k0(), false, z);
        } else {
            ss3.q(i).a(s, null, this);
            if (!fma.w0 || k97Var == null || !k97Var.J3() || k97.S5(k97Var.k) || ai3.B(k97.B0(k97Var.k))) {
                if (df4.H(i).U(s)) {
                    this.q0 = (byte) 3;
                    Float s2 = rr5.z().s(s);
                    radialProgress2.o(z, s2 != null ? s2.floatValue() : 0.0f);
                    radialProgress2.setIcon(k0(), true, z);
                } else {
                    this.q0 = (byte) 2;
                    radialProgress2.o(z, 0.0f);
                    radialProgress2.setIcon(k0(), false, z);
                }
            } else {
                this.q0 = (!MediaController.z().H(k97Var) || MediaController.z().G()) ? (byte) 0 : (byte) 1;
                radialProgress2.setIcon(k0(), false, z);
            }
        }
        n0();
    }

    public final void n0() {
        k97 k97Var;
        int i;
        TLRPC.Document document = this.a0;
        if (document == null || (k97Var = this.Z) == null) {
            return;
        }
        u5a u5aVar = this.c0;
        if (!u5aVar.e) {
            u5aVar.g(k97Var.b0);
        }
        if (!MediaController.z().H(k97Var)) {
            int i2 = 0;
            while (true) {
                if (i2 >= document.attributes.size()) {
                    i = 0;
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i2);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    i = (int) documentAttribute.duration;
                    break;
                }
                i2++;
            }
        } else {
            i = k97Var.i0;
        }
        String h0 = ul.h0(i, false, false);
        String str = this.g0;
        TextPaint textPaint = this.d0;
        if (str == null || !str.equals(h0)) {
            this.g0 = h0;
            textPaint.setTextSize(ul.M(16.0f));
            this.f0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        gs9 gs9Var = this.a;
        textPaint.setColor(svb.w0(gs9Var.D() ? svb.Wc : svb.Vc, gs9Var.D));
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // qs3
    public final void m(long j, long j2) {
    }
}
