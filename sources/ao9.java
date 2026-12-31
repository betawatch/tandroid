// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ao9 extends bo9 implements js3, ss7 {
    public boolean A0;
    public boolean B0;
    public final int C0;
    public final z77 c0;
    public final TLRPC.Document d0;
    public final RadialProgress2 e0;
    public final r2a f0;
    public final TextPaint g0;
    public final TextPaint h0;
    public final TextPaint i0;
    public StaticLayout j0;
    public StaticLayout k0;
    public StaticLayout l0;
    public String m0;
    public float n0;
    public final int o0;
    public final int p0;
    public final int q0;
    public int r0;
    public int s0;
    public int t0;
    public int u0;
    public boolean v0;
    public final RectF w0;
    public byte x0;
    public int y0;
    public boolean z0;

    public ao9(fp9 fp9Var, Rect rect, int i, zjc zjcVar) {
        super(fp9Var, rect, i);
        this.g0 = new TextPaint(1);
        this.h0 = new TextPaint(1);
        this.i0 = new TextPaint(1);
        int M = pm.M(16.0f);
        this.o0 = M;
        int M2 = pm.M(9.0f);
        this.p0 = M2;
        int M3 = pm.M(44.0f);
        this.q0 = M3;
        this.u0 = -1;
        this.w0 = new RectF();
        this.y0 = -1;
        z77 z77Var = (z77) fp9Var.m.get(zjcVar);
        this.c0 = z77Var;
        this.d0 = z77Var != null ? z77Var.I0() : null;
        this.C0 = ls3.q(fp9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.e0 = radialProgress2;
        radialProgress2.setCircleRadius(pm.M(24.0f));
        radialProgress2.o(M - pm.M(2.0f), M2 - pm.M(2.0f), pm.M(2.0f) + M + M3, pm.M(2.0f) + M2 + M3);
        r2a r2aVar = new r2a(null);
        this.f0 = r2aVar;
        r2aVar.h = new s09((Object) this, (byte) 16);
        n0();
        o0(false);
    }

    @Override // js3
    public final void G(boolean z) {
        o0(true);
    }

    @Override // bo9
    public final int K() {
        return L();
    }

    @Override // bo9
    public final boolean Q() {
        return this.f0.e;
    }

    @Override // js3
    public final void S(String str) {
        this.e0.n(true, 1.0f);
        o0(true);
    }

    @Override // bo9
    public final void U() {
        View view = this.b0;
        if (view != null) {
            this.e0.l(view);
            this.f0.s = this.b0;
        }
        this.n0 = MediaController.x().H(this.c0) ? 1.0f : 0.0f;
        o0(false);
        fp9 fp9Var = this.a;
        int i = fp9Var.a;
        int i2 = fp9Var.a;
        ws7.f(i).b(this, ws7.j2);
        ws7.f(i2).b(this, ws7.h2);
        ws7.f(i2).b(this, ws7.i2);
        ws7.f(i2).b(this, ws7.g2);
    }

    @Override // bo9
    public final void W() {
        fp9 fp9Var = this.a;
        ls3.q(fp9Var.a).v(this);
        int i = fp9Var.a;
        ws7.f(i).n(this, ws7.j2);
        ws7.f(i).n(this, ws7.h2);
        ws7.f(i).n(this, ws7.i2);
        ws7.f(i).n(this, ws7.g2);
    }

    @Override // bo9
    public final void X(Canvas canvas) {
        Drawable drawable;
        z77 z77Var = this.c0;
        if (z77Var == null || this.d0 == null) {
            return;
        }
        int i = this.u0;
        int i2 = this.c;
        fp9 fp9Var = this.a;
        if (i != i2 + fp9Var.S + fp9Var.T || this.v0 != j0()) {
            n0();
        }
        canvas.save();
        canvas.translate(-fp9Var.S, 0.0f);
        int i3 = fp9Var.D() ? ave.yc : ave.Te;
        int i4 = fp9Var.D() ? ave.zc : ave.Ue;
        int i5 = fp9Var.D() ? ave.Ab : ave.fd;
        int i6 = fp9Var.D() ? ave.Bb : ave.gd;
        RadialProgress2 radialProgress2 = this.e0;
        radialProgress2.f(i3, i4, i5, i6);
        radialProgress2.d = ave.u0(fp9Var.D() ? ave.oc : ave.me, fp9Var.D);
        radialProgress2.k(ave.u0(fp9Var.D() ? ave.yc : ave.Te, fp9Var.D));
        radialProgress2.draw(canvas);
        boolean H = MediaController.x().H(z77Var);
        float f = this.n0;
        if (H) {
            if (f != 1.0f) {
                this.n0 = Math.min(1.0f, f + 0.16f);
                View view = this.b0;
                if (view != null) {
                    view.invalidate();
                }
            }
        } else if (f != 0.0f) {
            this.n0 = Math.max(0.0f, f - 0.16f);
            View view2 = this.b0;
            if (view2 != null) {
                view2.invalidate();
            }
        }
        int u0 = ave.u0(fp9Var.D() ? ave.hc : ave.fe, fp9Var.D);
        int u02 = ave.u0(fp9Var.D() ? ave.ic : ave.ge, fp9Var.D);
        int u03 = ave.u0(fp9Var.D() ? ave.kc : ave.ie, fp9Var.D);
        int u04 = ave.u0(fp9Var.D() ? ave.kc : ave.ie, fp9Var.D);
        int u05 = ave.u0(fp9Var.D() ? ave.jc : ave.he, fp9Var.D);
        r2a r2aVar = this.f0;
        r2aVar.f(u0, u02, u03, u04, u05);
        float f2 = this.n0;
        int i7 = this.o0;
        if (f2 > 0.0f) {
            if (f2 != 1.0f) {
                canvas.saveLayerAlpha(this.r0, this.s0, pm.M(24.0f) + r2 + this.t0, pm.M(30.0f) + this.s0, (int) (this.n0 * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(this.r0, this.s0);
            r2aVar.b(canvas);
            canvas.restore();
            if (this.l0 != null) {
                int u06 = ave.u0(fp9Var.D() ? ave.fc : ave.de, fp9Var.D);
                TextPaint textPaint = this.g0;
                textPaint.setColor(u06);
                textPaint.setAlpha((int) (textPaint.getAlpha() * this.n0));
                canvas.save();
                canvas.translate(pm.M(54.0f) + i7, pm.M(6.0f) + this.s0);
                this.l0.draw(canvas);
                canvas.restore();
            }
        }
        if (this.n0 < 1.0f && this.k0 != null) {
            int u07 = ave.u0(fp9Var.D() ? ave.fc : ave.de, fp9Var.D);
            TextPaint textPaint2 = this.i0;
            textPaint2.setColor(u07);
            textPaint2.setAlpha((int) ((1.0f - this.n0) * textPaint2.getAlpha()));
            canvas.save();
            canvas.translate(pm.M(54.0f) + i7, pm.M(6.0f) + this.s0);
            this.k0.draw(canvas);
            canvas.restore();
        }
        if (this.j0 != null) {
            this.h0.setColor(ave.u0(fp9Var.D() ? ave.ec : ave.ce, fp9Var.D));
            canvas.save();
            canvas.translate(pm.M(54.0f) + i7, this.s0 - pm.M(16.0f));
            this.j0.draw(canvas);
            canvas.restore();
        }
        boolean z = this.v0;
        RectF rectF = this.w0;
        if (z) {
            if (fp9Var.D()) {
                wue wueVar = fp9Var.D;
                drawable = wueVar != null ? wueVar.getDrawable("drawableMsgOutMenu") : null;
                if (drawable == null) {
                    drawable = ave.R0("drawableMsgOutMenu");
                }
            } else {
                drawable = ave.W3;
            }
            int M = (this.u0 + this.b.right) - pm.M(32.0f);
            int M2 = pm.M(7.0f);
            drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
            drawable.draw(canvas);
            rectF.set(M - pm.M(8.0f), 0.0f, pm.M(8.0f) + drawable.getIntrinsicWidth() + M, pm.M(54.0f));
        } else {
            rectF.setEmpty();
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r1 == 3) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    @Override // bo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        fp9 fp9Var = this.a;
        int i = fp9Var.S;
        z77 z77Var = fp9Var.b;
        int i2 = fp9Var.a;
        float f = x + i;
        float y = motionEvent.getY();
        boolean contains = this.w0.contains(f, y);
        if (actionMasked == 0 && contains) {
            this.B0 = true;
            return true;
        }
        boolean z3 = this.B0;
        TLRPC.Document document = this.d0;
        if (z3) {
            if (actionMasked == 2 && !contains) {
                this.B0 = false;
                return true;
            }
            if (actionMasked == 1) {
                if (contains) {
                    z2 = true;
                    this.B0 = false;
                    if (z2 && j0()) {
                        view = this.b0;
                        if (view != null) {
                            view.playSoundEffect(0);
                        }
                        fp9Var.F.B(fp9Var.E, document, F());
                        return true;
                    }
                    return true;
                }
            }
            z2 = false;
            this.B0 = false;
            if (z2) {
                view = this.b0;
                if (view != null) {
                }
                fp9Var.F.B(fp9Var.E, document, F());
                return true;
            }
            return true;
        }
        int i3 = this.p0;
        int i4 = this.o0;
        if (actionMasked == 0 && this.y0 >= 0) {
            float f2 = this.q0 / 2.0f;
            if (Math.abs(f - ((i4 + f2) + pm.M(18.0f))) <= pm.M(16.0f) && Math.abs(y - ((f2 + i3) + pm.M(18.0f))) <= pm.M(16.0f)) {
                this.A0 = true;
                return true;
            }
        }
        boolean z4 = this.A0;
        z77 z77Var2 = this.c0;
        RadialProgress2 radialProgress2 = this.e0;
        if (!z4) {
            float f3 = this.n0;
            r2a r2aVar = this.f0;
            if ((f3 <= 0.0f && !r2aVar.e) || !r2aVar.e(f - this.r0, y - this.s0, actionMasked)) {
                if (actionMasked == 0) {
                    if (this.x0 != -1 && f >= i4 && f <= pm.M(48.0f) + i4 && y >= i3 && y <= pm.M(48.0f) + i3) {
                        this.z0 = true;
                        View view2 = this.b0;
                        if (view2 != null) {
                            view2.invalidate();
                            return true;
                        }
                    }
                    return this.z0;
                }
                if (actionMasked == 1) {
                    if (this.z0) {
                        this.z0 = false;
                        View view3 = this.b0;
                        if (view3 != null) {
                            view3.playSoundEffect(0);
                        }
                        byte b = this.x0;
                        if (b == 0) {
                            if (this.y0 == 0) {
                                le4.I(i2).a0(document, z77Var, 2, 0);
                            }
                            if (MediaController.x().m0(fp9Var.l, this.c0, 0L, false, null, 0L)) {
                                if (this.y0 == 0) {
                                    this.y0 = 1;
                                    z = false;
                                    radialProgress2.j(3, false, true);
                                    radialProgress2.n(false, 0.0f);
                                } else {
                                    z = false;
                                }
                                this.x0 = (byte) 1;
                                radialProgress2.setIcon(m0(), z, true);
                                View view4 = this.b0;
                                if (view4 != null) {
                                    view4.invalidate();
                                }
                            }
                        } else if (b == 1) {
                            if (MediaController.x().P(z77Var2, true)) {
                                this.x0 = (byte) 0;
                                radialProgress2.setIcon(m0(), false, true);
                                View view5 = this.b0;
                                if (view5 != null) {
                                    view5.invalidate();
                                }
                            }
                        } else if (b == 2) {
                            radialProgress2.n(false, 0.0f);
                            le4.I(i2).a0(document, z77Var, 1, 1);
                            this.x0 = (byte) 3;
                            radialProgress2.setIcon(m0(), true, true);
                            View view6 = this.b0;
                            if (view6 != null) {
                                view6.invalidate();
                            }
                        } else if (b == 3) {
                            le4.I(i2).g(document);
                            this.x0 = (byte) 2;
                            radialProgress2.setIcon(m0(), false, true);
                            View view7 = this.b0;
                            if (view7 != null) {
                                view7.invalidate();
                            }
                        }
                        View view8 = this.b0;
                        if (view8 != null) {
                            view8.invalidate();
                        }
                    }
                } else if (actionMasked == 3) {
                    this.z0 = false;
                }
                return this.z0;
            }
            if (actionMasked == 0) {
                b0(true);
            }
            if (actionMasked == 1 || actionMasked == 3) {
                b0(false);
            }
            View view9 = this.b0;
            if (view9 != null) {
                view9.invalidate();
                return true;
            }
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.A0 = false;
            if (actionMasked == 1) {
                View view10 = this.b0;
                if (view10 != null) {
                    view10.playSoundEffect(0);
                }
                int i5 = this.y0;
                if (i5 == 0) {
                    this.y0 = 1;
                    radialProgress2.j(3, false, true);
                    radialProgress2.n(false, 0.0f);
                    le4.I(i2).a0(document, z77Var, 2, 0);
                    View view11 = this.b0;
                    if (view11 != null) {
                        view11.invalidate();
                        return true;
                    }
                } else if (i5 == 1) {
                    if (MediaController.x().H(z77Var2)) {
                        MediaController.x().l(true, true, false, false);
                    }
                    this.y0 = 0;
                    le4.I(i2).g(document);
                    int i6 = this.y0;
                    radialProgress2.j(i6 < 0 ? 4 : i6 == 0 ? 2 : 3, false, true);
                    View view12 = this.b0;
                    if (view12 != null) {
                        view12.invalidate();
                        return true;
                    }
                }
            }
        }
        return true;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z77 z77Var;
        z77 z77Var2 = this.c0;
        if (z77Var2 != null) {
            if (i == ws7.j2) {
                o0(true);
                return;
            }
            if (i == ws7.h2 || i == ws7.i2) {
                o0(true);
                return;
            }
            if (i == ws7.g2) {
                if (z77Var2.j1() != ((Integer) objArr[0]).intValue() || (z77Var = MediaController.x().y0) == null) {
                    return;
                }
                z77Var2.b0 = z77Var.b0;
                z77Var2.i0 = z77Var.i0;
                z77Var2.j0 = z77Var.j0;
                p0();
            }
        }
    }

    @Override // js3
    public final int getObserverTag() {
        return this.C0;
    }

    @Override // js3
    public final void i(long j, long j2) {
        this.e0.n(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        int i = this.y0;
        if (i >= 0) {
            if (i == 1) {
                return;
            }
        } else if (this.x0 == 3) {
            return;
        }
        o0(true);
    }

    public final boolean j0() {
        fp9 fp9Var;
        hc2 hc2Var;
        ac2 ac2Var;
        return (this.d0 == null || (hc2Var = (fp9Var = this.a).E) == null || (ac2Var = fp9Var.F) == null || !ac2Var.U1(hc2Var)) ? false : true;
    }

    public final boolean k0() {
        z77 z77Var;
        return (!oia.v0 || (z77Var = this.c0) == null || !z77Var.W3() || z77.h6(z77Var.k) || nth.B(z77.E0(z77Var.k))) ? false : true;
    }

    public final int l0() {
        TLRPC.Document document = this.d0;
        if (document == null) {
            return 0;
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            jvb jvbVar = document.attributes.get(i);
            if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                return (int) jvbVar.duration;
            }
        }
        return 0;
    }

    public final int m0() {
        byte b = this.x0;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        return b == 3 ? 3 : 0;
    }

    public final void n0() {
        String str;
        char c;
        char c2;
        fp9 fp9Var = this.a;
        this.u0 = this.c + fp9Var.S + fp9Var.T;
        this.v0 = j0();
        int M = pm.M(50.0f) + this.o0;
        int i = this.q0;
        int i2 = M + i;
        this.r0 = i2;
        this.t0 = c50.d(this.v0 ? 42.0f : 18.0f, this.u0 - i2, 0);
        z77 z77Var = this.c0;
        String B1 = z77Var != null ? z77Var.B1(false) : null;
        String D1 = z77Var != null ? z77Var.D1(false) : null;
        if (TextUtils.isEmpty(D1)) {
            str = null;
        } else {
            String str2 = B1;
            B1 = D1;
            str = str2;
        }
        int M2 = pm.M(50.0f) + this.t0;
        boolean isEmpty = TextUtils.isEmpty(B1);
        int i3 = this.p0;
        if (isEmpty) {
            c = ' ';
            c2 = '\n';
            this.j0 = null;
            this.s0 = ((i - pm.M(30.0f)) / 2) + i3;
        } else {
            float M3 = pm.M(16.0f);
            TextPaint textPaint = this.h0;
            textPaint.setTextSize(M3);
            textPaint.setTypeface(pm.o());
            c2 = '\n';
            c = ' ';
            this.j0 = new StaticLayout(TextUtils.ellipsize(B1.replace('\n', ' '), textPaint, M2, TextUtils.TruncateAt.END), this.h0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s0 = pm.M(11.0f) + ((i - pm.M(30.0f)) / 2) + i3;
        }
        String h0 = pm.h0(l0(), false, false);
        if (!TextUtils.isEmpty(str)) {
            StringBuilder l = c50.l(h0, " · ");
            l.append(str.replace(c2, c));
            h0 = l.toString();
        }
        float M4 = pm.M(16.0f);
        TextPaint textPaint2 = this.i0;
        textPaint2.setTextSize(M4);
        this.k0 = new StaticLayout(TextUtils.ellipsize(h0, textPaint2, M2, TextUtils.TruncateAt.END), this.i0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.f0.h(this.t0, pm.M(30.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0027, code lost:
    
        if (le4.L(r2).exists() != false) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0(boolean z) {
        boolean z2;
        boolean isEmpty;
        int i = this.a.a;
        TLRPC.Document document = this.d0;
        String t = le4.t(null, document);
        if (document != null) {
            le4.I(i);
            if (!le4.M(document, null, true, true).exists()) {
                le4.I(i);
            }
            z2 = true;
            isEmpty = TextUtils.isEmpty(t);
            int i2 = -1;
            RadialProgress2 radialProgress2 = this.e0;
            if (!isEmpty) {
                this.y0 = -1;
                radialProgress2.setIcon(4, false, false);
                if (this.b0 != null) {
                    radialProgress2.j(4, true, false);
                    return;
                }
                return;
            }
            if (!z2 && k0()) {
                i2 = le4.I(i).V(t) ? 1 : 0;
            }
            this.y0 = i2;
            if (this.b0 != null) {
                radialProgress2.j(i2 >= 0 ? i2 == 0 ? 2 : 3 : 4, true, z);
            }
            z77 z77Var = this.c0;
            if (z2) {
                ls3.q(i).v(this);
                if (!MediaController.x().H(z77Var) || MediaController.x().G()) {
                    this.x0 = (byte) 0;
                } else {
                    this.x0 = (byte) 1;
                }
                radialProgress2.setIcon(m0(), false, z);
            } else {
                ls3.q(i).a(t, null, this);
                if (k0()) {
                    this.x0 = (!MediaController.x().H(z77Var) || MediaController.x().G()) ? (byte) 0 : (byte) 1;
                    radialProgress2.setIcon(m0(), false, z);
                    if (this.y0 == 1) {
                        Float s = sq5.z().s(t);
                        radialProgress2.n(z, s != null ? s.floatValue() : 0.0f);
                    }
                } else if (le4.I(i).V(t)) {
                    this.x0 = (byte) 3;
                    Float s2 = sq5.z().s(t);
                    radialProgress2.n(z, s2 != null ? s2.floatValue() : 0.0f);
                    radialProgress2.setIcon(m0(), true, z);
                } else {
                    this.x0 = (byte) 2;
                    radialProgress2.n(z, 0.0f);
                    radialProgress2.setIcon(m0(), false, z);
                }
            }
            p0();
            return;
        }
        z2 = false;
        isEmpty = TextUtils.isEmpty(t);
        int i22 = -1;
        RadialProgress2 radialProgress22 = this.e0;
        if (!isEmpty) {
        }
    }

    public final void p0() {
        z77 z77Var;
        if (this.d0 == null || (z77Var = this.c0) == null) {
            return;
        }
        r2a r2aVar = this.f0;
        if (!r2aVar.e) {
            r2aVar.g(z77Var.b0);
        }
        String h0 = pm.h0(MediaController.x().H(z77Var) ? z77Var.i0 : l0(), false, false);
        String str = this.m0;
        if (str == null || !str.equals(h0)) {
            this.m0 = h0;
            float M = pm.M(16.0f);
            TextPaint textPaint = this.g0;
            textPaint.setTextSize(M);
            this.l0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
