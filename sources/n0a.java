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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class n0a extends o0a implements ex3, r28 {
    public boolean A0;
    public boolean B0;
    public final int C0;
    public final qh7 c0;
    public final TLRPC.Document d0;
    public final RadialProgress2 e0;
    public final aga f0;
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

    public n0a(s1a s1aVar, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(s1aVar, rect, i);
        this.g0 = new TextPaint(1);
        this.h0 = new TextPaint(1);
        this.i0 = new TextPaint(1);
        int M = cn.M(16.0f);
        this.o0 = M;
        int M2 = cn.M(9.0f);
        this.p0 = M2;
        int M3 = cn.M(44.0f);
        this.q0 = M3;
        this.u0 = -1;
        this.w0 = new RectF();
        this.y0 = -1;
        qh7 qh7Var = (qh7) s1aVar.m.get(pageblockaudio);
        this.c0 = qh7Var;
        this.d0 = qh7Var != null ? qh7Var.I0() : null;
        this.C0 = gx3.q(s1aVar.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.e0 = radialProgress2;
        radialProgress2.setCircleRadius(cn.M(24.0f));
        radialProgress2.o(M - cn.M(2.0f), M2 - cn.M(2.0f), cn.M(2.0f) + M + M3, cn.M(2.0f) + M2 + M3);
        aga agaVar = new aga(null);
        this.f0 = agaVar;
        agaVar.h = new zj9((Object) this, (byte) 10);
        n0();
        o0(false);
    }

    @Override // ex3
    public final void G(boolean z) {
        o0(true);
    }

    @Override // o0a
    public final int K() {
        return L();
    }

    @Override // o0a
    public final boolean Q() {
        return this.f0.e;
    }

    @Override // ex3
    public final void S(String str) {
        this.e0.n(true, 1.0f);
        o0(true);
    }

    @Override // o0a
    public final void U() {
        View view = this.b0;
        if (view != null) {
            this.e0.l(view);
            this.f0.s = this.b0;
        }
        this.n0 = MediaController.x().H(this.c0) ? 1.0f : 0.0f;
        o0(false);
        s1a s1aVar = this.a;
        int i = s1aVar.a;
        int i2 = s1aVar.a;
        v28.f(i).b(this, v28.j2);
        v28.f(i2).b(this, v28.h2);
        v28.f(i2).b(this, v28.i2);
        v28.f(i2).b(this, v28.g2);
    }

    @Override // o0a
    public final void W() {
        s1a s1aVar = this.a;
        gx3.q(s1aVar.a).v(this);
        int i = s1aVar.a;
        v28.f(i).n(this, v28.j2);
        v28.f(i).n(this, v28.h2);
        v28.f(i).n(this, v28.i2);
        v28.f(i).n(this, v28.g2);
    }

    @Override // o0a
    public final void X(Canvas canvas) {
        Drawable drawable;
        qh7 qh7Var = this.c0;
        if (qh7Var == null || this.d0 == null) {
            return;
        }
        int i = this.u0;
        int i2 = this.c;
        s1a s1aVar = this.a;
        if (i != i2 + s1aVar.S + s1aVar.T || this.v0 != j0()) {
            n0();
        }
        canvas.save();
        canvas.translate(-s1aVar.S, 0.0f);
        int i3 = s1aVar.D() ? d7c.yc : d7c.Te;
        int i4 = s1aVar.D() ? d7c.zc : d7c.Ue;
        int i5 = s1aVar.D() ? d7c.Ab : d7c.fd;
        int i6 = s1aVar.D() ? d7c.Bb : d7c.gd;
        RadialProgress2 radialProgress2 = this.e0;
        radialProgress2.f(i3, i4, i5, i6);
        radialProgress2.d = d7c.u0(s1aVar.D() ? d7c.oc : d7c.me, s1aVar.D);
        radialProgress2.k(d7c.u0(s1aVar.D() ? d7c.yc : d7c.Te, s1aVar.D));
        radialProgress2.draw(canvas);
        boolean H = MediaController.x().H(qh7Var);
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
        int u0 = d7c.u0(s1aVar.D() ? d7c.hc : d7c.fe, s1aVar.D);
        int u02 = d7c.u0(s1aVar.D() ? d7c.ic : d7c.ge, s1aVar.D);
        int u03 = d7c.u0(s1aVar.D() ? d7c.kc : d7c.ie, s1aVar.D);
        int u04 = d7c.u0(s1aVar.D() ? d7c.kc : d7c.ie, s1aVar.D);
        int u05 = d7c.u0(s1aVar.D() ? d7c.jc : d7c.he, s1aVar.D);
        aga agaVar = this.f0;
        agaVar.f(u0, u02, u03, u04, u05);
        float f2 = this.n0;
        int i7 = this.o0;
        if (f2 > 0.0f) {
            if (f2 != 1.0f) {
                canvas.saveLayerAlpha(this.r0, this.s0, cn.M(24.0f) + r2 + this.t0, cn.M(30.0f) + this.s0, (int) (this.n0 * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(this.r0, this.s0);
            agaVar.b(canvas);
            canvas.restore();
            if (this.l0 != null) {
                int u06 = d7c.u0(s1aVar.D() ? d7c.fc : d7c.de, s1aVar.D);
                TextPaint textPaint = this.g0;
                textPaint.setColor(u06);
                textPaint.setAlpha((int) (textPaint.getAlpha() * this.n0));
                canvas.save();
                canvas.translate(cn.M(54.0f) + i7, cn.M(6.0f) + this.s0);
                this.l0.draw(canvas);
                canvas.restore();
            }
        }
        if (this.n0 < 1.0f && this.k0 != null) {
            int u07 = d7c.u0(s1aVar.D() ? d7c.fc : d7c.de, s1aVar.D);
            TextPaint textPaint2 = this.i0;
            textPaint2.setColor(u07);
            textPaint2.setAlpha((int) ((1.0f - this.n0) * textPaint2.getAlpha()));
            canvas.save();
            canvas.translate(cn.M(54.0f) + i7, cn.M(6.0f) + this.s0);
            this.k0.draw(canvas);
            canvas.restore();
        }
        if (this.j0 != null) {
            this.h0.setColor(d7c.u0(s1aVar.D() ? d7c.ec : d7c.ce, s1aVar.D));
            canvas.save();
            canvas.translate(cn.M(54.0f) + i7, this.s0 - cn.M(16.0f));
            this.j0.draw(canvas);
            canvas.restore();
        }
        boolean z = this.v0;
        RectF rectF = this.w0;
        if (z) {
            if (s1aVar.D()) {
                z6c z6cVar = s1aVar.D;
                drawable = z6cVar != null ? z6cVar.getDrawable("drawableMsgOutMenu") : null;
                if (drawable == null) {
                    drawable = d7c.R0("drawableMsgOutMenu");
                }
            } else {
                drawable = d7c.W3;
            }
            int M = (this.u0 + this.b.right) - cn.M(32.0f);
            int M2 = cn.M(7.0f);
            drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
            drawable.draw(canvas);
            rectF.set(M - cn.M(8.0f), 0.0f, cn.M(8.0f) + drawable.getIntrinsicWidth() + M, cn.M(54.0f));
        } else {
            rectF.setEmpty();
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r1 == 3) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    @Override // o0a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        s1a s1aVar = this.a;
        int i = s1aVar.S;
        qh7 qh7Var = s1aVar.b;
        int i2 = s1aVar.a;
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
                        s1aVar.F.D(s1aVar.E, document, F());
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
                s1aVar.F.D(s1aVar.E, document, F());
                return true;
            }
            return true;
        }
        int i3 = this.p0;
        int i4 = this.o0;
        if (actionMasked == 0 && this.y0 >= 0) {
            float f2 = this.q0 / 2.0f;
            if (Math.abs(f - ((i4 + f2) + cn.M(18.0f))) <= cn.M(16.0f) && Math.abs(y - ((f2 + i3) + cn.M(18.0f))) <= cn.M(16.0f)) {
                this.A0 = true;
                return true;
            }
        }
        boolean z4 = this.A0;
        qh7 qh7Var2 = this.c0;
        RadialProgress2 radialProgress2 = this.e0;
        if (!z4) {
            float f3 = this.n0;
            aga agaVar = this.f0;
            if ((f3 <= 0.0f && !agaVar.e) || !agaVar.e(f - this.r0, y - this.s0, actionMasked)) {
                if (actionMasked == 0) {
                    if (this.x0 != -1 && f >= i4 && f <= cn.M(48.0f) + i4 && y >= i3 && y <= cn.M(48.0f) + i3) {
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
                                mk4.I(i2).a0(document, qh7Var, 2, 0);
                            }
                            if (MediaController.x().m0(s1aVar.l, this.c0, 0L, false, null, 0L)) {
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
                            if (MediaController.x().P(qh7Var2, true)) {
                                this.x0 = (byte) 0;
                                radialProgress2.setIcon(m0(), false, true);
                                View view5 = this.b0;
                                if (view5 != null) {
                                    view5.invalidate();
                                }
                            }
                        } else if (b == 2) {
                            radialProgress2.n(false, 0.0f);
                            mk4.I(i2).a0(document, qh7Var, 1, 1);
                            this.x0 = (byte) 3;
                            radialProgress2.setIcon(m0(), true, true);
                            View view6 = this.b0;
                            if (view6 != null) {
                                view6.invalidate();
                            }
                        } else if (b == 3) {
                            mk4.I(i2).g(document);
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
                    mk4.I(i2).a0(document, qh7Var, 2, 0);
                    View view11 = this.b0;
                    if (view11 != null) {
                        view11.invalidate();
                        return true;
                    }
                } else if (i5 == 1) {
                    if (MediaController.x().H(qh7Var2)) {
                        MediaController.x().l(true, true, false, false);
                    }
                    this.y0 = 0;
                    mk4.I(i2).g(document);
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

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qh7 qh7Var;
        qh7 qh7Var2 = this.c0;
        if (qh7Var2 != null) {
            if (i == v28.j2) {
                o0(true);
                return;
            }
            if (i == v28.h2 || i == v28.i2) {
                o0(true);
                return;
            }
            if (i == v28.g2) {
                if (qh7Var2.i1() != ((Integer) objArr[0]).intValue() || (qh7Var = MediaController.x().y0) == null) {
                    return;
                }
                qh7Var2.b0 = qh7Var.b0;
                qh7Var2.i0 = qh7Var.i0;
                qh7Var2.j0 = qh7Var.j0;
                p0();
            }
        }
    }

    @Override // ex3
    public final int getObserverTag() {
        return this.C0;
    }

    @Override // ex3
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
        s1a s1aVar;
        dg2 dg2Var;
        wf2 wf2Var;
        return (this.d0 == null || (dg2Var = (s1aVar = this.a).E) == null || (wf2Var = s1aVar.F) == null || !wf2Var.V1(dg2Var)) ? false : true;
    }

    public final boolean k0() {
        qh7 qh7Var;
        return (!xwa.v0 || (qh7Var = this.c0) == null || !qh7Var.U3() || qh7.f6(qh7Var.k) || im3.B(qh7.E0(qh7Var.k))) ? false : true;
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
        s1a s1aVar = this.a;
        this.u0 = this.c + s1aVar.S + s1aVar.T;
        this.v0 = j0();
        int M = cn.M(50.0f) + this.o0;
        int i = this.q0;
        int i2 = M + i;
        this.r0 = i2;
        this.t0 = y50.d(this.v0 ? 42.0f : 18.0f, this.u0 - i2, 0);
        qh7 qh7Var = this.c0;
        String A1 = qh7Var != null ? qh7Var.A1(false) : null;
        String C1 = qh7Var != null ? qh7Var.C1(false) : null;
        if (TextUtils.isEmpty(C1)) {
            str = null;
        } else {
            String str2 = A1;
            A1 = C1;
            str = str2;
        }
        int M2 = cn.M(50.0f) + this.t0;
        boolean isEmpty = TextUtils.isEmpty(A1);
        int i3 = this.p0;
        if (isEmpty) {
            c = ' ';
            c2 = '\n';
            this.j0 = null;
            this.s0 = ((i - cn.M(30.0f)) / 2) + i3;
        } else {
            float M3 = cn.M(16.0f);
            TextPaint textPaint = this.h0;
            textPaint.setTextSize(M3);
            textPaint.setTypeface(cn.o());
            c2 = '\n';
            c = ' ';
            this.j0 = new StaticLayout(TextUtils.ellipsize(A1.replace('\n', ' '), textPaint, M2, TextUtils.TruncateAt.END), this.h0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s0 = cn.M(11.0f) + ((i - cn.M(30.0f)) / 2) + i3;
        }
        String h0 = cn.h0(l0(), false, false);
        if (!TextUtils.isEmpty(str)) {
            StringBuilder l = y50.l(h0, " · ");
            l.append(str.replace(c2, c));
            h0 = l.toString();
        }
        float M4 = cn.M(16.0f);
        TextPaint textPaint2 = this.i0;
        textPaint2.setTextSize(M4);
        this.k0 = new StaticLayout(TextUtils.ellipsize(h0, textPaint2, M2, TextUtils.TruncateAt.END), this.i0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.f0.h(this.t0, cn.M(30.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0027, code lost:
    
        if (mk4.L(r2).exists() != false) goto L8;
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
        String t = mk4.t(null, document);
        if (document != null) {
            mk4.I(i);
            if (!mk4.M(document, null, true, true).exists()) {
                mk4.I(i);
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
                i2 = mk4.I(i).V(t) ? 1 : 0;
            }
            this.y0 = i2;
            if (this.b0 != null) {
                radialProgress2.j(i2 >= 0 ? i2 == 0 ? 2 : 3 : 4, true, z);
            }
            qh7 qh7Var = this.c0;
            if (z2) {
                gx3.q(i).v(this);
                if (!MediaController.x().H(qh7Var) || MediaController.x().G()) {
                    this.x0 = (byte) 0;
                } else {
                    this.x0 = (byte) 1;
                }
                radialProgress2.setIcon(m0(), false, z);
            } else {
                gx3.q(i).a(t, null, this);
                if (k0()) {
                    this.x0 = (!MediaController.x().H(qh7Var) || MediaController.x().G()) ? (byte) 0 : (byte) 1;
                    radialProgress2.setIcon(m0(), false, z);
                    if (this.y0 == 1) {
                        Float s = sz5.z().s(t);
                        radialProgress2.n(z, s != null ? s.floatValue() : 0.0f);
                    }
                } else if (mk4.I(i).V(t)) {
                    this.x0 = (byte) 3;
                    Float s2 = sz5.z().s(t);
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
        qh7 qh7Var;
        if (this.d0 == null || (qh7Var = this.c0) == null) {
            return;
        }
        aga agaVar = this.f0;
        if (!agaVar.e) {
            agaVar.g(qh7Var.b0);
        }
        String h0 = cn.h0(MediaController.x().H(qh7Var) ? qh7Var.i0 : l0(), false, false);
        String str = this.m0;
        if (str == null || !str.equals(h0)) {
            this.m0 = h0;
            float M = cn.M(16.0f);
            TextPaint textPaint = this.g0;
            textPaint.setTextSize(M);
            this.l0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // ex3
    public final void n(long j, long j2) {
    }
}
