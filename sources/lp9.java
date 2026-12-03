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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lp9 extends mp9 implements ks3, zr7 {
    public final s87 Z;
    public final TLRPC.Document a0;
    public final RadialProgress2 b0;
    public final b4a c0;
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

    public lp9(qq9 qq9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(qq9Var, rect, i);
        this.d0 = new TextPaint(1);
        int M = ol.M(16.0f);
        this.h0 = M;
        int M2 = ol.M(9.0f);
        this.i0 = M2;
        int M3 = ol.M(44.0f);
        this.j0 = M3;
        this.n0 = -1;
        this.p0 = new RectF();
        s87 s87Var = (s87) qq9Var.m.get(pageblockaudio);
        this.Z = s87Var;
        this.a0 = s87Var != null ? s87Var.F0() : null;
        this.t0 = ms3.q(qq9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.b0 = radialProgress2;
        radialProgress2.setCircleRadius(ol.M(24.0f));
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        b4a b4aVar = new b4a(null);
        this.c0 = b4aVar;
        b4aVar.h = new ik9(this, (byte) 6);
        l0();
        m0(false);
    }

    @Override // ks3
    public final void B(boolean z) {
        m0(true);
    }

    @Override // mp9
    public final int K() {
        return L();
    }

    @Override // ks3
    public final void O(String str) {
        this.b0.o(true, 1.0f);
        m0(true);
    }

    @Override // mp9
    public final boolean R() {
        return this.c0.e;
    }

    @Override // mp9
    public final void U() {
        View view = this.Y;
        if (view != null) {
            this.b0.m(view);
            this.c0.s = this.Y;
        }
        m0(false);
        qq9 qq9Var = this.a;
        int i = qq9Var.a;
        int i2 = qq9Var.a;
        ds7.f(i).b(this, ds7.h2);
        ds7.f(i2).b(this, ds7.f2);
        ds7.f(i2).b(this, ds7.g2);
        ds7.f(i2).b(this, ds7.e2);
    }

    @Override // mp9
    public final void W() {
        qq9 qq9Var = this.a;
        ms3.q(qq9Var.a).v(this);
        int i = qq9Var.a;
        ds7.f(i).n(this, ds7.h2);
        ds7.f(i).n(this, ds7.f2);
        ds7.f(i).n(this, ds7.g2);
        ds7.f(i).n(this, ds7.e2);
    }

    @Override // mp9
    public final void X(Canvas canvas) {
        Drawable drawable;
        if (this.Z == null || this.a0 == null) {
            return;
        }
        int i = this.n0;
        int i2 = this.c;
        qq9 qq9Var = this.a;
        if (i != i2 + qq9Var.S + qq9Var.T || this.o0 != j0()) {
            l0();
        }
        canvas.save();
        canvas.translate(-qq9Var.S, 0.0f);
        int i3 = qq9Var.D() ? wtb.Ec : wtb.Ze;
        int i4 = qq9Var.D() ? wtb.Fc : wtb.af;
        int i5 = qq9Var.D() ? wtb.Gb : wtb.ld;
        int i6 = qq9Var.D() ? wtb.Hb : wtb.md;
        RadialProgress2 radialProgress2 = this.b0;
        radialProgress2.g(i3, i4, i5, i6);
        radialProgress2.d = wtb.v0(qq9Var.D() ? wtb.uc : wtb.se, qq9Var.D);
        radialProgress2.draw(canvas);
        int v0 = wtb.v0(qq9Var.D() ? wtb.nc : wtb.le, qq9Var.D);
        int v02 = wtb.v0(qq9Var.D() ? wtb.oc : wtb.me, qq9Var.D);
        int v03 = wtb.v0(qq9Var.D() ? wtb.qc : wtb.oe, qq9Var.D);
        int v04 = wtb.v0(qq9Var.D() ? wtb.qc : wtb.oe, qq9Var.D);
        int v05 = wtb.v0(qq9Var.D() ? wtb.pc : wtb.ne, qq9Var.D);
        b4a b4aVar = this.c0;
        b4aVar.f(v0, v02, v03, v04, v05);
        canvas.save();
        canvas.translate(this.k0, this.l0);
        b4aVar.b(canvas);
        canvas.restore();
        StaticLayout staticLayout = this.f0;
        int i7 = this.h0;
        if (staticLayout != null) {
            canvas.save();
            canvas.translate(ol.M(54.0f) + i7, ol.M(6.0f) + this.l0);
            this.f0.draw(canvas);
            canvas.restore();
        }
        if (this.e0 != null) {
            canvas.save();
            canvas.translate(ol.M(54.0f) + i7, this.l0 - ol.M(16.0f));
            this.e0.draw(canvas);
            canvas.restore();
        }
        boolean z = this.o0;
        RectF rectF = this.p0;
        if (z) {
            if (qq9Var.D()) {
                rtb rtbVar = qq9Var.D;
                drawable = rtbVar != null ? rtbVar.getDrawable("drawableMsgOutMenu") : null;
                if (drawable == null) {
                    drawable = wtb.P0("drawableMsgOutMenu");
                }
            } else {
                drawable = wtb.c4;
            }
            int M = (this.n0 + this.b.right) - ol.M(32.0f);
            int M2 = ol.M(7.0f);
            drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
            drawable.draw(canvas);
            rectF.set(M - ol.M(8.0f), 0.0f, ol.M(8.0f) + drawable.getIntrinsicWidth() + M, ol.M(54.0f));
        } else {
            rectF.setEmpty();
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (r1 == 3) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    @Override // mp9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(MotionEvent motionEvent) {
        boolean z;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        qq9 qq9Var = this.a;
        float f = x + qq9Var.S;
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
                        qq9Var.F.F(qq9Var.E, document, G());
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
                qq9Var.F.F(qq9Var.E, document, G());
                return true;
            }
            return true;
        }
        if (!this.c0.e(f - this.k0, y - this.l0, actionMasked)) {
            if (actionMasked == 0) {
                if (this.q0 != -1) {
                    if (f >= this.h0 && f <= ol.M(48.0f) + r1) {
                        if (y >= this.i0 && y <= ol.M(48.0f) + r1) {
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
                    int i = qq9Var.a;
                    byte b = this.q0;
                    RadialProgress2 radialProgress2 = this.b0;
                    if (b == 0) {
                        if (MediaController.y().p0(qq9Var.l, this.Z, 0L, false, null, 0L)) {
                            this.q0 = (byte) 1;
                            radialProgress2.setIcon(k0(), false, true);
                            View view4 = this.Y;
                            if (view4 != null) {
                                view4.invalidate();
                            }
                        }
                    } else if (b == 1) {
                        if (MediaController.y().T(this.Z, true)) {
                            this.q0 = (byte) 0;
                            radialProgress2.setIcon(k0(), false, true);
                            View view5 = this.Y;
                            if (view5 != null) {
                                view5.invalidate();
                            }
                        }
                    } else if (b == 2) {
                        radialProgress2.o(false, 0.0f);
                        pe4.H(i).Z(document, qq9Var.b, 1, 1);
                        this.q0 = (byte) 3;
                        radialProgress2.setIcon(k0(), true, true);
                        View view6 = this.Y;
                        if (view6 != null) {
                            view6.invalidate();
                        }
                    } else if (b == 3) {
                        pe4.H(i).g(document);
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

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        s87 s87Var;
        s87 s87Var2 = this.Z;
        if (s87Var2 != null) {
            if (i == ds7.h2) {
                m0(true);
                return;
            }
            if (i == ds7.f2 || i == ds7.g2) {
                m0(true);
                return;
            }
            if (i == ds7.e2) {
                if (s87Var2.e1() != ((Integer) objArr[0]).intValue() || (s87Var = MediaController.y().v0) == null) {
                    return;
                }
                s87Var2.b0 = s87Var.b0;
                s87Var2.i0 = s87Var.i0;
                s87Var2.j0 = s87Var.j0;
                n0();
            }
        }
    }

    @Override // ks3
    public final int getObserverTag() {
        return this.t0;
    }

    @Override // ks3
    public final void h(long j, long j2) {
        this.b0.o(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        if (this.q0 != 3) {
            m0(true);
        }
    }

    public final boolean j0() {
        qq9 qq9Var;
        ld2 ld2Var;
        fd2 fd2Var;
        return (this.a0 == null || (ld2Var = (qq9Var = this.a).E) == null || (fd2Var = qq9Var.F) == null || !fd2Var.W1(ld2Var)) ? false : true;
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
        qq9 qq9Var = this.a;
        this.n0 = this.c + qq9Var.S + qq9Var.T;
        this.o0 = j0();
        int M = ol.M(50.0f) + this.h0;
        int i = this.j0;
        int i2 = M + i;
        this.k0 = i2;
        this.m0 = z00.d(this.o0 ? 42.0f : 18.0f, this.n0 - i2, 0);
        s87 s87Var = this.Z;
        String w1 = s87Var != null ? s87Var.w1(false) : null;
        String y1 = s87Var != null ? s87Var.y1(false) : null;
        boolean isEmpty = TextUtils.isEmpty(y1);
        int i3 = this.i0;
        if (isEmpty && TextUtils.isEmpty(w1)) {
            this.e0 = null;
            this.l0 = ((i - ol.M(30.0f)) / 2) + i3;
        } else {
            SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(y1) || TextUtils.isEmpty(w1)) ? !TextUtils.isEmpty(y1) ? new SpannableStringBuilder(y1) : new SpannableStringBuilder(w1) : new SpannableStringBuilder(ig4.p(w1, " - ", y1));
            if (!TextUtils.isEmpty(w1)) {
                spannableStringBuilder.setSpan(new ydc(ol.o()), 0, w1.length(), 18);
            }
            this.d0.setTextSize(ol.M(16.0f));
            int M2 = ol.M(50.0f) + this.m0;
            this.e0 = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, wtb.O2, M2, TextUtils.TruncateAt.END), this.d0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.l0 = ol.M(11.0f) + ((i - ol.M(30.0f)) / 2) + i3;
        }
        this.c0.h(this.m0, ol.M(30.0f));
    }

    public final void m0(boolean z) {
        File L;
        int i = this.a.a;
        TLRPC.Document document = this.a0;
        String s = pe4.s(null, document);
        if (document == null) {
            L = null;
        } else {
            pe4.H(i);
            L = pe4.L(document, null, true, true);
        }
        boolean z2 = L != null && L.exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.b0;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        s87 s87Var = this.Z;
        if (z2) {
            ms3.q(i).v(this);
            if (!MediaController.y().G(s87Var) || MediaController.y().F()) {
                this.q0 = (byte) 0;
            } else {
                this.q0 = (byte) 1;
            }
            radialProgress2.setIcon(k0(), false, z);
        } else {
            ms3.q(i).a(s, null, this);
            if (!lka.w0 || s87Var == null || !s87Var.I3() || s87.R5(s87Var.k) || uh3.B(s87.B0(s87Var.k))) {
                if (pe4.H(i).U(s)) {
                    this.q0 = (byte) 3;
                    Float s2 = br5.z().s(s);
                    radialProgress2.o(z, s2 != null ? s2.floatValue() : 0.0f);
                    radialProgress2.setIcon(k0(), true, z);
                } else {
                    this.q0 = (byte) 2;
                    radialProgress2.o(z, 0.0f);
                    radialProgress2.setIcon(k0(), false, z);
                }
            } else {
                this.q0 = (!MediaController.y().G(s87Var) || MediaController.y().F()) ? (byte) 0 : (byte) 1;
                radialProgress2.setIcon(k0(), false, z);
            }
        }
        n0();
    }

    public final void n0() {
        s87 s87Var;
        int i;
        TLRPC.Document document = this.a0;
        if (document == null || (s87Var = this.Z) == null) {
            return;
        }
        b4a b4aVar = this.c0;
        if (!b4aVar.e) {
            b4aVar.g(s87Var.b0);
        }
        if (!MediaController.y().G(s87Var)) {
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
            i = s87Var.i0;
        }
        String h0 = ol.h0(i, false, false);
        String str = this.g0;
        TextPaint textPaint = this.d0;
        if (str == null || !str.equals(h0)) {
            this.g0 = h0;
            textPaint.setTextSize(ol.M(16.0f));
            this.f0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        qq9 qq9Var = this.a;
        textPaint.setColor(wtb.v0(qq9Var.D() ? wtb.Wc : wtb.Vc, qq9Var.D));
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // ks3
    public final void m(long j, long j2) {
    }
}
