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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class as9 extends bs9 implements yt3, uv7 {
    public boolean A0;
    public boolean B0;
    public final int C0;
    public final xa7 c0;
    public final TLRPC.Document d0;
    public final RadialProgress2 e0;
    public final x6a f0;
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

    public as9(ft9 ft9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(ft9Var, rect, i);
        this.g0 = new TextPaint(1);
        this.h0 = new TextPaint(1);
        this.i0 = new TextPaint(1);
        int M = nm.M(16.0f);
        this.o0 = M;
        int M2 = nm.M(9.0f);
        this.p0 = M2;
        int M3 = nm.M(44.0f);
        this.q0 = M3;
        this.u0 = -1;
        this.w0 = new RectF();
        this.y0 = -1;
        xa7 xa7Var = (xa7) ft9Var.m.get(pageblockaudio);
        this.c0 = xa7Var;
        this.d0 = xa7Var != null ? xa7Var.I0() : null;
        this.C0 = au3.q(ft9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.e0 = radialProgress2;
        radialProgress2.setCircleRadius(nm.M(24.0f));
        radialProgress2.o(M - nm.M(2.0f), M2 - nm.M(2.0f), nm.M(2.0f) + M + M3, nm.M(2.0f) + M2 + M3);
        x6a x6aVar = new x6a(null);
        this.f0 = x6aVar;
        x6aVar.h = new tb9((Object) this, (byte) 10);
        n0();
        o0(false);
    }

    @Override // yt3
    public final void H(boolean z) {
        o0(true);
    }

    @Override // bs9
    public final int K() {
        return L();
    }

    @Override // bs9
    public final boolean Q() {
        return this.f0.e;
    }

    @Override // yt3
    public final void T(String str) {
        this.e0.n(true, 1.0f);
        o0(true);
    }

    @Override // bs9
    public final void U() {
        View view = this.b0;
        if (view != null) {
            this.e0.l(view);
            this.f0.s = this.b0;
        }
        this.n0 = MediaController.x().H(this.c0) ? 1.0f : 0.0f;
        o0(false);
        ft9 ft9Var = this.a;
        int i = ft9Var.a;
        int i2 = ft9Var.a;
        yv7.f(i).b(this, yv7.j2);
        yv7.f(i2).b(this, yv7.h2);
        yv7.f(i2).b(this, yv7.i2);
        yv7.f(i2).b(this, yv7.g2);
    }

    @Override // bs9
    public final void W() {
        ft9 ft9Var = this.a;
        au3.q(ft9Var.a).v(this);
        int i = ft9Var.a;
        yv7.f(i).n(this, yv7.j2);
        yv7.f(i).n(this, yv7.h2);
        yv7.f(i).n(this, yv7.i2);
        yv7.f(i).n(this, yv7.g2);
    }

    @Override // bs9
    public final void X(Canvas canvas) {
        Drawable drawable;
        xa7 xa7Var = this.c0;
        if (xa7Var == null || this.d0 == null) {
            return;
        }
        int i = this.u0;
        int i2 = this.c;
        ft9 ft9Var = this.a;
        if (i != i2 + ft9Var.S + ft9Var.T || this.v0 != j0()) {
            n0();
        }
        canvas.save();
        canvas.translate(-ft9Var.S, 0.0f);
        int i3 = ft9Var.D() ? aje.yc : aje.Te;
        int i4 = ft9Var.D() ? aje.zc : aje.Ue;
        int i5 = ft9Var.D() ? aje.Ab : aje.fd;
        int i6 = ft9Var.D() ? aje.Bb : aje.gd;
        RadialProgress2 radialProgress2 = this.e0;
        radialProgress2.f(i3, i4, i5, i6);
        radialProgress2.d = aje.u0(ft9Var.D() ? aje.oc : aje.me, ft9Var.D);
        radialProgress2.k(aje.u0(ft9Var.D() ? aje.yc : aje.Te, ft9Var.D));
        radialProgress2.draw(canvas);
        boolean H = MediaController.x().H(xa7Var);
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
        int u0 = aje.u0(ft9Var.D() ? aje.hc : aje.fe, ft9Var.D);
        int u02 = aje.u0(ft9Var.D() ? aje.ic : aje.ge, ft9Var.D);
        int u03 = aje.u0(ft9Var.D() ? aje.kc : aje.ie, ft9Var.D);
        int u04 = aje.u0(ft9Var.D() ? aje.kc : aje.ie, ft9Var.D);
        int u05 = aje.u0(ft9Var.D() ? aje.jc : aje.he, ft9Var.D);
        x6a x6aVar = this.f0;
        x6aVar.f(u0, u02, u03, u04, u05);
        float f2 = this.n0;
        int i7 = this.o0;
        if (f2 > 0.0f) {
            if (f2 != 1.0f) {
                canvas.saveLayerAlpha(this.r0, this.s0, nm.M(24.0f) + r2 + this.t0, nm.M(30.0f) + this.s0, (int) (this.n0 * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(this.r0, this.s0);
            x6aVar.b(canvas);
            canvas.restore();
            if (this.l0 != null) {
                int u06 = aje.u0(ft9Var.D() ? aje.fc : aje.de, ft9Var.D);
                TextPaint textPaint = this.g0;
                textPaint.setColor(u06);
                textPaint.setAlpha((int) (textPaint.getAlpha() * this.n0));
                canvas.save();
                canvas.translate(nm.M(54.0f) + i7, nm.M(6.0f) + this.s0);
                this.l0.draw(canvas);
                canvas.restore();
            }
        }
        if (this.n0 < 1.0f && this.k0 != null) {
            int u07 = aje.u0(ft9Var.D() ? aje.fc : aje.de, ft9Var.D);
            TextPaint textPaint2 = this.i0;
            textPaint2.setColor(u07);
            textPaint2.setAlpha((int) ((1.0f - this.n0) * textPaint2.getAlpha()));
            canvas.save();
            canvas.translate(nm.M(54.0f) + i7, nm.M(6.0f) + this.s0);
            this.k0.draw(canvas);
            canvas.restore();
        }
        if (this.j0 != null) {
            this.h0.setColor(aje.u0(ft9Var.D() ? aje.ec : aje.ce, ft9Var.D));
            canvas.save();
            canvas.translate(nm.M(54.0f) + i7, this.s0 - nm.M(16.0f));
            this.j0.draw(canvas);
            canvas.restore();
        }
        boolean z = this.v0;
        RectF rectF = this.w0;
        if (z) {
            if (ft9Var.D()) {
                wie wieVar = ft9Var.D;
                drawable = wieVar != null ? wieVar.getDrawable("drawableMsgOutMenu") : null;
                if (drawable == null) {
                    drawable = aje.R0("drawableMsgOutMenu");
                }
            } else {
                drawable = aje.W3;
            }
            int M = (this.u0 + this.b.right) - nm.M(32.0f);
            int M2 = nm.M(7.0f);
            drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
            drawable.draw(canvas);
            rectF.set(M - nm.M(8.0f), 0.0f, nm.M(8.0f) + drawable.getIntrinsicWidth() + M, nm.M(54.0f));
        } else {
            rectF.setEmpty();
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r1 == 3) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    @Override // bs9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        ft9 ft9Var = this.a;
        int i = ft9Var.S;
        xa7 xa7Var = ft9Var.b;
        int i2 = ft9Var.a;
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
                        ft9Var.F.E(ft9Var.E, document, F());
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
                ft9Var.F.E(ft9Var.E, document, F());
                return true;
            }
            return true;
        }
        int i3 = this.p0;
        int i4 = this.o0;
        if (actionMasked == 0 && this.y0 >= 0) {
            float f2 = this.q0 / 2.0f;
            if (Math.abs(f - ((i4 + f2) + nm.M(18.0f))) <= nm.M(16.0f) && Math.abs(y - ((f2 + i3) + nm.M(18.0f))) <= nm.M(16.0f)) {
                this.A0 = true;
                return true;
            }
        }
        boolean z4 = this.A0;
        xa7 xa7Var2 = this.c0;
        RadialProgress2 radialProgress2 = this.e0;
        if (!z4) {
            float f3 = this.n0;
            x6a x6aVar = this.f0;
            if ((f3 <= 0.0f && !x6aVar.e) || !x6aVar.e(f - this.r0, y - this.s0, actionMasked)) {
                if (actionMasked == 0) {
                    if (this.x0 != -1 && f >= i4 && f <= nm.M(48.0f) + i4 && y >= i3 && y <= nm.M(48.0f) + i3) {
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
                                og4.I(i2).a0(document, xa7Var, 2, 0);
                            }
                            if (MediaController.x().m0(ft9Var.l, this.c0, 0L, false, null, 0L)) {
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
                            if (MediaController.x().P(xa7Var2, true)) {
                                this.x0 = (byte) 0;
                                radialProgress2.setIcon(m0(), false, true);
                                View view5 = this.b0;
                                if (view5 != null) {
                                    view5.invalidate();
                                }
                            }
                        } else if (b == 2) {
                            radialProgress2.n(false, 0.0f);
                            og4.I(i2).a0(document, xa7Var, 1, 1);
                            this.x0 = (byte) 3;
                            radialProgress2.setIcon(m0(), true, true);
                            View view6 = this.b0;
                            if (view6 != null) {
                                view6.invalidate();
                            }
                        } else if (b == 3) {
                            og4.I(i2).g(document);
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
                    og4.I(i2).a0(document, xa7Var, 2, 0);
                    View view11 = this.b0;
                    if (view11 != null) {
                        view11.invalidate();
                        return true;
                    }
                } else if (i5 == 1) {
                    if (MediaController.x().H(xa7Var2)) {
                        MediaController.x().l(true, true, false, false);
                    }
                    this.y0 = 0;
                    og4.I(i2).g(document);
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

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xa7 xa7Var;
        xa7 xa7Var2 = this.c0;
        if (xa7Var2 != null) {
            if (i == yv7.j2) {
                o0(true);
                return;
            }
            if (i == yv7.h2 || i == yv7.i2) {
                o0(true);
                return;
            }
            if (i == yv7.g2) {
                if (xa7Var2.j1() != ((Integer) objArr[0]).intValue() || (xa7Var = MediaController.x().y0) == null) {
                    return;
                }
                xa7Var2.b0 = xa7Var.b0;
                xa7Var2.i0 = xa7Var.i0;
                xa7Var2.j0 = xa7Var.j0;
                p0();
            }
        }
    }

    @Override // yt3
    public final int getObserverTag() {
        return this.C0;
    }

    @Override // yt3
    public final void j(long j, long j2) {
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
        ft9 ft9Var;
        od2 od2Var;
        hd2 hd2Var;
        return (this.d0 == null || (od2Var = (ft9Var = this.a).E) == null || (hd2Var = ft9Var.F) == null || !hd2Var.Z1(od2Var)) ? false : true;
    }

    public final boolean k0() {
        xa7 xa7Var;
        return (!fna.v0 || (xa7Var = this.c0) == null || !xa7Var.V3() || xa7.g6(xa7Var.k) || fj3.B(xa7.E0(xa7Var.k))) ? false : true;
    }

    public final int l0() {
        TLRPC.Document document = this.d0;
        if (document == null) {
            return 0;
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                return (int) documentAttribute.duration;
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
        ft9 ft9Var = this.a;
        this.u0 = this.c + ft9Var.S + ft9Var.T;
        this.v0 = j0();
        int M = nm.M(50.0f) + this.o0;
        int i = this.q0;
        int i2 = M + i;
        this.r0 = i2;
        this.t0 = h50.d(this.v0 ? 42.0f : 18.0f, this.u0 - i2, 0);
        xa7 xa7Var = this.c0;
        String B1 = xa7Var != null ? xa7Var.B1(false) : null;
        String D1 = xa7Var != null ? xa7Var.D1(false) : null;
        if (TextUtils.isEmpty(D1)) {
            str = null;
        } else {
            String str2 = B1;
            B1 = D1;
            str = str2;
        }
        int M2 = nm.M(50.0f) + this.t0;
        boolean isEmpty = TextUtils.isEmpty(B1);
        int i3 = this.p0;
        if (isEmpty) {
            c = ' ';
            c2 = '\n';
            this.j0 = null;
            this.s0 = ((i - nm.M(30.0f)) / 2) + i3;
        } else {
            float M3 = nm.M(16.0f);
            TextPaint textPaint = this.h0;
            textPaint.setTextSize(M3);
            textPaint.setTypeface(nm.o());
            c2 = '\n';
            c = ' ';
            this.j0 = new StaticLayout(TextUtils.ellipsize(B1.replace('\n', ' '), textPaint, M2, TextUtils.TruncateAt.END), this.h0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s0 = nm.M(11.0f) + ((i - nm.M(30.0f)) / 2) + i3;
        }
        String h0 = nm.h0(l0(), false, false);
        if (!TextUtils.isEmpty(str)) {
            StringBuilder l = h50.l(h0, " · ");
            l.append(str.replace(c2, c));
            h0 = l.toString();
        }
        float M4 = nm.M(16.0f);
        TextPaint textPaint2 = this.i0;
        textPaint2.setTextSize(M4);
        this.k0 = new StaticLayout(TextUtils.ellipsize(h0, textPaint2, M2, TextUtils.TruncateAt.END), this.i0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.f0.h(this.t0, nm.M(30.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0027, code lost:
    
        if (og4.L(r2).exists() != false) goto L8;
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
        String t = og4.t(null, document);
        if (document != null) {
            og4.I(i);
            if (!og4.M(document, null, true, true).exists()) {
                og4.I(i);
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
                i2 = og4.I(i).V(t) ? 1 : 0;
            }
            this.y0 = i2;
            if (this.b0 != null) {
                radialProgress2.j(i2 >= 0 ? i2 == 0 ? 2 : 3 : 4, true, z);
            }
            xa7 xa7Var = this.c0;
            if (z2) {
                au3.q(i).v(this);
                if (!MediaController.x().H(xa7Var) || MediaController.x().G()) {
                    this.x0 = (byte) 0;
                } else {
                    this.x0 = (byte) 1;
                }
                radialProgress2.setIcon(m0(), false, z);
            } else {
                au3.q(i).a(t, null, this);
                if (k0()) {
                    this.x0 = (!MediaController.x().H(xa7Var) || MediaController.x().G()) ? (byte) 0 : (byte) 1;
                    radialProgress2.setIcon(m0(), false, z);
                    if (this.y0 == 1) {
                        Float s = xt5.z().s(t);
                        radialProgress2.n(z, s != null ? s.floatValue() : 0.0f);
                    }
                } else if (og4.I(i).V(t)) {
                    this.x0 = (byte) 3;
                    Float s2 = xt5.z().s(t);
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
        xa7 xa7Var;
        if (this.d0 == null || (xa7Var = this.c0) == null) {
            return;
        }
        x6a x6aVar = this.f0;
        if (!x6aVar.e) {
            x6aVar.g(xa7Var.b0);
        }
        String h0 = nm.h0(MediaController.x().H(xa7Var) ? xa7Var.i0 : l0(), false, false);
        String str = this.m0;
        if (str == null || !str.equals(h0)) {
            this.m0 = h0;
            float M = nm.M(16.0f);
            TextPaint textPaint = this.g0;
            textPaint.setTextSize(M);
            this.l0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // yt3
    public final void n(long j, long j2) {
    }
}
