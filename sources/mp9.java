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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class mp9 extends np9 implements ls3, as7 {
    public final u87 Z;
    public final TLRPC.Document a0;
    public final RadialProgress2 b0;
    public final c4a c0;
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

    public mp9(rq9 rq9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(rq9Var, rect, i);
        this.d0 = new TextPaint(1);
        int M = pl.M(16.0f);
        this.h0 = M;
        int M2 = pl.M(9.0f);
        this.i0 = M2;
        int M3 = pl.M(44.0f);
        this.j0 = M3;
        this.n0 = -1;
        this.p0 = new RectF();
        u87 u87Var = (u87) rq9Var.m.get(pageblockaudio);
        this.Z = u87Var;
        this.a0 = u87Var != null ? u87Var.F0() : null;
        this.t0 = ns3.q(rq9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.b0 = radialProgress2;
        radialProgress2.setCircleRadius(pl.M(24.0f));
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        c4a c4aVar = new c4a(null);
        this.c0 = c4aVar;
        c4aVar.h = new jk9(this, (byte) 6);
        l0();
        m0(false);
    }

    @Override // ls3
    public final void B(boolean z) {
        m0(true);
    }

    @Override // np9
    public final int K() {
        return L();
    }

    @Override // ls3
    public final void O(String str) {
        this.b0.o(true, 1.0f);
        m0(true);
    }

    @Override // np9
    public final boolean R() {
        return this.c0.e;
    }

    @Override // np9
    public final void U() {
        View view = this.Y;
        if (view != null) {
            this.b0.m(view);
            this.c0.s = this.Y;
        }
        m0(false);
        rq9 rq9Var = this.a;
        int i = rq9Var.a;
        int i2 = rq9Var.a;
        es7.f(i).b(this, es7.h2);
        es7.f(i2).b(this, es7.f2);
        es7.f(i2).b(this, es7.g2);
        es7.f(i2).b(this, es7.e2);
    }

    @Override // np9
    public final void W() {
        rq9 rq9Var = this.a;
        ns3.q(rq9Var.a).v(this);
        int i = rq9Var.a;
        es7.f(i).n(this, es7.h2);
        es7.f(i).n(this, es7.f2);
        es7.f(i).n(this, es7.g2);
        es7.f(i).n(this, es7.e2);
    }

    @Override // np9
    public final void X(Canvas canvas) {
        Drawable drawable;
        if (this.Z == null || this.a0 == null) {
            return;
        }
        int i = this.n0;
        int i2 = this.c;
        rq9 rq9Var = this.a;
        if (i != i2 + rq9Var.S + rq9Var.T || this.o0 != j0()) {
            l0();
        }
        canvas.save();
        canvas.translate(-rq9Var.S, 0.0f);
        int i3 = rq9Var.D() ? wtb.Ec : wtb.Ze;
        int i4 = rq9Var.D() ? wtb.Fc : wtb.af;
        int i5 = rq9Var.D() ? wtb.Gb : wtb.ld;
        int i6 = rq9Var.D() ? wtb.Hb : wtb.md;
        RadialProgress2 radialProgress2 = this.b0;
        radialProgress2.g(i3, i4, i5, i6);
        radialProgress2.d = wtb.v0(rq9Var.D() ? wtb.uc : wtb.se, rq9Var.D);
        radialProgress2.draw(canvas);
        int v0 = wtb.v0(rq9Var.D() ? wtb.nc : wtb.le, rq9Var.D);
        int v02 = wtb.v0(rq9Var.D() ? wtb.oc : wtb.me, rq9Var.D);
        int v03 = wtb.v0(rq9Var.D() ? wtb.qc : wtb.oe, rq9Var.D);
        int v04 = wtb.v0(rq9Var.D() ? wtb.qc : wtb.oe, rq9Var.D);
        int v05 = wtb.v0(rq9Var.D() ? wtb.pc : wtb.ne, rq9Var.D);
        c4a c4aVar = this.c0;
        c4aVar.f(v0, v02, v03, v04, v05);
        canvas.save();
        canvas.translate(this.k0, this.l0);
        c4aVar.b(canvas);
        canvas.restore();
        StaticLayout staticLayout = this.f0;
        int i7 = this.h0;
        if (staticLayout != null) {
            canvas.save();
            canvas.translate(pl.M(54.0f) + i7, pl.M(6.0f) + this.l0);
            this.f0.draw(canvas);
            canvas.restore();
        }
        if (this.e0 != null) {
            canvas.save();
            canvas.translate(pl.M(54.0f) + i7, this.l0 - pl.M(16.0f));
            this.e0.draw(canvas);
            canvas.restore();
        }
        boolean z = this.o0;
        RectF rectF = this.p0;
        if (z) {
            if (rq9Var.D()) {
                stb stbVar = rq9Var.D;
                drawable = stbVar != null ? stbVar.getDrawable("drawableMsgOutMenu") : null;
                if (drawable == null) {
                    drawable = wtb.P0("drawableMsgOutMenu");
                }
            } else {
                drawable = wtb.c4;
            }
            int M = (this.n0 + this.b.right) - pl.M(32.0f);
            int M2 = pl.M(7.0f);
            drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
            drawable.draw(canvas);
            rectF.set(M - pl.M(8.0f), 0.0f, pl.M(8.0f) + drawable.getIntrinsicWidth() + M, pl.M(54.0f));
        } else {
            rectF.setEmpty();
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (r1 == 3) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    @Override // np9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(MotionEvent motionEvent) {
        boolean z;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        rq9 rq9Var = this.a;
        float f = x + rq9Var.S;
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
                        rq9Var.F.F(rq9Var.E, document, G());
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
                rq9Var.F.F(rq9Var.E, document, G());
                return true;
            }
            return true;
        }
        if (!this.c0.e(f - this.k0, y - this.l0, actionMasked)) {
            if (actionMasked == 0) {
                if (this.q0 != -1) {
                    if (f >= this.h0 && f <= pl.M(48.0f) + r1) {
                        if (y >= this.i0 && y <= pl.M(48.0f) + r1) {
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
                    int i = rq9Var.a;
                    byte b = this.q0;
                    RadialProgress2 radialProgress2 = this.b0;
                    if (b == 0) {
                        if (MediaController.z().q0(rq9Var.l, this.Z, 0L, false, null, 0L)) {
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
                        qe4.H(i).Z(document, rq9Var.b, 1, 1);
                        this.q0 = (byte) 3;
                        radialProgress2.setIcon(k0(), true, true);
                        View view6 = this.Y;
                        if (view6 != null) {
                            view6.invalidate();
                        }
                    } else if (b == 3) {
                        qe4.H(i).g(document);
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

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        u87 u87Var;
        u87 u87Var2 = this.Z;
        if (u87Var2 != null) {
            if (i == es7.h2) {
                m0(true);
                return;
            }
            if (i == es7.f2 || i == es7.g2) {
                m0(true);
                return;
            }
            if (i == es7.e2) {
                if (u87Var2.f1() != ((Integer) objArr[0]).intValue() || (u87Var = MediaController.z().v0) == null) {
                    return;
                }
                u87Var2.b0 = u87Var.b0;
                u87Var2.i0 = u87Var.i0;
                u87Var2.j0 = u87Var.j0;
                n0();
            }
        }
    }

    @Override // ls3
    public final int getObserverTag() {
        return this.t0;
    }

    @Override // ls3
    public final void h(long j, long j2) {
        this.b0.o(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        if (this.q0 != 3) {
            m0(true);
        }
    }

    public final boolean j0() {
        rq9 rq9Var;
        md2 md2Var;
        gd2 gd2Var;
        return (this.a0 == null || (md2Var = (rq9Var = this.a).E) == null || (gd2Var = rq9Var.F) == null || !gd2Var.W1(md2Var)) ? false : true;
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
        rq9 rq9Var = this.a;
        this.n0 = this.c + rq9Var.S + rq9Var.T;
        this.o0 = j0();
        int M = pl.M(50.0f) + this.h0;
        int i = this.j0;
        int i2 = M + i;
        this.k0 = i2;
        this.m0 = a10.d(this.o0 ? 42.0f : 18.0f, this.n0 - i2, 0);
        u87 u87Var = this.Z;
        String x1 = u87Var != null ? u87Var.x1(false) : null;
        String z1 = u87Var != null ? u87Var.z1(false) : null;
        boolean isEmpty = TextUtils.isEmpty(z1);
        int i3 = this.i0;
        if (isEmpty && TextUtils.isEmpty(x1)) {
            this.e0 = null;
            this.l0 = ((i - pl.M(30.0f)) / 2) + i3;
        } else {
            SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(z1) || TextUtils.isEmpty(x1)) ? !TextUtils.isEmpty(z1) ? new SpannableStringBuilder(z1) : new SpannableStringBuilder(x1) : new SpannableStringBuilder(en4.p(x1, " - ", z1));
            if (!TextUtils.isEmpty(x1)) {
                spannableStringBuilder.setSpan(new zdc(pl.o()), 0, x1.length(), 18);
            }
            this.d0.setTextSize(pl.M(16.0f));
            int M2 = pl.M(50.0f) + this.m0;
            this.e0 = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, wtb.O2, M2, TextUtils.TruncateAt.END), this.d0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.l0 = pl.M(11.0f) + ((i - pl.M(30.0f)) / 2) + i3;
        }
        this.c0.h(this.m0, pl.M(30.0f));
    }

    public final void m0(boolean z) {
        File L;
        int i = this.a.a;
        TLRPC.Document document = this.a0;
        String s = qe4.s(null, document);
        if (document == null) {
            L = null;
        } else {
            qe4.H(i);
            L = qe4.L(document, null, true, true);
        }
        boolean z2 = L != null && L.exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.b0;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        u87 u87Var = this.Z;
        if (z2) {
            ns3.q(i).v(this);
            if (!MediaController.z().H(u87Var) || MediaController.z().G()) {
                this.q0 = (byte) 0;
            } else {
                this.q0 = (byte) 1;
            }
            radialProgress2.setIcon(k0(), false, z);
        } else {
            ns3.q(i).a(s, null, this);
            if (!mka.w0 || u87Var == null || !u87Var.J3() || u87.S5(u87Var.k) || vh3.B(u87.B0(u87Var.k))) {
                if (qe4.H(i).U(s)) {
                    this.q0 = (byte) 3;
                    Float s2 = dr5.z().s(s);
                    radialProgress2.o(z, s2 != null ? s2.floatValue() : 0.0f);
                    radialProgress2.setIcon(k0(), true, z);
                } else {
                    this.q0 = (byte) 2;
                    radialProgress2.o(z, 0.0f);
                    radialProgress2.setIcon(k0(), false, z);
                }
            } else {
                this.q0 = (!MediaController.z().H(u87Var) || MediaController.z().G()) ? (byte) 0 : (byte) 1;
                radialProgress2.setIcon(k0(), false, z);
            }
        }
        n0();
    }

    public final void n0() {
        u87 u87Var;
        int i;
        TLRPC.Document document = this.a0;
        if (document == null || (u87Var = this.Z) == null) {
            return;
        }
        c4a c4aVar = this.c0;
        if (!c4aVar.e) {
            c4aVar.g(u87Var.b0);
        }
        if (!MediaController.z().H(u87Var)) {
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
            i = u87Var.i0;
        }
        String h0 = pl.h0(i, false, false);
        String str = this.g0;
        TextPaint textPaint = this.d0;
        if (str == null || !str.equals(h0)) {
            this.g0 = h0;
            textPaint.setTextSize(pl.M(16.0f));
            this.f0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        rq9 rq9Var = this.a;
        textPaint.setColor(wtb.v0(rq9Var.D() ? wtb.Wc : wtb.Vc, rq9Var.D));
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // ls3
    public final void m(long j, long j2) {
    }
}
