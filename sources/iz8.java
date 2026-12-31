// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.function.IntSupplier;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class iz8 extends View implements ss7 {
    public static final float[] H0 = new float[128];
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public float D0;
    public float E0;
    public VelocityTracker F0;
    public gz8 G0;
    public float H;
    public float I;
    public float J;
    public float K;
    public final un L;
    public float M;
    public c0b N;
    public final ArrayList O;
    public final ArrayList P;
    public final HashSet Q;
    public int R;
    public final DecelerateInterpolator S;
    public final LinearInterpolator T;
    public final ArrayList U;
    public boolean V;
    public final gy8 W;
    public boolean a;
    public final float[] a0;
    public boolean b;
    public long b0;
    public final int c;
    public float c0;
    public final long d;
    public float d0;
    public final ju5 e;
    public final xz8 e0;
    public final ov8 f;
    public boolean f0;
    public IntSupplier g0;
    public boolean h;
    public double h0;
    public double i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public ti8 n;
    public float n0;
    public float o0;
    public Object p0;
    public final float[] q0;
    public float r;
    public final float[] r0;
    public float s;
    public int s0;
    public hz8 t0;
    public uy4 u0;
    public uy4 v0;
    public boolean w;
    public float w0;
    public float x;
    public float x0;
    public float y;
    public float y0;
    public float z0;

    public iz8(Context context, int i, long j, ju5 ju5Var, ov8 ov8Var) {
        super(context);
        this.a = Build.VERSION.SDK_INT >= 33 && oia.o() >= 2;
        this.h = true;
        this.L = new un(this, 0L, 350L, t43.h);
        this.M = 1.0f;
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new HashSet();
        this.S = new DecelerateInterpolator();
        this.T = new LinearInterpolator();
        this.U = new ArrayList();
        this.W = new gy8();
        this.a0 = new float[2];
        this.e0 = xz8.x;
        this.l0 = 1.0f;
        this.q0 = new float[ws7.w1];
        this.r0 = new float[ws7.w1];
        this.c = i;
        this.d = j;
        this.e = ju5Var;
        this.f = ov8Var;
    }

    private void setAvatarBeat(float f) {
        if (this.l0 != f) {
            this.l0 = f;
            ov8 ov8Var = this.f;
            ov8Var.setPivotX(f == 1.0f ? 0.0f : ov8Var.getWidth() / 2.0f);
            ov8Var.setPivotY(f != 1.0f ? ov8Var.getHeight() / 2.0f : 0.0f);
            ov8Var.setScaleX(f);
            ov8Var.setScaleY(f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:234:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, boolean z) {
        uy4 uy4Var;
        float f;
        uy4 uy4Var2;
        int i;
        boolean z2;
        float f2;
        int i2;
        boolean z3;
        float f3;
        float f4;
        int i3;
        uy4 uy4Var3;
        float f5;
        gz8 gz8Var;
        float f6;
        float f7;
        float f8;
        float B;
        float f9;
        Canvas canvas2;
        double d;
        double d2;
        iy8 iy8Var;
        Bitmap a;
        float f10;
        float f11;
        Canvas canvas3 = canvas;
        boolean z4 = z;
        if (!this.V) {
            return;
        }
        int i4 = 33;
        boolean z5 = true;
        if (this.t0 == null || !canvas3.isHardwareAccelerated() || Build.VERSION.SDK_INT < 33) {
            uy4Var = null;
        } else {
            ju5 ju5Var = this.e;
            uy4 uy4Var4 = z4 ? this.v0 : this.u0;
            if (uy4Var4 == null) {
                uy4Var4 = new uy4();
                if (z4) {
                    this.v0 = uy4Var4;
                } else {
                    this.u0 = uy4Var4;
                }
            }
            Canvas a2 = uy4Var4.a(getWidth(), getHeight());
            ProfileActivity profileActivity = ((eu8) this.t0).b;
            RectF rectF = ProfileActivity.o7;
            float[] fArr = profileActivity.v6;
            if (profileActivity.g1 != null) {
                profileActivity.p2(fArr);
                a2.save();
                a2.translate(profileActivity.g1.getX() - fArr[0], profileActivity.g1.getY() - fArr[1]);
                jx8 jx8Var = profileActivity.g1;
                jx8Var.T = true;
                jx8Var.draw(a2);
                jx8Var.T = false;
                a2.restore();
            }
            if (z4 && ju5Var.getVisibility() == 0 && ju5Var.getAlpha() > 0.0f) {
                a2.save();
                a2.translate(ju5Var.getLeft(), ju5Var.getTop());
                a2.concat(ju5Var.getMatrix());
                ju5Var.draw(a2);
                a2.restore();
            }
            uy4Var4.b();
            uy4Var = uy4Var4;
        }
        canvas3.save();
        canvas3.clipRect(0.0f, 0.0f, getWidth(), this.J);
        float f12 = 0.001f;
        float f13 = 1.0f;
        if (canvas3.isHardwareAccelerated() && Build.VERSION.SDK_INT >= 33) {
            if (z4) {
                float l = Utilities.l((this.r - 0.0f) / 0.1f);
                float f14 = (1.0f - this.x) * (1.0f - ((3.0f - (l * 2.0f)) * (l * l)));
                if (this.s0 != 0 && f14 > 0.01f && this.o0 > 1.0f) {
                    if (this.p0 == null) {
                        bz4 a3 = bz4.a();
                        this.p0 = a3;
                        if (a3 == null) {
                            this.p0 = Boolean.FALSE;
                        }
                    }
                    Object obj = this.p0;
                    bz4 bz4Var = obj instanceof bz4 ? (bz4) obj : null;
                    if (bz4Var != null) {
                        bz4Var.d(this.m0, this.n0, this.o0, f14, this.s0, this.r0);
                        float f15 = pm.p;
                        float f16 = (this.o0 * 1.04f) + 4.0f;
                        canvas3.save();
                        canvas3.scale(f15, f15);
                        float f17 = this.m0;
                        float f18 = this.n0;
                        canvas3.drawRect(f17 - f16, f18 - f16, f17 + f16, f18 + f16, bz4Var.b);
                        canvas3.restore();
                    }
                }
            } else if (this.k0 > 0.001f) {
                if (this.p0 == null) {
                    bz4 a4 = bz4.a();
                    this.p0 = a4;
                    if (a4 == null) {
                        this.p0 = Boolean.FALSE;
                    }
                }
                Object obj2 = this.p0;
                bz4 bz4Var2 = obj2 instanceof bz4 ? (bz4) obj2 : null;
                if (bz4Var2 != null) {
                    int s = ave.s(this.g0.getAsInt(), 1308622847);
                    boolean e = a3i.e(131072);
                    xz8 xz8Var = this.e0;
                    float f19 = (float) xz8Var.t;
                    float f20 = this.m0;
                    float f21 = this.n0;
                    float f22 = this.o0;
                    float f23 = this.k0;
                    if (e) {
                        vz8 vz8Var = xz8Var.u;
                        f = 0.0f;
                        uy4Var2 = uy4Var;
                        float f24 = ((float) vz8Var.a) * f19;
                        f11 = ((float) vz8Var.b) * f19;
                        f10 = f24;
                    } else {
                        f = 0.0f;
                        uy4Var2 = uy4Var;
                        f10 = 0.0f;
                        f11 = 0.0f;
                    }
                    bz4Var2.c(f20, f21, f22, f23, f10, f11, s, this.q0, this.s0);
                    bz4Var2.b(canvas3, getWidth(), this.J, pm.p);
                    i = 0;
                    while (i < this.U.size()) {
                        gz8 gz8Var2 = (gz8) this.U.get(i);
                        if ((gz8Var2.t >= f ? z5 : false) == z4) {
                            iz8 iz8Var = gz8Var2.z;
                            if (gz8Var2.u > f) {
                                float f25 = gz8Var2.r;
                                if (f25 >= 0.5f) {
                                    float f26 = pm.p;
                                    f3 = f12;
                                    float f27 = f25 * f26;
                                    RectF rectF2 = gz8Var2.n;
                                    float f28 = gz8Var2.p;
                                    f2 = f13;
                                    float f29 = gz8Var2.q;
                                    rectF2.set(f28 - f27, f29 - f27, f28 + f27, f29 + f27);
                                    boolean z6 = (gz8Var2.k == null || !canvas3.isHardwareAccelerated()) ? false : z5;
                                    if (!z6 || Build.VERSION.SDK_INT < i4) {
                                        f5 = f25;
                                        i2 = i;
                                        z3 = z5;
                                        gz8Var = gz8Var2;
                                        f6 = f26;
                                        uy4Var3 = uy4Var2;
                                        f7 = 0.5f;
                                        canvas3.save();
                                        canvas3.translate(gz8Var.p, gz8Var.q);
                                        float f30 = f5 / 21.0f;
                                        canvas3.scale(f30, f30);
                                        Paint paint = gz8Var.j;
                                        if (paint != null) {
                                            paint.setAlpha((int) (gz8Var.u * 255.0f));
                                            f4 = 0.0f;
                                            canvas3.drawCircle(0.0f, 0.0f, pm.M(10.0f) + pm.M(21.0f), gz8Var.j);
                                        } else {
                                            f4 = 0.0f;
                                        }
                                        gz8Var.g.d();
                                        gz8Var.g.b(canvas3, ave.q1(0.9f, -1), gz8Var.u);
                                        canvas3.restore();
                                    } else {
                                        fy8 fy8Var = gz8Var2.v;
                                        float f31 = fy8Var == null ? f : (float) fy8Var.m;
                                        if (!gz8Var2.y && (iy8Var = gz8Var2.x) != null && (a = iy8Var.a()) != null) {
                                            gz8Var2.k.d(a);
                                            gz8Var2.y = z5;
                                        }
                                        vy4 vy4Var = gz8Var2.k;
                                        float[] fArr2 = H0;
                                        hy8 hy8Var = gz8Var2.w;
                                        i2 = i;
                                        double d3 = f25;
                                        z3 = z5;
                                        double d4 = iz8Var.c0;
                                        f5 = f25;
                                        double d5 = f31;
                                        double d6 = iz8Var.W.l;
                                        float f32 = f31;
                                        boolean[] zArr = hy8Var.l;
                                        double min = Math.min(Math.max(d5, 0.0d), 1.0d);
                                        double d7 = 1.0d;
                                        int i5 = 0;
                                        int i6 = 0;
                                        while (i5 < 16) {
                                            double d8 = zArr[i5] ? d7 : d7 - min;
                                            if (d8 < 0.02d) {
                                                d = d3;
                                            } else {
                                                double d9 = d8;
                                                d = d3;
                                                double min2 = Math.min(((Math.sin((hy8Var.i[i5] * d4) + hy8Var.f[i5]) * 0.5d) + 0.5d) * d9 * ((d6 * 0.8d) + d7), d7);
                                                double d10 = ((0.2d * min2) + 0.8d) * hy8Var.e[i5] * d;
                                                if (zArr[i5]) {
                                                    d7 = 1.0d;
                                                    d2 = (2.0d * min) + 1.0d;
                                                } else {
                                                    d7 = 1.0d;
                                                    d2 = 1.0d;
                                                }
                                                double d11 = d10 * d2 * ((0.45d * d6) + d7);
                                                double d12 = ((0.1d * d6) + d7) * d;
                                                double d13 = -((hy8Var.h[i5] * d4) + hy8Var.g[i5]);
                                                int i7 = i6 << 3;
                                                fArr2[i7] = (float) (hy8Var.a[i5] * d12);
                                                fArr2[i7 + 1] = (float) (hy8Var.b[i5] * d12);
                                                fArr2[i7 + 2] = (float) d11;
                                                fArr2[i7 + 3] = (float) Math.cos(d13);
                                                fArr2[i7 + 4] = (float) Math.sin(d13);
                                                fArr2[i7 + 5] = (float) (((0.55d * min2) + 0.35d) * d9);
                                                fArr2[i7 + 6] = (float) (0.4d * min2);
                                                fArr2[i7 + 7] = hy8Var.k[i5] ? f2 : f;
                                                i6++;
                                            }
                                            i5++;
                                            d3 = d;
                                        }
                                        vy4Var.e(i6, fArr2);
                                        gz8Var = gz8Var2;
                                        float l2 = Utilities.l((-gz8Var.s) / 100.0f) * 0.08f;
                                        float l3 = (f2 - (Utilities.l(f32) * 0.45f)) * 1.05f * (fy8Var == null ? f2 : (float) fy8Var.J);
                                        float min3 = (float) Math.min(fy8Var == null ? 0.0d : fy8Var.I, 1.4d);
                                        float f33 = iz8Var.k0;
                                        float A = (f33 * 0.25f) + loa.A(f33, 1.3f, f2, min3);
                                        vy4 vy4Var2 = gz8Var.k;
                                        float f34 = iz8Var.c0;
                                        float f35 = iz8Var.d0;
                                        if (fy8Var != null) {
                                            vy4Var2.c(f5, f2 / f26, f34, f35, l3, l2, A, f32 + f2, (float) fy8Var.p, (float) fy8Var.q, (float) fy8Var.y, (float) fy8Var.z, gz8Var.u);
                                            f2 = 1.0f;
                                        } else {
                                            f2 = f2;
                                            vy4Var2.c(f5, f2 / f26, f34, f35, l3, l2, A, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, gz8Var.u);
                                        }
                                        if (uy4Var2 != null) {
                                            vy4 vy4Var3 = gz8Var.k;
                                            uy4Var3 = uy4Var2;
                                            RenderNode renderNode = uy4Var3.a;
                                            float f36 = gz8Var.p;
                                            float f37 = gz8Var.q;
                                            if (iz8Var.k0 <= f3) {
                                                B = f;
                                                f7 = 0.5f;
                                                canvas2 = canvas;
                                                f6 = f26;
                                                f9 = f5;
                                            } else {
                                                if (a3i.e(131072)) {
                                                    xz8 xz8Var2 = iz8Var.e0;
                                                    f8 = (float) (xz8Var2.t * xz8Var2.u.b);
                                                } else {
                                                    f8 = f;
                                                }
                                                f7 = 0.5f;
                                                B = loa.B(f8, 0.14f, 0.5f, iz8Var.k0);
                                                f6 = f26;
                                                f9 = f5;
                                                canvas2 = canvas;
                                            }
                                            vy4Var3.b(canvas2, renderNode, f36, f37, f9, f6, B);
                                            canvas3 = canvas2;
                                            f5 = f9;
                                        } else {
                                            canvas3 = canvas;
                                            f6 = f26;
                                            uy4Var3 = uy4Var2;
                                            f7 = 0.5f;
                                        }
                                        canvas3.save();
                                        canvas3.translate(gz8Var.p, gz8Var.q);
                                        canvas3.scale(f6, f6);
                                        vy4 vy4Var4 = gz8Var.k;
                                        float f38 = f;
                                        canvas3.drawCircle(f38, f38, vy4Var4.a + vy4Var4.b, vy4Var4.c);
                                        canvas3.restore();
                                        f4 = 0.0f;
                                    }
                                    if (gz8Var.l != null) {
                                        canvas3.save();
                                        canvas3.translate(gz8Var.p, gz8Var.q);
                                        int i8 = (int) ((26.0f * f27) / 21.0f);
                                        if (z6) {
                                            float f39 = iz8Var.c0;
                                            canvas3.translate(0.07f * f27 * ((float) Math.sin(0.43f * f39)), loa.A((float) Math.sin(f39 * 1.1f), 0.03f, ((float) Math.sin((0.61f * f39) + f2)) * 0.06f, f27));
                                            canvas3.rotate(((float) Math.sin(f39 * f7)) * 5.0f);
                                        }
                                        int i9 = (-i8) / 2;
                                        int i10 = i8 / 2;
                                        gz8Var.l.setBounds(i9, i9, i10, i10);
                                        gz8Var.l.setAlpha((int) (gz8Var.u * 255.0f));
                                        gz8Var.l.draw(canvas3);
                                        canvas3.restore();
                                    }
                                    if (z6) {
                                        i3 = 33;
                                        if (Build.VERSION.SDK_INT >= 33) {
                                            canvas3.save();
                                            canvas3.translate(gz8Var.p, gz8Var.q);
                                            canvas3.scale(f6, f6);
                                            float f40 = f5 * 1.1f;
                                            float f41 = -f40;
                                            canvas3.drawRect(f41, f41, f40, f40, gz8Var.k.d);
                                            canvas.restore();
                                        }
                                    } else {
                                        i3 = 33;
                                    }
                                    z4 = z;
                                    f = f4;
                                    uy4Var2 = uy4Var3;
                                    i4 = i3;
                                    f12 = f3;
                                    f13 = f2;
                                    z5 = z3;
                                    i = i2 + 1;
                                    canvas3 = canvas;
                                }
                            }
                        }
                        f2 = f13;
                        i2 = i;
                        z3 = z5;
                        f3 = f12;
                        f4 = f;
                        i3 = i4;
                        uy4Var3 = uy4Var2;
                        z4 = z;
                        f = f4;
                        uy4Var2 = uy4Var3;
                        i4 = i3;
                        f12 = f3;
                        f13 = f2;
                        z5 = z3;
                        i = i2 + 1;
                        canvas3 = canvas;
                    }
                    boolean z7 = z5;
                    canvas.restore();
                    if (z) {
                        if (!a3i.e(131072)) {
                            gy8 gy8Var = this.W;
                            if (gy8Var.n == 0) {
                                double d14 = gy8Var.h;
                                ArrayList arrayList = gy8Var.m;
                                if (d14 != 0.0d) {
                                    z2 = !arrayList.isEmpty();
                                } else {
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    while (i11 < size) {
                                        Object obj3 = arrayList.get(i11);
                                        i11++;
                                        fy8 fy8Var2 = (fy8) obj3;
                                        if (Math.abs(fy8Var2.f) <= 0.001d) {
                                            if (Math.abs(fy8Var2.i) + Math.abs(fy8Var2.h) + Math.abs(fy8Var2.g) <= 0.05d) {
                                                if (Math.abs(fy8Var2.l) + Math.abs(fy8Var2.k) + Math.abs(fy8Var2.j) <= 0.5d && Math.abs(fy8Var2.m) <= 0.001d && Math.abs(fy8Var2.n) <= 0.01d && Math.abs(fy8Var2.L - (!fy8Var2.N ? 1 : 0)) <= 0.001d && Math.abs(fy8Var2.M) <= 0.01d && Math.hypot(fy8Var2.p, fy8Var2.q) <= 0.05d && Math.hypot(fy8Var2.r, fy8Var2.s) <= 0.5d && Double.isNaN(fy8Var2.o) && Math.hypot(fy8Var2.y, fy8Var2.z) <= 0.001d && Math.abs(fy8Var2.G) <= 0.001d) {
                                                }
                                            }
                                        }
                                    }
                                    z2 = false;
                                }
                                if (!z2) {
                                    xz8 xz8Var3 = this.e0;
                                    if (xz8Var3.t <= 0.001d && ((xz8Var3.b <= 0 || !xz8Var3.w) && this.h0 == 0.0d && this.i0 == 0.0d)) {
                                        return;
                                    }
                                }
                            }
                            z2 = z7;
                            if (!z2) {
                            }
                        }
                        postInvalidateOnAnimation();
                        return;
                    }
                    return;
                }
            }
        }
        f = 0.0f;
        uy4Var2 = uy4Var;
        i = 0;
        while (i < this.U.size()) {
        }
        boolean z72 = z5;
        canvas.restore();
        if (z) {
        }
    }

    public final boolean b(float f, float f2) {
        return this.a && this.h && this.V && getVisibility() == 0 && getAlpha() >= 1.0f && this.r <= 0.0f && this.s >= 1.0f && f2 <= this.J && Math.abs(f - this.w0) <= this.y0 && Math.abs(f2 - this.x0) <= this.z0;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x021e A[LOOP:4: B:84:0x021a->B:86:0x021e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x022c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        rwb rwbVar;
        boolean z;
        int i;
        ArrayList arrayList;
        int i2;
        int i3;
        int i4;
        int i5;
        gz8 gz8Var;
        gz8 gz8Var2;
        if (!gg7.w1(this.c).r4.d2.f) {
            return;
        }
        this.R = gg7.w1(this.c).r4.b2.f();
        this.O.clear();
        this.O.addAll(this.P);
        this.P.clear();
        this.Q.clear();
        long j = this.d;
        int i6 = this.c;
        if (j >= 0) {
            s8d b2 = gg7.w1(i6).b2(Long.valueOf(this.d));
            if (b2 != null) {
                rwbVar = b2.emoji_status;
            }
            rwbVar = null;
        } else {
            s8d b22 = gg7.w1(i6).b2(Long.valueOf(-this.d));
            if (b22 != null) {
                rwbVar = b22.emoji_status;
            }
            rwbVar = null;
        }
        if (rwbVar instanceof twb) {
            this.Q.add(Long.valueOf(((twb) rwbVar).collectible_id));
        }
        int i7 = 0;
        c0b D = l0b.v(this.c, false).D(this.d, true);
        this.N = D;
        if (D != null) {
            for (int i8 = 0; i8 < this.N.l.size(); i8++) {
                etc etcVar = (etc) this.N.l.get(i8);
                if (!etcVar.unsaved && etcVar.pinned_to_top) {
                    fwc fwcVar = etcVar.gift;
                    if (fwcVar instanceof nxc) {
                        gz8 gz8Var3 = new gz8(this, (nxc) fwcVar);
                        if (!this.Q.contains(Long.valueOf(gz8Var3.a))) {
                            this.P.add(gz8Var3);
                            this.Q.add(Long.valueOf(gz8Var3.a));
                        }
                    }
                }
            }
        }
        if (this.P.size() == this.O.size()) {
            for (int i9 = 0; i9 < this.P.size(); i9++) {
                gz8 gz8Var4 = (gz8) this.P.get(i9);
                gz8 gz8Var5 = (gz8) this.O.get(i9);
                if (gz8Var5 == null) {
                    gz8Var4.getClass();
                } else if (gz8Var5.a == gz8Var4.a) {
                }
            }
            z = false;
            for (i = 0; i < this.P.size(); i++) {
                gz8 gz8Var6 = (gz8) this.P.get(i);
                int i10 = 0;
                while (true) {
                    if (i10 >= this.O.size()) {
                        gz8Var2 = null;
                        break;
                    } else {
                        if (((gz8) this.O.get(i10)).a == gz8Var6.a) {
                            gz8Var2 = (gz8) this.O.get(i10);
                            break;
                        }
                        i10++;
                    }
                }
                if (gz8Var2 != null) {
                    gz8Var6.getClass();
                    gz8Var6.i = gz8Var2.i;
                    gz8Var6.l = gz8Var2.l;
                    gz8Var6.j = gz8Var2.j;
                    gz8Var6.k = gz8Var2.k;
                    gz8Var6.w = gz8Var2.w;
                    gz8Var6.x = gz8Var2.x;
                    gz8Var6.y = gz8Var2.y;
                    gz8Var6.m = gz8Var2.m;
                    gz8Var6.g = gz8Var2.g;
                    gz8Var6.h = gz8Var2.h;
                } else {
                    float M = pm.M(22.5f);
                    int i11 = gz8Var6.d;
                    gz8Var6.i = new RadialGradient(0.0f, 0.0f, M, new int[]{i11, ave.q1(0.0f, i11)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                    Paint paint = new Paint(1);
                    gz8Var6.j = paint;
                    paint.setShader(gz8Var6.i);
                    if (this.a && Build.VERSION.SDK_INT >= 33) {
                        gz8Var6.k = vy4.a(gz8Var6.d);
                        gz8Var6.w = new hy8(gz8Var6.a);
                        TLRPC.Document document = gz8Var6.f;
                        if (document != null) {
                            gz8Var6.x = new iy8(this.c, document);
                            if (isAttachedToWindow()) {
                                gz8Var6.x.a.b(this);
                            }
                        }
                    }
                    TLRPC.Document document2 = gz8Var6.b;
                    int i12 = this.c;
                    if (document2 != null) {
                        gz8Var6.l = en.l(i12, 0, document2);
                    } else {
                        gz8Var6.l = en.m(i12, gz8Var6.c, null, 0);
                    }
                    un unVar = new un(this, 0L, 320L, (Interpolator) null);
                    gz8Var6.m = unVar;
                    unVar.f(true, 0.0f);
                    if (isAttachedToWindow()) {
                        gz8Var6.l.b(this);
                    }
                }
            }
            arrayList = new ArrayList();
            for (i2 = 0; i2 < this.R; i2 = zo6.h(i2, i2, 1, arrayList)) {
            }
            for (i3 = 0; i3 < this.O.size(); i3++) {
                gz8 gz8Var7 = (gz8) this.O.get(i3);
                int i13 = 0;
                while (true) {
                    if (i13 >= this.P.size()) {
                        gz8Var = null;
                        break;
                    } else {
                        if (((gz8) this.P.get(i13)).a == gz8Var7.a) {
                            gz8Var = (gz8) this.P.get(i13);
                            break;
                        }
                        i13++;
                    }
                }
                if (gz8Var == null) {
                    gz8Var7.l.o(this);
                    gz8Var7.l = null;
                    gz8Var7.i = null;
                    iy8 iy8Var = gz8Var7.x;
                    if (iy8Var != null) {
                        iy8Var.a.o(this);
                        gz8Var7.x = null;
                    }
                } else {
                    arrayList.remove(Integer.valueOf(gz8Var7.h));
                }
            }
            if (!arrayList.isEmpty()) {
                zf0 zf0Var = new zf0(arrayList);
                for (int i14 = 0; i14 < this.P.size(); i14++) {
                    gz8 gz8Var8 = (gz8) this.P.get(i14);
                    if (gz8Var8.h == -1) {
                        gz8Var8.h = ((Integer) zf0Var.e()).intValue();
                    }
                }
            }
            if (this.a) {
                int size = this.P.size();
                long[] jArr = new long[size];
                for (int i15 = 0; i15 < size; i15++) {
                    jArr[i15] = ((gz8) this.P.get(i15)).a;
                }
                gy8 gy8Var = this.W;
                ArrayList arrayList2 = gy8Var.m;
                HashMap hashMap = new HashMap();
                for (int i16 = 0; i16 < size; i16++) {
                    if (!hashMap.containsKey(Long.valueOf(jArr[i16]))) {
                        hashMap.put(Long.valueOf(jArr[i16]), Integer.valueOf(i16));
                    }
                }
                int size2 = arrayList2.size();
                int i17 = 0;
                while (i17 < size2) {
                    Object obj = arrayList2.get(i17);
                    i17++;
                    fy8 fy8Var = (fy8) obj;
                    Integer num = (Integer) hashMap.get(Long.valueOf(fy8Var.a));
                    if (num != null) {
                        fy8Var.b = num.intValue();
                        fy8Var.N = false;
                    } else {
                        fy8Var.N = true;
                    }
                }
                int size3 = arrayList2.size();
                fy8 fy8Var2 = null;
                int i18 = 0;
                while (i18 < size3) {
                    Object obj2 = arrayList2.get(i18);
                    i18++;
                    fy8 fy8Var3 = (fy8) obj2;
                    if (!fy8Var3.N && (fy8Var2 == null || fy8Var3.b == 0)) {
                        fy8Var2 = fy8Var3;
                    }
                }
                double d = fy8Var2 != null ? fy8Var2.e : 0.6d;
                int i19 = 0;
                while (i19 < size) {
                    if (((Integer) hashMap.get(Long.valueOf(jArr[i19]))).intValue() == i19 && gy8Var.c(jArr[i19]) == null) {
                        double d2 = ((i19 % 3) * 2.0943951023931953d) + d;
                        int size4 = arrayList2.size();
                        int i20 = i7;
                        while (true) {
                            if (i20 >= size4) {
                                i4 = size;
                                break;
                            }
                            Object obj3 = arrayList2.get(i20);
                            i20++;
                            fy8 fy8Var4 = (fy8) obj3;
                            if (!fy8Var4.N) {
                                i4 = size;
                                if (fy8Var4.b == i19 - 3) {
                                    d2 = 3.141592653589793d + fy8Var4.e;
                                    break;
                                }
                            } else {
                                i4 = size;
                            }
                            size = i4;
                        }
                        i5 = i19;
                        arrayList2.add(new fy8(jArr[i19], i5, d2, gy8Var.h * gy8Var.i));
                    } else {
                        i4 = size;
                        i5 = i19;
                    }
                    i19 = i5 + 1;
                    size = i4;
                    i7 = 0;
                }
                fy8 fy8Var5 = gy8Var.o;
                if (fy8Var5 != null && fy8Var5.N) {
                    gy8Var.o = null;
                    gy8Var.n = (byte) 0;
                }
                Collections.sort(arrayList2, new eh7((byte) 17));
            }
            if (z) {
                return;
            }
            invalidate();
            return;
        }
        z = true;
        while (i < this.P.size()) {
        }
        arrayList = new ArrayList();
        while (i2 < this.R) {
        }
        while (i3 < this.O.size()) {
        }
        if (!arrayList.isEmpty()) {
        }
        if (this.a) {
        }
        if (z) {
        }
    }

    public final void d() {
        boolean z = this.a && isAttachedToWindow();
        if (this.f0 != z) {
            this.f0 = z;
            xz8 xz8Var = this.e0;
            if (z) {
                xz8Var.b++;
                return;
            }
            xz8Var.b = Math.max(0, xz8Var.b - 1);
            if (xz8Var.b == 0) {
                xz8Var.t = 0.0d;
                vz8 vz8Var = xz8Var.u;
                vz8Var.c = 0.0d;
                vz8Var.b = 0.0d;
                vz8Var.a = 0.0d;
                vz8Var.f = 0;
            }
            setAvatarBeat(1.0f);
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.M3 && ((Long) objArr[0]).longValue() == this.d) {
            c();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x09f5  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0a0d  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0a22  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0a48  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0a50  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0a41  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0a10  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02bc A[ADDED_TO_REGION] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float M;
        int M2;
        float f;
        float f2;
        float l;
        float f3;
        float f4;
        float f5;
        gz8 gz8Var;
        float f6;
        float f7;
        float f8;
        double d;
        double d2;
        double d3;
        float f9;
        int i;
        float f10;
        hy8 hy8Var;
        double d4;
        double d5;
        double d6;
        double min;
        boolean z;
        double exp;
        double d7;
        double d8;
        double d9;
        iz8 iz8Var = this;
        if (!iz8Var.a) {
            float f11 = 0.5f;
            if (iz8Var.P.isEmpty() || iz8Var.r >= 1.0f || iz8Var.s <= 0.0f) {
                return;
            }
            float x = iz8Var.e.getX();
            float y = iz8Var.e.getY();
            float scaleX = iz8Var.e.getScaleX() * iz8Var.e.getWidth();
            float scaleY = iz8Var.e.getScaleY() * iz8Var.e.getHeight();
            float O = pm.O(96.0f);
            float min2 = Math.min(x, (iz8Var.getWidth() - O) / 2.0f);
            float C = os2.C(iz8Var.K, O, 2.0f, y);
            float max = Math.max(scaleX, O);
            float max2 = Math.max(scaleY, O);
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, iz8Var.getWidth(), iz8Var.J);
            float f12 = (max / 2.0f) + min2;
            float f13 = (max2 / 2.0f) + C;
            float f14 = (scaleX / 2.0f) + x;
            float f15 = (scaleY / 2.0f) + y;
            float f16 = iz8Var.J;
            float f17 = f16 / iz8Var.K;
            float l2 = Utilities.l((f16 - (a.getCurrentActionBarHeight() + pm.m)) / pm.M(50.0f));
            int i2 = 0;
            while (i2 < iz8Var.P.size()) {
                gz8 gz8Var2 = (gz8) iz8Var.P.get(i2);
                float f18 = gz8Var2.m.f(false, 1.0f);
                float V1 = pm.V1(f11, 1.0f, f18);
                float f19 = f13;
                float g = of4.g(1.0f, iz8Var.x, (1.0f - iz8Var.r) * f18, l2);
                int i3 = gz8Var2.h;
                float f20 = C;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            M = ((f12 * 2.0f) / 3.0f) - (pm.M(12.0f) * f17);
                            f = (f20 + max2) - pm.M(16.0f);
                        } else if (i3 == 3) {
                            M = (pm.M(20.0f) * f17) + (1.5f * f12);
                            M2 = pm.M(13.0f);
                        } else if (i3 != 4) {
                            M = (pm.M(12.0f) * f17) + ((f12 * 4.0f) / 3.0f);
                            f = (f20 + max2) - pm.M(16.0f);
                        } else {
                            M = (pm.M(12.0f) * f17) + ((f12 * 4.0f) / 3.0f);
                            f = f20 - pm.M(4.0f);
                        }
                        f2 = 0.9f;
                        float min3 = (!iz8Var.w || f18 >= 1.0f) ? iz8Var.s : Math.min(f18, iz8Var.s);
                        float f21 = f2 * 0.2f;
                        l = min3 >= 1.0f - f21 ? 1.0f : Utilities.l(((min3 - 0.32000002f) + f21) / 0.67999995f);
                        if (l < 1.0f) {
                            M = pm.V1(f14, M, iz8Var.S.getInterpolation(l));
                            f = pm.V1(f15, f, iz8Var.T.getInterpolation(l));
                            f3 = 2.0f;
                            V1 = pm.V1(V1 / 2.0f, V1, l);
                        } else {
                            f3 = 2.0f;
                        }
                        if (g <= 0.0f) {
                            f4 = f15;
                            f5 = f12;
                            f11 = 0.5f;
                        } else {
                            float M3 = pm.M(45.0f);
                            float f22 = V1;
                            float f23 = M3 / f3;
                            f4 = f15;
                            f5 = f12;
                            gz8Var2.n.set(M - f23, f - f23, M + f23, f + f23);
                            canvas.save();
                            canvas.translate(M, f);
                            canvas.rotate(0.0f);
                            float a = gz8Var2.o.a(0.1f) * f22;
                            canvas.scale(a, a);
                            gz8Var2.g.d();
                            gz8Var2.g.b(canvas, gz8Var2.d, g);
                            Paint paint = gz8Var2.j;
                            if (paint != null) {
                                paint.setAlpha((int) (g * 255.0f * 1.0f));
                                float f24 = (-M3) / 2.0f;
                                gz8Var = gz8Var2;
                                f11 = 0.5f;
                                canvas.drawRect(f24, f24, f23, f23, gz8Var2.j);
                            } else {
                                gz8Var = gz8Var2;
                                f11 = 0.5f;
                            }
                            if (gz8Var.l != null) {
                                int M4 = pm.M(24.0f);
                                int i4 = (-M4) / 2;
                                int i5 = M4 / 2;
                                gz8Var.l.setBounds(i4, i4, i5, i5);
                                gz8Var.l.setAlpha((int) (g * 255.0f));
                                gz8Var.l.draw(canvas);
                            }
                            canvas.restore();
                        }
                        i2++;
                        iz8Var = this;
                        f13 = f19;
                        C = f20;
                        f15 = f4;
                        f12 = f5;
                    } else {
                        M = ((f12 * 2.0f) / 3.0f) - (pm.M(6.0f) * f17);
                        f = f20 - pm.M(4.0f);
                    }
                    f2 = 0.0f;
                    if (iz8Var.w) {
                    }
                    float f212 = f2 * 0.2f;
                    if (min3 >= 1.0f - f212) {
                    }
                    if (l < 1.0f) {
                    }
                    if (g <= 0.0f) {
                    }
                    i2++;
                    iz8Var = this;
                    f13 = f19;
                    C = f20;
                    f15 = f4;
                    f12 = f5;
                } else {
                    M = (f12 / 2.0f) - (pm.M(20.0f) * f17);
                    M2 = pm.M(13.0f);
                }
                f = f19 - M2;
                f2 = 1.6f;
                if (iz8Var.w) {
                }
                float f2122 = f2 * 0.2f;
                if (min3 >= 1.0f - f2122) {
                }
                if (l < 1.0f) {
                }
                if (g <= 0.0f) {
                }
                i2++;
                iz8Var = this;
                f13 = f19;
                C = f20;
                f15 = f4;
                f12 = f5;
            }
            canvas.restore();
            return;
        }
        iz8Var.U.clear();
        boolean z2 = !iz8Var.P.isEmpty() && iz8Var.r < 1.0f && iz8Var.s > 0.0f;
        iz8Var.V = z2;
        if (z2) {
            float x2 = iz8Var.e.getX();
            float y2 = iz8Var.e.getY();
            float scaleX2 = iz8Var.e.getScaleX() * iz8Var.e.getWidth();
            float scaleY2 = iz8Var.e.getScaleY() * iz8Var.e.getHeight();
            float O2 = pm.O(96.0f);
            float min4 = Math.min(x2, (iz8Var.getWidth() - O2) / 2.0f);
            float C2 = os2.C(iz8Var.K, O2, 2.0f, y2);
            float max3 = min4 + (Math.max(scaleX2, O2) / 2.0f);
            float max4 = (Math.max(scaleY2, O2) / 2.0f) + C2;
            float f25 = scaleX2 / 2.0f;
            float f26 = x2 + f25;
            float f27 = (scaleY2 / 2.0f) + y2;
            float f28 = pm.p;
            boolean e = a3i.e(131072);
            gy8 gy8Var = iz8Var.W;
            float f29 = 1.0f;
            gy8Var.a = max3 / f28;
            gy8Var.b = max4 / f28;
            gy8Var.c = r17 / f28;
            gy8Var.d = Math.min(1.0d, (((iz8Var.getWidth() / 2.0f) / f28) - 4.0f) / 206.8d);
            gy8 gy8Var2 = iz8Var.W;
            gy8Var2.getClass();
            gy8Var2.e = pm.m / f28;
            gy8Var2.f = iz8Var.getWidth() / f28;
            gy8 gy8Var3 = iz8Var.W;
            gy8Var3.g = iz8Var.J / f28;
            double d10 = 1.0d;
            double d11 = iz8Var.b ? 0.0d : 0.3499999940395355d;
            boolean z3 = true;
            if (gy8Var3.h == d11) {
                f6 = 2.0f;
            } else {
                gy8Var3.h = d11;
                ArrayList arrayList = gy8Var3.m;
                int size = arrayList.size();
                f6 = 2.0f;
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    ((fy8) obj).f = gy8Var3.i * d11;
                }
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            long j = iz8Var.b0;
            if (j != uptimeMillis) {
                if (j == 0) {
                    min = 0.0d;
                    d = 6.283185307179586d;
                } else {
                    d = 6.283185307179586d;
                    min = Math.min(uptimeMillis - j, 100L) / 1000.0d;
                }
                iz8Var.b0 = uptimeMillis;
                xz8 xz8Var = iz8Var.e0;
                int i7 = iz8Var.c;
                d2 = 0.001d;
                long j2 = iz8Var.d;
                if (xz8Var.b > 0) {
                    MediaController x3 = MediaController.x();
                    f7 = f28;
                    bg7 bg7Var = x3.U0;
                    f8 = f25;
                    z77 z77Var = x3.y0;
                    if (bg7Var != null && bg7Var.a == i7 && bg7Var.b == j2 && z77Var != null && !x3.G()) {
                        if (xz8Var.a.tryLock()) {
                            try {
                                if (xz8Var.f == null || Double.isNaN(xz8Var.i)) {
                                    z = false;
                                } else {
                                    z = xz8Var.f.d(((MediaController.x().y0 == null ? -1L : r3.z(r5)) / 1000.0d) - xz8Var.i, xz8Var.v);
                                }
                            } finally {
                                xz8Var.a.unlock();
                            }
                        } else {
                            z = xz8Var.w;
                        }
                        xz8Var.w = z;
                        double d12 = !z ? 1.0d : 0.0d;
                        double d13 = xz8Var.t;
                        exp = ((1.0d - Math.exp((-Math.min(Math.max(min, 0.0d), 0.1d)) / 0.35d)) * (d12 - d13)) + d13;
                        xz8Var.t = exp;
                        if (exp >= 0.001d) {
                            d7 = 0.0d;
                            xz8Var.t = 0.0d;
                        } else if (z) {
                            vz8 vz8Var = xz8Var.u;
                            vz8 vz8Var2 = xz8Var.v;
                            vz8Var.a = vz8Var2.a;
                            vz8Var.b = vz8Var2.b;
                            vz8Var.c = vz8Var2.c;
                            vz8Var.f = vz8Var2.f;
                            int i8 = 0;
                            while (true) {
                                vz8 vz8Var3 = xz8Var.v;
                                if (i8 >= vz8Var3.f) {
                                    break;
                                }
                                vz8 vz8Var4 = xz8Var.u;
                                vz8Var4.d[i8] = vz8Var3.d[i8];
                                vz8Var4.e[i8] = vz8Var3.e[i8];
                                i8++;
                            }
                            d7 = 0.0d;
                            double d14 = iz8Var.e0.w ? 1.0d : d7;
                            double d15 = d / (d14 > d7 ? 0.9d : 0.6d);
                            if (min > d7) {
                                double d16 = iz8Var.i0;
                                d8 = min;
                                double d17 = iz8Var.h0;
                                double d18 = ((((d14 - d17) * (d15 * d15)) - ((d15 * 2.0d) * d16)) * d8) + d16;
                                iz8Var.i0 = d18;
                                double d19 = (d18 * d8) + d17;
                                iz8Var.h0 = d19;
                                if (Math.abs(d19 - d14) < 0.001d && Math.abs(iz8Var.i0) < 0.001d) {
                                    iz8Var.h0 = d14;
                                    iz8Var.i0 = 0.0d;
                                }
                            } else {
                                d8 = min;
                            }
                            d9 = d8;
                            iz8Var.W.h(d9, uptimeMillis / 1000.0d, iz8Var.b, iz8Var.e0);
                            if (e && min > d7) {
                                iz8Var.c0 = (float) ((iz8Var.c0 + d9) % 3600.0d);
                                iz8Var.d0 = (float) (((0.8999999761581421d * d9) + iz8Var.d0) % 3600.0d);
                            }
                            d3 = d9;
                        } else {
                            d7 = 0.0d;
                        }
                        vz8 vz8Var5 = xz8Var.u;
                        vz8Var5.c = d7;
                        vz8Var5.b = d7;
                        vz8Var5.a = d7;
                        vz8Var5.f = 0;
                        if (iz8Var.e0.w) {
                        }
                        double d152 = d / (d14 > d7 ? 0.9d : 0.6d);
                        if (min > d7) {
                        }
                        d9 = d8;
                        iz8Var.W.h(d9, uptimeMillis / 1000.0d, iz8Var.b, iz8Var.e0);
                        if (e) {
                            iz8Var.c0 = (float) ((iz8Var.c0 + d9) % 3600.0d);
                            iz8Var.d0 = (float) (((0.8999999761581421d * d9) + iz8Var.d0) % 3600.0d);
                        }
                        d3 = d9;
                    }
                } else {
                    f7 = f28;
                    f8 = f25;
                }
                z = false;
                xz8Var.w = z;
                if (!z) {
                }
                double d132 = xz8Var.t;
                exp = ((1.0d - Math.exp((-Math.min(Math.max(min, 0.0d), 0.1d)) / 0.35d)) * (d12 - d132)) + d132;
                xz8Var.t = exp;
                if (exp >= 0.001d) {
                }
                vz8 vz8Var52 = xz8Var.u;
                vz8Var52.c = d7;
                vz8Var52.b = d7;
                vz8Var52.a = d7;
                vz8Var52.f = 0;
                if (iz8Var.e0.w) {
                }
                double d1522 = d / (d14 > d7 ? 0.9d : 0.6d);
                if (min > d7) {
                }
                d9 = d8;
                iz8Var.W.h(d9, uptimeMillis / 1000.0d, iz8Var.b, iz8Var.e0);
                if (e) {
                }
                d3 = d9;
            } else {
                f7 = f28;
                f8 = f25;
                d = 6.283185307179586d;
                d2 = 0.001d;
                d3 = 0.0d;
            }
            gy8 gy8Var4 = iz8Var.W;
            float[] fArr = iz8Var.a0;
            double[] dArr = gy8Var4.t;
            f36[] f36VarArr = gy8.y;
            int length = f36VarArr.length;
            double d20 = 0.0d;
            int i9 = 0;
            double d21 = 0.0d;
            while (i9 < length) {
                f36[] f36VarArr2 = f36VarArr;
                f36 f36Var = f36VarArr2[i9];
                int i10 = length;
                int i11 = i9;
                double d22 = gy8Var4.d * f36Var.e * 1.4d;
                int i12 = 0;
                while (i12 < 36) {
                    gy8Var4.f(f36Var, (i12 * d) / 36.0d, dArr);
                    d21 = Math.max(d21, Math.abs(dArr[0] - gy8Var4.a) + d22);
                    d20 = Math.max(d20, Math.abs(dArr[1] - gy8Var4.b) + d22);
                    i12++;
                    f26 = f26;
                }
                f36VarArr = f36VarArr2;
                length = i10;
                i9 = i11 + 1;
            }
            float f30 = f26;
            fArr[0] = (float) d21;
            fArr[1] = (float) d20;
            iz8Var.w0 = max3;
            iz8Var.x0 = max4;
            float[] fArr2 = iz8Var.a0;
            iz8Var.y0 = fArr2[0] * f7;
            iz8Var.z0 = fArr2[1] * f7;
            float l3 = Utilities.l((iz8Var.J - (a.getCurrentActionBarHeight() + pm.m)) / pm.M(50.0f));
            int i13 = 0;
            while (i13 < iz8Var.P.size()) {
                gz8 gz8Var3 = (gz8) iz8Var.P.get(i13);
                fy8 c = iz8Var.W.c(gz8Var3.a);
                gz8Var3.v = c;
                if (c == null) {
                    f10 = l3;
                    i = i13;
                } else {
                    if (d3 <= 0.0d || (hy8Var = gz8Var3.w) == null) {
                        f9 = l3;
                        i = i13;
                    } else {
                        double d23 = c.A;
                        double d24 = c.B;
                        double d25 = c.D;
                        double d26 = c.m;
                        i = i13;
                        boolean[] zArr = hy8Var.l;
                        double[] dArr2 = hy8Var.d;
                        double[] dArr3 = hy8Var.c;
                        double[] dArr4 = hy8Var.f;
                        double[] dArr5 = hy8Var.n;
                        double[] dArr6 = hy8Var.m;
                        double[] dArr7 = hy8Var.b;
                        double[] dArr8 = hy8Var.a;
                        f9 = l3;
                        double min5 = Math.min(Math.max(d3, 0.0d), 0.03333333333333333d);
                        boolean z4 = hy8Var.o;
                        double d27 = hy8Var.p;
                        double d28 = hy8Var.q;
                        hy8Var.o = z3;
                        hy8Var.p = d23;
                        hy8Var.q = d24;
                        if (min5 > 0.0d && z4 && d25 > d10) {
                            double d29 = (d23 - d27) / min5;
                            double d30 = (d24 - d28) / min5;
                            double d31 = hy8Var.r;
                            double d32 = hy8Var.s;
                            double d33 = -min5;
                            double exp2 = d10 - Math.exp(d33 / 0.03d);
                            double d34 = hy8Var.r;
                            hy8Var.r = ((d29 - d34) * exp2) + d34;
                            double d35 = hy8Var.s;
                            hy8Var.s = ((d30 - d35) * exp2) + d35;
                            double exp3 = d10 - Math.exp(d33 / 0.05d);
                            double d36 = hy8Var.t;
                            double d37 = ((((hy8Var.r - d31) / min5) - d36) * exp3) + d36;
                            hy8Var.t = d37;
                            double d38 = hy8Var.u;
                            double d39 = ((((hy8Var.s - d32) / min5) - d38) * exp3) + d38;
                            hy8Var.u = d39;
                            double d40 = 0.9d / d25;
                            double d41 = (-d37) * d40;
                            double d42 = (-d39) * d40;
                            double hypot = ((Math.hypot(d37, d39) / d25) * min5 * 0.08d) + hy8Var.v;
                            double d43 = d10;
                            double min6 = Math.min(hypot, d43);
                            hy8Var.v = min6;
                            hy8Var.v = min6 * Math.exp(d33 / 1.6d);
                            double min7 = Math.min(Math.max(d26, 0.0d), d43);
                            double d44 = (0.18d * min7) + 0.34d;
                            double d45 = 0.0d;
                            int i14 = 0;
                            int i15 = 16;
                            while (i14 < 16) {
                                dArr5[i14] = d45;
                                dArr6[i14] = d45;
                                i14++;
                                d45 = 0.0d;
                            }
                            int i16 = 0;
                            while (i16 < i15) {
                                if (zArr[i16] || min7 < 0.5d) {
                                    int i17 = i16 + 1;
                                    d4 = min7;
                                    while (i17 < 16) {
                                        if (zArr[i17] || d4 < 0.5d) {
                                            double d46 = dArr8[i16] - dArr8[i17];
                                            d5 = d42;
                                            double d47 = dArr7[i16] - dArr7[i17];
                                            d6 = d44;
                                            double max5 = Math.max(Math.hypot(d46, d47), d2);
                                            if (max5 < d6) {
                                                double d48 = ((d6 - max5) / d6) * 2.4d;
                                                double d49 = (d46 / max5) * d48;
                                                dArr6[i16] = dArr6[i16] + d49;
                                                double d50 = (d47 / max5) * d48;
                                                dArr5[i16] = dArr5[i16] + d50;
                                                dArr6[i17] = dArr6[i17] - d49;
                                                dArr5[i17] = dArr5[i17] - d50;
                                            }
                                        } else {
                                            d5 = d42;
                                            d6 = d44;
                                        }
                                        i17++;
                                        d44 = d6;
                                        d42 = d5;
                                        d2 = 0.001d;
                                    }
                                } else {
                                    d4 = min7;
                                }
                                i16++;
                                min7 = d4;
                                d44 = d44;
                                d42 = d42;
                                i15 = 16;
                                d2 = 0.001d;
                            }
                            double d51 = min7;
                            double d52 = d42;
                            int i18 = 0;
                            while (i18 < i15) {
                                double d53 = dArr8[i18];
                                double d54 = dArr7[i18];
                                double hypot2 = Math.hypot(d53, d54);
                                int i19 = i18;
                                double d55 = hy8Var.v;
                                double d56 = (d55 * 0.9d) + 0.08d;
                                double d57 = d55;
                                double d58 = (-d54) * d56;
                                double d59 = d56 * d53;
                                if (d57 > 0.02d) {
                                    double cos = (Math.cos((d54 * 4.0d) - dArr4[i19]) * Math.sin((dArr4[i19] * 3.0d) + (d53 * 5.0d)) * 1.2d * hy8Var.v) + d58;
                                    double cos2 = Math.cos((4.0d * d53) + dArr4[i19]) * 1.2d;
                                    double d60 = hy8Var.v;
                                    d59 = (cos2 * d60) + d59;
                                    d57 = d60;
                                    d58 = cos;
                                }
                                double d61 = 3.0d - (1.8d * d57);
                                double d62 = hy8Var.j[i19];
                                double d63 = dArr3[i19];
                                double d64 = ((d58 - d63) * d61) + (d41 * d62);
                                double d65 = ((1.0d - d57) * d62 * 0.03d) + ((d59 - dArr2[i19]) * d61) + (d52 * d62);
                                double d66 = d64 + dArr6[i19];
                                double d67 = d65 + dArr5[i19];
                                double d68 = (0.06d * d51) + 0.36d;
                                if (hypot2 < d68 && hypot2 > 0.001d) {
                                    double d69 = d68 - hypot2;
                                    d66 = ((d53 / hypot2) * d69 * 6.0d) + d66;
                                    d67 = ((d54 / hypot2) * d69 * 6.0d) + d67;
                                }
                                if (hypot2 > 0.78d) {
                                    double d70 = hypot2 - 0.78d;
                                    d66 -= ((d53 / hypot2) * d70) * 90.0d;
                                    d67 -= ((d54 / hypot2) * d70) * 90.0d;
                                }
                                dArr3[i19] = (d66 * min5) + d63;
                                double d71 = (d67 * min5) + dArr2[i19];
                                dArr2[i19] = d71;
                                double hypot3 = Math.hypot(dArr3[i19], d71);
                                if (hypot3 > 5.0d) {
                                    double d72 = 5.0d / hypot3;
                                    dArr3[i19] = dArr3[i19] * d72;
                                    dArr2[i19] = dArr2[i19] * d72;
                                }
                                dArr8[i19] = (dArr3[i19] * min5) + dArr8[i19];
                                double d73 = (dArr2[i19] * min5) + dArr7[i19];
                                dArr7[i19] = d73;
                                double hypot4 = Math.hypot(dArr8[i19], d73);
                                if (hypot4 > 0.88d) {
                                    double d74 = 0.88d / hypot4;
                                    dArr8[i19] = dArr8[i19] * d74;
                                    dArr7[i19] = dArr7[i19] * d74;
                                }
                                i18 = i19 + 1;
                                i15 = 16;
                            }
                            d10 = 1.0d;
                            d2 = 0.001d;
                        }
                    }
                    float f31 = ((float) c.A) * f7;
                    float f32 = ((float) c.B) * f7;
                    float f33 = (float) c.D;
                    float l4 = Utilities.l((float) c.L);
                    float min8 = (iz8Var.w || l4 >= f29) ? iz8Var.s : Math.min(l4, iz8Var.s);
                    float f34 = c.d * 0.16f;
                    float l5 = min8 >= f29 - f34 ? f29 : Utilities.l(((min8 - 0.32f) + f34) / 0.68f);
                    if (l5 < f29) {
                        f31 = pm.V1(f30, f31, iz8Var.S.getInterpolation(l5));
                        f32 = pm.V1(f27, f32, iz8Var.T.getInterpolation(l5));
                        f33 = pm.V1(f33 / f6, f33, l5);
                    }
                    gz8Var3.p = f31;
                    gz8Var3.q = f32;
                    gz8Var3.r = f33;
                    double d75 = c.C;
                    float f35 = (float) d75;
                    gz8Var3.s = f35;
                    gz8Var3.t = (float) (d75 + (c.F ? 500 : 0));
                    float f36 = f29;
                    f10 = f9;
                    gz8Var3.u = pm.V1(0.75f, f36, (Utilities.i(f35 / 100.0f, f36, -1.0f) + f36) / f6) * of4.g(f36, iz8Var.x, f36 - iz8Var.r, f10);
                    iz8Var.U.add(gz8Var3);
                }
                i13 = i + 1;
                l3 = f10;
                z3 = true;
                f29 = 1.0f;
            }
            Collections.sort(iz8Var.U, new eh7((byte) 19));
            iz8Var.m0 = f30 / f7;
            iz8Var.n0 = f27 / f7;
            iz8Var.o0 = f8 / f7;
            float max6 = (1.0f - iz8Var.x) * ((float) Math.max(iz8Var.h0, 0.0d));
            float l6 = Utilities.l((iz8Var.r - 0.05f) / 0.55f);
            float l7 = Utilities.l((iz8Var.s - 0.0f) / 0.5f);
            iz8Var.j0 = (3.0f - (l7 * f6)) * l7 * l7 * (1.0f - ((3.0f - (l6 * f6)) * (l6 * l6))) * max6;
            IntSupplier intSupplier = iz8Var.g0;
            iz8Var.k0 = (intSupplier == null || intSupplier.getAsInt() == 0) ? 0.0f : iz8Var.j0;
            iz8Var.setAvatarBeat((!e || iz8Var.j0 <= 0.001f) ? 1.0f : (((float) (iz8Var.e0.b(0.0d) * 0.05d)) * iz8Var.j0) + 1.0f);
            iz8Var.s0 = 0;
            for (int i20 = 0; i20 < iz8Var.U.size() && iz8Var.s0 < 16; i20++) {
                gz8 gz8Var4 = (gz8) iz8Var.U.get(i20);
                fy8 fy8Var = gz8Var4.v;
                if (gz8Var4.k != null && fy8Var != null) {
                    int i21 = iz8Var.s0;
                    int i22 = i21 * 7;
                    int i23 = gz8Var4.d;
                    float f37 = ((i23 >> 16) & ws7.d4) / 255.0f;
                    float f38 = ((i23 >> 8) & ws7.d4) / 255.0f;
                    float f39 = (i23 & ws7.d4) / 255.0f;
                    float[] fArr3 = iz8Var.q0;
                    float[] fArr4 = iz8Var.r0;
                    float f40 = gz8Var4.p / f7;
                    fArr4[i22] = f40;
                    fArr3[i22] = f40;
                    int i24 = i22 + 1;
                    float f41 = gz8Var4.q / f7;
                    fArr4[i24] = f41;
                    fArr3[i24] = f41;
                    int i25 = i22 + 2;
                    float f42 = gz8Var4.r;
                    float f43 = gz8Var4.u;
                    fArr3[i25] = f42 * f43;
                    fArr4[i25] = f42;
                    int i26 = i22 + 3;
                    fArr4[i26] = f37;
                    fArr3[i26] = f37;
                    int i27 = i22 + 4;
                    fArr4[i27] = f38;
                    fArr3[i27] = f38;
                    int i28 = i22 + 5;
                    fArr4[i28] = f39;
                    fArr3[i28] = f39;
                    int i29 = i22 + 6;
                    fArr3[i29] = (float) fy8Var.I;
                    fArr4[i29] = (gz8Var4.s > 0.0f ? 1.0f : 0.55f) * f43;
                    iz8Var.s0 = i21 + 1;
                }
            }
        } else {
            iz8Var.b0 = 0L;
            iz8Var.setAvatarBeat(1.0f);
        }
        iz8Var.a(canvas, false);
        ti8 ti8Var = iz8Var.n;
        if (ti8Var != null) {
            ti8Var.invalidate();
        }
    }

    public View getFrontLayer() {
        if (!this.a) {
            return null;
        }
        ti8 ti8Var = this.n;
        if (ti8Var != null) {
            return ti8Var;
        }
        ti8 ti8Var2 = new ti8((byte) 3, getContext(), this);
        this.n = ti8Var2;
        return ti8Var2;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        ti8 ti8Var = this.n;
        if (ti8Var != null) {
            ti8Var.invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        this.b = pm.x0() == 0.0f;
        ws7.f(this.c).b(this, ws7.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gz8 gz8Var = (gz8) obj;
            gz8Var.l.b(this);
            iy8 iy8Var = gz8Var.x;
            if (iy8Var != null) {
                iy8Var.a.b(this);
            }
        }
        c();
        d();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        ws7.f(this.c).n(this, ws7.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gz8 gz8Var = (gz8) obj;
            gz8Var.l.o(this);
            iy8 iy8Var = gz8Var.x;
            if (iy8Var != null) {
                iy8Var.a.o(this);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        gz8 gz8Var;
        gz8 gz8Var2;
        if (this.h && !this.a) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.P;
                if (i >= arrayList.size()) {
                    gz8Var = null;
                    break;
                }
                if (((gz8) arrayList.get(i)).n.contains(x, y)) {
                    gz8Var = (gz8) arrayList.get(i);
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() == 0) {
                this.G0 = gz8Var;
                if (gz8Var != null) {
                    gz8Var.o.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                gz8 gz8Var3 = this.G0;
                if (gz8Var3 != gz8Var && gz8Var3 != null) {
                    gz8Var3.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 1) {
                gz8 gz8Var4 = this.G0;
                if (gz8Var4 != null) {
                    j4h.u(getContext(), "https://t.me/nft/" + gz8Var4.e);
                    this.G0.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 3 && (gz8Var2 = this.G0) != null) {
                gz8Var2.o.c(false);
                this.G0 = null;
            }
            if (this.G0 != null) {
                return true;
            }
        }
        return false;
    }

    public void setActionBarActionMode(float f) {
        this.x = f;
        invalidate();
    }

    public void setActive(boolean z) {
        this.h = z;
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        ti8 ti8Var = this.n;
        if (ti8Var != null) {
            ti8Var.invalidate();
        }
    }

    public void setBubbles(boolean z) {
        this.a = Build.VERSION.SDK_INT >= 33 && oia.o() >= 2 && z;
        d();
    }

    public void setClubColor(IntSupplier intSupplier) {
        this.g0 = intSupplier;
    }

    public void setExpandCoords(float f) {
        this.J = f;
        invalidate();
    }

    public void setExpandProgress(float f) {
        if (this.r != f) {
            this.r = f;
            invalidate();
        }
    }

    public void setLensBackground(hz8 hz8Var) {
        this.t0 = hz8Var;
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.M == f) {
            return;
        }
        this.M = f;
        invalidate();
    }
}
