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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class hp9 extends vo9 implements rr3 {
    public static Paint r0;
    public static ColorMatrixColorFilter s0;
    public final boolean Z;
    public final ImageReceiver a0;
    public final ImageReceiver b0;
    public Bitmap c0;
    public RadialProgress2 d0;
    public int e0;
    public int f0;
    public boolean g0;
    public final int h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public int m0;
    public final int n0;
    public boolean o0;
    private final Path p0;
    public final vp9 q0;

    public hp9(zp9 zp9Var, Rect rect, int i, boolean z) {
        super(zp9Var, rect, i);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.a0 = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.b0 = imageReceiver2;
        this.i0 = -1;
        this.n0 = gl.M(48.0f);
        this.p0 = new Path();
        this.q0 = new vp9();
        this.Z = z;
        this.h0 = tr3.q(zp9Var.a).k();
        imageReceiver.A1 = true;
        imageReceiver2.A1 = true;
        imageReceiver.h1 = new wm8(this, (byte) 10);
    }

    @Override // rr3
    public final void B(boolean z) {
        u0(false);
    }

    @Override // vo9
    public final void C(int i, Rect rect) {
        Rect rect2 = this.b;
        int i2 = rect2.left;
        int i3 = (this.a.C - i2) - rect2.right;
        int i4 = this.e0;
        int i5 = (i3 > i4 ? (i3 - i4) / 2 : 0) + i2;
        int i6 = ((int) this.P) + rect2.top;
        rect.set(i5, i6, i4 + i5, this.f0 + i6);
    }

    @Override // vo9
    public final int D() {
        return 1;
    }

    @Override // vo9
    public final CharSequence F(int i) {
        String M0 = ve6.M0(r0() ? 2131753918 : 2131753933, null);
        return (!s0() || this.q0.b()) ? M0 : TextUtils.concat(M0, ", ", ve6.M0(2131744911, null));
    }

    @Override // vo9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.f0 + rect.bottom;
    }

    @Override // vo9
    public final int K() {
        return L();
    }

    @Override // vo9
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.e0 + rect.right;
    }

    @Override // rr3
    public final void N(String str) {
        RadialProgress2 radialProgress2 = this.d0;
        if (radialProgress2 != null) {
            radialProgress2.o(true, 1.0f);
        }
        if (q0() && (j0() || this.o0)) {
            k0(true);
        }
        u0(true);
    }

    @Override // vo9
    public final void U() {
        View view = this.Y;
        ImageReceiver imageReceiver = this.a0;
        imageReceiver.p0(view);
        imageReceiver.I();
        View view2 = this.Y;
        ImageReceiver imageReceiver2 = this.b0;
        imageReceiver2.p0(view2);
        imageReceiver2.I();
        u0(false);
    }

    @Override // vo9
    public final boolean V(int i, View view) {
        if (s0()) {
            vp9 vp9Var = this.q0;
            if (!vp9Var.b && vp9Var.f == null) {
                ImageReceiver imageReceiver = this.a0;
                float f = imageReceiver.N0;
                float f2 = imageReceiver.O0;
                vp9Var.c(this.Y, (f / 2.0f) + imageReceiver.L0, (f2 / 2.0f) + imageReceiver.M0, f, f2);
                return true;
            }
        }
        zp9 zp9Var = this.a;
        sc2 sc2Var = zp9Var.F;
        if (sc2Var == null) {
            return false;
        }
        sc2Var.S0(zp9Var.E, o0());
        return true;
    }

    @Override // vo9
    public final void W() {
        this.a0.K();
        this.b0.K();
        this.c0 = null;
        tr3.q(this.a.a).v(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    @Override // vo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        ImageReceiver imageReceiver;
        ImageReceiver imageReceiver2;
        Canvas canvas2 = canvas;
        if (r0 == null) {
            Paint paint = new Paint(1);
            r0 = paint;
            paint.setColor(251658240);
        }
        zp9 zp9Var = this.a;
        int i = zp9Var.C;
        Rect rect = this.b;
        int i2 = (i - rect.left) - rect.right;
        boolean S = S();
        int M = gl.M(2.0f);
        int i3 = (S || zp9Var.C()) ? 0 : zp9Var.S - M;
        int i4 = (S || zp9Var.C()) ? 0 : zp9Var.T - M;
        boolean z = (zp9Var.C - rect.left) - rect.right > this.e0;
        if (S) {
            canvas2.save();
            this.p0.rewind();
            this.p0.addRoundRect(0.0f, 0.0f, i2, this.f0, gl.M(8.0f), gl.M(8.0f), Path.Direction.CW);
            canvas2.clipPath(this.p0);
        }
        ImageReceiver imageReceiver3 = this.a0;
        if (imageReceiver3.B() && imageReceiver3.i1 == 1.0f) {
            imageReceiver = imageReceiver3;
        } else {
            imageReceiver = imageReceiver3;
            canvas2.drawRect(-i3, 0.0f, i2 + i4, this.f0, r0);
        }
        kua kuaVar = null;
        ImageReceiver imageReceiver4 = this.b0;
        if (z) {
            t0();
            v0(imageReceiver4, false);
            imageReceiver2 = imageReceiver;
            v0(imageReceiver2, true);
            if (imageReceiver4.n() != null) {
                imageReceiver4.i0(-i3, 0.0f, i3 + i2 + i4, this.f0);
                imageReceiver4.setAlpha(imageReceiver2.i1);
                imageReceiver4.h(canvas2, null);
            }
            imageReceiver2.S0 = true;
            imageReceiver2.i0(0.0f, 0.0f, (zp9Var.C - rect.left) - rect.right, this.f0);
        } else {
            imageReceiver2 = imageReceiver;
            v0(imageReceiver2, false);
            imageReceiver2.S0 = false;
            imageReceiver2.i0(-i3, 0.0f, i3 + i2 + i4, this.f0);
        }
        imageReceiver2.h(canvas2, null);
        if (s0()) {
            vp9 vp9Var = this.q0;
            if (!vp9Var.b()) {
                if (!vp9Var.b()) {
                    t0();
                    float f = imageReceiver2.L0;
                    float f2 = imageReceiver2.M0;
                    float f3 = imageReceiver2.N0;
                    float f4 = imageReceiver2.O0;
                    if (f3 > 0.0f && f4 > 0.0f) {
                        canvas2.save();
                        canvas2.clipRect(f, f2, f + f3, f2 + f4);
                        vp9Var.a(canvas2);
                        if (imageReceiver4.n() != null) {
                            v0(imageReceiver4, false);
                            imageReceiver4.i0(f, f2, f3, f4);
                            imageReceiver4.setAlpha(imageReceiver2.i1);
                            imageReceiver4.h(canvas2, null);
                        }
                        View view = zp9Var.Q;
                        if (view != null) {
                            kua kuaVar2 = zp9Var.R;
                            if (kuaVar2 == null || !kuaVar2.i) {
                                kuaVar = kuaVar2;
                            } else {
                                zp9Var.R = null;
                            }
                            if (kuaVar == null) {
                                kuaVar = kua.e(view);
                                zp9Var.R = kuaVar;
                            }
                        }
                        if (kuaVar != null) {
                            canvas2.translate(f, f2);
                            kuaVar.c(canvas2, this.Y, Math.round(f3), Math.round(f4), imageReceiver2.i1, false);
                            canvas2 = canvas2;
                        }
                        canvas2.restore();
                        View view2 = this.Y;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                    }
                }
                if (S) {
                    return;
                }
                canvas2.restore();
                return;
            }
        }
        RadialProgress2 radialProgress2 = this.d0;
        if (radialProgress2 != null && this.i0 != -1) {
            int i5 = (zp9Var.C - rect.left) - rect.right;
            int i6 = this.e0;
            int i7 = (i5 > i6 ? (i5 - i6) / 2 : 0) + this.l0;
            int i8 = this.m0;
            int i9 = this.n0;
            radialProgress2.p(i7, i8, i7 + i9, i9 + i8);
            this.d0.draw(canvas2);
        }
        if (S) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    @Override // vo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(MotionEvent motionEvent) {
        boolean z;
        sc2 sc2Var;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        Rect rect = this.b;
        int i = rect.left;
        float f = x - i;
        zp9 zp9Var = this.a;
        float f2 = f - ((zp9Var.C - i) - rect.right > this.e0 ? (r5 - r3) / 2 : 0);
        float y = motionEvent.getY() - rect.top;
        boolean z2 = f2 >= 0.0f && f2 <= ((float) this.e0) && y >= 0.0f && y <= ((float) this.f0);
        int i2 = this.i0;
        if (i2 != -1) {
            if (f2 >= this.l0) {
                int i3 = this.n0;
                if (f2 <= r10 + i3) {
                    if (y >= this.m0 && y <= r1 + i3) {
                        z = true;
                        if (actionMasked != 0) {
                            if (z2) {
                                if (!z && i2 != 0 && i2 != 2) {
                                    this.k0 = true;
                                    return true;
                                }
                                this.j0 = true;
                                View view = this.Y;
                                if (view != null) {
                                    view.invalidate();
                                    return true;
                                }
                            }
                        }
                        if (actionMasked != 1) {
                            if (actionMasked != 3) {
                                return this.k0 || this.j0;
                            }
                            this.k0 = false;
                            this.j0 = false;
                            return false;
                        }
                        boolean z3 = this.j0;
                        ImageReceiver imageReceiver = this.a0;
                        if (!z3) {
                            if (this.k0) {
                                this.k0 = false;
                                if (z2) {
                                    View view2 = this.Y;
                                    if (view2 != null) {
                                        view2.playSoundEffect(0);
                                    }
                                    if (s0()) {
                                        vp9 vp9Var = this.q0;
                                        if (!vp9Var.b && vp9Var.f == null) {
                                            float f3 = imageReceiver.N0;
                                            float f4 = imageReceiver.O0;
                                            vp9Var.c(this.Y, (f3 / 2.0f) + imageReceiver.L0, (f4 / 2.0f) + imageReceiver.M0, f3, f4);
                                            return true;
                                        }
                                    }
                                    sc2 sc2Var2 = zp9Var.F;
                                    if (sc2Var2 != null) {
                                        sc2Var2.S0(zp9Var.E, o0());
                                        return true;
                                    }
                                }
                            }
                        }
                        this.j0 = false;
                        View view3 = this.Y;
                        if (view3 != null) {
                            view3.playSoundEffect(0);
                            this.Y.invalidate();
                        }
                        int i4 = this.i0;
                        if (i4 == 0) {
                            this.o0 = true;
                            RadialProgress2 radialProgress2 = this.d0;
                            if (radialProgress2 != null) {
                                radialProgress2.o(true, 0.0f);
                            }
                            k0(true);
                            this.i0 = 1;
                            RadialProgress2 radialProgress22 = this.d0;
                            if (radialProgress22 != null) {
                                radialProgress22.setIcon(3, true, true);
                            }
                            View view4 = this.Y;
                            if (view4 != null) {
                                view4.invalidate();
                                return true;
                            }
                        } else if (i4 == 1) {
                            this.o0 = false;
                            imageReceiver.c();
                            this.i0 = 0;
                            RadialProgress2 radialProgress23 = this.d0;
                            if (radialProgress23 != null) {
                                radialProgress23.setIcon(2, false, true);
                            }
                            View view5 = this.Y;
                            if (view5 != null) {
                                view5.invalidate();
                                return true;
                            }
                        } else if (i4 == 2) {
                            this.o0 = true;
                            imageReceiver.u0 = true;
                            k0(true);
                            imageReceiver.w0(false);
                            this.i0 = -1;
                            RadialProgress2 radialProgress24 = this.d0;
                            if (radialProgress24 != null) {
                                radialProgress24.setIcon(4, false, true);
                            }
                            View view6 = this.Y;
                            if (view6 != null) {
                                view6.invalidate();
                                return true;
                            }
                        } else if (i4 == 3 && (sc2Var = zp9Var.F) != null) {
                            sc2Var.S0(zp9Var.E, o0());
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

    @Override // rr3
    public final int getObserverTag() {
        return this.h0;
    }

    @Override // rr3
    public final void h(long j, long j2) {
        RadialProgress2 radialProgress2 = this.d0;
        if (radialProgress2 != null) {
            radialProgress2.o(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        }
        if (this.i0 != 1) {
            u0(true);
        }
    }

    public boolean j0() {
        return true;
    }

    public abstract void k0(boolean z);

    public boolean l0() {
        return (tr3.q(this.a.a).m() & 1) != 0;
    }

    public abstract boolean m0();

    public final void n0() {
        this.a0.i0(0.0f, 0.0f, this.e0, this.f0);
        int i = this.e0;
        int i2 = this.n0;
        this.l0 = (i - i2) / 2;
        this.m0 = (this.f0 - i2) / 2;
        boolean l0 = l0();
        this.g0 = l0;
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
        Bitmap n;
        ImageReceiver imageReceiver = this.b0;
        Bitmap n2 = imageReceiver.n();
        ImageReceiver imageReceiver2 = this.a0;
        if ((n2 != null && imageReceiver2.m() != null) || (n = imageReceiver2.n()) == null || n.isRecycled()) {
            return;
        }
        if (n != this.c0 || imageReceiver.n() == null) {
            this.c0 = n;
            imageReceiver.f0(Utilities.D(n, false));
            ColorMatrixColorFilter colorMatrixColorFilter = s0;
            if (colorMatrixColorFilter == null) {
                ColorMatrix colorMatrix = new ColorMatrix();
                gl.m2(colorMatrix, 0.9f);
                gl.i(colorMatrix, 0.6f);
                ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                s0 = colorMatrixColorFilter2;
                colorMatrixColorFilter = colorMatrixColorFilter2;
            }
            imageReceiver.p1 = colorMatrixColorFilter;
        }
    }

    public final void u0(boolean z) {
        RadialProgress2 radialProgress2 = this.d0;
        View view = this.Y;
        int i = this.n0;
        if (radialProgress2 == null) {
            if (view != null) {
                RadialProgress2 radialProgress22 = new RadialProgress2(view, null);
                this.d0 = radialProgress22;
                radialProgress22.d = -1;
                radialProgress22.setColors(1711276032, 2130706432, -1, -2500135);
                RadialProgress2 radialProgress23 = this.d0;
                int i2 = this.l0;
                int i3 = this.m0;
                radialProgress23.p(i2, i3, i2 + i, i + i3);
            }
        } else if (view != null) {
            radialProgress2.m(view);
            RadialProgress2 radialProgress24 = this.d0;
            int i4 = this.l0;
            int i5 = this.m0;
            radialProgress24.p(i4, i5, i4 + i, i + i5);
        }
        String p0 = p0();
        if (TextUtils.isEmpty(p0)) {
            this.i0 = -1;
            RadialProgress2 radialProgress25 = this.d0;
            if (radialProgress25 != null) {
                radialProgress25.setIcon(4, false, false);
                return;
            }
            return;
        }
        ImageReceiver imageReceiver = this.a0;
        km m = imageReceiver.m();
        boolean z2 = m != null && (m.s() || imageReceiver.F());
        boolean m0 = m0();
        zp9 zp9Var = this.a;
        if (m0 || (q0() && z2)) {
            tr3.q(zp9Var.a).v(this);
            if (r0() && !z2) {
                this.i0 = 3;
                RadialProgress2 radialProgress26 = this.d0;
                if (radialProgress26 != null) {
                    radialProgress26.setIcon(0, false, z);
                }
            } else if (!q0() || z2 || j0() || this.o0) {
                this.i0 = -1;
                RadialProgress2 radialProgress27 = this.d0;
                if (radialProgress27 != null) {
                    radialProgress27.setIcon(4, false, z);
                }
            } else {
                this.i0 = 2;
                RadialProgress2 radialProgress28 = this.d0;
                if (radialProgress28 != null) {
                    radialProgress28.setIcon(8, false, z);
                }
            }
        } else {
            tr3.q(zp9Var.a).a(p0, null, this);
            if (this.g0 || this.o0 || vd4.H(zp9Var.a).U(p0)) {
                this.i0 = 1;
                Float s = iq5.z().s(p0);
                r2 = s != null ? s.floatValue() : 0.0f;
                RadialProgress2 radialProgress29 = this.d0;
                if (radialProgress29 != null) {
                    radialProgress29.setIcon(3, true, z);
                }
            } else if (r0()) {
                this.i0 = 3;
                RadialProgress2 radialProgress210 = this.d0;
                if (radialProgress210 != null) {
                    radialProgress210.setIcon(0, true, z);
                }
            } else {
                this.i0 = 0;
                RadialProgress2 radialProgress211 = this.d0;
                if (radialProgress211 != null) {
                    radialProgress211.setIcon(2, true, z);
                }
            }
            RadialProgress2 radialProgress212 = this.d0;
            if (radialProgress212 != null) {
                radialProgress212.o(false, r2);
            }
        }
        View view2 = this.Y;
        if (view2 != null) {
            view2.invalidate();
        }
    }

    public final void v0(ImageReceiver imageReceiver, boolean z) {
        if (z) {
            imageReceiver.q0(0);
            return;
        }
        int i = vja.U0;
        int M = i > 2 ? gl.M(i - 2) : gl.M(i);
        int min = Math.min(gl.M(3.0f), M);
        zp9 zp9Var = this.a;
        if (zp9Var.C()) {
            imageReceiver.q0(gl.M(12.0f));
            return;
        }
        boolean z2 = this.Z;
        int i2 = (!z2 || zp9Var.A() || (!zp9Var.D() && zp9Var.F())) ? min : M;
        if (!z2 || (zp9Var.D() && zp9Var.F())) {
            M = min;
        }
        imageReceiver.r0(i2, M, min, min);
    }

    @Override // rr3
    public final void l(long j, long j2) {
    }
}
