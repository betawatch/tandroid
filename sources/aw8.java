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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class aw8 extends View implements fq7 {
    public static final float[] H0 = new float[128];
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public float D0;
    public float E0;
    public VelocityTracker F0;
    public yv8 G0;
    public float H;
    public float I;
    public float J;
    public float K;
    public final un L;
    public float M;
    public eva N;
    public final ArrayList O;
    public final ArrayList P;
    public final HashSet Q;
    public int R;
    public final DecelerateInterpolator S;
    public final LinearInterpolator T;
    public final ArrayList U;
    public boolean V;
    public final yu8 W;
    public boolean a;
    public final float[] a0;
    public boolean b;
    public long b0;
    public final int c;
    public float c0;
    public final long d;
    public float d0;
    public final ks5 e;
    public final pw8 e0;
    public final js8 f;
    public boolean f0;
    public IntSupplier g0;
    public boolean h;
    public double h0;
    public double i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public zf8 n;
    public float n0;
    public float o0;
    public Object p0;
    public final float[] q0;
    public float r;
    public final float[] r0;
    public float s;
    public int s0;
    public zv8 t0;
    public ax4 u0;
    public ax4 v0;
    public boolean w;
    public float w0;
    public float x;
    public float x0;
    public float y;
    public float y0;
    public float z0;

    public aw8(Context context, int i, long j, ks5 ks5Var, js8 js8Var) {
        super(context);
        this.a = Build.VERSION.SDK_INT >= 33 && yda.o() >= 2;
        this.h = true;
        this.L = new un(this, 0L, 350L, q33.h);
        this.M = 1.0f;
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new HashSet();
        this.S = new DecelerateInterpolator();
        this.T = new LinearInterpolator();
        this.U = new ArrayList();
        this.W = new yu8();
        this.a0 = new float[2];
        this.e0 = pw8.x;
        this.l0 = 1.0f;
        this.q0 = new float[jq7.w1];
        this.r0 = new float[jq7.w1];
        this.c = i;
        this.d = j;
        this.e = ks5Var;
        this.f = js8Var;
    }

    private void setAvatarBeat(float f) {
        if (this.l0 != f) {
            this.l0 = f;
            js8 js8Var = this.f;
            js8Var.setPivotX(f == 1.0f ? 0.0f : js8Var.getWidth() / 2.0f);
            js8Var.setPivotY(f != 1.0f ? js8Var.getHeight() / 2.0f : 0.0f);
            js8Var.setScaleX(f);
            js8Var.setScaleY(f);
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
        ax4 ax4Var;
        float f;
        ax4 ax4Var2;
        int i;
        boolean z2;
        float f2;
        int i2;
        boolean z3;
        float f3;
        float f4;
        int i3;
        ax4 ax4Var3;
        float f5;
        yv8 yv8Var;
        float f6;
        float f7;
        float f8;
        float A;
        float f9;
        Canvas canvas2;
        double d;
        double d2;
        av8 av8Var;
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
            ax4Var = null;
        } else {
            ks5 ks5Var = this.e;
            ax4 ax4Var4 = z4 ? this.v0 : this.u0;
            if (ax4Var4 == null) {
                ax4Var4 = new ax4();
                if (z4) {
                    this.v0 = ax4Var4;
                } else {
                    this.u0 = ax4Var4;
                }
            }
            Canvas a2 = ax4Var4.a(getWidth(), getHeight());
            ProfileActivity profileActivity = ((br8) this.t0).b;
            RectF rectF = ProfileActivity.o7;
            float[] fArr = profileActivity.v6;
            if (profileActivity.g1 != null) {
                profileActivity.p2(fArr);
                a2.save();
                a2.translate(profileActivity.g1.getX() - fArr[0], profileActivity.g1.getY() - fArr[1]);
                du8 du8Var = profileActivity.g1;
                du8Var.T = true;
                du8Var.draw(a2);
                du8Var.T = false;
                a2.restore();
            }
            if (z4 && ks5Var.getVisibility() == 0 && ks5Var.getAlpha() > 0.0f) {
                a2.save();
                a2.translate(ks5Var.getLeft(), ks5Var.getTop());
                a2.concat(ks5Var.getMatrix());
                ks5Var.draw(a2);
                a2.restore();
            }
            ax4Var4.b();
            ax4Var = ax4Var4;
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
                        gx4 a3 = gx4.a();
                        this.p0 = a3;
                        if (a3 == null) {
                            this.p0 = Boolean.FALSE;
                        }
                    }
                    Object obj = this.p0;
                    gx4 gx4Var = obj instanceof gx4 ? (gx4) obj : null;
                    if (gx4Var != null) {
                        gx4Var.d(this.m0, this.n0, this.o0, f14, this.s0, this.r0);
                        float f15 = pm.p;
                        float f16 = (this.o0 * 1.04f) + 4.0f;
                        canvas3.save();
                        canvas3.scale(f15, f15);
                        float f17 = this.m0;
                        float f18 = this.n0;
                        canvas3.drawRect(f17 - f16, f18 - f16, f17 + f16, f18 + f16, gx4Var.b);
                        canvas3.restore();
                    }
                }
            } else if (this.k0 > 0.001f) {
                if (this.p0 == null) {
                    gx4 a4 = gx4.a();
                    this.p0 = a4;
                    if (a4 == null) {
                        this.p0 = Boolean.FALSE;
                    }
                }
                Object obj2 = this.p0;
                gx4 gx4Var2 = obj2 instanceof gx4 ? (gx4) obj2 : null;
                if (gx4Var2 != null) {
                    int s = eve.s(this.g0.getAsInt(), 1308622847);
                    boolean e = a3i.e(131072);
                    pw8 pw8Var = this.e0;
                    float f19 = (float) pw8Var.t;
                    float f20 = this.m0;
                    float f21 = this.n0;
                    float f22 = this.o0;
                    float f23 = this.k0;
                    if (e) {
                        nw8 nw8Var = pw8Var.u;
                        f = 0.0f;
                        ax4Var2 = ax4Var;
                        float f24 = ((float) nw8Var.a) * f19;
                        f11 = ((float) nw8Var.b) * f19;
                        f10 = f24;
                    } else {
                        f = 0.0f;
                        ax4Var2 = ax4Var;
                        f10 = 0.0f;
                        f11 = 0.0f;
                    }
                    gx4Var2.c(f20, f21, f22, f23, f10, f11, s, this.q0, this.s0);
                    gx4Var2.b(canvas3, getWidth(), this.J, pm.p);
                    i = 0;
                    while (i < this.U.size()) {
                        yv8 yv8Var2 = (yv8) this.U.get(i);
                        if ((yv8Var2.t >= f ? z5 : false) == z4) {
                            aw8 aw8Var = yv8Var2.z;
                            if (yv8Var2.u > f) {
                                float f25 = yv8Var2.r;
                                if (f25 >= 0.5f) {
                                    float f26 = pm.p;
                                    f3 = f12;
                                    float f27 = f25 * f26;
                                    RectF rectF2 = yv8Var2.n;
                                    float f28 = yv8Var2.p;
                                    f2 = f13;
                                    float f29 = yv8Var2.q;
                                    rectF2.set(f28 - f27, f29 - f27, f28 + f27, f29 + f27);
                                    boolean z6 = (yv8Var2.k == null || !canvas3.isHardwareAccelerated()) ? false : z5;
                                    if (!z6 || Build.VERSION.SDK_INT < i4) {
                                        f5 = f25;
                                        i2 = i;
                                        z3 = z5;
                                        yv8Var = yv8Var2;
                                        f6 = f26;
                                        ax4Var3 = ax4Var2;
                                        f7 = 0.5f;
                                        canvas3.save();
                                        canvas3.translate(yv8Var.p, yv8Var.q);
                                        float f30 = f5 / 21.0f;
                                        canvas3.scale(f30, f30);
                                        Paint paint = yv8Var.j;
                                        if (paint != null) {
                                            paint.setAlpha((int) (yv8Var.u * 255.0f));
                                            f4 = 0.0f;
                                            canvas3.drawCircle(0.0f, 0.0f, pm.M(10.0f) + pm.M(21.0f), yv8Var.j);
                                        } else {
                                            f4 = 0.0f;
                                        }
                                        yv8Var.g.d();
                                        yv8Var.g.b(canvas3, eve.q1(0.9f, -1), yv8Var.u);
                                        canvas3.restore();
                                    } else {
                                        xu8 xu8Var = yv8Var2.v;
                                        float f31 = xu8Var == null ? f : (float) xu8Var.m;
                                        if (!yv8Var2.y && (av8Var = yv8Var2.x) != null && (a = av8Var.a()) != null) {
                                            yv8Var2.k.d(a);
                                            yv8Var2.y = z5;
                                        }
                                        bx4 bx4Var = yv8Var2.k;
                                        float[] fArr2 = H0;
                                        zu8 zu8Var = yv8Var2.w;
                                        i2 = i;
                                        double d3 = f25;
                                        z3 = z5;
                                        double d4 = aw8Var.c0;
                                        f5 = f25;
                                        double d5 = f31;
                                        double d6 = aw8Var.W.l;
                                        float f32 = f31;
                                        boolean[] zArr = zu8Var.l;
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
                                                double min2 = Math.min(((Math.sin((zu8Var.i[i5] * d4) + zu8Var.f[i5]) * 0.5d) + 0.5d) * d9 * ((d6 * 0.8d) + d7), d7);
                                                double d10 = ((0.2d * min2) + 0.8d) * zu8Var.e[i5] * d;
                                                if (zArr[i5]) {
                                                    d7 = 1.0d;
                                                    d2 = (2.0d * min) + 1.0d;
                                                } else {
                                                    d7 = 1.0d;
                                                    d2 = 1.0d;
                                                }
                                                double d11 = d10 * d2 * ((0.45d * d6) + d7);
                                                double d12 = ((0.1d * d6) + d7) * d;
                                                double d13 = -((zu8Var.h[i5] * d4) + zu8Var.g[i5]);
                                                int i7 = i6 << 3;
                                                fArr2[i7] = (float) (zu8Var.a[i5] * d12);
                                                fArr2[i7 + 1] = (float) (zu8Var.b[i5] * d12);
                                                fArr2[i7 + 2] = (float) d11;
                                                fArr2[i7 + 3] = (float) Math.cos(d13);
                                                fArr2[i7 + 4] = (float) Math.sin(d13);
                                                fArr2[i7 + 5] = (float) (((0.55d * min2) + 0.35d) * d9);
                                                fArr2[i7 + 6] = (float) (0.4d * min2);
                                                fArr2[i7 + 7] = zu8Var.k[i5] ? f2 : f;
                                                i6++;
                                            }
                                            i5++;
                                            d3 = d;
                                        }
                                        bx4Var.e(i6, fArr2);
                                        yv8Var = yv8Var2;
                                        float l2 = Utilities.l((-yv8Var.s) / 100.0f) * 0.08f;
                                        float l3 = (f2 - (Utilities.l(f32) * 0.45f)) * 1.05f * (xu8Var == null ? f2 : (float) xu8Var.J);
                                        float min3 = (float) Math.min(xu8Var == null ? 0.0d : xu8Var.I, 1.4d);
                                        float f33 = aw8Var.k0;
                                        float z7 = (f33 * 0.25f) + dja.z(f33, 1.3f, f2, min3);
                                        bx4 bx4Var2 = yv8Var.k;
                                        float f34 = aw8Var.c0;
                                        float f35 = aw8Var.d0;
                                        if (xu8Var != null) {
                                            bx4Var2.c(f5, f2 / f26, f34, f35, l3, l2, z7, f32 + f2, (float) xu8Var.p, (float) xu8Var.q, (float) xu8Var.y, (float) xu8Var.z, yv8Var.u);
                                            f2 = 1.0f;
                                        } else {
                                            f2 = f2;
                                            bx4Var2.c(f5, f2 / f26, f34, f35, l3, l2, z7, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, yv8Var.u);
                                        }
                                        if (ax4Var2 != null) {
                                            bx4 bx4Var3 = yv8Var.k;
                                            ax4Var3 = ax4Var2;
                                            RenderNode renderNode = ax4Var3.a;
                                            float f36 = yv8Var.p;
                                            float f37 = yv8Var.q;
                                            if (aw8Var.k0 <= f3) {
                                                A = f;
                                                f7 = 0.5f;
                                                canvas2 = canvas;
                                                f6 = f26;
                                                f9 = f5;
                                            } else {
                                                if (a3i.e(131072)) {
                                                    pw8 pw8Var2 = aw8Var.e0;
                                                    f8 = (float) (pw8Var2.t * pw8Var2.u.b);
                                                } else {
                                                    f8 = f;
                                                }
                                                f7 = 0.5f;
                                                A = dja.A(f8, 0.14f, 0.5f, aw8Var.k0);
                                                f6 = f26;
                                                f9 = f5;
                                                canvas2 = canvas;
                                            }
                                            bx4Var3.b(canvas2, renderNode, f36, f37, f9, f6, A);
                                            canvas3 = canvas2;
                                            f5 = f9;
                                        } else {
                                            canvas3 = canvas;
                                            f6 = f26;
                                            ax4Var3 = ax4Var2;
                                            f7 = 0.5f;
                                        }
                                        canvas3.save();
                                        canvas3.translate(yv8Var.p, yv8Var.q);
                                        canvas3.scale(f6, f6);
                                        bx4 bx4Var4 = yv8Var.k;
                                        float f38 = f;
                                        canvas3.drawCircle(f38, f38, bx4Var4.a + bx4Var4.b, bx4Var4.c);
                                        canvas3.restore();
                                        f4 = 0.0f;
                                    }
                                    if (yv8Var.l != null) {
                                        canvas3.save();
                                        canvas3.translate(yv8Var.p, yv8Var.q);
                                        int i8 = (int) ((26.0f * f27) / 21.0f);
                                        if (z6) {
                                            float f39 = aw8Var.c0;
                                            canvas3.translate(0.07f * f27 * ((float) Math.sin(0.43f * f39)), dja.z((float) Math.sin(f39 * 1.1f), 0.03f, ((float) Math.sin((0.61f * f39) + f2)) * 0.06f, f27));
                                            canvas3.rotate(((float) Math.sin(f39 * f7)) * 5.0f);
                                        }
                                        int i9 = (-i8) / 2;
                                        int i10 = i8 / 2;
                                        yv8Var.l.setBounds(i9, i9, i10, i10);
                                        yv8Var.l.setAlpha((int) (yv8Var.u * 255.0f));
                                        yv8Var.l.draw(canvas3);
                                        canvas3.restore();
                                    }
                                    if (z6) {
                                        i3 = 33;
                                        if (Build.VERSION.SDK_INT >= 33) {
                                            canvas3.save();
                                            canvas3.translate(yv8Var.p, yv8Var.q);
                                            canvas3.scale(f6, f6);
                                            float f40 = f5 * 1.1f;
                                            float f41 = -f40;
                                            canvas3.drawRect(f41, f41, f40, f40, yv8Var.k.d);
                                            canvas.restore();
                                        }
                                    } else {
                                        i3 = 33;
                                    }
                                    z4 = z;
                                    f = f4;
                                    ax4Var2 = ax4Var3;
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
                        ax4Var3 = ax4Var2;
                        z4 = z;
                        f = f4;
                        ax4Var2 = ax4Var3;
                        i4 = i3;
                        f12 = f3;
                        f13 = f2;
                        z5 = z3;
                        i = i2 + 1;
                        canvas3 = canvas;
                    }
                    boolean z8 = z5;
                    canvas.restore();
                    if (z) {
                        if (!a3i.e(131072)) {
                            yu8 yu8Var = this.W;
                            if (yu8Var.n == 0) {
                                double d14 = yu8Var.h;
                                ArrayList arrayList = yu8Var.m;
                                if (d14 != 0.0d) {
                                    z2 = !arrayList.isEmpty();
                                } else {
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    while (i11 < size) {
                                        Object obj3 = arrayList.get(i11);
                                        i11++;
                                        xu8 xu8Var2 = (xu8) obj3;
                                        if (Math.abs(xu8Var2.f) <= 0.001d) {
                                            if (Math.abs(xu8Var2.i) + Math.abs(xu8Var2.h) + Math.abs(xu8Var2.g) <= 0.05d) {
                                                if (Math.abs(xu8Var2.l) + Math.abs(xu8Var2.k) + Math.abs(xu8Var2.j) <= 0.5d && Math.abs(xu8Var2.m) <= 0.001d && Math.abs(xu8Var2.n) <= 0.01d && Math.abs(xu8Var2.L - (!xu8Var2.N ? 1 : 0)) <= 0.001d && Math.abs(xu8Var2.M) <= 0.01d && Math.hypot(xu8Var2.p, xu8Var2.q) <= 0.05d && Math.hypot(xu8Var2.r, xu8Var2.s) <= 0.5d && Double.isNaN(xu8Var2.o) && Math.hypot(xu8Var2.y, xu8Var2.z) <= 0.001d && Math.abs(xu8Var2.G) <= 0.001d) {
                                                }
                                            }
                                        }
                                    }
                                    z2 = false;
                                }
                                if (!z2) {
                                    pw8 pw8Var3 = this.e0;
                                    if (pw8Var3.t <= 0.001d && ((pw8Var3.b <= 0 || !pw8Var3.w) && this.h0 == 0.0d && this.i0 == 0.0d)) {
                                        return;
                                    }
                                }
                            }
                            z2 = z8;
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
        ax4Var2 = ax4Var;
        i = 0;
        while (i < this.U.size()) {
        }
        boolean z82 = z5;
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
        xtb xtbVar;
        boolean z;
        int i;
        ArrayList arrayList;
        int i2;
        int i3;
        int i4;
        int i5;
        yv8 yv8Var;
        yv8 yv8Var2;
        if (!rd7.w1(this.c).r4.d2.f) {
            return;
        }
        this.R = rd7.w1(this.c).r4.b2.f();
        this.O.clear();
        this.O.addAll(this.P);
        this.P.clear();
        this.Q.clear();
        long j = this.d;
        int i6 = this.c;
        if (j >= 0) {
            w8d b2 = rd7.w1(i6).b2(Long.valueOf(this.d));
            if (b2 != null) {
                xtbVar = b2.emoji_status;
            }
            xtbVar = null;
        } else {
            w8d b22 = rd7.w1(i6).b2(Long.valueOf(-this.d));
            if (b22 != null) {
                xtbVar = b22.emoji_status;
            }
            xtbVar = null;
        }
        if (xtbVar instanceof ztb) {
            this.Q.add(Long.valueOf(((ztb) xtbVar).collectible_id));
        }
        int i7 = 0;
        eva D = nva.v(this.c, false).D(this.d, true);
        this.N = D;
        if (D != null) {
            for (int i8 = 0; i8 < this.N.l.size(); i8++) {
                btc btcVar = (btc) this.N.l.get(i8);
                if (!btcVar.unsaved && btcVar.pinned_to_top) {
                    cwc cwcVar = btcVar.gift;
                    if (cwcVar instanceof kxc) {
                        yv8 yv8Var3 = new yv8(this, (kxc) cwcVar);
                        if (!this.Q.contains(Long.valueOf(yv8Var3.a))) {
                            this.P.add(yv8Var3);
                            this.Q.add(Long.valueOf(yv8Var3.a));
                        }
                    }
                }
            }
        }
        if (this.P.size() == this.O.size()) {
            for (int i9 = 0; i9 < this.P.size(); i9++) {
                yv8 yv8Var4 = (yv8) this.P.get(i9);
                yv8 yv8Var5 = (yv8) this.O.get(i9);
                if (yv8Var5 == null) {
                    yv8Var4.getClass();
                } else if (yv8Var5.a == yv8Var4.a) {
                }
            }
            z = false;
            for (i = 0; i < this.P.size(); i++) {
                yv8 yv8Var6 = (yv8) this.P.get(i);
                int i10 = 0;
                while (true) {
                    if (i10 >= this.O.size()) {
                        yv8Var2 = null;
                        break;
                    } else {
                        if (((yv8) this.O.get(i10)).a == yv8Var6.a) {
                            yv8Var2 = (yv8) this.O.get(i10);
                            break;
                        }
                        i10++;
                    }
                }
                if (yv8Var2 != null) {
                    yv8Var6.getClass();
                    yv8Var6.i = yv8Var2.i;
                    yv8Var6.l = yv8Var2.l;
                    yv8Var6.j = yv8Var2.j;
                    yv8Var6.k = yv8Var2.k;
                    yv8Var6.w = yv8Var2.w;
                    yv8Var6.x = yv8Var2.x;
                    yv8Var6.y = yv8Var2.y;
                    yv8Var6.m = yv8Var2.m;
                    yv8Var6.g = yv8Var2.g;
                    yv8Var6.h = yv8Var2.h;
                } else {
                    float M = pm.M(22.5f);
                    int i11 = yv8Var6.d;
                    yv8Var6.i = new RadialGradient(0.0f, 0.0f, M, new int[]{i11, eve.q1(0.0f, i11)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                    Paint paint = new Paint(1);
                    yv8Var6.j = paint;
                    paint.setShader(yv8Var6.i);
                    if (this.a && Build.VERSION.SDK_INT >= 33) {
                        yv8Var6.k = bx4.a(yv8Var6.d);
                        yv8Var6.w = new zu8(yv8Var6.a);
                        dsb dsbVar = yv8Var6.f;
                        if (dsbVar != null) {
                            yv8Var6.x = new av8(this.c, dsbVar);
                            if (isAttachedToWindow()) {
                                yv8Var6.x.a.b(this);
                            }
                        }
                    }
                    dsb dsbVar2 = yv8Var6.b;
                    int i12 = this.c;
                    if (dsbVar2 != null) {
                        yv8Var6.l = en.l(i12, 0, dsbVar2);
                    } else {
                        yv8Var6.l = en.m(i12, yv8Var6.c, null, 0);
                    }
                    un unVar = new un(this, 0L, 320L, (Interpolator) null);
                    yv8Var6.m = unVar;
                    unVar.f(true, 0.0f);
                    if (isAttachedToWindow()) {
                        yv8Var6.l.b(this);
                    }
                }
            }
            arrayList = new ArrayList();
            for (i2 = 0; i2 < this.R; i2 = tm6.i(i2, i2, 1, arrayList)) {
            }
            for (i3 = 0; i3 < this.O.size(); i3++) {
                yv8 yv8Var7 = (yv8) this.O.get(i3);
                int i13 = 0;
                while (true) {
                    if (i13 >= this.P.size()) {
                        yv8Var = null;
                        break;
                    } else {
                        if (((yv8) this.P.get(i13)).a == yv8Var7.a) {
                            yv8Var = (yv8) this.P.get(i13);
                            break;
                        }
                        i13++;
                    }
                }
                if (yv8Var == null) {
                    yv8Var7.l.o(this);
                    yv8Var7.l = null;
                    yv8Var7.i = null;
                    av8 av8Var = yv8Var7.x;
                    if (av8Var != null) {
                        av8Var.a.o(this);
                        yv8Var7.x = null;
                    }
                } else {
                    arrayList.remove(Integer.valueOf(yv8Var7.h));
                }
            }
            if (!arrayList.isEmpty()) {
                yf0 yf0Var = new yf0(arrayList);
                for (int i14 = 0; i14 < this.P.size(); i14++) {
                    yv8 yv8Var8 = (yv8) this.P.get(i14);
                    if (yv8Var8.h == -1) {
                        yv8Var8.h = ((Integer) yf0Var.e()).intValue();
                    }
                }
            }
            if (this.a) {
                int size = this.P.size();
                long[] jArr = new long[size];
                for (int i15 = 0; i15 < size; i15++) {
                    jArr[i15] = ((yv8) this.P.get(i15)).a;
                }
                yu8 yu8Var = this.W;
                ArrayList arrayList2 = yu8Var.m;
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
                    xu8 xu8Var = (xu8) obj;
                    Integer num = (Integer) hashMap.get(Long.valueOf(xu8Var.a));
                    if (num != null) {
                        xu8Var.b = num.intValue();
                        xu8Var.N = false;
                    } else {
                        xu8Var.N = true;
                    }
                }
                int size3 = arrayList2.size();
                xu8 xu8Var2 = null;
                int i18 = 0;
                while (i18 < size3) {
                    Object obj2 = arrayList2.get(i18);
                    i18++;
                    xu8 xu8Var3 = (xu8) obj2;
                    if (!xu8Var3.N && (xu8Var2 == null || xu8Var3.b == 0)) {
                        xu8Var2 = xu8Var3;
                    }
                }
                double d = xu8Var2 != null ? xu8Var2.e : 0.6d;
                int i19 = 0;
                while (i19 < size) {
                    if (((Integer) hashMap.get(Long.valueOf(jArr[i19]))).intValue() == i19 && yu8Var.c(jArr[i19]) == null) {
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
                            xu8 xu8Var4 = (xu8) obj3;
                            if (!xu8Var4.N) {
                                i4 = size;
                                if (xu8Var4.b == i19 - 3) {
                                    d2 = 3.141592653589793d + xu8Var4.e;
                                    break;
                                }
                            } else {
                                i4 = size;
                            }
                            size = i4;
                        }
                        i5 = i19;
                        arrayList2.add(new xu8(jArr[i19], i5, d2, yu8Var.h * yu8Var.i));
                    } else {
                        i4 = size;
                        i5 = i19;
                    }
                    i19 = i5 + 1;
                    size = i4;
                    i7 = 0;
                }
                xu8 xu8Var5 = yu8Var.o;
                if (xu8Var5 != null && xu8Var5.N) {
                    yu8Var.o = null;
                    yu8Var.n = (byte) 0;
                }
                Collections.sort(arrayList2, new pe7((byte) 17));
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
            pw8 pw8Var = this.e0;
            if (z) {
                pw8Var.b++;
                return;
            }
            pw8Var.b = Math.max(0, pw8Var.b - 1);
            if (pw8Var.b == 0) {
                pw8Var.t = 0.0d;
                nw8 nw8Var = pw8Var.u;
                nw8Var.c = 0.0d;
                nw8Var.b = 0.0d;
                nw8Var.a = 0.0d;
                nw8Var.f = 0;
            }
            setAvatarBeat(1.0f);
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.M3 && ((Long) objArr[0]).longValue() == this.d) {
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
        yv8 yv8Var;
        float f6;
        float f7;
        float f8;
        double d;
        double d2;
        double d3;
        float f9;
        int i;
        float f10;
        zu8 zu8Var;
        double d4;
        double d5;
        double d6;
        double min;
        boolean z;
        double exp;
        double d7;
        double d8;
        double d9;
        aw8 aw8Var = this;
        if (!aw8Var.a) {
            float f11 = 0.5f;
            if (aw8Var.P.isEmpty() || aw8Var.r >= 1.0f || aw8Var.s <= 0.0f) {
                return;
            }
            float x = aw8Var.e.getX();
            float y = aw8Var.e.getY();
            float scaleX = aw8Var.e.getScaleX() * aw8Var.e.getWidth();
            float scaleY = aw8Var.e.getScaleY() * aw8Var.e.getHeight();
            float O = pm.O(96.0f);
            float min2 = Math.min(x, (aw8Var.getWidth() - O) / 2.0f);
            float C = sr2.C(aw8Var.K, O, 2.0f, y);
            float max = Math.max(scaleX, O);
            float max2 = Math.max(scaleY, O);
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, aw8Var.getWidth(), aw8Var.J);
            float f12 = (max / 2.0f) + min2;
            float f13 = (max2 / 2.0f) + C;
            float f14 = (scaleX / 2.0f) + x;
            float f15 = (scaleY / 2.0f) + y;
            float f16 = aw8Var.J;
            float f17 = f16 / aw8Var.K;
            float l2 = Utilities.l((f16 - (a.getCurrentActionBarHeight() + pm.m)) / pm.M(50.0f));
            int i2 = 0;
            while (i2 < aw8Var.P.size()) {
                yv8 yv8Var2 = (yv8) aw8Var.P.get(i2);
                float f18 = yv8Var2.m.f(false, 1.0f);
                float V1 = pm.V1(f11, 1.0f, f18);
                float f19 = f13;
                float g = vd4.g(1.0f, aw8Var.x, (1.0f - aw8Var.r) * f18, l2);
                int i3 = yv8Var2.h;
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
                        float min3 = (!aw8Var.w || f18 >= 1.0f) ? aw8Var.s : Math.min(f18, aw8Var.s);
                        float f21 = f2 * 0.2f;
                        l = min3 >= 1.0f - f21 ? 1.0f : Utilities.l(((min3 - 0.32000002f) + f21) / 0.67999995f);
                        if (l < 1.0f) {
                            M = pm.V1(f14, M, aw8Var.S.getInterpolation(l));
                            f = pm.V1(f15, f, aw8Var.T.getInterpolation(l));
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
                            yv8Var2.n.set(M - f23, f - f23, M + f23, f + f23);
                            canvas.save();
                            canvas.translate(M, f);
                            canvas.rotate(0.0f);
                            float a = yv8Var2.o.a(0.1f) * f22;
                            canvas.scale(a, a);
                            yv8Var2.g.d();
                            yv8Var2.g.b(canvas, yv8Var2.d, g);
                            Paint paint = yv8Var2.j;
                            if (paint != null) {
                                paint.setAlpha((int) (g * 255.0f * 1.0f));
                                float f24 = (-M3) / 2.0f;
                                yv8Var = yv8Var2;
                                f11 = 0.5f;
                                canvas.drawRect(f24, f24, f23, f23, yv8Var2.j);
                            } else {
                                yv8Var = yv8Var2;
                                f11 = 0.5f;
                            }
                            if (yv8Var.l != null) {
                                int M4 = pm.M(24.0f);
                                int i4 = (-M4) / 2;
                                int i5 = M4 / 2;
                                yv8Var.l.setBounds(i4, i4, i5, i5);
                                yv8Var.l.setAlpha((int) (g * 255.0f));
                                yv8Var.l.draw(canvas);
                            }
                            canvas.restore();
                        }
                        i2++;
                        aw8Var = this;
                        f13 = f19;
                        C = f20;
                        f15 = f4;
                        f12 = f5;
                    } else {
                        M = ((f12 * 2.0f) / 3.0f) - (pm.M(6.0f) * f17);
                        f = f20 - pm.M(4.0f);
                    }
                    f2 = 0.0f;
                    if (aw8Var.w) {
                    }
                    float f212 = f2 * 0.2f;
                    if (min3 >= 1.0f - f212) {
                    }
                    if (l < 1.0f) {
                    }
                    if (g <= 0.0f) {
                    }
                    i2++;
                    aw8Var = this;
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
                if (aw8Var.w) {
                }
                float f2122 = f2 * 0.2f;
                if (min3 >= 1.0f - f2122) {
                }
                if (l < 1.0f) {
                }
                if (g <= 0.0f) {
                }
                i2++;
                aw8Var = this;
                f13 = f19;
                C = f20;
                f15 = f4;
                f12 = f5;
            }
            canvas.restore();
            return;
        }
        aw8Var.U.clear();
        boolean z2 = !aw8Var.P.isEmpty() && aw8Var.r < 1.0f && aw8Var.s > 0.0f;
        aw8Var.V = z2;
        if (z2) {
            float x2 = aw8Var.e.getX();
            float y2 = aw8Var.e.getY();
            float scaleX2 = aw8Var.e.getScaleX() * aw8Var.e.getWidth();
            float scaleY2 = aw8Var.e.getScaleY() * aw8Var.e.getHeight();
            float O2 = pm.O(96.0f);
            float min4 = Math.min(x2, (aw8Var.getWidth() - O2) / 2.0f);
            float C2 = sr2.C(aw8Var.K, O2, 2.0f, y2);
            float max3 = min4 + (Math.max(scaleX2, O2) / 2.0f);
            float max4 = (Math.max(scaleY2, O2) / 2.0f) + C2;
            float f25 = scaleX2 / 2.0f;
            float f26 = x2 + f25;
            float f27 = (scaleY2 / 2.0f) + y2;
            float f28 = pm.p;
            boolean e = a3i.e(131072);
            yu8 yu8Var = aw8Var.W;
            float f29 = 1.0f;
            yu8Var.a = max3 / f28;
            yu8Var.b = max4 / f28;
            yu8Var.c = r17 / f28;
            yu8Var.d = Math.min(1.0d, (((aw8Var.getWidth() / 2.0f) / f28) - 4.0f) / 206.8d);
            yu8 yu8Var2 = aw8Var.W;
            yu8Var2.getClass();
            yu8Var2.e = pm.m / f28;
            yu8Var2.f = aw8Var.getWidth() / f28;
            yu8 yu8Var3 = aw8Var.W;
            yu8Var3.g = aw8Var.J / f28;
            double d10 = 1.0d;
            double d11 = aw8Var.b ? 0.0d : 0.3499999940395355d;
            boolean z3 = true;
            if (yu8Var3.h == d11) {
                f6 = 2.0f;
            } else {
                yu8Var3.h = d11;
                ArrayList arrayList = yu8Var3.m;
                int size = arrayList.size();
                f6 = 2.0f;
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    ((xu8) obj).f = yu8Var3.i * d11;
                }
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            long j = aw8Var.b0;
            if (j != uptimeMillis) {
                if (j == 0) {
                    min = 0.0d;
                    d = 6.283185307179586d;
                } else {
                    d = 6.283185307179586d;
                    min = Math.min(uptimeMillis - j, 100L) / 1000.0d;
                }
                aw8Var.b0 = uptimeMillis;
                pw8 pw8Var = aw8Var.e0;
                int i7 = aw8Var.c;
                d2 = 0.001d;
                long j2 = aw8Var.d;
                if (pw8Var.b > 0) {
                    MediaController x3 = MediaController.x();
                    f7 = f28;
                    md7 md7Var = x3.U0;
                    f8 = f25;
                    n57 n57Var = x3.y0;
                    if (md7Var != null && md7Var.a == i7 && md7Var.b == j2 && n57Var != null && !x3.G()) {
                        if (pw8Var.a.tryLock()) {
                            try {
                                if (pw8Var.f == null || Double.isNaN(pw8Var.i)) {
                                    z = false;
                                } else {
                                    z = pw8Var.f.d(((MediaController.x().y0 == null ? -1L : r3.z(r5)) / 1000.0d) - pw8Var.i, pw8Var.v);
                                }
                            } finally {
                                pw8Var.a.unlock();
                            }
                        } else {
                            z = pw8Var.w;
                        }
                        pw8Var.w = z;
                        double d12 = !z ? 1.0d : 0.0d;
                        double d13 = pw8Var.t;
                        exp = ((1.0d - Math.exp((-Math.min(Math.max(min, 0.0d), 0.1d)) / 0.35d)) * (d12 - d13)) + d13;
                        pw8Var.t = exp;
                        if (exp >= 0.001d) {
                            d7 = 0.0d;
                            pw8Var.t = 0.0d;
                        } else if (z) {
                            nw8 nw8Var = pw8Var.u;
                            nw8 nw8Var2 = pw8Var.v;
                            nw8Var.a = nw8Var2.a;
                            nw8Var.b = nw8Var2.b;
                            nw8Var.c = nw8Var2.c;
                            nw8Var.f = nw8Var2.f;
                            int i8 = 0;
                            while (true) {
                                nw8 nw8Var3 = pw8Var.v;
                                if (i8 >= nw8Var3.f) {
                                    break;
                                }
                                nw8 nw8Var4 = pw8Var.u;
                                nw8Var4.d[i8] = nw8Var3.d[i8];
                                nw8Var4.e[i8] = nw8Var3.e[i8];
                                i8++;
                            }
                            d7 = 0.0d;
                            double d14 = aw8Var.e0.w ? 1.0d : d7;
                            double d15 = d / (d14 > d7 ? 0.9d : 0.6d);
                            if (min > d7) {
                                double d16 = aw8Var.i0;
                                d8 = min;
                                double d17 = aw8Var.h0;
                                double d18 = ((((d14 - d17) * (d15 * d15)) - ((d15 * 2.0d) * d16)) * d8) + d16;
                                aw8Var.i0 = d18;
                                double d19 = (d18 * d8) + d17;
                                aw8Var.h0 = d19;
                                if (Math.abs(d19 - d14) < 0.001d && Math.abs(aw8Var.i0) < 0.001d) {
                                    aw8Var.h0 = d14;
                                    aw8Var.i0 = 0.0d;
                                }
                            } else {
                                d8 = min;
                            }
                            d9 = d8;
                            aw8Var.W.h(d9, uptimeMillis / 1000.0d, aw8Var.b, aw8Var.e0);
                            if (e && min > d7) {
                                aw8Var.c0 = (float) ((aw8Var.c0 + d9) % 3600.0d);
                                aw8Var.d0 = (float) (((0.8999999761581421d * d9) + aw8Var.d0) % 3600.0d);
                            }
                            d3 = d9;
                        } else {
                            d7 = 0.0d;
                        }
                        nw8 nw8Var5 = pw8Var.u;
                        nw8Var5.c = d7;
                        nw8Var5.b = d7;
                        nw8Var5.a = d7;
                        nw8Var5.f = 0;
                        if (aw8Var.e0.w) {
                        }
                        double d152 = d / (d14 > d7 ? 0.9d : 0.6d);
                        if (min > d7) {
                        }
                        d9 = d8;
                        aw8Var.W.h(d9, uptimeMillis / 1000.0d, aw8Var.b, aw8Var.e0);
                        if (e) {
                            aw8Var.c0 = (float) ((aw8Var.c0 + d9) % 3600.0d);
                            aw8Var.d0 = (float) (((0.8999999761581421d * d9) + aw8Var.d0) % 3600.0d);
                        }
                        d3 = d9;
                    }
                } else {
                    f7 = f28;
                    f8 = f25;
                }
                z = false;
                pw8Var.w = z;
                if (!z) {
                }
                double d132 = pw8Var.t;
                exp = ((1.0d - Math.exp((-Math.min(Math.max(min, 0.0d), 0.1d)) / 0.35d)) * (d12 - d132)) + d132;
                pw8Var.t = exp;
                if (exp >= 0.001d) {
                }
                nw8 nw8Var52 = pw8Var.u;
                nw8Var52.c = d7;
                nw8Var52.b = d7;
                nw8Var52.a = d7;
                nw8Var52.f = 0;
                if (aw8Var.e0.w) {
                }
                double d1522 = d / (d14 > d7 ? 0.9d : 0.6d);
                if (min > d7) {
                }
                d9 = d8;
                aw8Var.W.h(d9, uptimeMillis / 1000.0d, aw8Var.b, aw8Var.e0);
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
            yu8 yu8Var4 = aw8Var.W;
            float[] fArr = aw8Var.a0;
            double[] dArr = yu8Var4.t;
            b16[] b16VarArr = yu8.y;
            int length = b16VarArr.length;
            double d20 = 0.0d;
            int i9 = 0;
            double d21 = 0.0d;
            while (i9 < length) {
                b16[] b16VarArr2 = b16VarArr;
                b16 b16Var = b16VarArr2[i9];
                int i10 = length;
                int i11 = i9;
                double d22 = yu8Var4.d * b16Var.e * 1.4d;
                int i12 = 0;
                while (i12 < 36) {
                    yu8Var4.f(b16Var, (i12 * d) / 36.0d, dArr);
                    d21 = Math.max(d21, Math.abs(dArr[0] - yu8Var4.a) + d22);
                    d20 = Math.max(d20, Math.abs(dArr[1] - yu8Var4.b) + d22);
                    i12++;
                    f26 = f26;
                }
                b16VarArr = b16VarArr2;
                length = i10;
                i9 = i11 + 1;
            }
            float f30 = f26;
            fArr[0] = (float) d21;
            fArr[1] = (float) d20;
            aw8Var.w0 = max3;
            aw8Var.x0 = max4;
            float[] fArr2 = aw8Var.a0;
            aw8Var.y0 = fArr2[0] * f7;
            aw8Var.z0 = fArr2[1] * f7;
            float l3 = Utilities.l((aw8Var.J - (a.getCurrentActionBarHeight() + pm.m)) / pm.M(50.0f));
            int i13 = 0;
            while (i13 < aw8Var.P.size()) {
                yv8 yv8Var3 = (yv8) aw8Var.P.get(i13);
                xu8 c = aw8Var.W.c(yv8Var3.a);
                yv8Var3.v = c;
                if (c == null) {
                    f10 = l3;
                    i = i13;
                } else {
                    if (d3 <= 0.0d || (zu8Var = yv8Var3.w) == null) {
                        f9 = l3;
                        i = i13;
                    } else {
                        double d23 = c.A;
                        double d24 = c.B;
                        double d25 = c.D;
                        double d26 = c.m;
                        i = i13;
                        boolean[] zArr = zu8Var.l;
                        double[] dArr2 = zu8Var.d;
                        double[] dArr3 = zu8Var.c;
                        double[] dArr4 = zu8Var.f;
                        double[] dArr5 = zu8Var.n;
                        double[] dArr6 = zu8Var.m;
                        double[] dArr7 = zu8Var.b;
                        double[] dArr8 = zu8Var.a;
                        f9 = l3;
                        double min5 = Math.min(Math.max(d3, 0.0d), 0.03333333333333333d);
                        boolean z4 = zu8Var.o;
                        double d27 = zu8Var.p;
                        double d28 = zu8Var.q;
                        zu8Var.o = z3;
                        zu8Var.p = d23;
                        zu8Var.q = d24;
                        if (min5 > 0.0d && z4 && d25 > d10) {
                            double d29 = (d23 - d27) / min5;
                            double d30 = (d24 - d28) / min5;
                            double d31 = zu8Var.r;
                            double d32 = zu8Var.s;
                            double d33 = -min5;
                            double exp2 = d10 - Math.exp(d33 / 0.03d);
                            double d34 = zu8Var.r;
                            zu8Var.r = ((d29 - d34) * exp2) + d34;
                            double d35 = zu8Var.s;
                            zu8Var.s = ((d30 - d35) * exp2) + d35;
                            double exp3 = d10 - Math.exp(d33 / 0.05d);
                            double d36 = zu8Var.t;
                            double d37 = ((((zu8Var.r - d31) / min5) - d36) * exp3) + d36;
                            zu8Var.t = d37;
                            double d38 = zu8Var.u;
                            double d39 = ((((zu8Var.s - d32) / min5) - d38) * exp3) + d38;
                            zu8Var.u = d39;
                            double d40 = 0.9d / d25;
                            double d41 = (-d37) * d40;
                            double d42 = (-d39) * d40;
                            double hypot = ((Math.hypot(d37, d39) / d25) * min5 * 0.08d) + zu8Var.v;
                            double d43 = d10;
                            double min6 = Math.min(hypot, d43);
                            zu8Var.v = min6;
                            zu8Var.v = min6 * Math.exp(d33 / 1.6d);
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
                                double d55 = zu8Var.v;
                                double d56 = (d55 * 0.9d) + 0.08d;
                                double d57 = d55;
                                double d58 = (-d54) * d56;
                                double d59 = d56 * d53;
                                if (d57 > 0.02d) {
                                    double cos = (Math.cos((d54 * 4.0d) - dArr4[i19]) * Math.sin((dArr4[i19] * 3.0d) + (d53 * 5.0d)) * 1.2d * zu8Var.v) + d58;
                                    double cos2 = Math.cos((4.0d * d53) + dArr4[i19]) * 1.2d;
                                    double d60 = zu8Var.v;
                                    d59 = (cos2 * d60) + d59;
                                    d57 = d60;
                                    d58 = cos;
                                }
                                double d61 = 3.0d - (1.8d * d57);
                                double d62 = zu8Var.j[i19];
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
                    float min8 = (aw8Var.w || l4 >= f29) ? aw8Var.s : Math.min(l4, aw8Var.s);
                    float f34 = c.d * 0.16f;
                    float l5 = min8 >= f29 - f34 ? f29 : Utilities.l(((min8 - 0.32f) + f34) / 0.68f);
                    if (l5 < f29) {
                        f31 = pm.V1(f30, f31, aw8Var.S.getInterpolation(l5));
                        f32 = pm.V1(f27, f32, aw8Var.T.getInterpolation(l5));
                        f33 = pm.V1(f33 / f6, f33, l5);
                    }
                    yv8Var3.p = f31;
                    yv8Var3.q = f32;
                    yv8Var3.r = f33;
                    double d75 = c.C;
                    float f35 = (float) d75;
                    yv8Var3.s = f35;
                    yv8Var3.t = (float) (d75 + (c.F ? 500 : 0));
                    float f36 = f29;
                    f10 = f9;
                    yv8Var3.u = pm.V1(0.75f, f36, (Utilities.i(f35 / 100.0f, f36, -1.0f) + f36) / f6) * vd4.g(f36, aw8Var.x, f36 - aw8Var.r, f10);
                    aw8Var.U.add(yv8Var3);
                }
                i13 = i + 1;
                l3 = f10;
                z3 = true;
                f29 = 1.0f;
            }
            Collections.sort(aw8Var.U, new pe7((byte) 19));
            aw8Var.m0 = f30 / f7;
            aw8Var.n0 = f27 / f7;
            aw8Var.o0 = f8 / f7;
            float max6 = (1.0f - aw8Var.x) * ((float) Math.max(aw8Var.h0, 0.0d));
            float l6 = Utilities.l((aw8Var.r - 0.05f) / 0.55f);
            float l7 = Utilities.l((aw8Var.s - 0.0f) / 0.5f);
            aw8Var.j0 = (3.0f - (l7 * f6)) * l7 * l7 * (1.0f - ((3.0f - (l6 * f6)) * (l6 * l6))) * max6;
            IntSupplier intSupplier = aw8Var.g0;
            aw8Var.k0 = (intSupplier == null || intSupplier.getAsInt() == 0) ? 0.0f : aw8Var.j0;
            aw8Var.setAvatarBeat((!e || aw8Var.j0 <= 0.001f) ? 1.0f : (((float) (aw8Var.e0.b(0.0d) * 0.05d)) * aw8Var.j0) + 1.0f);
            aw8Var.s0 = 0;
            for (int i20 = 0; i20 < aw8Var.U.size() && aw8Var.s0 < 16; i20++) {
                yv8 yv8Var4 = (yv8) aw8Var.U.get(i20);
                xu8 xu8Var = yv8Var4.v;
                if (yv8Var4.k != null && xu8Var != null) {
                    int i21 = aw8Var.s0;
                    int i22 = i21 * 7;
                    int i23 = yv8Var4.d;
                    float f37 = ((i23 >> 16) & jq7.d4) / 255.0f;
                    float f38 = ((i23 >> 8) & jq7.d4) / 255.0f;
                    float f39 = (i23 & jq7.d4) / 255.0f;
                    float[] fArr3 = aw8Var.q0;
                    float[] fArr4 = aw8Var.r0;
                    float f40 = yv8Var4.p / f7;
                    fArr4[i22] = f40;
                    fArr3[i22] = f40;
                    int i24 = i22 + 1;
                    float f41 = yv8Var4.q / f7;
                    fArr4[i24] = f41;
                    fArr3[i24] = f41;
                    int i25 = i22 + 2;
                    float f42 = yv8Var4.r;
                    float f43 = yv8Var4.u;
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
                    fArr3[i29] = (float) xu8Var.I;
                    fArr4[i29] = (yv8Var4.s > 0.0f ? 1.0f : 0.55f) * f43;
                    aw8Var.s0 = i21 + 1;
                }
            }
        } else {
            aw8Var.b0 = 0L;
            aw8Var.setAvatarBeat(1.0f);
        }
        aw8Var.a(canvas, false);
        zf8 zf8Var = aw8Var.n;
        if (zf8Var != null) {
            zf8Var.invalidate();
        }
    }

    public View getFrontLayer() {
        if (!this.a) {
            return null;
        }
        zf8 zf8Var = this.n;
        if (zf8Var != null) {
            return zf8Var;
        }
        zf8 zf8Var2 = new zf8((byte) 4, getContext(), this);
        this.n = zf8Var2;
        return zf8Var2;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        zf8 zf8Var = this.n;
        if (zf8Var != null) {
            zf8Var.invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        this.b = pm.x0() == 0.0f;
        jq7.f(this.c).b(this, jq7.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yv8 yv8Var = (yv8) obj;
            yv8Var.l.b(this);
            av8 av8Var = yv8Var.x;
            if (av8Var != null) {
                av8Var.a.b(this);
            }
        }
        c();
        d();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        jq7.f(this.c).n(this, jq7.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yv8 yv8Var = (yv8) obj;
            yv8Var.l.o(this);
            av8 av8Var = yv8Var.x;
            if (av8Var != null) {
                av8Var.a.o(this);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yv8 yv8Var;
        yv8 yv8Var2;
        if (this.h && !this.a) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.P;
                if (i >= arrayList.size()) {
                    yv8Var = null;
                    break;
                }
                if (((yv8) arrayList.get(i)).n.contains(x, y)) {
                    yv8Var = (yv8) arrayList.get(i);
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() == 0) {
                this.G0 = yv8Var;
                if (yv8Var != null) {
                    yv8Var.o.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                yv8 yv8Var3 = this.G0;
                if (yv8Var3 != yv8Var && yv8Var3 != null) {
                    yv8Var3.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 1) {
                yv8 yv8Var4 = this.G0;
                if (yv8Var4 != null) {
                    i4h.u(getContext(), "https://t.me/nft/" + yv8Var4.e);
                    this.G0.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 3 && (yv8Var2 = this.G0) != null) {
                yv8Var2.o.c(false);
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
        zf8 zf8Var = this.n;
        if (zf8Var != null) {
            zf8Var.invalidate();
        }
    }

    public void setBubbles(boolean z) {
        this.a = Build.VERSION.SDK_INT >= 33 && yda.o() >= 2 && z;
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

    public void setLensBackground(zv8 zv8Var) {
        this.t0 = zv8Var;
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.M == f) {
            return;
        }
        this.M = f;
        invalidate();
    }
}
