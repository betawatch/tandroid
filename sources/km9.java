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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class km9 extends lm9 implements tq3, ap7 {
    public final y57 X;
    public final TLRPC.Document Y;
    public final RadialProgress2 Z;
    public final c1a a0;
    public final TextPaint b0;
    public StaticLayout c0;
    public StaticLayout d0;
    public String e0;
    public final int f0;
    public final int g0;
    public final int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public boolean m0;
    public final RectF n0;
    public byte o0;
    public boolean p0;
    public boolean q0;
    public final int r0;

    public km9(pn9 pn9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(pn9Var, rect, i);
        this.b0 = new TextPaint(1);
        int M = gl.M(16.0f);
        this.f0 = M;
        int M2 = gl.M(9.0f);
        this.g0 = M2;
        int M3 = gl.M(44.0f);
        this.h0 = M3;
        this.l0 = -1;
        this.n0 = new RectF();
        y57 y57Var = (y57) pn9Var.m.get(pageblockaudio);
        this.X = y57Var;
        this.Y = y57Var != null ? y57Var.F0() : null;
        this.r0 = vq3.q(pn9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.Z = radialProgress2;
        radialProgress2.setCircleRadius(gl.M(24.0f));
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        c1a c1aVar = new c1a(null);
        this.a0 = c1aVar;
        c1aVar.h = new ud9(this, (byte) 7);
        j0();
        k0(false);
    }

    @Override // tq3
    public final void B(boolean z) {
        k0(true);
    }

    @Override // lm9
    public final int I() {
        return J();
    }

    @Override // tq3
    public final void M(String str) {
        this.Z.o(true, 1.0f);
        k0(true);
    }

    @Override // lm9
    public final boolean P() {
        return this.a0.e;
    }

    @Override // lm9
    public final void S() {
        View view = this.W;
        if (view != null) {
            this.Z.m(view);
            this.a0.s = this.W;
        }
        k0(false);
        pn9 pn9Var = this.a;
        int i = pn9Var.a;
        int i2 = pn9Var.a;
        ep7.f(i).b(this, ep7.h2);
        ep7.f(i2).b(this, ep7.f2);
        ep7.f(i2).b(this, ep7.g2);
        ep7.f(i2).b(this, ep7.e2);
    }

    @Override // lm9
    public final void U() {
        pn9 pn9Var = this.a;
        vq3.q(pn9Var.a).v(this);
        int i = pn9Var.a;
        ep7.f(i).n(this, ep7.h2);
        ep7.f(i).n(this, ep7.f2);
        ep7.f(i).n(this, ep7.g2);
        ep7.f(i).n(this, ep7.e2);
    }

    @Override // lm9
    public final void V(Canvas canvas) {
        Drawable drawable;
        if (this.X == null || this.Y == null) {
            return;
        }
        int i = this.l0;
        int i2 = this.c;
        pn9 pn9Var = this.a;
        if (i != i2 + pn9Var.S + pn9Var.T || this.m0 != h0()) {
            j0();
        }
        canvas.save();
        canvas.translate(-pn9Var.S, 0.0f);
        int i3 = pn9Var.D() ? pqb.Ec : pqb.Ze;
        int i4 = pn9Var.D() ? pqb.Fc : pqb.af;
        int i5 = pn9Var.D() ? pqb.Gb : pqb.ld;
        int i6 = pn9Var.D() ? pqb.Hb : pqb.md;
        RadialProgress2 radialProgress2 = this.Z;
        radialProgress2.g(i3, i4, i5, i6);
        radialProgress2.d = pqb.v0(pn9Var.D() ? pqb.uc : pqb.se, pn9Var.D);
        radialProgress2.draw(canvas);
        int v0 = pqb.v0(pn9Var.D() ? pqb.nc : pqb.le, pn9Var.D);
        int v02 = pqb.v0(pn9Var.D() ? pqb.oc : pqb.me, pn9Var.D);
        int v03 = pqb.v0(pn9Var.D() ? pqb.qc : pqb.oe, pn9Var.D);
        int v04 = pqb.v0(pn9Var.D() ? pqb.qc : pqb.oe, pn9Var.D);
        int v05 = pqb.v0(pn9Var.D() ? pqb.pc : pqb.ne, pn9Var.D);
        c1a c1aVar = this.a0;
        c1aVar.f(v0, v02, v03, v04, v05);
        canvas.save();
        canvas.translate(this.i0, this.j0);
        c1aVar.b(canvas);
        canvas.restore();
        StaticLayout staticLayout = this.d0;
        int i7 = this.f0;
        if (staticLayout != null) {
            canvas.save();
            canvas.translate(gl.M(54.0f) + i7, gl.M(6.0f) + this.j0);
            this.d0.draw(canvas);
            canvas.restore();
        }
        if (this.c0 != null) {
            canvas.save();
            canvas.translate(gl.M(54.0f) + i7, this.j0 - gl.M(16.0f));
            this.c0.draw(canvas);
            canvas.restore();
        }
        boolean z = this.m0;
        RectF rectF = this.n0;
        if (z) {
            if (pn9Var.D()) {
                kqb kqbVar = pn9Var.D;
                drawable = kqbVar != null ? kqbVar.getDrawable("drawableMsgOutMenu") : null;
                if (drawable == null) {
                    drawable = pqb.P0("drawableMsgOutMenu");
                }
            } else {
                drawable = pqb.c4;
            }
            int M = (this.l0 + this.b.right) - gl.M(32.0f);
            int M2 = gl.M(7.0f);
            drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
            drawable.draw(canvas);
            rectF.set(M - gl.M(8.0f), 0.0f, gl.M(8.0f) + drawable.getIntrinsicWidth() + M, gl.M(54.0f));
        } else {
            rectF.setEmpty();
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (r1 == 3) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    @Override // lm9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X(MotionEvent motionEvent) {
        boolean z;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        pn9 pn9Var = this.a;
        float f = x + pn9Var.S;
        float y = motionEvent.getY();
        boolean contains = this.n0.contains(f, y);
        if (actionMasked == 0 && contains) {
            this.q0 = true;
            return true;
        }
        boolean z2 = this.q0;
        TLRPC.Document document = this.Y;
        if (z2) {
            if (actionMasked == 2 && !contains) {
                this.q0 = false;
                return true;
            }
            if (actionMasked == 1) {
                if (contains) {
                    z = true;
                    this.q0 = false;
                    if (z && h0()) {
                        view = this.W;
                        if (view != null) {
                            view.playSoundEffect(0);
                        }
                        pn9Var.F.F(pn9Var.E, document, E());
                        return true;
                    }
                    return true;
                }
            }
            z = false;
            this.q0 = false;
            if (z) {
                view = this.W;
                if (view != null) {
                }
                pn9Var.F.F(pn9Var.E, document, E());
                return true;
            }
            return true;
        }
        if (!this.a0.e(f - this.i0, y - this.j0, actionMasked)) {
            if (actionMasked == 0) {
                if (this.o0 != -1) {
                    if (f >= this.f0 && f <= gl.M(48.0f) + r1) {
                        if (y >= this.g0 && y <= gl.M(48.0f) + r1) {
                            this.p0 = true;
                            View view2 = this.W;
                            if (view2 != null) {
                                view2.invalidate();
                                return true;
                            }
                        }
                    }
                }
                return this.p0;
            }
            if (actionMasked == 1) {
                if (this.p0) {
                    this.p0 = false;
                    View view3 = this.W;
                    if (view3 != null) {
                        view3.playSoundEffect(0);
                    }
                    int i = pn9Var.a;
                    byte b = this.o0;
                    RadialProgress2 radialProgress2 = this.Z;
                    if (b == 0) {
                        if (MediaController.z().r0(pn9Var.l, this.X, 0L, false, null, 0L)) {
                            this.o0 = (byte) 1;
                            radialProgress2.setIcon(i0(), false, true);
                            View view4 = this.W;
                            if (view4 != null) {
                                view4.invalidate();
                            }
                        }
                    } else if (b == 1) {
                        if (MediaController.z().V(this.X, true)) {
                            this.o0 = (byte) 0;
                            radialProgress2.setIcon(i0(), false, true);
                            View view5 = this.W;
                            if (view5 != null) {
                                view5.invalidate();
                            }
                        }
                    } else if (b == 2) {
                        radialProgress2.o(false, 0.0f);
                        tc4.H(i).Y(document, pn9Var.b, 1, 1);
                        this.o0 = (byte) 3;
                        radialProgress2.setIcon(i0(), true, true);
                        View view6 = this.W;
                        if (view6 != null) {
                            view6.invalidate();
                        }
                    } else if (b == 3) {
                        tc4.H(i).g(document);
                        this.o0 = (byte) 2;
                        radialProgress2.setIcon(i0(), false, true);
                        View view7 = this.W;
                        if (view7 != null) {
                            view7.invalidate();
                        }
                    }
                    View view8 = this.W;
                    if (view8 != null) {
                        view8.invalidate();
                    }
                }
            } else if (actionMasked == 3) {
                this.p0 = false;
            }
            return this.p0;
        }
        if (actionMasked == 0) {
            Z(true);
        }
        if (actionMasked == 1 || actionMasked == 3) {
            Z(false);
        }
        View view9 = this.W;
        if (view9 != null) {
            view9.invalidate();
            return true;
        }
        return true;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        y57 y57Var;
        y57 y57Var2 = this.X;
        if (y57Var2 != null) {
            if (i == ep7.h2) {
                k0(true);
                return;
            }
            if (i == ep7.f2 || i == ep7.g2) {
                k0(true);
                return;
            }
            if (i == ep7.e2) {
                if (y57Var2.e1() != ((Integer) objArr[0]).intValue() || (y57Var = MediaController.z().v0) == null) {
                    return;
                }
                y57Var2.b0 = y57Var.b0;
                y57Var2.i0 = y57Var.i0;
                y57Var2.j0 = y57Var.j0;
                l0();
            }
        }
    }

    @Override // tq3
    public final int getObserverTag() {
        return this.r0;
    }

    public final boolean h0() {
        pn9 pn9Var;
        ec2 ec2Var;
        yb2 yb2Var;
        return (this.Y == null || (ec2Var = (pn9Var = this.a).E) == null || (yb2Var = pn9Var.F) == null || !yb2Var.W1(ec2Var)) ? false : true;
    }

    @Override // tq3
    public final void i(long j, long j2) {
        this.Z.o(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        if (this.o0 != 3) {
            k0(true);
        }
    }

    public final int i0() {
        byte b = this.o0;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        return b == 3 ? 3 : 0;
    }

    public final void j0() {
        pn9 pn9Var = this.a;
        this.l0 = this.c + pn9Var.S + pn9Var.T;
        this.m0 = h0();
        int M = gl.M(50.0f) + this.f0;
        int i = this.h0;
        int i2 = M + i;
        this.i0 = i2;
        this.k0 = b00.d(this.m0 ? 42.0f : 18.0f, this.l0 - i2, 0);
        y57 y57Var = this.X;
        String w1 = y57Var != null ? y57Var.w1(false) : null;
        String y1 = y57Var != null ? y57Var.y1(false) : null;
        boolean isEmpty = TextUtils.isEmpty(y1);
        int i3 = this.g0;
        if (isEmpty && TextUtils.isEmpty(w1)) {
            this.c0 = null;
            this.j0 = ((i - gl.M(30.0f)) / 2) + i3;
        } else {
            SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(y1) || TextUtils.isEmpty(w1)) ? !TextUtils.isEmpty(y1) ? new SpannableStringBuilder(y1) : new SpannableStringBuilder(w1) : new SpannableStringBuilder(me4.p(w1, " - ", y1));
            if (!TextUtils.isEmpty(w1)) {
                spannableStringBuilder.setSpan(new qac(gl.o()), 0, w1.length(), 18);
            }
            this.b0.setTextSize(gl.M(16.0f));
            int M2 = gl.M(50.0f) + this.k0;
            this.c0 = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, pqb.O2, M2, TextUtils.TruncateAt.END), this.b0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.j0 = gl.M(11.0f) + ((i - gl.M(30.0f)) / 2) + i3;
        }
        this.a0.h(this.k0, gl.M(30.0f));
    }

    public final void k0(boolean z) {
        File K;
        int i = this.a.a;
        TLRPC.Document document = this.Y;
        String s = tc4.s(null, document);
        if (document == null) {
            K = null;
        } else {
            tc4.H(i);
            K = tc4.K(document, null, true, true);
        }
        boolean z2 = K != null && K.exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.Z;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        y57 y57Var = this.X;
        if (z2) {
            vq3.q(i).v(this);
            if (!MediaController.z().H(y57Var) || MediaController.z().G()) {
                this.o0 = (byte) 0;
            } else {
                this.o0 = (byte) 1;
            }
            radialProgress2.setIcon(i0(), false, z);
        } else {
            vq3.q(i).a(s, null, this);
            if (!kha.x0 || y57Var == null || !y57Var.I3() || y57.Q5(y57Var.k) || fg3.B(y57.B0(y57Var.k))) {
                if (tc4.H(i).T(s)) {
                    this.o0 = (byte) 3;
                    Float s2 = ho5.z().s(s);
                    radialProgress2.o(z, s2 != null ? s2.floatValue() : 0.0f);
                    radialProgress2.setIcon(i0(), true, z);
                } else {
                    this.o0 = (byte) 2;
                    radialProgress2.o(z, 0.0f);
                    radialProgress2.setIcon(i0(), false, z);
                }
            } else {
                this.o0 = (!MediaController.z().H(y57Var) || MediaController.z().G()) ? (byte) 0 : (byte) 1;
                radialProgress2.setIcon(i0(), false, z);
            }
        }
        l0();
    }

    public final void l0() {
        y57 y57Var;
        int i;
        TLRPC.Document document = this.Y;
        if (document == null || (y57Var = this.X) == null) {
            return;
        }
        c1a c1aVar = this.a0;
        if (!c1aVar.e) {
            c1aVar.g(y57Var.b0);
        }
        if (!MediaController.z().H(y57Var)) {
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
            i = y57Var.i0;
        }
        String h0 = gl.h0(i, false, false);
        String str = this.e0;
        TextPaint textPaint = this.b0;
        if (str == null || !str.equals(h0)) {
            this.e0 = h0;
            textPaint.setTextSize(gl.M(16.0f));
            this.d0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        pn9 pn9Var = this.a;
        textPaint.setColor(pqb.v0(pn9Var.D() ? pqb.Wc : pqb.Vc, pn9Var.D));
        View view = this.W;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // tq3
    public final void l(long j, long j2) {
    }
}
