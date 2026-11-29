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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class um9 extends vm9 implements qr3, kp7 {
    public final s67 X;
    public final TLRPC.Document Y;
    public final RadialProgress2 Z;
    public final k1a a0;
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

    public um9(zn9 zn9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(zn9Var, rect, i);
        this.b0 = new TextPaint(1);
        int L = hm.L(16.0f);
        this.f0 = L;
        int L2 = hm.L(9.0f);
        this.g0 = L2;
        int L3 = hm.L(44.0f);
        this.h0 = L3;
        this.l0 = -1;
        this.n0 = new RectF();
        s67 s67Var = (s67) zn9Var.m.get(pageblockaudio);
        this.X = s67Var;
        this.Y = s67Var != null ? s67Var.F0() : null;
        this.r0 = sr3.q(zn9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.Z = radialProgress2;
        radialProgress2.setCircleRadius(hm.L(24.0f));
        radialProgress2.p(L, L2, L + L3, L3 + L2);
        k1a k1aVar = new k1a(null);
        this.a0 = k1aVar;
        k1aVar.h = new y89((Object) this, (byte) 9);
        j0();
        k0(false);
    }

    @Override // qr3
    public final void A(boolean z) {
        k0(true);
    }

    @Override // vm9
    public final int I() {
        return J();
    }

    @Override // qr3
    public final void N(String str) {
        this.Z.o(true, 1.0f);
        k0(true);
    }

    @Override // vm9
    public final boolean P() {
        return this.a0.e;
    }

    @Override // vm9
    public final void S() {
        View view = this.W;
        if (view != null) {
            this.Z.m(view);
            this.a0.s = this.W;
        }
        k0(false);
        zn9 zn9Var = this.a;
        int i = zn9Var.a;
        int i2 = zn9Var.a;
        op7.f(i).b(this, op7.h2);
        op7.f(i2).b(this, op7.f2);
        op7.f(i2).b(this, op7.g2);
        op7.f(i2).b(this, op7.e2);
    }

    @Override // vm9
    public final void U() {
        zn9 zn9Var = this.a;
        sr3.q(zn9Var.a).v(this);
        int i = zn9Var.a;
        op7.f(i).n(this, op7.h2);
        op7.f(i).n(this, op7.f2);
        op7.f(i).n(this, op7.g2);
        op7.f(i).n(this, op7.e2);
    }

    @Override // vm9
    public final void V(Canvas canvas) {
        Drawable drawable;
        if (this.X == null || this.Y == null) {
            return;
        }
        int i = this.l0;
        int i2 = this.c;
        zn9 zn9Var = this.a;
        if (i != i2 + zn9Var.S + zn9Var.T || this.m0 != h0()) {
            j0();
        }
        canvas.save();
        canvas.translate(-zn9Var.S, 0.0f);
        int i3 = zn9Var.D() ? brb.Ec : brb.Ze;
        int i4 = zn9Var.D() ? brb.Fc : brb.af;
        int i5 = zn9Var.D() ? brb.Gb : brb.ld;
        int i6 = zn9Var.D() ? brb.Hb : brb.md;
        RadialProgress2 radialProgress2 = this.Z;
        radialProgress2.g(i3, i4, i5, i6);
        radialProgress2.d = brb.v0(zn9Var.D() ? brb.uc : brb.se, zn9Var.D);
        radialProgress2.draw(canvas);
        int v0 = brb.v0(zn9Var.D() ? brb.nc : brb.le, zn9Var.D);
        int v02 = brb.v0(zn9Var.D() ? brb.oc : brb.me, zn9Var.D);
        int v03 = brb.v0(zn9Var.D() ? brb.qc : brb.oe, zn9Var.D);
        int v04 = brb.v0(zn9Var.D() ? brb.qc : brb.oe, zn9Var.D);
        int v05 = brb.v0(zn9Var.D() ? brb.pc : brb.ne, zn9Var.D);
        k1a k1aVar = this.a0;
        k1aVar.f(v0, v02, v03, v04, v05);
        canvas.save();
        canvas.translate(this.i0, this.j0);
        k1aVar.b(canvas);
        canvas.restore();
        StaticLayout staticLayout = this.d0;
        int i7 = this.f0;
        if (staticLayout != null) {
            canvas.save();
            canvas.translate(hm.L(54.0f) + i7, hm.L(6.0f) + this.j0);
            this.d0.draw(canvas);
            canvas.restore();
        }
        if (this.c0 != null) {
            canvas.save();
            canvas.translate(hm.L(54.0f) + i7, this.j0 - hm.L(16.0f));
            this.c0.draw(canvas);
            canvas.restore();
        }
        boolean z = this.m0;
        RectF rectF = this.n0;
        if (z) {
            if (zn9Var.D()) {
                wqb wqbVar = zn9Var.D;
                drawable = wqbVar != null ? wqbVar.getDrawable("drawableMsgOutMenu") : null;
                if (drawable == null) {
                    drawable = brb.P0("drawableMsgOutMenu");
                }
            } else {
                drawable = brb.c4;
            }
            int L = (this.l0 + this.b.right) - hm.L(32.0f);
            int L2 = hm.L(7.0f);
            drawable.setBounds(L, L2, drawable.getIntrinsicWidth() + L, drawable.getIntrinsicHeight() + L2);
            drawable.draw(canvas);
            rectF.set(L - hm.L(8.0f), 0.0f, hm.L(8.0f) + drawable.getIntrinsicWidth() + L, hm.L(54.0f));
        } else {
            rectF.setEmpty();
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (r1 == 3) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    @Override // vm9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X(MotionEvent motionEvent) {
        boolean z;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        zn9 zn9Var = this.a;
        float f = x + zn9Var.S;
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
                        zn9Var.F.F(zn9Var.E, document, E());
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
                zn9Var.F.F(zn9Var.E, document, E());
                return true;
            }
            return true;
        }
        if (!this.a0.e(f - this.i0, y - this.j0, actionMasked)) {
            if (actionMasked == 0) {
                if (this.o0 != -1) {
                    if (f >= this.f0 && f <= hm.L(48.0f) + r1) {
                        if (y >= this.g0 && y <= hm.L(48.0f) + r1) {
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
                    int i = zn9Var.a;
                    byte b = this.o0;
                    RadialProgress2 radialProgress2 = this.Z;
                    if (b == 0) {
                        if (MediaController.z().q0(zn9Var.l, this.X, 0L, false, null, 0L)) {
                            this.o0 = (byte) 1;
                            radialProgress2.setIcon(i0(), false, true);
                            View view4 = this.W;
                            if (view4 != null) {
                                view4.invalidate();
                            }
                        }
                    } else if (b == 1) {
                        if (MediaController.z().U(this.X, true)) {
                            this.o0 = (byte) 0;
                            radialProgress2.setIcon(i0(), false, true);
                            View view5 = this.W;
                            if (view5 != null) {
                                view5.invalidate();
                            }
                        }
                    } else if (b == 2) {
                        radialProgress2.o(false, 0.0f);
                        ad4.G(i).X(document, zn9Var.b, 1, 1);
                        this.o0 = (byte) 3;
                        radialProgress2.setIcon(i0(), true, true);
                        View view6 = this.W;
                        if (view6 != null) {
                            view6.invalidate();
                        }
                    } else if (b == 3) {
                        ad4.G(i).f(document);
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

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        s67 s67Var;
        s67 s67Var2 = this.X;
        if (s67Var2 != null) {
            if (i == op7.h2) {
                k0(true);
                return;
            }
            if (i == op7.f2 || i == op7.g2) {
                k0(true);
                return;
            }
            if (i == op7.e2) {
                if (s67Var2.e1() != ((Integer) objArr[0]).intValue() || (s67Var = MediaController.z().v0) == null) {
                    return;
                }
                s67Var2.b0 = s67Var.b0;
                s67Var2.i0 = s67Var.i0;
                s67Var2.j0 = s67Var.j0;
                l0();
            }
        }
    }

    @Override // qr3
    public final int getObserverTag() {
        return this.r0;
    }

    @Override // qr3
    public final void h(long j, long j2) {
        this.Z.o(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        if (this.o0 != 3) {
            k0(true);
        }
    }

    public final boolean h0() {
        zn9 zn9Var;
        bd2 bd2Var;
        vc2 vc2Var;
        return (this.Y == null || (bd2Var = (zn9Var = this.a).E) == null || (vc2Var = zn9Var.F) == null || !vc2Var.W1(bd2Var)) ? false : true;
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
        zn9 zn9Var = this.a;
        this.l0 = this.c + zn9Var.S + zn9Var.T;
        this.m0 = h0();
        int L = hm.L(50.0f) + this.f0;
        int i = this.h0;
        int i2 = L + i;
        this.i0 = i2;
        this.k0 = b10.d(this.m0 ? 42.0f : 18.0f, this.l0 - i2, 0);
        s67 s67Var = this.X;
        String w1 = s67Var != null ? s67Var.w1(false) : null;
        String y1 = s67Var != null ? s67Var.y1(false) : null;
        boolean isEmpty = TextUtils.isEmpty(y1);
        int i3 = this.g0;
        if (isEmpty && TextUtils.isEmpty(w1)) {
            this.c0 = null;
            this.j0 = ((i - hm.L(30.0f)) / 2) + i3;
        } else {
            SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(y1) || TextUtils.isEmpty(w1)) ? !TextUtils.isEmpty(y1) ? new SpannableStringBuilder(y1) : new SpannableStringBuilder(w1) : new SpannableStringBuilder(te4.p(w1, " - ", y1));
            if (!TextUtils.isEmpty(w1)) {
                spannableStringBuilder.setSpan(new bbc(hm.o()), 0, w1.length(), 18);
            }
            this.b0.setTextSize(hm.L(16.0f));
            int L2 = hm.L(50.0f) + this.k0;
            this.c0 = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, brb.O2, L2, TextUtils.TruncateAt.END), this.b0, L2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.j0 = hm.L(11.0f) + ((i - hm.L(30.0f)) / 2) + i3;
        }
        this.a0.h(this.k0, hm.L(30.0f));
    }

    public final void k0(boolean z) {
        File J;
        int i = this.a.a;
        TLRPC.Document document = this.Y;
        String r = ad4.r(null, document);
        if (document == null) {
            J = null;
        } else {
            ad4.G(i);
            J = ad4.J(document, null, true, true);
        }
        boolean z2 = J != null && J.exists();
        boolean isEmpty = TextUtils.isEmpty(r);
        RadialProgress2 radialProgress2 = this.Z;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        s67 s67Var = this.X;
        if (z2) {
            sr3.q(i).v(this);
            if (!MediaController.z().H(s67Var) || MediaController.z().G()) {
                this.o0 = (byte) 0;
            } else {
                this.o0 = (byte) 1;
            }
            radialProgress2.setIcon(i0(), false, z);
        } else {
            sr3.q(i).a(r, null, this);
            if (!rha.x0 || s67Var == null || !s67Var.I3() || s67.Q5(s67Var.k) || fh3.B(s67.B0(s67Var.k))) {
                if (ad4.G(i).S(r)) {
                    this.o0 = (byte) 3;
                    Float s = dp5.z().s(r);
                    radialProgress2.o(z, s != null ? s.floatValue() : 0.0f);
                    radialProgress2.setIcon(i0(), true, z);
                } else {
                    this.o0 = (byte) 2;
                    radialProgress2.o(z, 0.0f);
                    radialProgress2.setIcon(i0(), false, z);
                }
            } else {
                this.o0 = (!MediaController.z().H(s67Var) || MediaController.z().G()) ? (byte) 0 : (byte) 1;
                radialProgress2.setIcon(i0(), false, z);
            }
        }
        l0();
    }

    public final void l0() {
        s67 s67Var;
        int i;
        TLRPC.Document document = this.Y;
        if (document == null || (s67Var = this.X) == null) {
            return;
        }
        k1a k1aVar = this.a0;
        if (!k1aVar.e) {
            k1aVar.g(s67Var.b0);
        }
        if (!MediaController.z().H(s67Var)) {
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
            i = s67Var.i0;
        }
        String g0 = hm.g0(i, false, false);
        String str = this.e0;
        TextPaint textPaint = this.b0;
        if (str == null || !str.equals(g0)) {
            this.e0 = g0;
            textPaint.setTextSize(hm.L(16.0f));
            this.d0 = new StaticLayout(g0, textPaint, (int) Math.ceil(textPaint.measureText(g0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        zn9 zn9Var = this.a;
        textPaint.setColor(brb.v0(zn9Var.D() ? brb.Wc : brb.Vc, zn9Var.D));
        View view = this.W;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // qr3
    public final void l(long j, long j2) {
    }
}
