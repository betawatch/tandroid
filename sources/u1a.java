// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class u1a extends i1a implements ax3 {
    public static Paint u0;
    public static ColorMatrixColorFilter v0;
    public final boolean c0;
    public final ImageReceiver d0;
    public final ImageReceiver e0;
    public Bitmap f0;
    public RadialProgress2 g0;
    public int h0;
    public int i0;
    public boolean j0;
    public final int k0;
    public int l0;
    public boolean m0;
    public boolean n0;
    public int o0;
    public int p0;
    public final int q0;
    public boolean r0;
    private final Path s0;
    public final i2a t0;

    public u1a(m2a m2aVar, Rect rect, int i, boolean z) {
        super(m2aVar, rect, i);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.d0 = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.e0 = imageReceiver2;
        this.l0 = -1;
        this.q0 = an.M(48.0f);
        this.s0 = new Path();
        this.t0 = new i2a();
        this.c0 = z;
        this.k0 = cx3.q(m2aVar.a).k();
        imageReceiver.C1 = true;
        imageReceiver2.C1 = true;
        imageReceiver.k1 = new qs8(this, (byte) 10);
    }

    @Override // i1a
    public final void B(int i, Rect rect) {
        Rect rect2 = this.b;
        int i2 = rect2.left;
        int i3 = (this.a.C - i2) - rect2.right;
        int i4 = this.h0;
        int i5 = (i3 > i4 ? (i3 - i4) / 2 : 0) + i2;
        int i6 = ((int) this.S) + rect2.top;
        rect.set(i5, i6, i4 + i5, this.i0 + i6);
    }

    @Override // i1a
    public final int C() {
        return 1;
    }

    @Override // i1a
    public final CharSequence E(int i) {
        String M0 = qo6.M0(r0() ? 2131753886 : 2131753901, null);
        return (!s0() || this.t0.b()) ? M0 : TextUtils.concat(M0, ", ", qo6.M0(2131744715, null));
    }

    @Override // ax3
    public final void F(boolean z) {
        u0(false);
    }

    @Override // i1a
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.i0 + rect.bottom;
    }

    @Override // i1a
    public final int K() {
        return L();
    }

    @Override // i1a
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.h0 + rect.right;
    }

    @Override // ax3
    public final void S(String str) {
        RadialProgress2 radialProgress2 = this.g0;
        if (radialProgress2 != null) {
            radialProgress2.n(true, 1.0f);
        }
        if (q0() && (j0() || this.r0)) {
            k0(true);
        }
        u0(true);
    }

    @Override // i1a
    public final void U() {
        View view = this.b0;
        ImageReceiver imageReceiver = this.d0;
        imageReceiver.o0(view);
        imageReceiver.H();
        View view2 = this.b0;
        ImageReceiver imageReceiver2 = this.e0;
        imageReceiver2.o0(view2);
        imageReceiver2.H();
        u0(false);
    }

    @Override // i1a
    public final boolean V(int i, View view) {
        if (s0()) {
            i2a i2aVar = this.t0;
            if (!i2aVar.b && i2aVar.f == null) {
                ImageReceiver imageReceiver = this.d0;
                float f = imageReceiver.Q0;
                float f2 = imageReceiver.R0;
                i2aVar.c(this.b0, (f / 2.0f) + imageReceiver.O0, (f2 / 2.0f) + imageReceiver.P0, f, f2);
                return true;
            }
        }
        m2a m2aVar = this.a;
        pf2 pf2Var = m2aVar.F;
        if (pf2Var == null) {
            return false;
        }
        pf2Var.R0(m2aVar.E, o0());
        return true;
    }

    @Override // i1a
    public final void W() {
        this.d0.J();
        this.e0.J();
        this.f0 = null;
        cx3.q(this.a.a).v(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    @Override // i1a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        ImageReceiver imageReceiver;
        ImageReceiver imageReceiver2;
        Canvas canvas2 = canvas;
        if (u0 == null) {
            Paint paint = new Paint(1);
            u0 = paint;
            paint.setColor(251658240);
        }
        m2a m2aVar = this.a;
        int i = m2aVar.C;
        Rect rect = this.b;
        int i2 = (i - rect.left) - rect.right;
        boolean R = R();
        int M = an.M(2.0f);
        int i3 = (R || m2aVar.C()) ? 0 : m2aVar.S - M;
        int i4 = (R || m2aVar.C()) ? 0 : m2aVar.T - M;
        boolean z = (m2aVar.C - rect.left) - rect.right > this.h0;
        if (R) {
            canvas2.save();
            this.s0.rewind();
            this.s0.addRoundRect(0.0f, 0.0f, i2, this.i0, an.M(8.0f), an.M(8.0f), Path.Direction.CW);
            canvas2.clipPath(this.s0);
        }
        ImageReceiver imageReceiver3 = this.d0;
        if (imageReceiver3.A() && imageReceiver3.l1 == 1.0f) {
            imageReceiver = imageReceiver3;
        } else {
            imageReceiver = imageReceiver3;
            canvas2.drawRect(-i3, 0.0f, i2 + i4, this.i0, u0);
        }
        ImageReceiver imageReceiver4 = this.e0;
        if (z) {
            t0();
            v0(imageReceiver4, false);
            imageReceiver2 = imageReceiver;
            v0(imageReceiver2, true);
            if (imageReceiver4.m() != null) {
                imageReceiver4.h0(-i3, 0.0f, i3 + i2 + i4, this.i0);
                imageReceiver4.setAlpha(imageReceiver2.l1);
                imageReceiver4.g(canvas2);
            }
            imageReceiver2.V0 = true;
            imageReceiver2.h0(0.0f, 0.0f, (m2aVar.C - rect.left) - rect.right, this.i0);
        } else {
            imageReceiver2 = imageReceiver;
            v0(imageReceiver2, false);
            imageReceiver2.V0 = false;
            imageReceiver2.h0(-i3, 0.0f, i3 + i2 + i4, this.i0);
        }
        imageReceiver2.g(canvas2);
        if (s0()) {
            i2a i2aVar = this.t0;
            if (!i2aVar.b()) {
                if (!i2aVar.b()) {
                    t0();
                    float f = imageReceiver2.O0;
                    float f2 = imageReceiver2.P0;
                    float f3 = imageReceiver2.Q0;
                    float f4 = imageReceiver2.R0;
                    if (f3 > 0.0f && f4 > 0.0f) {
                        canvas2.save();
                        canvas2.clipRect(f, f2, f + f3, f2 + f4);
                        i2aVar.a(canvas2);
                        if (imageReceiver4.m() != null) {
                            v0(imageReceiver4, false);
                            imageReceiver4.h0(f, f2, f3, f4);
                            imageReceiver4.setAlpha(imageReceiver2.l1);
                            imageReceiver4.g(canvas2);
                        }
                        View view = m2aVar.Q;
                        q8b q8bVar = null;
                        if (view != null) {
                            q8b q8bVar2 = m2aVar.R;
                            if (q8bVar2 == null || !q8bVar2.i) {
                                q8bVar = q8bVar2;
                            } else {
                                m2aVar.R = null;
                            }
                            if (q8bVar == null) {
                                q8bVar = q8b.e(view);
                                m2aVar.R = q8bVar;
                            }
                        }
                        if (q8bVar != null) {
                            canvas2.translate(f, f2);
                            q8bVar.c(canvas, this.b0, Math.round(f3), Math.round(f4), imageReceiver2.l1, false);
                            canvas2 = canvas;
                        }
                        canvas2.restore();
                        View view2 = this.b0;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                    }
                }
                if (R) {
                    return;
                }
                canvas2.restore();
                return;
            }
        }
        RadialProgress2 radialProgress2 = this.g0;
        if (radialProgress2 != null && this.l0 != -1) {
            int i5 = (m2aVar.C - rect.left) - rect.right;
            int i6 = this.h0;
            int i7 = (i5 > i6 ? (i5 - i6) / 2 : 0) + this.o0;
            int i8 = this.p0;
            int i9 = this.q0;
            radialProgress2.o(i7, i8, i7 + i9, i9 + i8);
            this.g0.draw(canvas2);
        }
        if (R) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    @Override // i1a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(MotionEvent motionEvent) {
        boolean z;
        pf2 pf2Var;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        Rect rect = this.b;
        int i = rect.left;
        float f = x - i;
        m2a m2aVar = this.a;
        float f2 = f - ((m2aVar.C - i) - rect.right > this.h0 ? (r5 - r3) / 2 : 0);
        float y = motionEvent.getY() - rect.top;
        boolean z2 = f2 >= 0.0f && f2 <= ((float) this.h0) && y >= 0.0f && y <= ((float) this.i0);
        int i2 = this.l0;
        if (i2 != -1) {
            if (f2 >= this.o0) {
                int i3 = this.q0;
                if (f2 <= r10 + i3) {
                    if (y >= this.p0 && y <= r1 + i3) {
                        z = true;
                        if (actionMasked != 0) {
                            if (z2) {
                                if (!z && i2 != 0 && i2 != 2) {
                                    this.n0 = true;
                                    return true;
                                }
                                this.m0 = true;
                                View view = this.b0;
                                if (view != null) {
                                    view.invalidate();
                                    return true;
                                }
                            }
                        }
                        if (actionMasked != 1) {
                            if (actionMasked != 3) {
                                return this.n0 || this.m0;
                            }
                            this.n0 = false;
                            this.m0 = false;
                            return false;
                        }
                        boolean z3 = this.m0;
                        ImageReceiver imageReceiver = this.d0;
                        if (!z3) {
                            if (this.n0) {
                                this.n0 = false;
                                if (z2) {
                                    View view2 = this.b0;
                                    if (view2 != null) {
                                        view2.playSoundEffect(0);
                                    }
                                    if (s0()) {
                                        i2a i2aVar = this.t0;
                                        if (!i2aVar.b && i2aVar.f == null) {
                                            float f3 = imageReceiver.Q0;
                                            float f4 = imageReceiver.R0;
                                            i2aVar.c(this.b0, (f3 / 2.0f) + imageReceiver.O0, (f4 / 2.0f) + imageReceiver.P0, f3, f4);
                                            return true;
                                        }
                                    }
                                    pf2 pf2Var2 = m2aVar.F;
                                    if (pf2Var2 != null) {
                                        pf2Var2.R0(m2aVar.E, o0());
                                        return true;
                                    }
                                }
                            }
                        }
                        this.m0 = false;
                        View view3 = this.b0;
                        if (view3 != null) {
                            view3.playSoundEffect(0);
                            this.b0.invalidate();
                        }
                        int i4 = this.l0;
                        if (i4 == 0) {
                            this.r0 = true;
                            RadialProgress2 radialProgress2 = this.g0;
                            if (radialProgress2 != null) {
                                radialProgress2.n(true, 0.0f);
                            }
                            k0(true);
                            this.l0 = 1;
                            RadialProgress2 radialProgress22 = this.g0;
                            if (radialProgress22 != null) {
                                radialProgress22.setIcon(3, true, true);
                            }
                            View view4 = this.b0;
                            if (view4 != null) {
                                view4.invalidate();
                                return true;
                            }
                        } else if (i4 == 1) {
                            this.r0 = false;
                            imageReceiver.c();
                            this.l0 = 0;
                            RadialProgress2 radialProgress23 = this.g0;
                            if (radialProgress23 != null) {
                                radialProgress23.setIcon(2, false, true);
                            }
                            View view5 = this.b0;
                            if (view5 != null) {
                                view5.invalidate();
                                return true;
                            }
                        } else if (i4 == 2) {
                            this.r0 = true;
                            imageReceiver.x0 = true;
                            k0(true);
                            imageReceiver.v0(false);
                            this.l0 = -1;
                            RadialProgress2 radialProgress24 = this.g0;
                            if (radialProgress24 != null) {
                                radialProgress24.setIcon(4, false, true);
                            }
                            View view6 = this.b0;
                            if (view6 != null) {
                                view6.invalidate();
                                return true;
                            }
                        } else if (i4 == 3 && (pf2Var = m2aVar.F) != null) {
                            pf2Var.R0(m2aVar.E, o0());
                            return true;
                        }
                    }
                }
            }
        }
        z = false;
        if (actionMasked != 0) {
        }
    }

    @Override // ax3
    public final int getObserverTag() {
        return this.k0;
    }

    @Override // ax3
    public final void i(long j, long j2) {
        RadialProgress2 radialProgress2 = this.g0;
        if (radialProgress2 != null) {
            radialProgress2.n(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        }
        if (this.l0 != 1) {
            u0(true);
        }
    }

    public boolean j0() {
        return true;
    }

    public abstract void k0(boolean z);

    public boolean l0() {
        return (cx3.q(this.a.a).m() & 1) != 0;
    }

    public abstract boolean m0();

    public final void n0() {
        this.d0.h0(0.0f, 0.0f, this.h0, this.i0);
        int i = this.h0;
        int i2 = this.q0;
        this.o0 = (i - i2) / 2;
        this.p0 = (this.i0 - i2) / 2;
        boolean l0 = l0();
        this.j0 = l0;
        k0(l0 || m0());
    }

    public abstract TL_iv.PageBlock o0();

    public abstract String p0();

    public boolean q0() {
        return false;
    }

    public boolean r0() {
        return false;
    }

    public abstract boolean s0();

    public final void t0() {
        Bitmap m;
        ImageReceiver imageReceiver = this.e0;
        Bitmap m2 = imageReceiver.m();
        ImageReceiver imageReceiver2 = this.d0;
        if ((m2 != null && imageReceiver2.l() != null) || (m = imageReceiver2.m()) == null || m.isRecycled()) {
            return;
        }
        if (m != this.f0 || imageReceiver.m() == null) {
            this.f0 = m;
            imageReceiver.e0(Utilities.D(m, false));
            ColorMatrixColorFilter colorMatrixColorFilter = v0;
            if (colorMatrixColorFilter == null) {
                ColorMatrix colorMatrix = new ColorMatrix();
                an.p2(colorMatrix, 0.9f);
                an.i(colorMatrix, 0.6f);
                ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                v0 = colorMatrixColorFilter2;
                colorMatrixColorFilter = colorMatrixColorFilter2;
            }
            imageReceiver.r1 = colorMatrixColorFilter;
        }
    }

    public final void u0(boolean z) {
        RadialProgress2 radialProgress2 = this.g0;
        View view = this.b0;
        int i = this.q0;
        if (radialProgress2 == null) {
            if (view != null) {
                RadialProgress2 radialProgress22 = new RadialProgress2(view, null);
                this.g0 = radialProgress22;
                radialProgress22.d = -1;
                radialProgress22.setColors(1711276032, 2130706432, -1, -2500135);
                RadialProgress2 radialProgress23 = this.g0;
                int i2 = this.o0;
                int i3 = this.p0;
                radialProgress23.o(i2, i3, i2 + i, i + i3);
            }
        } else if (view != null) {
            radialProgress2.l(view);
            RadialProgress2 radialProgress24 = this.g0;
            int i4 = this.o0;
            int i5 = this.p0;
            radialProgress24.o(i4, i5, i4 + i, i + i5);
        }
        String p0 = p0();
        if (TextUtils.isEmpty(p0)) {
            this.l0 = -1;
            RadialProgress2 radialProgress25 = this.g0;
            if (radialProgress25 != null) {
                radialProgress25.setIcon(4, false, false);
                return;
            }
            return;
        }
        ImageReceiver imageReceiver = this.d0;
        fo l = imageReceiver.l();
        boolean z2 = l != null && (l.s() || imageReceiver.E());
        boolean m0 = m0();
        m2a m2aVar = this.a;
        if (m0 || (q0() && z2)) {
            cx3.q(m2aVar.a).v(this);
            if (r0() && !z2) {
                this.l0 = 3;
                RadialProgress2 radialProgress26 = this.g0;
                if (radialProgress26 != null) {
                    radialProgress26.setIcon(0, false, z);
                }
            } else if (!q0() || z2 || j0() || this.r0) {
                this.l0 = -1;
                RadialProgress2 radialProgress27 = this.g0;
                if (radialProgress27 != null) {
                    radialProgress27.setIcon(4, false, z);
                }
            } else {
                this.l0 = 2;
                RadialProgress2 radialProgress28 = this.g0;
                if (radialProgress28 != null) {
                    radialProgress28.setIcon(8, false, z);
                }
            }
        } else {
            cx3.q(m2aVar.a).a(p0, null, this);
            if (this.j0 || this.r0 || hk4.I(m2aVar.a).V(p0)) {
                this.l0 = 1;
                Float s = nz5.z().s(p0);
                r2 = s != null ? s.floatValue() : 0.0f;
                RadialProgress2 radialProgress29 = this.g0;
                if (radialProgress29 != null) {
                    radialProgress29.setIcon(3, true, z);
                }
            } else if (r0()) {
                this.l0 = 3;
                RadialProgress2 radialProgress210 = this.g0;
                if (radialProgress210 != null) {
                    radialProgress210.setIcon(0, true, z);
                }
            } else {
                this.l0 = 0;
                RadialProgress2 radialProgress211 = this.g0;
                if (radialProgress211 != null) {
                    radialProgress211.setIcon(2, true, z);
                }
            }
            RadialProgress2 radialProgress212 = this.g0;
            if (radialProgress212 != null) {
                radialProgress212.n(false, r2);
            }
        }
        View view2 = this.b0;
        if (view2 != null) {
            view2.invalidate();
        }
    }

    public final void v0(ImageReceiver imageReceiver, boolean z) {
        if (z) {
            imageReceiver.p0(0);
            return;
        }
        int i = pxa.U0;
        int M = i > 2 ? an.M(i - 2) : an.M(i);
        int min = Math.min(an.M(3.0f), M);
        m2a m2aVar = this.a;
        if (m2aVar.C()) {
            imageReceiver.p0(an.M(12.0f));
            return;
        }
        boolean z2 = this.c0;
        int i2 = (!z2 || m2aVar.A() || (!m2aVar.D() && m2aVar.F())) ? min : M;
        if (!z2 || (m2aVar.D() && m2aVar.F())) {
            M = min;
        }
        imageReceiver.q0(i2, M, min, min);
    }

    @Override // ax3
    public final void n(long j, long j2) {
    }
}
