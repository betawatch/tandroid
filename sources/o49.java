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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class o49 extends View implements ax7 {
    public static final float[] H0 = new float[128];
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public float D0;
    public float E0;
    public VelocityTracker F0;
    public m49 G0;
    public float H;
    public float I;
    public float J;
    public float K;
    public final sn L;
    public float M;
    public y6b N;
    public final ArrayList O;
    public final ArrayList P;
    public final HashSet Q;
    public int R;
    public final DecelerateInterpolator S;
    public final LinearInterpolator T;
    public final ArrayList U;
    public boolean V;
    public final l39 W;
    public boolean a;
    public final float[] a0;
    public boolean b;
    public long b0;
    public final int c;
    public float c0;
    public final long d;
    public float d0;
    public final tx5 e;
    public final d59 e0;
    public final p09 f;
    public boolean f0;
    public IntSupplier g0;
    public boolean h;
    public double h0;
    public double i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public vv8 n;
    public float n0;
    public float o0;
    public Object p0;
    public final float[] q0;
    public float r;
    public final float[] r0;
    public float s;
    public int s0;
    public n49 t0;
    public k15 u0;
    public k15 v0;
    public boolean w;
    public float w0;
    public float x;
    public float x0;
    public float y;
    public float y0;
    public float z0;

    public o49(Context context, int i, long j, tx5 tx5Var, p09 p09Var) {
        super(context);
        this.a = Build.VERSION.SDK_INT >= 33 && apa.o() >= 2;
        this.h = true;
        this.L = new sn(this, 0L, 350L, i63.h);
        this.M = 1.0f;
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new HashSet();
        this.S = new DecelerateInterpolator();
        this.T = new LinearInterpolator();
        this.U = new ArrayList();
        this.W = new l39();
        this.a0 = new float[2];
        this.e0 = d59.x;
        this.l0 = 1.0f;
        this.q0 = new float[ex7.w1];
        this.r0 = new float[ex7.w1];
        this.c = i;
        this.d = j;
        this.e = tx5Var;
        this.f = p09Var;
    }

    private void setAvatarBeat(float f) {
        if (this.l0 != f) {
            this.l0 = f;
            p09 p09Var = this.f;
            p09Var.setPivotX(f == 1.0f ? 0.0f : p09Var.getWidth() / 2.0f);
            p09Var.setPivotY(f != 1.0f ? p09Var.getHeight() / 2.0f : 0.0f);
            p09Var.setScaleX(f);
            p09Var.setScaleY(f);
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
        k15 k15Var;
        float f;
        k15 k15Var2;
        int i;
        boolean z2;
        float f2;
        int i2;
        boolean z3;
        float f3;
        float f4;
        int i3;
        k15 k15Var3;
        float f5;
        m49 m49Var;
        float f6;
        float f7;
        float f8;
        float B;
        float f9;
        Canvas canvas2;
        double d;
        double d2;
        n39 n39Var;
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
            k15Var = null;
        } else {
            tx5 tx5Var = this.e;
            k15 k15Var4 = z4 ? this.v0 : this.u0;
            if (k15Var4 == null) {
                k15Var4 = new k15();
                if (z4) {
                    this.v0 = k15Var4;
                } else {
                    this.u0 = k15Var4;
                }
            }
            Canvas a2 = k15Var4.a(getWidth(), getHeight());
            ProfileActivity profileActivity = ((ez8) this.t0).b;
            RectF rectF = ProfileActivity.o7;
            float[] fArr = profileActivity.v6;
            if (profileActivity.g1 != null) {
                profileActivity.p2(fArr);
                a2.save();
                a2.translate(profileActivity.g1.getX() - fArr[0], profileActivity.g1.getY() - fArr[1]);
                m29 m29Var = profileActivity.g1;
                m29Var.T = true;
                m29Var.draw(a2);
                m29Var.T = false;
                a2.restore();
            }
            if (z4 && tx5Var.getVisibility() == 0 && tx5Var.getAlpha() > 0.0f) {
                a2.save();
                a2.translate(tx5Var.getLeft(), tx5Var.getTop());
                a2.concat(tx5Var.getMatrix());
                tx5Var.draw(a2);
                a2.restore();
            }
            k15Var4.b();
            k15Var = k15Var4;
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
                        r15 a3 = r15.a();
                        this.p0 = a3;
                        if (a3 == null) {
                            this.p0 = Boolean.FALSE;
                        }
                    }
                    Object obj = this.p0;
                    r15 r15Var = obj instanceof r15 ? (r15) obj : null;
                    if (r15Var != null) {
                        r15Var.d(this.m0, this.n0, this.o0, f14, this.s0, this.r0);
                        float f15 = nm.p;
                        float f16 = (this.o0 * 1.04f) + 4.0f;
                        canvas3.save();
                        canvas3.scale(f15, f15);
                        float f17 = this.m0;
                        float f18 = this.n0;
                        canvas3.drawRect(f17 - f16, f18 - f16, f17 + f16, f18 + f16, r15Var.b);
                        canvas3.restore();
                    }
                }
            } else if (this.k0 > 0.001f) {
                if (this.p0 == null) {
                    r15 a4 = r15.a();
                    this.p0 = a4;
                    if (a4 == null) {
                        this.p0 = Boolean.FALSE;
                    }
                }
                Object obj2 = this.p0;
                r15 r15Var2 = obj2 instanceof r15 ? (r15) obj2 : null;
                if (r15Var2 != null) {
                    int s = yle.s(this.g0.getAsInt(), 1308622847);
                    boolean e = tuh.e(131072);
                    d59 d59Var = this.e0;
                    float f19 = (float) d59Var.t;
                    float f20 = this.m0;
                    float f21 = this.n0;
                    float f22 = this.o0;
                    float f23 = this.k0;
                    if (e) {
                        b59 b59Var = d59Var.u;
                        f = 0.0f;
                        k15Var2 = k15Var;
                        float f24 = ((float) b59Var.a) * f19;
                        f11 = ((float) b59Var.b) * f19;
                        f10 = f24;
                    } else {
                        f = 0.0f;
                        k15Var2 = k15Var;
                        f10 = 0.0f;
                        f11 = 0.0f;
                    }
                    r15Var2.c(f20, f21, f22, f23, f10, f11, s, this.q0, this.s0);
                    r15Var2.b(canvas3, getWidth(), this.J, nm.p);
                    i = 0;
                    while (i < this.U.size()) {
                        m49 m49Var2 = (m49) this.U.get(i);
                        if ((m49Var2.t >= f ? z5 : false) == z4) {
                            o49 o49Var = m49Var2.z;
                            if (m49Var2.u > f) {
                                float f25 = m49Var2.r;
                                if (f25 >= 0.5f) {
                                    float f26 = nm.p;
                                    f3 = f12;
                                    float f27 = f25 * f26;
                                    RectF rectF2 = m49Var2.n;
                                    float f28 = m49Var2.p;
                                    f2 = f13;
                                    float f29 = m49Var2.q;
                                    rectF2.set(f28 - f27, f29 - f27, f28 + f27, f29 + f27);
                                    boolean z6 = (m49Var2.k == null || !canvas3.isHardwareAccelerated()) ? false : z5;
                                    if (!z6 || Build.VERSION.SDK_INT < i4) {
                                        f5 = f25;
                                        i2 = i;
                                        z3 = z5;
                                        m49Var = m49Var2;
                                        f6 = f26;
                                        k15Var3 = k15Var2;
                                        f7 = 0.5f;
                                        canvas3.save();
                                        canvas3.translate(m49Var.p, m49Var.q);
                                        float f30 = f5 / 21.0f;
                                        canvas3.scale(f30, f30);
                                        Paint paint = m49Var.j;
                                        if (paint != null) {
                                            paint.setAlpha((int) (m49Var.u * 255.0f));
                                            f4 = 0.0f;
                                            canvas3.drawCircle(0.0f, 0.0f, nm.M(10.0f) + nm.M(21.0f), m49Var.j);
                                        } else {
                                            f4 = 0.0f;
                                        }
                                        m49Var.g.d();
                                        m49Var.g.b(canvas3, yle.q1(0.9f, -1), m49Var.u);
                                        canvas3.restore();
                                    } else {
                                        k39 k39Var = m49Var2.v;
                                        float f31 = k39Var == null ? f : (float) k39Var.m;
                                        if (!m49Var2.y && (n39Var = m49Var2.x) != null && (a = n39Var.a()) != null) {
                                            m49Var2.k.d(a);
                                            m49Var2.y = z5;
                                        }
                                        l15 l15Var = m49Var2.k;
                                        float[] fArr2 = H0;
                                        m39 m39Var = m49Var2.w;
                                        i2 = i;
                                        double d3 = f25;
                                        z3 = z5;
                                        double d4 = o49Var.c0;
                                        f5 = f25;
                                        double d5 = f31;
                                        double d6 = o49Var.W.l;
                                        float f32 = f31;
                                        boolean[] zArr = m39Var.l;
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
                                                double min2 = Math.min(((Math.sin((m39Var.i[i5] * d4) + m39Var.f[i5]) * 0.5d) + 0.5d) * d9 * ((d6 * 0.8d) + d7), d7);
                                                double d10 = ((0.2d * min2) + 0.8d) * m39Var.e[i5] * d;
                                                if (zArr[i5]) {
                                                    d7 = 1.0d;
                                                    d2 = (2.0d * min) + 1.0d;
                                                } else {
                                                    d7 = 1.0d;
                                                    d2 = 1.0d;
                                                }
                                                double d11 = d10 * d2 * ((0.45d * d6) + d7);
                                                double d12 = ((0.1d * d6) + d7) * d;
                                                double d13 = -((m39Var.h[i5] * d4) + m39Var.g[i5]);
                                                int i7 = i6 << 3;
                                                fArr2[i7] = (float) (m39Var.a[i5] * d12);
                                                fArr2[i7 + 1] = (float) (m39Var.b[i5] * d12);
                                                fArr2[i7 + 2] = (float) d11;
                                                fArr2[i7 + 3] = (float) Math.cos(d13);
                                                fArr2[i7 + 4] = (float) Math.sin(d13);
                                                fArr2[i7 + 5] = (float) (((0.55d * min2) + 0.35d) * d9);
                                                fArr2[i7 + 6] = (float) (0.4d * min2);
                                                fArr2[i7 + 7] = m39Var.k[i5] ? f2 : f;
                                                i6++;
                                            }
                                            i5++;
                                            d3 = d;
                                        }
                                        l15Var.e(i6, fArr2);
                                        m49Var = m49Var2;
                                        float l2 = Utilities.l((-m49Var.s) / 100.0f) * 0.08f;
                                        float l3 = (f2 - (Utilities.l(f32) * 0.45f)) * 1.05f * (k39Var == null ? f2 : (float) k39Var.J);
                                        float min3 = (float) Math.min(k39Var == null ? 0.0d : k39Var.I, 1.4d);
                                        float f33 = o49Var.k0;
                                        float A = (f33 * 0.25f) + mob.A(f33, 1.3f, f2, min3);
                                        l15 l15Var2 = m49Var.k;
                                        float f34 = o49Var.c0;
                                        float f35 = o49Var.d0;
                                        if (k39Var != null) {
                                            l15Var2.c(f5, f2 / f26, f34, f35, l3, l2, A, f32 + f2, (float) k39Var.p, (float) k39Var.q, (float) k39Var.y, (float) k39Var.z, m49Var.u);
                                            f2 = 1.0f;
                                        } else {
                                            f2 = f2;
                                            l15Var2.c(f5, f2 / f26, f34, f35, l3, l2, A, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, m49Var.u);
                                        }
                                        if (k15Var2 != null) {
                                            l15 l15Var3 = m49Var.k;
                                            k15Var3 = k15Var2;
                                            RenderNode renderNode = k15Var3.a;
                                            float f36 = m49Var.p;
                                            float f37 = m49Var.q;
                                            if (o49Var.k0 <= f3) {
                                                B = f;
                                                f7 = 0.5f;
                                                canvas2 = canvas;
                                                f6 = f26;
                                                f9 = f5;
                                            } else {
                                                if (tuh.e(131072)) {
                                                    d59 d59Var2 = o49Var.e0;
                                                    f8 = (float) (d59Var2.t * d59Var2.u.b);
                                                } else {
                                                    f8 = f;
                                                }
                                                f7 = 0.5f;
                                                B = mob.B(f8, 0.14f, 0.5f, o49Var.k0);
                                                f6 = f26;
                                                f9 = f5;
                                                canvas2 = canvas;
                                            }
                                            l15Var3.b(canvas2, renderNode, f36, f37, f9, f6, B);
                                            canvas3 = canvas2;
                                            f5 = f9;
                                        } else {
                                            canvas3 = canvas;
                                            f6 = f26;
                                            k15Var3 = k15Var2;
                                            f7 = 0.5f;
                                        }
                                        canvas3.save();
                                        canvas3.translate(m49Var.p, m49Var.q);
                                        canvas3.scale(f6, f6);
                                        l15 l15Var4 = m49Var.k;
                                        float f38 = f;
                                        canvas3.drawCircle(f38, f38, l15Var4.a + l15Var4.b, l15Var4.c);
                                        canvas3.restore();
                                        f4 = 0.0f;
                                    }
                                    if (m49Var.l != null) {
                                        canvas3.save();
                                        canvas3.translate(m49Var.p, m49Var.q);
                                        int i8 = (int) ((26.0f * f27) / 21.0f);
                                        if (z6) {
                                            float f39 = o49Var.c0;
                                            canvas3.translate(0.07f * f27 * ((float) Math.sin(0.43f * f39)), mob.A((float) Math.sin(f39 * 1.1f), 0.03f, ((float) Math.sin((0.61f * f39) + f2)) * 0.06f, f27));
                                            canvas3.rotate(((float) Math.sin(f39 * f7)) * 5.0f);
                                        }
                                        int i9 = (-i8) / 2;
                                        int i10 = i8 / 2;
                                        m49Var.l.setBounds(i9, i9, i10, i10);
                                        m49Var.l.setAlpha((int) (m49Var.u * 255.0f));
                                        m49Var.l.draw(canvas3);
                                        canvas3.restore();
                                    }
                                    if (z6) {
                                        i3 = 33;
                                        if (Build.VERSION.SDK_INT >= 33) {
                                            canvas3.save();
                                            canvas3.translate(m49Var.p, m49Var.q);
                                            canvas3.scale(f6, f6);
                                            float f40 = f5 * 1.1f;
                                            float f41 = -f40;
                                            canvas3.drawRect(f41, f41, f40, f40, m49Var.k.d);
                                            canvas.restore();
                                        }
                                    } else {
                                        i3 = 33;
                                    }
                                    z4 = z;
                                    f = f4;
                                    k15Var2 = k15Var3;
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
                        k15Var3 = k15Var2;
                        z4 = z;
                        f = f4;
                        k15Var2 = k15Var3;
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
                        if (!tuh.e(131072)) {
                            l39 l39Var = this.W;
                            if (l39Var.n == 0) {
                                double d14 = l39Var.h;
                                ArrayList arrayList = l39Var.m;
                                if (d14 != 0.0d) {
                                    z2 = !arrayList.isEmpty();
                                } else {
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    while (i11 < size) {
                                        Object obj3 = arrayList.get(i11);
                                        i11++;
                                        k39 k39Var2 = (k39) obj3;
                                        if (Math.abs(k39Var2.f) <= 0.001d) {
                                            if (Math.abs(k39Var2.i) + Math.abs(k39Var2.h) + Math.abs(k39Var2.g) <= 0.05d) {
                                                if (Math.abs(k39Var2.l) + Math.abs(k39Var2.k) + Math.abs(k39Var2.j) <= 0.5d && Math.abs(k39Var2.m) <= 0.001d && Math.abs(k39Var2.n) <= 0.01d && Math.abs(k39Var2.L - (!k39Var2.N ? 1 : 0)) <= 0.001d && Math.abs(k39Var2.M) <= 0.01d && Math.hypot(k39Var2.p, k39Var2.q) <= 0.05d && Math.hypot(k39Var2.r, k39Var2.s) <= 0.5d && Double.isNaN(k39Var2.o) && Math.hypot(k39Var2.y, k39Var2.z) <= 0.001d && Math.abs(k39Var2.G) <= 0.001d) {
                                                }
                                            }
                                        }
                                    }
                                    z2 = false;
                                }
                                if (!z2) {
                                    d59 d59Var3 = this.e0;
                                    if (d59Var3.t <= 0.001d && ((d59Var3.b <= 0 || !d59Var3.w) && this.h0 == 0.0d && this.i0 == 0.0d)) {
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
        k15Var2 = k15Var;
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
        TLRPC.EmojiStatus emojiStatus;
        boolean z;
        int i;
        ArrayList arrayList;
        int i2;
        int i3;
        int i4;
        int i5;
        m49 m49Var;
        m49 m49Var2;
        if (!mk7.w1(this.c).r4.d2.f) {
            return;
        }
        this.R = mk7.w1(this.c).r4.b2.f();
        this.O.clear();
        this.O.addAll(this.P);
        this.P.clear();
        this.Q.clear();
        long j = this.d;
        int i6 = this.c;
        if (j >= 0) {
            k2d b2 = mk7.w1(i6).b2(Long.valueOf(this.d));
            if (b2 != null) {
                emojiStatus = b2.emoji_status;
            }
            emojiStatus = null;
        } else {
            k2d b22 = mk7.w1(i6).b2(Long.valueOf(-this.d));
            if (b22 != null) {
                emojiStatus = b22.emoji_status;
            }
            emojiStatus = null;
        }
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            this.Q.add(Long.valueOf(((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id));
        }
        int i7 = 0;
        y6b D = h7b.v(this.c, false).D(this.d, true);
        this.N = D;
        if (D != null) {
            for (int i8 = 0; i8 < this.N.l.size(); i8++) {
                voc vocVar = (voc) this.N.l.get(i8);
                if (!vocVar.unsaved && vocVar.pinned_to_top) {
                    TL_stars.StarGift starGift = vocVar.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        m49 m49Var3 = new m49(this, (TL_stars.TL_starGiftUnique) starGift);
                        if (!this.Q.contains(Long.valueOf(m49Var3.a))) {
                            this.P.add(m49Var3);
                            this.Q.add(Long.valueOf(m49Var3.a));
                        }
                    }
                }
            }
        }
        if (this.P.size() == this.O.size()) {
            for (int i9 = 0; i9 < this.P.size(); i9++) {
                m49 m49Var4 = (m49) this.P.get(i9);
                m49 m49Var5 = (m49) this.O.get(i9);
                if (m49Var5 == null) {
                    m49Var4.getClass();
                } else if (m49Var5.a == m49Var4.a) {
                }
            }
            z = false;
            for (i = 0; i < this.P.size(); i++) {
                m49 m49Var6 = (m49) this.P.get(i);
                int i10 = 0;
                while (true) {
                    if (i10 >= this.O.size()) {
                        m49Var2 = null;
                        break;
                    } else {
                        if (((m49) this.O.get(i10)).a == m49Var6.a) {
                            m49Var2 = (m49) this.O.get(i10);
                            break;
                        }
                        i10++;
                    }
                }
                if (m49Var2 != null) {
                    m49Var6.getClass();
                    m49Var6.i = m49Var2.i;
                    m49Var6.l = m49Var2.l;
                    m49Var6.j = m49Var2.j;
                    m49Var6.k = m49Var2.k;
                    m49Var6.w = m49Var2.w;
                    m49Var6.x = m49Var2.x;
                    m49Var6.y = m49Var2.y;
                    m49Var6.m = m49Var2.m;
                    m49Var6.g = m49Var2.g;
                    m49Var6.h = m49Var2.h;
                } else {
                    float M = nm.M(22.5f);
                    int i11 = m49Var6.d;
                    m49Var6.i = new RadialGradient(0.0f, 0.0f, M, new int[]{i11, yle.q1(0.0f, i11)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                    Paint paint = new Paint(1);
                    m49Var6.j = paint;
                    paint.setShader(m49Var6.i);
                    if (this.a && Build.VERSION.SDK_INT >= 33) {
                        m49Var6.k = l15.a(m49Var6.d);
                        m49Var6.w = new m39(m49Var6.a);
                        TLRPC.Document document = m49Var6.f;
                        if (document != null) {
                            m49Var6.x = new n39(this.c, document);
                            if (isAttachedToWindow()) {
                                m49Var6.x.a.b(this);
                            }
                        }
                    }
                    TLRPC.Document document2 = m49Var6.b;
                    int i12 = this.c;
                    if (document2 != null) {
                        m49Var6.l = cn.l(i12, 0, document2);
                    } else {
                        m49Var6.l = cn.m(i12, m49Var6.c, null, 0);
                    }
                    sn snVar = new sn(this, 0L, 320L, (Interpolator) null);
                    m49Var6.m = snVar;
                    snVar.f(true, 0.0f);
                    if (isAttachedToWindow()) {
                        m49Var6.l.b(this);
                    }
                }
            }
            arrayList = new ArrayList();
            for (i2 = 0; i2 < this.R; i2 = zt6.g(i2, i2, 1, arrayList)) {
            }
            for (i3 = 0; i3 < this.O.size(); i3++) {
                m49 m49Var7 = (m49) this.O.get(i3);
                int i13 = 0;
                while (true) {
                    if (i13 >= this.P.size()) {
                        m49Var = null;
                        break;
                    } else {
                        if (((m49) this.P.get(i13)).a == m49Var7.a) {
                            m49Var = (m49) this.P.get(i13);
                            break;
                        }
                        i13++;
                    }
                }
                if (m49Var == null) {
                    m49Var7.l.o(this);
                    m49Var7.l = null;
                    m49Var7.i = null;
                    n39 n39Var = m49Var7.x;
                    if (n39Var != null) {
                        n39Var.a.o(this);
                        m49Var7.x = null;
                    }
                } else {
                    arrayList.remove(Integer.valueOf(m49Var7.h));
                }
            }
            if (!arrayList.isEmpty()) {
                fg0 fg0Var = new fg0(arrayList);
                for (int i14 = 0; i14 < this.P.size(); i14++) {
                    m49 m49Var8 = (m49) this.P.get(i14);
                    if (m49Var8.h == -1) {
                        m49Var8.h = ((Integer) fg0Var.e()).intValue();
                    }
                }
            }
            if (this.a) {
                int size = this.P.size();
                long[] jArr = new long[size];
                for (int i15 = 0; i15 < size; i15++) {
                    jArr[i15] = ((m49) this.P.get(i15)).a;
                }
                l39 l39Var = this.W;
                ArrayList arrayList2 = l39Var.m;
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
                    k39 k39Var = (k39) obj;
                    Integer num = (Integer) hashMap.get(Long.valueOf(k39Var.a));
                    if (num != null) {
                        k39Var.b = num.intValue();
                        k39Var.N = false;
                    } else {
                        k39Var.N = true;
                    }
                }
                int size3 = arrayList2.size();
                k39 k39Var2 = null;
                int i18 = 0;
                while (i18 < size3) {
                    Object obj2 = arrayList2.get(i18);
                    i18++;
                    k39 k39Var3 = (k39) obj2;
                    if (!k39Var3.N && (k39Var2 == null || k39Var3.b == 0)) {
                        k39Var2 = k39Var3;
                    }
                }
                double d = k39Var2 != null ? k39Var2.e : 0.6d;
                int i19 = 0;
                while (i19 < size) {
                    if (((Integer) hashMap.get(Long.valueOf(jArr[i19]))).intValue() == i19 && l39Var.c(jArr[i19]) == null) {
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
                            k39 k39Var4 = (k39) obj3;
                            if (!k39Var4.N) {
                                i4 = size;
                                if (k39Var4.b == i19 - 3) {
                                    d2 = 3.141592653589793d + k39Var4.e;
                                    break;
                                }
                            } else {
                                i4 = size;
                            }
                            size = i4;
                        }
                        i5 = i19;
                        arrayList2.add(new k39(jArr[i19], i5, d2, l39Var.h * l39Var.i));
                    } else {
                        i4 = size;
                        i5 = i19;
                    }
                    i19 = i5 + 1;
                    size = i4;
                    i7 = 0;
                }
                k39 k39Var5 = l39Var.o;
                if (k39Var5 != null && k39Var5.N) {
                    l39Var.o = null;
                    l39Var.n = (byte) 0;
                }
                Collections.sort(arrayList2, new il7((byte) 17));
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
            d59 d59Var = this.e0;
            if (z) {
                d59Var.b++;
                return;
            }
            d59Var.b = Math.max(0, d59Var.b - 1);
            if (d59Var.b == 0) {
                d59Var.t = 0.0d;
                b59 b59Var = d59Var.u;
                b59Var.c = 0.0d;
                b59Var.b = 0.0d;
                b59Var.a = 0.0d;
                b59Var.f = 0;
            }
            setAvatarBeat(1.0f);
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.M3 && ((Long) objArr[0]).longValue() == this.d) {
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
        m49 m49Var;
        float f6;
        float f7;
        float f8;
        double d;
        double d2;
        double d3;
        float f9;
        int i;
        float f10;
        m39 m39Var;
        double d4;
        double d5;
        double d6;
        double min;
        boolean z;
        double exp;
        double d7;
        double d8;
        double d9;
        o49 o49Var = this;
        if (!o49Var.a) {
            float f11 = 0.5f;
            if (o49Var.P.isEmpty() || o49Var.r >= 1.0f || o49Var.s <= 0.0f) {
                return;
            }
            float x = o49Var.e.getX();
            float y = o49Var.e.getY();
            float scaleX = o49Var.e.getScaleX() * o49Var.e.getWidth();
            float scaleY = o49Var.e.getScaleY() * o49Var.e.getHeight();
            float O = nm.O(96.0f);
            float min2 = Math.min(x, (o49Var.getWidth() - O) / 2.0f);
            float C = eu2.C(o49Var.K, O, 2.0f, y);
            float max = Math.max(scaleX, O);
            float max2 = Math.max(scaleY, O);
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, o49Var.getWidth(), o49Var.J);
            float f12 = (max / 2.0f) + min2;
            float f13 = (max2 / 2.0f) + C;
            float f14 = (scaleX / 2.0f) + x;
            float f15 = (scaleY / 2.0f) + y;
            float f16 = o49Var.J;
            float f17 = f16 / o49Var.K;
            float l2 = Utilities.l((f16 - (a.getCurrentActionBarHeight() + nm.m)) / nm.M(50.0f));
            int i2 = 0;
            while (i2 < o49Var.P.size()) {
                m49 m49Var2 = (m49) o49Var.P.get(i2);
                float f18 = m49Var2.m.f(false, 1.0f);
                float V1 = nm.V1(f11, 1.0f, f18);
                float f19 = f13;
                float h = sh4.h(1.0f, o49Var.x, (1.0f - o49Var.r) * f18, l2);
                int i3 = m49Var2.h;
                float f20 = C;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            M = ((f12 * 2.0f) / 3.0f) - (nm.M(12.0f) * f17);
                            f = (f20 + max2) - nm.M(16.0f);
                        } else if (i3 == 3) {
                            M = (nm.M(20.0f) * f17) + (1.5f * f12);
                            M2 = nm.M(13.0f);
                        } else if (i3 != 4) {
                            M = (nm.M(12.0f) * f17) + ((f12 * 4.0f) / 3.0f);
                            f = (f20 + max2) - nm.M(16.0f);
                        } else {
                            M = (nm.M(12.0f) * f17) + ((f12 * 4.0f) / 3.0f);
                            f = f20 - nm.M(4.0f);
                        }
                        f2 = 0.9f;
                        float min3 = (!o49Var.w || f18 >= 1.0f) ? o49Var.s : Math.min(f18, o49Var.s);
                        float f21 = f2 * 0.2f;
                        l = min3 >= 1.0f - f21 ? 1.0f : Utilities.l(((min3 - 0.32000002f) + f21) / 0.67999995f);
                        if (l < 1.0f) {
                            M = nm.V1(f14, M, o49Var.S.getInterpolation(l));
                            f = nm.V1(f15, f, o49Var.T.getInterpolation(l));
                            f3 = 2.0f;
                            V1 = nm.V1(V1 / 2.0f, V1, l);
                        } else {
                            f3 = 2.0f;
                        }
                        if (h <= 0.0f) {
                            f4 = f15;
                            f5 = f12;
                            f11 = 0.5f;
                        } else {
                            float M3 = nm.M(45.0f);
                            float f22 = V1;
                            float f23 = M3 / f3;
                            f4 = f15;
                            f5 = f12;
                            m49Var2.n.set(M - f23, f - f23, M + f23, f + f23);
                            canvas.save();
                            canvas.translate(M, f);
                            canvas.rotate(0.0f);
                            float a = m49Var2.o.a(0.1f) * f22;
                            canvas.scale(a, a);
                            m49Var2.g.d();
                            m49Var2.g.b(canvas, m49Var2.d, h);
                            Paint paint = m49Var2.j;
                            if (paint != null) {
                                paint.setAlpha((int) (h * 255.0f * 1.0f));
                                float f24 = (-M3) / 2.0f;
                                m49Var = m49Var2;
                                f11 = 0.5f;
                                canvas.drawRect(f24, f24, f23, f23, m49Var2.j);
                            } else {
                                m49Var = m49Var2;
                                f11 = 0.5f;
                            }
                            if (m49Var.l != null) {
                                int M4 = nm.M(24.0f);
                                int i4 = (-M4) / 2;
                                int i5 = M4 / 2;
                                m49Var.l.setBounds(i4, i4, i5, i5);
                                m49Var.l.setAlpha((int) (h * 255.0f));
                                m49Var.l.draw(canvas);
                            }
                            canvas.restore();
                        }
                        i2++;
                        o49Var = this;
                        f13 = f19;
                        C = f20;
                        f15 = f4;
                        f12 = f5;
                    } else {
                        M = ((f12 * 2.0f) / 3.0f) - (nm.M(6.0f) * f17);
                        f = f20 - nm.M(4.0f);
                    }
                    f2 = 0.0f;
                    if (o49Var.w) {
                    }
                    float f212 = f2 * 0.2f;
                    if (min3 >= 1.0f - f212) {
                    }
                    if (l < 1.0f) {
                    }
                    if (h <= 0.0f) {
                    }
                    i2++;
                    o49Var = this;
                    f13 = f19;
                    C = f20;
                    f15 = f4;
                    f12 = f5;
                } else {
                    M = (f12 / 2.0f) - (nm.M(20.0f) * f17);
                    M2 = nm.M(13.0f);
                }
                f = f19 - M2;
                f2 = 1.6f;
                if (o49Var.w) {
                }
                float f2122 = f2 * 0.2f;
                if (min3 >= 1.0f - f2122) {
                }
                if (l < 1.0f) {
                }
                if (h <= 0.0f) {
                }
                i2++;
                o49Var = this;
                f13 = f19;
                C = f20;
                f15 = f4;
                f12 = f5;
            }
            canvas.restore();
            return;
        }
        o49Var.U.clear();
        boolean z2 = !o49Var.P.isEmpty() && o49Var.r < 1.0f && o49Var.s > 0.0f;
        o49Var.V = z2;
        if (z2) {
            float x2 = o49Var.e.getX();
            float y2 = o49Var.e.getY();
            float scaleX2 = o49Var.e.getScaleX() * o49Var.e.getWidth();
            float scaleY2 = o49Var.e.getScaleY() * o49Var.e.getHeight();
            float O2 = nm.O(96.0f);
            float min4 = Math.min(x2, (o49Var.getWidth() - O2) / 2.0f);
            float C2 = eu2.C(o49Var.K, O2, 2.0f, y2);
            float max3 = min4 + (Math.max(scaleX2, O2) / 2.0f);
            float max4 = (Math.max(scaleY2, O2) / 2.0f) + C2;
            float f25 = scaleX2 / 2.0f;
            float f26 = x2 + f25;
            float f27 = (scaleY2 / 2.0f) + y2;
            float f28 = nm.p;
            boolean e = tuh.e(131072);
            l39 l39Var = o49Var.W;
            float f29 = 1.0f;
            l39Var.a = max3 / f28;
            l39Var.b = max4 / f28;
            l39Var.c = r17 / f28;
            l39Var.d = Math.min(1.0d, (((o49Var.getWidth() / 2.0f) / f28) - 4.0f) / 206.8d);
            l39 l39Var2 = o49Var.W;
            l39Var2.getClass();
            l39Var2.e = nm.m / f28;
            l39Var2.f = o49Var.getWidth() / f28;
            l39 l39Var3 = o49Var.W;
            l39Var3.g = o49Var.J / f28;
            double d10 = 1.0d;
            double d11 = o49Var.b ? 0.0d : 0.3499999940395355d;
            boolean z3 = true;
            if (l39Var3.h == d11) {
                f6 = 2.0f;
            } else {
                l39Var3.h = d11;
                ArrayList arrayList = l39Var3.m;
                int size = arrayList.size();
                f6 = 2.0f;
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    ((k39) obj).f = l39Var3.i * d11;
                }
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            long j = o49Var.b0;
            if (j != uptimeMillis) {
                if (j == 0) {
                    min = 0.0d;
                    d = 6.283185307179586d;
                } else {
                    d = 6.283185307179586d;
                    min = Math.min(uptimeMillis - j, 100L) / 1000.0d;
                }
                o49Var.b0 = uptimeMillis;
                d59 d59Var = o49Var.e0;
                int i7 = o49Var.c;
                d2 = 0.001d;
                long j2 = o49Var.d;
                if (d59Var.b > 0) {
                    MediaController x3 = MediaController.x();
                    f7 = f28;
                    hk7 hk7Var = x3.U0;
                    f8 = f25;
                    dc7 dc7Var = x3.y0;
                    if (hk7Var != null && hk7Var.a == i7 && hk7Var.b == j2 && dc7Var != null && !x3.G()) {
                        if (d59Var.a.tryLock()) {
                            try {
                                if (d59Var.f == null || Double.isNaN(d59Var.i)) {
                                    z = false;
                                } else {
                                    z = d59Var.f.d(((MediaController.x().y0 == null ? -1L : r3.z(r5)) / 1000.0d) - d59Var.i, d59Var.v);
                                }
                            } finally {
                                d59Var.a.unlock();
                            }
                        } else {
                            z = d59Var.w;
                        }
                        d59Var.w = z;
                        double d12 = !z ? 1.0d : 0.0d;
                        double d13 = d59Var.t;
                        exp = ((1.0d - Math.exp((-Math.min(Math.max(min, 0.0d), 0.1d)) / 0.35d)) * (d12 - d13)) + d13;
                        d59Var.t = exp;
                        if (exp >= 0.001d) {
                            d7 = 0.0d;
                            d59Var.t = 0.0d;
                        } else if (z) {
                            b59 b59Var = d59Var.u;
                            b59 b59Var2 = d59Var.v;
                            b59Var.a = b59Var2.a;
                            b59Var.b = b59Var2.b;
                            b59Var.c = b59Var2.c;
                            b59Var.f = b59Var2.f;
                            int i8 = 0;
                            while (true) {
                                b59 b59Var3 = d59Var.v;
                                if (i8 >= b59Var3.f) {
                                    break;
                                }
                                b59 b59Var4 = d59Var.u;
                                b59Var4.d[i8] = b59Var3.d[i8];
                                b59Var4.e[i8] = b59Var3.e[i8];
                                i8++;
                            }
                            d7 = 0.0d;
                            double d14 = o49Var.e0.w ? 1.0d : d7;
                            double d15 = d / (d14 > d7 ? 0.9d : 0.6d);
                            if (min > d7) {
                                double d16 = o49Var.i0;
                                d8 = min;
                                double d17 = o49Var.h0;
                                double d18 = ((((d14 - d17) * (d15 * d15)) - ((d15 * 2.0d) * d16)) * d8) + d16;
                                o49Var.i0 = d18;
                                double d19 = (d18 * d8) + d17;
                                o49Var.h0 = d19;
                                if (Math.abs(d19 - d14) < 0.001d && Math.abs(o49Var.i0) < 0.001d) {
                                    o49Var.h0 = d14;
                                    o49Var.i0 = 0.0d;
                                }
                            } else {
                                d8 = min;
                            }
                            d9 = d8;
                            o49Var.W.h(d9, uptimeMillis / 1000.0d, o49Var.b, o49Var.e0);
                            if (e && min > d7) {
                                o49Var.c0 = (float) ((o49Var.c0 + d9) % 3600.0d);
                                o49Var.d0 = (float) (((0.8999999761581421d * d9) + o49Var.d0) % 3600.0d);
                            }
                            d3 = d9;
                        } else {
                            d7 = 0.0d;
                        }
                        b59 b59Var5 = d59Var.u;
                        b59Var5.c = d7;
                        b59Var5.b = d7;
                        b59Var5.a = d7;
                        b59Var5.f = 0;
                        if (o49Var.e0.w) {
                        }
                        double d152 = d / (d14 > d7 ? 0.9d : 0.6d);
                        if (min > d7) {
                        }
                        d9 = d8;
                        o49Var.W.h(d9, uptimeMillis / 1000.0d, o49Var.b, o49Var.e0);
                        if (e) {
                            o49Var.c0 = (float) ((o49Var.c0 + d9) % 3600.0d);
                            o49Var.d0 = (float) (((0.8999999761581421d * d9) + o49Var.d0) % 3600.0d);
                        }
                        d3 = d9;
                    }
                } else {
                    f7 = f28;
                    f8 = f25;
                }
                z = false;
                d59Var.w = z;
                if (!z) {
                }
                double d132 = d59Var.t;
                exp = ((1.0d - Math.exp((-Math.min(Math.max(min, 0.0d), 0.1d)) / 0.35d)) * (d12 - d132)) + d132;
                d59Var.t = exp;
                if (exp >= 0.001d) {
                }
                b59 b59Var52 = d59Var.u;
                b59Var52.c = d7;
                b59Var52.b = d7;
                b59Var52.a = d7;
                b59Var52.f = 0;
                if (o49Var.e0.w) {
                }
                double d1522 = d / (d14 > d7 ? 0.9d : 0.6d);
                if (min > d7) {
                }
                d9 = d8;
                o49Var.W.h(d9, uptimeMillis / 1000.0d, o49Var.b, o49Var.e0);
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
            l39 l39Var4 = o49Var.W;
            float[] fArr = o49Var.a0;
            double[] dArr = l39Var4.t;
            q66[] q66VarArr = l39.y;
            int length = q66VarArr.length;
            double d20 = 0.0d;
            int i9 = 0;
            double d21 = 0.0d;
            while (i9 < length) {
                q66[] q66VarArr2 = q66VarArr;
                q66 q66Var = q66VarArr2[i9];
                int i10 = length;
                int i11 = i9;
                double d22 = l39Var4.d * q66Var.e * 1.4d;
                int i12 = 0;
                while (i12 < 36) {
                    l39Var4.f(q66Var, (i12 * d) / 36.0d, dArr);
                    d21 = Math.max(d21, Math.abs(dArr[0] - l39Var4.a) + d22);
                    d20 = Math.max(d20, Math.abs(dArr[1] - l39Var4.b) + d22);
                    i12++;
                    f26 = f26;
                }
                q66VarArr = q66VarArr2;
                length = i10;
                i9 = i11 + 1;
            }
            float f30 = f26;
            fArr[0] = (float) d21;
            fArr[1] = (float) d20;
            o49Var.w0 = max3;
            o49Var.x0 = max4;
            float[] fArr2 = o49Var.a0;
            o49Var.y0 = fArr2[0] * f7;
            o49Var.z0 = fArr2[1] * f7;
            float l3 = Utilities.l((o49Var.J - (a.getCurrentActionBarHeight() + nm.m)) / nm.M(50.0f));
            int i13 = 0;
            while (i13 < o49Var.P.size()) {
                m49 m49Var3 = (m49) o49Var.P.get(i13);
                k39 c = o49Var.W.c(m49Var3.a);
                m49Var3.v = c;
                if (c == null) {
                    f10 = l3;
                    i = i13;
                } else {
                    if (d3 <= 0.0d || (m39Var = m49Var3.w) == null) {
                        f9 = l3;
                        i = i13;
                    } else {
                        double d23 = c.A;
                        double d24 = c.B;
                        double d25 = c.D;
                        double d26 = c.m;
                        i = i13;
                        boolean[] zArr = m39Var.l;
                        double[] dArr2 = m39Var.d;
                        double[] dArr3 = m39Var.c;
                        double[] dArr4 = m39Var.f;
                        double[] dArr5 = m39Var.n;
                        double[] dArr6 = m39Var.m;
                        double[] dArr7 = m39Var.b;
                        double[] dArr8 = m39Var.a;
                        f9 = l3;
                        double min5 = Math.min(Math.max(d3, 0.0d), 0.03333333333333333d);
                        boolean z4 = m39Var.o;
                        double d27 = m39Var.p;
                        double d28 = m39Var.q;
                        m39Var.o = z3;
                        m39Var.p = d23;
                        m39Var.q = d24;
                        if (min5 > 0.0d && z4 && d25 > d10) {
                            double d29 = (d23 - d27) / min5;
                            double d30 = (d24 - d28) / min5;
                            double d31 = m39Var.r;
                            double d32 = m39Var.s;
                            double d33 = -min5;
                            double exp2 = d10 - Math.exp(d33 / 0.03d);
                            double d34 = m39Var.r;
                            m39Var.r = ((d29 - d34) * exp2) + d34;
                            double d35 = m39Var.s;
                            m39Var.s = ((d30 - d35) * exp2) + d35;
                            double exp3 = d10 - Math.exp(d33 / 0.05d);
                            double d36 = m39Var.t;
                            double d37 = ((((m39Var.r - d31) / min5) - d36) * exp3) + d36;
                            m39Var.t = d37;
                            double d38 = m39Var.u;
                            double d39 = ((((m39Var.s - d32) / min5) - d38) * exp3) + d38;
                            m39Var.u = d39;
                            double d40 = 0.9d / d25;
                            double d41 = (-d37) * d40;
                            double d42 = (-d39) * d40;
                            double hypot = ((Math.hypot(d37, d39) / d25) * min5 * 0.08d) + m39Var.v;
                            double d43 = d10;
                            double min6 = Math.min(hypot, d43);
                            m39Var.v = min6;
                            m39Var.v = min6 * Math.exp(d33 / 1.6d);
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
                                double d55 = m39Var.v;
                                double d56 = (d55 * 0.9d) + 0.08d;
                                double d57 = d55;
                                double d58 = (-d54) * d56;
                                double d59 = d56 * d53;
                                if (d57 > 0.02d) {
                                    double cos = (Math.cos((d54 * 4.0d) - dArr4[i19]) * Math.sin((dArr4[i19] * 3.0d) + (d53 * 5.0d)) * 1.2d * m39Var.v) + d58;
                                    double cos2 = Math.cos((4.0d * d53) + dArr4[i19]) * 1.2d;
                                    double d60 = m39Var.v;
                                    d59 = (cos2 * d60) + d59;
                                    d57 = d60;
                                    d58 = cos;
                                }
                                double d61 = 3.0d - (1.8d * d57);
                                double d62 = m39Var.j[i19];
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
                    float min8 = (o49Var.w || l4 >= f29) ? o49Var.s : Math.min(l4, o49Var.s);
                    float f34 = c.d * 0.16f;
                    float l5 = min8 >= f29 - f34 ? f29 : Utilities.l(((min8 - 0.32f) + f34) / 0.68f);
                    if (l5 < f29) {
                        f31 = nm.V1(f30, f31, o49Var.S.getInterpolation(l5));
                        f32 = nm.V1(f27, f32, o49Var.T.getInterpolation(l5));
                        f33 = nm.V1(f33 / f6, f33, l5);
                    }
                    m49Var3.p = f31;
                    m49Var3.q = f32;
                    m49Var3.r = f33;
                    double d75 = c.C;
                    float f35 = (float) d75;
                    m49Var3.s = f35;
                    m49Var3.t = (float) (d75 + (c.F ? 500 : 0));
                    float f36 = f29;
                    f10 = f9;
                    m49Var3.u = nm.V1(0.75f, f36, (Utilities.i(f35 / 100.0f, f36, -1.0f) + f36) / f6) * sh4.h(f36, o49Var.x, f36 - o49Var.r, f10);
                    o49Var.U.add(m49Var3);
                }
                i13 = i + 1;
                l3 = f10;
                z3 = true;
                f29 = 1.0f;
            }
            Collections.sort(o49Var.U, new il7((byte) 19));
            o49Var.m0 = f30 / f7;
            o49Var.n0 = f27 / f7;
            o49Var.o0 = f8 / f7;
            float max6 = (1.0f - o49Var.x) * ((float) Math.max(o49Var.h0, 0.0d));
            float l6 = Utilities.l((o49Var.r - 0.05f) / 0.55f);
            float l7 = Utilities.l((o49Var.s - 0.0f) / 0.5f);
            o49Var.j0 = (3.0f - (l7 * f6)) * l7 * l7 * (1.0f - ((3.0f - (l6 * f6)) * (l6 * l6))) * max6;
            IntSupplier intSupplier = o49Var.g0;
            o49Var.k0 = (intSupplier == null || intSupplier.getAsInt() == 0) ? 0.0f : o49Var.j0;
            o49Var.setAvatarBeat((!e || o49Var.j0 <= 0.001f) ? 1.0f : (((float) (o49Var.e0.b(0.0d) * 0.05d)) * o49Var.j0) + 1.0f);
            o49Var.s0 = 0;
            for (int i20 = 0; i20 < o49Var.U.size() && o49Var.s0 < 16; i20++) {
                m49 m49Var4 = (m49) o49Var.U.get(i20);
                k39 k39Var = m49Var4.v;
                if (m49Var4.k != null && k39Var != null) {
                    int i21 = o49Var.s0;
                    int i22 = i21 * 7;
                    int i23 = m49Var4.d;
                    float f37 = ((i23 >> 16) & ex7.d4) / 255.0f;
                    float f38 = ((i23 >> 8) & ex7.d4) / 255.0f;
                    float f39 = (i23 & ex7.d4) / 255.0f;
                    float[] fArr3 = o49Var.q0;
                    float[] fArr4 = o49Var.r0;
                    float f40 = m49Var4.p / f7;
                    fArr4[i22] = f40;
                    fArr3[i22] = f40;
                    int i24 = i22 + 1;
                    float f41 = m49Var4.q / f7;
                    fArr4[i24] = f41;
                    fArr3[i24] = f41;
                    int i25 = i22 + 2;
                    float f42 = m49Var4.r;
                    float f43 = m49Var4.u;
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
                    fArr3[i29] = (float) k39Var.I;
                    fArr4[i29] = (m49Var4.s > 0.0f ? 1.0f : 0.55f) * f43;
                    o49Var.s0 = i21 + 1;
                }
            }
        } else {
            o49Var.b0 = 0L;
            o49Var.setAvatarBeat(1.0f);
        }
        o49Var.a(canvas, false);
        vv8 vv8Var = o49Var.n;
        if (vv8Var != null) {
            vv8Var.invalidate();
        }
    }

    public View getFrontLayer() {
        if (!this.a) {
            return null;
        }
        vv8 vv8Var = this.n;
        if (vv8Var != null) {
            return vv8Var;
        }
        vv8 vv8Var2 = new vv8((byte) 2, getContext(), this);
        this.n = vv8Var2;
        return vv8Var2;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        vv8 vv8Var = this.n;
        if (vv8Var != null) {
            vv8Var.invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        this.b = nm.x0() == 0.0f;
        ex7.f(this.c).b(this, ex7.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m49 m49Var = (m49) obj;
            m49Var.l.b(this);
            n39 n39Var = m49Var.x;
            if (n39Var != null) {
                n39Var.a.b(this);
            }
        }
        c();
        d();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        ex7.f(this.c).n(this, ex7.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m49 m49Var = (m49) obj;
            m49Var.l.o(this);
            n39 n39Var = m49Var.x;
            if (n39Var != null) {
                n39Var.a.o(this);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        m49 m49Var;
        m49 m49Var2;
        if (this.h && !this.a) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.P;
                if (i >= arrayList.size()) {
                    m49Var = null;
                    break;
                }
                if (((m49) arrayList.get(i)).n.contains(x, y)) {
                    m49Var = (m49) arrayList.get(i);
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() == 0) {
                this.G0 = m49Var;
                if (m49Var != null) {
                    m49Var.o.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                m49 m49Var3 = this.G0;
                if (m49Var3 != m49Var && m49Var3 != null) {
                    m49Var3.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 1) {
                m49 m49Var4 = this.G0;
                if (m49Var4 != null) {
                    f21.u(getContext(), "https://t.me/nft/" + m49Var4.e);
                    this.G0.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 3 && (m49Var2 = this.G0) != null) {
                m49Var2.o.c(false);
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
        vv8 vv8Var = this.n;
        if (vv8Var != null) {
            vv8Var.invalidate();
        }
    }

    public void setBubbles(boolean z) {
        this.a = Build.VERSION.SDK_INT >= 33 && apa.o() >= 2 && z;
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

    public void setLensBackground(n49 n49Var) {
        this.t0 = n49Var;
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.M == f) {
            return;
        }
        this.M = f;
        invalidate();
    }
}
