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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class sa9 extends View implements m28 {
    public static final float[] H0 = new float[128];
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public float D0;
    public float E0;
    public VelocityTracker F0;
    public qa9 G0;
    public float H;
    public float I;
    public float J;
    public float K;
    public final go L;
    public float M;
    public kfb N;
    public final ArrayList O;
    public final ArrayList P;
    public final HashSet Q;
    public int R;
    public final DecelerateInterpolator S;
    public final LinearInterpolator T;
    public final ArrayList U;
    public boolean V;
    public final o99 W;
    public boolean a;
    public final float[] a0;
    public boolean b;
    public long b0;
    public final int c;
    public float c0;
    public final long d;
    public float d0;
    public final ye6 e;
    public final hb9 e0;
    public final o69 f;
    public boolean f0;
    public IntSupplier g0;
    public boolean h;
    public double h0;
    public double i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public v69 n;
    public float n0;
    public float o0;
    public Object p0;
    public final float[] q0;
    public float r;
    public final float[] r0;
    public float s;
    public int s0;
    public ra9 t0;
    public j55 u0;
    public j55 v0;
    public boolean w;
    public float w0;
    public float x;
    public float x0;
    public float y;
    public float y0;
    public float z0;

    public sa9(Context context, int i, long j, ye6 ye6Var, o69 o69Var) {
        super(context);
        this.a = Build.VERSION.SDK_INT >= 33 && pwa.o() >= 2;
        this.h = true;
        this.L = new go(this, 0L, 350L, c93.h);
        this.M = 1.0f;
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new HashSet();
        this.S = new DecelerateInterpolator();
        this.T = new LinearInterpolator();
        this.U = new ArrayList();
        this.W = new o99();
        this.a0 = new float[2];
        this.e0 = hb9.x;
        this.l0 = 1.0f;
        this.q0 = new float[q28.w1];
        this.r0 = new float[q28.w1];
        this.c = i;
        this.d = j;
        this.e = ye6Var;
        this.f = o69Var;
    }

    private void setAvatarBeat(float f) {
        if (this.l0 != f) {
            this.l0 = f;
            o69 o69Var = this.f;
            o69Var.setPivotX(f == 1.0f ? 0.0f : o69Var.getWidth() / 2.0f);
            o69Var.setPivotY(f != 1.0f ? o69Var.getHeight() / 2.0f : 0.0f);
            o69Var.setScaleX(f);
            o69Var.setScaleY(f);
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
        j55 j55Var;
        float f;
        j55 j55Var2;
        int i;
        boolean z2;
        float f2;
        int i2;
        boolean z3;
        float f3;
        float f4;
        int i3;
        j55 j55Var3;
        float f5;
        qa9 qa9Var;
        float f6;
        float f7;
        float f8;
        float B;
        float f9;
        Canvas canvas2;
        double d;
        double d2;
        q99 q99Var;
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
            j55Var = null;
        } else {
            ye6 ye6Var = this.e;
            j55 j55Var4 = z4 ? this.v0 : this.u0;
            if (j55Var4 == null) {
                j55Var4 = new j55();
                if (z4) {
                    this.v0 = j55Var4;
                } else {
                    this.u0 = j55Var4;
                }
            }
            Canvas a2 = j55Var4.a(getWidth(), getHeight());
            ProfileActivity profileActivity = ((c59) this.t0).b;
            RectF rectF = ProfileActivity.o7;
            float[] fArr = profileActivity.v6;
            if (profileActivity.g1 != null) {
                profileActivity.p2(fArr);
                a2.save();
                a2.translate(profileActivity.g1.getX() - fArr[0], profileActivity.g1.getY() - fArr[1]);
                q89 q89Var = profileActivity.g1;
                q89Var.T = true;
                q89Var.draw(a2);
                q89Var.T = false;
                a2.restore();
            }
            if (z4 && ye6Var.getVisibility() == 0 && ye6Var.getAlpha() > 0.0f) {
                a2.save();
                a2.translate(ye6Var.getLeft(), ye6Var.getTop());
                a2.concat(ye6Var.getMatrix());
                ye6Var.draw(a2);
                a2.restore();
            }
            j55Var4.b();
            j55Var = j55Var4;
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
                        q55 a3 = q55.a();
                        this.p0 = a3;
                        if (a3 == null) {
                            this.p0 = Boolean.FALSE;
                        }
                    }
                    Object obj = this.p0;
                    q55 q55Var = obj instanceof q55 ? (q55) obj : null;
                    if (q55Var != null) {
                        q55Var.d(this.m0, this.n0, this.o0, f14, this.s0, this.r0);
                        float f15 = an.p;
                        float f16 = (this.o0 * 1.04f) + 4.0f;
                        canvas3.save();
                        canvas3.scale(f15, f15);
                        float f17 = this.m0;
                        float f18 = this.n0;
                        canvas3.drawRect(f17 - f16, f18 - f16, f17 + f16, f18 + f16, q55Var.b);
                        canvas3.restore();
                    }
                }
            } else if (this.k0 > 0.001f) {
                if (this.p0 == null) {
                    q55 a4 = q55.a();
                    this.p0 = a4;
                    if (a4 == null) {
                        this.p0 = Boolean.FALSE;
                    }
                }
                Object obj2 = this.p0;
                q55 q55Var2 = obj2 instanceof q55 ? (q55) obj2 : null;
                if (q55Var2 != null) {
                    int s = fqd.s(this.g0.getAsInt(), 1308622847);
                    boolean e = gl6.e(131072);
                    hb9 hb9Var = this.e0;
                    float f19 = (float) hb9Var.t;
                    float f20 = this.m0;
                    float f21 = this.n0;
                    float f22 = this.o0;
                    float f23 = this.k0;
                    if (e) {
                        fb9 fb9Var = hb9Var.u;
                        f = 0.0f;
                        j55Var2 = j55Var;
                        float f24 = ((float) fb9Var.a) * f19;
                        f11 = ((float) fb9Var.b) * f19;
                        f10 = f24;
                    } else {
                        f = 0.0f;
                        j55Var2 = j55Var;
                        f10 = 0.0f;
                        f11 = 0.0f;
                    }
                    q55Var2.c(f20, f21, f22, f23, f10, f11, s, this.q0, this.s0);
                    q55Var2.b(canvas3, getWidth(), this.J, an.p);
                    i = 0;
                    while (i < this.U.size()) {
                        qa9 qa9Var2 = (qa9) this.U.get(i);
                        if ((qa9Var2.t >= f ? z5 : false) == z4) {
                            sa9 sa9Var = qa9Var2.z;
                            if (qa9Var2.u > f) {
                                float f25 = qa9Var2.r;
                                if (f25 >= 0.5f) {
                                    float f26 = an.p;
                                    f3 = f12;
                                    float f27 = f25 * f26;
                                    RectF rectF2 = qa9Var2.n;
                                    float f28 = qa9Var2.p;
                                    f2 = f13;
                                    float f29 = qa9Var2.q;
                                    rectF2.set(f28 - f27, f29 - f27, f28 + f27, f29 + f27);
                                    boolean z6 = (qa9Var2.k == null || !canvas3.isHardwareAccelerated()) ? false : z5;
                                    if (!z6 || Build.VERSION.SDK_INT < i4) {
                                        f5 = f25;
                                        i2 = i;
                                        z3 = z5;
                                        qa9Var = qa9Var2;
                                        f6 = f26;
                                        j55Var3 = j55Var2;
                                        f7 = 0.5f;
                                        canvas3.save();
                                        canvas3.translate(qa9Var.p, qa9Var.q);
                                        float f30 = f5 / 21.0f;
                                        canvas3.scale(f30, f30);
                                        Paint paint = qa9Var.j;
                                        if (paint != null) {
                                            paint.setAlpha((int) (qa9Var.u * 255.0f));
                                            f4 = 0.0f;
                                            canvas3.drawCircle(0.0f, 0.0f, an.M(10.0f) + an.M(21.0f), qa9Var.j);
                                        } else {
                                            f4 = 0.0f;
                                        }
                                        qa9Var.g.d();
                                        qa9Var.g.b(canvas3, fqd.q1(0.9f, -1), qa9Var.u);
                                        canvas3.restore();
                                    } else {
                                        n99 n99Var = qa9Var2.v;
                                        float f31 = n99Var == null ? f : (float) n99Var.m;
                                        if (!qa9Var2.y && (q99Var = qa9Var2.x) != null && (a = q99Var.a()) != null) {
                                            qa9Var2.k.d(a);
                                            qa9Var2.y = z5;
                                        }
                                        k55 k55Var = qa9Var2.k;
                                        float[] fArr2 = H0;
                                        p99 p99Var = qa9Var2.w;
                                        i2 = i;
                                        double d3 = f25;
                                        z3 = z5;
                                        double d4 = sa9Var.c0;
                                        f5 = f25;
                                        double d5 = f31;
                                        double d6 = sa9Var.W.l;
                                        float f32 = f31;
                                        boolean[] zArr = p99Var.l;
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
                                                double min2 = Math.min(((Math.sin((p99Var.i[i5] * d4) + p99Var.f[i5]) * 0.5d) + 0.5d) * d9 * ((d6 * 0.8d) + d7), d7);
                                                double d10 = ((0.2d * min2) + 0.8d) * p99Var.e[i5] * d;
                                                if (zArr[i5]) {
                                                    d7 = 1.0d;
                                                    d2 = (2.0d * min) + 1.0d;
                                                } else {
                                                    d7 = 1.0d;
                                                    d2 = 1.0d;
                                                }
                                                double d11 = d10 * d2 * ((0.45d * d6) + d7);
                                                double d12 = ((0.1d * d6) + d7) * d;
                                                double d13 = -((p99Var.h[i5] * d4) + p99Var.g[i5]);
                                                int i7 = i6 << 3;
                                                fArr2[i7] = (float) (p99Var.a[i5] * d12);
                                                fArr2[i7 + 1] = (float) (p99Var.b[i5] * d12);
                                                fArr2[i7 + 2] = (float) d11;
                                                fArr2[i7 + 3] = (float) Math.cos(d13);
                                                fArr2[i7 + 4] = (float) Math.sin(d13);
                                                fArr2[i7 + 5] = (float) (((0.55d * min2) + 0.35d) * d9);
                                                fArr2[i7 + 6] = (float) (0.4d * min2);
                                                fArr2[i7 + 7] = p99Var.k[i5] ? f2 : f;
                                                i6++;
                                            }
                                            i5++;
                                            d3 = d;
                                        }
                                        k55Var.e(i6, fArr2);
                                        qa9Var = qa9Var2;
                                        float l2 = Utilities.l((-qa9Var.s) / 100.0f) * 0.08f;
                                        float l3 = (f2 - (Utilities.l(f32) * 0.45f)) * 1.05f * (n99Var == null ? f2 : (float) n99Var.J);
                                        float min3 = (float) Math.min(n99Var == null ? 0.0d : n99Var.I, 1.4d);
                                        float f33 = sa9Var.k0;
                                        float A = (f33 * 0.25f) + uwb.A(f33, 1.3f, f2, min3);
                                        k55 k55Var2 = qa9Var.k;
                                        float f34 = sa9Var.c0;
                                        float f35 = sa9Var.d0;
                                        if (n99Var != null) {
                                            k55Var2.c(f5, f2 / f26, f34, f35, l3, l2, A, f32 + f2, (float) n99Var.p, (float) n99Var.q, (float) n99Var.y, (float) n99Var.z, qa9Var.u);
                                            f2 = 1.0f;
                                        } else {
                                            f2 = f2;
                                            k55Var2.c(f5, f2 / f26, f34, f35, l3, l2, A, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, qa9Var.u);
                                        }
                                        if (j55Var2 != null) {
                                            k55 k55Var3 = qa9Var.k;
                                            j55Var3 = j55Var2;
                                            RenderNode renderNode = j55Var3.a;
                                            float f36 = qa9Var.p;
                                            float f37 = qa9Var.q;
                                            if (sa9Var.k0 <= f3) {
                                                B = f;
                                                f7 = 0.5f;
                                                canvas2 = canvas;
                                                f6 = f26;
                                                f9 = f5;
                                            } else {
                                                if (gl6.e(131072)) {
                                                    hb9 hb9Var2 = sa9Var.e0;
                                                    f8 = (float) (hb9Var2.t * hb9Var2.u.b);
                                                } else {
                                                    f8 = f;
                                                }
                                                f7 = 0.5f;
                                                B = uwb.B(f8, 0.14f, 0.5f, sa9Var.k0);
                                                f6 = f26;
                                                f9 = f5;
                                                canvas2 = canvas;
                                            }
                                            k55Var3.b(canvas2, renderNode, f36, f37, f9, f6, B);
                                            canvas3 = canvas2;
                                            f5 = f9;
                                        } else {
                                            canvas3 = canvas;
                                            f6 = f26;
                                            j55Var3 = j55Var2;
                                            f7 = 0.5f;
                                        }
                                        canvas3.save();
                                        canvas3.translate(qa9Var.p, qa9Var.q);
                                        canvas3.scale(f6, f6);
                                        k55 k55Var4 = qa9Var.k;
                                        float f38 = f;
                                        canvas3.drawCircle(f38, f38, k55Var4.a + k55Var4.b, k55Var4.c);
                                        canvas3.restore();
                                        f4 = 0.0f;
                                    }
                                    if (qa9Var.l != null) {
                                        canvas3.save();
                                        canvas3.translate(qa9Var.p, qa9Var.q);
                                        int i8 = (int) ((26.0f * f27) / 21.0f);
                                        if (z6) {
                                            float f39 = sa9Var.c0;
                                            canvas3.translate(0.07f * f27 * ((float) Math.sin(0.43f * f39)), uwb.A((float) Math.sin(f39 * 1.1f), 0.03f, ((float) Math.sin((0.61f * f39) + f2)) * 0.06f, f27));
                                            canvas3.rotate(((float) Math.sin(f39 * f7)) * 5.0f);
                                        }
                                        int i9 = (-i8) / 2;
                                        int i10 = i8 / 2;
                                        qa9Var.l.setBounds(i9, i9, i10, i10);
                                        qa9Var.l.setAlpha((int) (qa9Var.u * 255.0f));
                                        qa9Var.l.draw(canvas3);
                                        canvas3.restore();
                                    }
                                    if (z6) {
                                        i3 = 33;
                                        if (Build.VERSION.SDK_INT >= 33) {
                                            canvas3.save();
                                            canvas3.translate(qa9Var.p, qa9Var.q);
                                            canvas3.scale(f6, f6);
                                            float f40 = f5 * 1.1f;
                                            float f41 = -f40;
                                            canvas3.drawRect(f41, f41, f40, f40, qa9Var.k.d);
                                            canvas.restore();
                                        }
                                    } else {
                                        i3 = 33;
                                    }
                                    z4 = z;
                                    f = f4;
                                    j55Var2 = j55Var3;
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
                        j55Var3 = j55Var2;
                        z4 = z;
                        f = f4;
                        j55Var2 = j55Var3;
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
                        if (!gl6.e(131072)) {
                            o99 o99Var = this.W;
                            if (o99Var.n == 0) {
                                double d14 = o99Var.h;
                                ArrayList arrayList = o99Var.m;
                                if (d14 != 0.0d) {
                                    z2 = !arrayList.isEmpty();
                                } else {
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    while (i11 < size) {
                                        Object obj3 = arrayList.get(i11);
                                        i11++;
                                        n99 n99Var2 = (n99) obj3;
                                        if (Math.abs(n99Var2.f) <= 0.001d) {
                                            if (Math.abs(n99Var2.i) + Math.abs(n99Var2.h) + Math.abs(n99Var2.g) <= 0.05d) {
                                                if (Math.abs(n99Var2.l) + Math.abs(n99Var2.k) + Math.abs(n99Var2.j) <= 0.5d && Math.abs(n99Var2.m) <= 0.001d && Math.abs(n99Var2.n) <= 0.01d && Math.abs(n99Var2.L - (!n99Var2.N ? 1 : 0)) <= 0.001d && Math.abs(n99Var2.M) <= 0.01d && Math.hypot(n99Var2.p, n99Var2.q) <= 0.05d && Math.hypot(n99Var2.r, n99Var2.s) <= 0.5d && Double.isNaN(n99Var2.o) && Math.hypot(n99Var2.y, n99Var2.z) <= 0.001d && Math.abs(n99Var2.G) <= 0.001d) {
                                                }
                                            }
                                        }
                                    }
                                    z2 = false;
                                }
                                if (!z2) {
                                    hb9 hb9Var3 = this.e0;
                                    if (hb9Var3.t <= 0.001d && ((hb9Var3.b <= 0 || !hb9Var3.w) && this.h0 == 0.0d && this.i0 == 0.0d)) {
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
        j55Var2 = j55Var;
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
        qa9 qa9Var;
        qa9 qa9Var2;
        if (!wp7.w1(this.c).r4.b2.f) {
            return;
        }
        this.R = wp7.w1(this.c).r4.Z1.f();
        this.O.clear();
        this.O.addAll(this.P);
        this.P.clear();
        this.Q.clear();
        long j = this.d;
        int i6 = this.c;
        if (j >= 0) {
            TLRPC.User b2 = wp7.w1(i6).b2(Long.valueOf(this.d));
            if (b2 != null) {
                emojiStatus = b2.emoji_status;
            }
            emojiStatus = null;
        } else {
            TLRPC.User b22 = wp7.w1(i6).b2(Long.valueOf(-this.d));
            if (b22 != null) {
                emojiStatus = b22.emoji_status;
            }
            emojiStatus = null;
        }
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            this.Q.add(Long.valueOf(((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id));
        }
        int i7 = 0;
        kfb D = tfb.v(this.c, false).D(this.d, true);
        this.N = D;
        if (D != null) {
            for (int i8 = 0; i8 < this.N.l.size(); i8++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.N.l.get(i8);
                if (!savedStarGift.unsaved && savedStarGift.pinned_to_top) {
                    TL_stars.StarGift starGift = savedStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        qa9 qa9Var3 = new qa9(this, (TL_stars.TL_starGiftUnique) starGift);
                        if (!this.Q.contains(Long.valueOf(qa9Var3.a))) {
                            this.P.add(qa9Var3);
                            this.Q.add(Long.valueOf(qa9Var3.a));
                        }
                    }
                }
            }
        }
        if (this.P.size() == this.O.size()) {
            for (int i9 = 0; i9 < this.P.size(); i9++) {
                qa9 qa9Var4 = (qa9) this.P.get(i9);
                qa9 qa9Var5 = (qa9) this.O.get(i9);
                if (qa9Var5 == null) {
                    qa9Var4.getClass();
                } else if (qa9Var5.a == qa9Var4.a) {
                }
            }
            z = false;
            for (i = 0; i < this.P.size(); i++) {
                qa9 qa9Var6 = (qa9) this.P.get(i);
                int i10 = 0;
                while (true) {
                    if (i10 >= this.O.size()) {
                        qa9Var2 = null;
                        break;
                    } else {
                        if (((qa9) this.O.get(i10)).a == qa9Var6.a) {
                            qa9Var2 = (qa9) this.O.get(i10);
                            break;
                        }
                        i10++;
                    }
                }
                if (qa9Var2 != null) {
                    qa9Var6.getClass();
                    qa9Var6.i = qa9Var2.i;
                    qa9Var6.l = qa9Var2.l;
                    qa9Var6.j = qa9Var2.j;
                    qa9Var6.k = qa9Var2.k;
                    qa9Var6.w = qa9Var2.w;
                    qa9Var6.x = qa9Var2.x;
                    qa9Var6.y = qa9Var2.y;
                    qa9Var6.m = qa9Var2.m;
                    qa9Var6.g = qa9Var2.g;
                    qa9Var6.h = qa9Var2.h;
                } else {
                    float M = an.M(22.5f);
                    int i11 = qa9Var6.d;
                    qa9Var6.i = new RadialGradient(0.0f, 0.0f, M, new int[]{i11, fqd.q1(0.0f, i11)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                    Paint paint = new Paint(1);
                    qa9Var6.j = paint;
                    paint.setShader(qa9Var6.i);
                    if (this.a && Build.VERSION.SDK_INT >= 33) {
                        qa9Var6.k = k55.a(qa9Var6.d);
                        qa9Var6.w = new p99(qa9Var6.a);
                        TLRPC.Document document = qa9Var6.f;
                        if (document != null) {
                            qa9Var6.x = new q99(this.c, document);
                            if (isAttachedToWindow()) {
                                qa9Var6.x.a.b(this);
                            }
                        }
                    }
                    TLRPC.Document document2 = qa9Var6.b;
                    int i12 = this.c;
                    if (document2 != null) {
                        qa9Var6.l = pn.l(i12, 0, document2);
                    } else {
                        qa9Var6.l = pn.m(i12, qa9Var6.c, null, 0);
                    }
                    go goVar = new go(this, 0L, 320L, (Interpolator) null);
                    qa9Var6.m = goVar;
                    goVar.f(true, 0.0f);
                    if (isAttachedToWindow()) {
                        qa9Var6.l.b(this);
                    }
                }
            }
            arrayList = new ArrayList();
            for (i2 = 0; i2 < this.R; i2 = cz6.f(i2, i2, 1, arrayList)) {
            }
            for (i3 = 0; i3 < this.O.size(); i3++) {
                qa9 qa9Var7 = (qa9) this.O.get(i3);
                int i13 = 0;
                while (true) {
                    if (i13 >= this.P.size()) {
                        qa9Var = null;
                        break;
                    } else {
                        if (((qa9) this.P.get(i13)).a == qa9Var7.a) {
                            qa9Var = (qa9) this.P.get(i13);
                            break;
                        }
                        i13++;
                    }
                }
                if (qa9Var == null) {
                    qa9Var7.l.o(this);
                    qa9Var7.l = null;
                    qa9Var7.i = null;
                    q99 q99Var = qa9Var7.x;
                    if (q99Var != null) {
                        q99Var.a.o(this);
                        qa9Var7.x = null;
                    }
                } else {
                    arrayList.remove(Integer.valueOf(qa9Var7.h));
                }
            }
            if (!arrayList.isEmpty()) {
                yg0 yg0Var = new yg0(arrayList);
                for (int i14 = 0; i14 < this.P.size(); i14++) {
                    qa9 qa9Var8 = (qa9) this.P.get(i14);
                    if (qa9Var8.h == -1) {
                        qa9Var8.h = ((Integer) yg0Var.e()).intValue();
                    }
                }
            }
            if (this.a) {
                int size = this.P.size();
                long[] jArr = new long[size];
                for (int i15 = 0; i15 < size; i15++) {
                    jArr[i15] = ((qa9) this.P.get(i15)).a;
                }
                o99 o99Var = this.W;
                ArrayList arrayList2 = o99Var.m;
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
                    n99 n99Var = (n99) obj;
                    Integer num = (Integer) hashMap.get(Long.valueOf(n99Var.a));
                    if (num != null) {
                        n99Var.b = num.intValue();
                        n99Var.N = false;
                    } else {
                        n99Var.N = true;
                    }
                }
                int size3 = arrayList2.size();
                n99 n99Var2 = null;
                int i18 = 0;
                while (i18 < size3) {
                    Object obj2 = arrayList2.get(i18);
                    i18++;
                    n99 n99Var3 = (n99) obj2;
                    if (!n99Var3.N && (n99Var2 == null || n99Var3.b == 0)) {
                        n99Var2 = n99Var3;
                    }
                }
                double d = n99Var2 != null ? n99Var2.e : 0.6d;
                int i19 = 0;
                while (i19 < size) {
                    if (((Integer) hashMap.get(Long.valueOf(jArr[i19]))).intValue() == i19 && o99Var.c(jArr[i19]) == null) {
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
                            n99 n99Var4 = (n99) obj3;
                            if (!n99Var4.N) {
                                i4 = size;
                                if (n99Var4.b == i19 - 3) {
                                    d2 = 3.141592653589793d + n99Var4.e;
                                    break;
                                }
                            } else {
                                i4 = size;
                            }
                            size = i4;
                        }
                        i5 = i19;
                        arrayList2.add(new n99(jArr[i19], i5, d2, o99Var.h * o99Var.i));
                    } else {
                        i4 = size;
                        i5 = i19;
                    }
                    i19 = i5 + 1;
                    size = i4;
                    i7 = 0;
                }
                n99 n99Var5 = o99Var.o;
                if (n99Var5 != null && n99Var5.N) {
                    o99Var.o = null;
                    o99Var.n = (byte) 0;
                }
                Collections.sort(arrayList2, new ev7((byte) 13));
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
            hb9 hb9Var = this.e0;
            if (z) {
                hb9Var.b++;
                return;
            }
            hb9Var.b = Math.max(0, hb9Var.b - 1);
            if (hb9Var.b == 0) {
                hb9Var.t = 0.0d;
                fb9 fb9Var = hb9Var.u;
                fb9Var.c = 0.0d;
                fb9Var.b = 0.0d;
                fb9Var.a = 0.0d;
                fb9Var.f = 0;
            }
            setAvatarBeat(1.0f);
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.M3 && ((Long) objArr[0]).longValue() == this.d) {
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
        qa9 qa9Var;
        float f6;
        float f7;
        float f8;
        double d;
        double d2;
        double d3;
        float f9;
        int i;
        float f10;
        p99 p99Var;
        double d4;
        double d5;
        double d6;
        double min;
        boolean z;
        double exp;
        double d7;
        double d8;
        double d9;
        sa9 sa9Var = this;
        if (!sa9Var.a) {
            float f11 = 0.5f;
            if (sa9Var.P.isEmpty() || sa9Var.r >= 1.0f || sa9Var.s <= 0.0f) {
                return;
            }
            float x = sa9Var.e.getX();
            float y = sa9Var.e.getY();
            float scaleX = sa9Var.e.getScaleX() * sa9Var.e.getWidth();
            float scaleY = sa9Var.e.getScaleY() * sa9Var.e.getHeight();
            float O = an.O(96.0f);
            float min2 = Math.min(x, (sa9Var.getWidth() - O) / 2.0f);
            float C = rw2.C(sa9Var.K, O, 2.0f, y);
            float max = Math.max(scaleX, O);
            float max2 = Math.max(scaleY, O);
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, sa9Var.getWidth(), sa9Var.J);
            float f12 = (max / 2.0f) + min2;
            float f13 = (max2 / 2.0f) + C;
            float f14 = (scaleX / 2.0f) + x;
            float f15 = (scaleY / 2.0f) + y;
            float f16 = sa9Var.J;
            float f17 = f16 / sa9Var.K;
            float l2 = Utilities.l((f16 - (a.getCurrentActionBarHeight() + an.m)) / an.M(50.0f));
            int i2 = 0;
            while (i2 < sa9Var.P.size()) {
                qa9 qa9Var2 = (qa9) sa9Var.P.get(i2);
                float f18 = qa9Var2.m.f(false, 1.0f);
                float V1 = an.V1(f11, 1.0f, f18);
                float f19 = f13;
                float h = jl4.h(1.0f, sa9Var.x, (1.0f - sa9Var.r) * f18, l2);
                int i3 = qa9Var2.h;
                float f20 = C;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            M = ((f12 * 2.0f) / 3.0f) - (an.M(12.0f) * f17);
                            f = (f20 + max2) - an.M(16.0f);
                        } else if (i3 == 3) {
                            M = (an.M(20.0f) * f17) + (1.5f * f12);
                            M2 = an.M(13.0f);
                        } else if (i3 != 4) {
                            M = (an.M(12.0f) * f17) + ((f12 * 4.0f) / 3.0f);
                            f = (f20 + max2) - an.M(16.0f);
                        } else {
                            M = (an.M(12.0f) * f17) + ((f12 * 4.0f) / 3.0f);
                            f = f20 - an.M(4.0f);
                        }
                        f2 = 0.9f;
                        float min3 = (!sa9Var.w || f18 >= 1.0f) ? sa9Var.s : Math.min(f18, sa9Var.s);
                        float f21 = f2 * 0.2f;
                        l = min3 >= 1.0f - f21 ? 1.0f : Utilities.l(((min3 - 0.32000002f) + f21) / 0.67999995f);
                        if (l < 1.0f) {
                            M = an.V1(f14, M, sa9Var.S.getInterpolation(l));
                            f = an.V1(f15, f, sa9Var.T.getInterpolation(l));
                            f3 = 2.0f;
                            V1 = an.V1(V1 / 2.0f, V1, l);
                        } else {
                            f3 = 2.0f;
                        }
                        if (h <= 0.0f) {
                            f4 = f15;
                            f5 = f12;
                            f11 = 0.5f;
                        } else {
                            float M3 = an.M(45.0f);
                            float f22 = V1;
                            float f23 = M3 / f3;
                            f4 = f15;
                            f5 = f12;
                            qa9Var2.n.set(M - f23, f - f23, M + f23, f + f23);
                            canvas.save();
                            canvas.translate(M, f);
                            canvas.rotate(0.0f);
                            float a = qa9Var2.o.a(0.1f) * f22;
                            canvas.scale(a, a);
                            qa9Var2.g.d();
                            qa9Var2.g.b(canvas, qa9Var2.d, h);
                            Paint paint = qa9Var2.j;
                            if (paint != null) {
                                paint.setAlpha((int) (h * 255.0f * 1.0f));
                                float f24 = (-M3) / 2.0f;
                                qa9Var = qa9Var2;
                                f11 = 0.5f;
                                canvas.drawRect(f24, f24, f23, f23, qa9Var2.j);
                            } else {
                                qa9Var = qa9Var2;
                                f11 = 0.5f;
                            }
                            if (qa9Var.l != null) {
                                int M4 = an.M(24.0f);
                                int i4 = (-M4) / 2;
                                int i5 = M4 / 2;
                                qa9Var.l.setBounds(i4, i4, i5, i5);
                                qa9Var.l.setAlpha((int) (h * 255.0f));
                                qa9Var.l.draw(canvas);
                            }
                            canvas.restore();
                        }
                        i2++;
                        sa9Var = this;
                        f13 = f19;
                        C = f20;
                        f15 = f4;
                        f12 = f5;
                    } else {
                        M = ((f12 * 2.0f) / 3.0f) - (an.M(6.0f) * f17);
                        f = f20 - an.M(4.0f);
                    }
                    f2 = 0.0f;
                    if (sa9Var.w) {
                    }
                    float f212 = f2 * 0.2f;
                    if (min3 >= 1.0f - f212) {
                    }
                    if (l < 1.0f) {
                    }
                    if (h <= 0.0f) {
                    }
                    i2++;
                    sa9Var = this;
                    f13 = f19;
                    C = f20;
                    f15 = f4;
                    f12 = f5;
                } else {
                    M = (f12 / 2.0f) - (an.M(20.0f) * f17);
                    M2 = an.M(13.0f);
                }
                f = f19 - M2;
                f2 = 1.6f;
                if (sa9Var.w) {
                }
                float f2122 = f2 * 0.2f;
                if (min3 >= 1.0f - f2122) {
                }
                if (l < 1.0f) {
                }
                if (h <= 0.0f) {
                }
                i2++;
                sa9Var = this;
                f13 = f19;
                C = f20;
                f15 = f4;
                f12 = f5;
            }
            canvas.restore();
            return;
        }
        sa9Var.U.clear();
        boolean z2 = !sa9Var.P.isEmpty() && sa9Var.r < 1.0f && sa9Var.s > 0.0f;
        sa9Var.V = z2;
        if (z2) {
            float x2 = sa9Var.e.getX();
            float y2 = sa9Var.e.getY();
            float scaleX2 = sa9Var.e.getScaleX() * sa9Var.e.getWidth();
            float scaleY2 = sa9Var.e.getScaleY() * sa9Var.e.getHeight();
            float O2 = an.O(96.0f);
            float min4 = Math.min(x2, (sa9Var.getWidth() - O2) / 2.0f);
            float C2 = rw2.C(sa9Var.K, O2, 2.0f, y2);
            float max3 = min4 + (Math.max(scaleX2, O2) / 2.0f);
            float max4 = (Math.max(scaleY2, O2) / 2.0f) + C2;
            float f25 = scaleX2 / 2.0f;
            float f26 = x2 + f25;
            float f27 = (scaleY2 / 2.0f) + y2;
            float f28 = an.p;
            boolean e = gl6.e(131072);
            o99 o99Var = sa9Var.W;
            float f29 = 1.0f;
            o99Var.a = max3 / f28;
            o99Var.b = max4 / f28;
            o99Var.c = r17 / f28;
            o99Var.d = Math.min(1.0d, (((sa9Var.getWidth() / 2.0f) / f28) - 4.0f) / 206.8d);
            o99 o99Var2 = sa9Var.W;
            o99Var2.getClass();
            o99Var2.e = an.m / f28;
            o99Var2.f = sa9Var.getWidth() / f28;
            o99 o99Var3 = sa9Var.W;
            o99Var3.g = sa9Var.J / f28;
            double d10 = 1.0d;
            double d11 = sa9Var.b ? 0.0d : 0.3499999940395355d;
            boolean z3 = true;
            if (o99Var3.h == d11) {
                f6 = 2.0f;
            } else {
                o99Var3.h = d11;
                ArrayList arrayList = o99Var3.m;
                int size = arrayList.size();
                f6 = 2.0f;
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    ((n99) obj).f = o99Var3.i * d11;
                }
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            long j = sa9Var.b0;
            if (j != uptimeMillis) {
                if (j == 0) {
                    min = 0.0d;
                    d = 6.283185307179586d;
                } else {
                    d = 6.283185307179586d;
                    min = Math.min(uptimeMillis - j, 100L) / 1000.0d;
                }
                sa9Var.b0 = uptimeMillis;
                hb9 hb9Var = sa9Var.e0;
                int i7 = sa9Var.c;
                d2 = 0.001d;
                long j2 = sa9Var.d;
                if (hb9Var.b > 0) {
                    MediaController x3 = MediaController.x();
                    f7 = f28;
                    rp7 rp7Var = x3.U0;
                    f8 = f25;
                    hh7 hh7Var = x3.y0;
                    if (rp7Var != null && rp7Var.a == i7 && rp7Var.b == j2 && hh7Var != null && !x3.G()) {
                        if (hb9Var.a.tryLock()) {
                            try {
                                if (hb9Var.f == null || Double.isNaN(hb9Var.i)) {
                                    z = false;
                                } else {
                                    z = hb9Var.f.d(((MediaController.x().y0 == null ? -1L : r3.z(r5)) / 1000.0d) - hb9Var.i, hb9Var.v);
                                }
                            } finally {
                                hb9Var.a.unlock();
                            }
                        } else {
                            z = hb9Var.w;
                        }
                        hb9Var.w = z;
                        double d12 = !z ? 1.0d : 0.0d;
                        double d13 = hb9Var.t;
                        exp = ((1.0d - Math.exp((-Math.min(Math.max(min, 0.0d), 0.1d)) / 0.35d)) * (d12 - d13)) + d13;
                        hb9Var.t = exp;
                        if (exp >= 0.001d) {
                            d7 = 0.0d;
                            hb9Var.t = 0.0d;
                        } else if (z) {
                            fb9 fb9Var = hb9Var.u;
                            fb9 fb9Var2 = hb9Var.v;
                            fb9Var.a = fb9Var2.a;
                            fb9Var.b = fb9Var2.b;
                            fb9Var.c = fb9Var2.c;
                            fb9Var.f = fb9Var2.f;
                            int i8 = 0;
                            while (true) {
                                fb9 fb9Var3 = hb9Var.v;
                                if (i8 >= fb9Var3.f) {
                                    break;
                                }
                                fb9 fb9Var4 = hb9Var.u;
                                fb9Var4.d[i8] = fb9Var3.d[i8];
                                fb9Var4.e[i8] = fb9Var3.e[i8];
                                i8++;
                            }
                            d7 = 0.0d;
                            double d14 = sa9Var.e0.w ? 1.0d : d7;
                            double d15 = d / (d14 > d7 ? 0.9d : 0.6d);
                            if (min > d7) {
                                double d16 = sa9Var.i0;
                                d8 = min;
                                double d17 = sa9Var.h0;
                                double d18 = ((((d14 - d17) * (d15 * d15)) - ((d15 * 2.0d) * d16)) * d8) + d16;
                                sa9Var.i0 = d18;
                                double d19 = (d18 * d8) + d17;
                                sa9Var.h0 = d19;
                                if (Math.abs(d19 - d14) < 0.001d && Math.abs(sa9Var.i0) < 0.001d) {
                                    sa9Var.h0 = d14;
                                    sa9Var.i0 = 0.0d;
                                }
                            } else {
                                d8 = min;
                            }
                            d9 = d8;
                            sa9Var.W.h(d9, uptimeMillis / 1000.0d, sa9Var.b, sa9Var.e0);
                            if (e && min > d7) {
                                sa9Var.c0 = (float) ((sa9Var.c0 + d9) % 3600.0d);
                                sa9Var.d0 = (float) (((0.8999999761581421d * d9) + sa9Var.d0) % 3600.0d);
                            }
                            d3 = d9;
                        } else {
                            d7 = 0.0d;
                        }
                        fb9 fb9Var5 = hb9Var.u;
                        fb9Var5.c = d7;
                        fb9Var5.b = d7;
                        fb9Var5.a = d7;
                        fb9Var5.f = 0;
                        if (sa9Var.e0.w) {
                        }
                        double d152 = d / (d14 > d7 ? 0.9d : 0.6d);
                        if (min > d7) {
                        }
                        d9 = d8;
                        sa9Var.W.h(d9, uptimeMillis / 1000.0d, sa9Var.b, sa9Var.e0);
                        if (e) {
                            sa9Var.c0 = (float) ((sa9Var.c0 + d9) % 3600.0d);
                            sa9Var.d0 = (float) (((0.8999999761581421d * d9) + sa9Var.d0) % 3600.0d);
                        }
                        d3 = d9;
                    }
                } else {
                    f7 = f28;
                    f8 = f25;
                }
                z = false;
                hb9Var.w = z;
                if (!z) {
                }
                double d132 = hb9Var.t;
                exp = ((1.0d - Math.exp((-Math.min(Math.max(min, 0.0d), 0.1d)) / 0.35d)) * (d12 - d132)) + d132;
                hb9Var.t = exp;
                if (exp >= 0.001d) {
                }
                fb9 fb9Var52 = hb9Var.u;
                fb9Var52.c = d7;
                fb9Var52.b = d7;
                fb9Var52.a = d7;
                fb9Var52.f = 0;
                if (sa9Var.e0.w) {
                }
                double d1522 = d / (d14 > d7 ? 0.9d : 0.6d);
                if (min > d7) {
                }
                d9 = d8;
                sa9Var.W.h(d9, uptimeMillis / 1000.0d, sa9Var.b, sa9Var.e0);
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
            o99 o99Var4 = sa9Var.W;
            float[] fArr = sa9Var.a0;
            double[] dArr = o99Var4.t;
            jc6[] jc6VarArr = o99.y;
            int length = jc6VarArr.length;
            double d20 = 0.0d;
            int i9 = 0;
            double d21 = 0.0d;
            while (i9 < length) {
                jc6[] jc6VarArr2 = jc6VarArr;
                jc6 jc6Var = jc6VarArr2[i9];
                int i10 = length;
                int i11 = i9;
                double d22 = o99Var4.d * jc6Var.e * 1.4d;
                int i12 = 0;
                while (i12 < 36) {
                    o99Var4.f(jc6Var, (i12 * d) / 36.0d, dArr);
                    d21 = Math.max(d21, Math.abs(dArr[0] - o99Var4.a) + d22);
                    d20 = Math.max(d20, Math.abs(dArr[1] - o99Var4.b) + d22);
                    i12++;
                    f26 = f26;
                }
                jc6VarArr = jc6VarArr2;
                length = i10;
                i9 = i11 + 1;
            }
            float f30 = f26;
            fArr[0] = (float) d21;
            fArr[1] = (float) d20;
            sa9Var.w0 = max3;
            sa9Var.x0 = max4;
            float[] fArr2 = sa9Var.a0;
            sa9Var.y0 = fArr2[0] * f7;
            sa9Var.z0 = fArr2[1] * f7;
            float l3 = Utilities.l((sa9Var.J - (a.getCurrentActionBarHeight() + an.m)) / an.M(50.0f));
            int i13 = 0;
            while (i13 < sa9Var.P.size()) {
                qa9 qa9Var3 = (qa9) sa9Var.P.get(i13);
                n99 c = sa9Var.W.c(qa9Var3.a);
                qa9Var3.v = c;
                if (c == null) {
                    f10 = l3;
                    i = i13;
                } else {
                    if (d3 <= 0.0d || (p99Var = qa9Var3.w) == null) {
                        f9 = l3;
                        i = i13;
                    } else {
                        double d23 = c.A;
                        double d24 = c.B;
                        double d25 = c.D;
                        double d26 = c.m;
                        i = i13;
                        boolean[] zArr = p99Var.l;
                        double[] dArr2 = p99Var.d;
                        double[] dArr3 = p99Var.c;
                        double[] dArr4 = p99Var.f;
                        double[] dArr5 = p99Var.n;
                        double[] dArr6 = p99Var.m;
                        double[] dArr7 = p99Var.b;
                        double[] dArr8 = p99Var.a;
                        f9 = l3;
                        double min5 = Math.min(Math.max(d3, 0.0d), 0.03333333333333333d);
                        boolean z4 = p99Var.o;
                        double d27 = p99Var.p;
                        double d28 = p99Var.q;
                        p99Var.o = z3;
                        p99Var.p = d23;
                        p99Var.q = d24;
                        if (min5 > 0.0d && z4 && d25 > d10) {
                            double d29 = (d23 - d27) / min5;
                            double d30 = (d24 - d28) / min5;
                            double d31 = p99Var.r;
                            double d32 = p99Var.s;
                            double d33 = -min5;
                            double exp2 = d10 - Math.exp(d33 / 0.03d);
                            double d34 = p99Var.r;
                            p99Var.r = ((d29 - d34) * exp2) + d34;
                            double d35 = p99Var.s;
                            p99Var.s = ((d30 - d35) * exp2) + d35;
                            double exp3 = d10 - Math.exp(d33 / 0.05d);
                            double d36 = p99Var.t;
                            double d37 = ((((p99Var.r - d31) / min5) - d36) * exp3) + d36;
                            p99Var.t = d37;
                            double d38 = p99Var.u;
                            double d39 = ((((p99Var.s - d32) / min5) - d38) * exp3) + d38;
                            p99Var.u = d39;
                            double d40 = 0.9d / d25;
                            double d41 = (-d37) * d40;
                            double d42 = (-d39) * d40;
                            double hypot = ((Math.hypot(d37, d39) / d25) * min5 * 0.08d) + p99Var.v;
                            double d43 = d10;
                            double min6 = Math.min(hypot, d43);
                            p99Var.v = min6;
                            p99Var.v = min6 * Math.exp(d33 / 1.6d);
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
                                double d55 = p99Var.v;
                                double d56 = (d55 * 0.9d) + 0.08d;
                                double d57 = d55;
                                double d58 = (-d54) * d56;
                                double d59 = d56 * d53;
                                if (d57 > 0.02d) {
                                    double cos = (Math.cos((d54 * 4.0d) - dArr4[i19]) * Math.sin((dArr4[i19] * 3.0d) + (d53 * 5.0d)) * 1.2d * p99Var.v) + d58;
                                    double cos2 = Math.cos((4.0d * d53) + dArr4[i19]) * 1.2d;
                                    double d60 = p99Var.v;
                                    d59 = (cos2 * d60) + d59;
                                    d57 = d60;
                                    d58 = cos;
                                }
                                double d61 = 3.0d - (1.8d * d57);
                                double d62 = p99Var.j[i19];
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
                    float min8 = (sa9Var.w || l4 >= f29) ? sa9Var.s : Math.min(l4, sa9Var.s);
                    float f34 = c.d * 0.16f;
                    float l5 = min8 >= f29 - f34 ? f29 : Utilities.l(((min8 - 0.32f) + f34) / 0.68f);
                    if (l5 < f29) {
                        f31 = an.V1(f30, f31, sa9Var.S.getInterpolation(l5));
                        f32 = an.V1(f27, f32, sa9Var.T.getInterpolation(l5));
                        f33 = an.V1(f33 / f6, f33, l5);
                    }
                    qa9Var3.p = f31;
                    qa9Var3.q = f32;
                    qa9Var3.r = f33;
                    double d75 = c.C;
                    float f35 = (float) d75;
                    qa9Var3.s = f35;
                    qa9Var3.t = (float) (d75 + (c.F ? 500 : 0));
                    float f36 = f29;
                    f10 = f9;
                    qa9Var3.u = an.V1(0.75f, f36, (Utilities.i(f35 / 100.0f, f36, -1.0f) + f36) / f6) * jl4.h(f36, sa9Var.x, f36 - sa9Var.r, f10);
                    sa9Var.U.add(qa9Var3);
                }
                i13 = i + 1;
                l3 = f10;
                z3 = true;
                f29 = 1.0f;
            }
            Collections.sort(sa9Var.U, new ev7((byte) 15));
            sa9Var.m0 = f30 / f7;
            sa9Var.n0 = f27 / f7;
            sa9Var.o0 = f8 / f7;
            float max6 = (1.0f - sa9Var.x) * ((float) Math.max(sa9Var.h0, 0.0d));
            float l6 = Utilities.l((sa9Var.r - 0.05f) / 0.55f);
            float l7 = Utilities.l((sa9Var.s - 0.0f) / 0.5f);
            sa9Var.j0 = (3.0f - (l7 * f6)) * l7 * l7 * (1.0f - ((3.0f - (l6 * f6)) * (l6 * l6))) * max6;
            IntSupplier intSupplier = sa9Var.g0;
            sa9Var.k0 = (intSupplier == null || intSupplier.getAsInt() == 0) ? 0.0f : sa9Var.j0;
            sa9Var.setAvatarBeat((!e || sa9Var.j0 <= 0.001f) ? 1.0f : (((float) (sa9Var.e0.b(0.0d) * 0.05d)) * sa9Var.j0) + 1.0f);
            sa9Var.s0 = 0;
            for (int i20 = 0; i20 < sa9Var.U.size() && sa9Var.s0 < 16; i20++) {
                qa9 qa9Var4 = (qa9) sa9Var.U.get(i20);
                n99 n99Var = qa9Var4.v;
                if (qa9Var4.k != null && n99Var != null) {
                    int i21 = sa9Var.s0;
                    int i22 = i21 * 7;
                    int i23 = qa9Var4.d;
                    float f37 = ((i23 >> 16) & q28.d4) / 255.0f;
                    float f38 = ((i23 >> 8) & q28.d4) / 255.0f;
                    float f39 = (i23 & q28.d4) / 255.0f;
                    float[] fArr3 = sa9Var.q0;
                    float[] fArr4 = sa9Var.r0;
                    float f40 = qa9Var4.p / f7;
                    fArr4[i22] = f40;
                    fArr3[i22] = f40;
                    int i24 = i22 + 1;
                    float f41 = qa9Var4.q / f7;
                    fArr4[i24] = f41;
                    fArr3[i24] = f41;
                    int i25 = i22 + 2;
                    float f42 = qa9Var4.r;
                    float f43 = qa9Var4.u;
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
                    fArr3[i29] = (float) n99Var.I;
                    fArr4[i29] = (qa9Var4.s > 0.0f ? 1.0f : 0.55f) * f43;
                    sa9Var.s0 = i21 + 1;
                }
            }
        } else {
            sa9Var.b0 = 0L;
            sa9Var.setAvatarBeat(1.0f);
        }
        sa9Var.a(canvas, false);
        v69 v69Var = sa9Var.n;
        if (v69Var != null) {
            v69Var.invalidate();
        }
    }

    public View getFrontLayer() {
        if (!this.a) {
            return null;
        }
        v69 v69Var = this.n;
        if (v69Var != null) {
            return v69Var;
        }
        v69 v69Var2 = new v69((byte) 1, getContext(), this);
        this.n = v69Var2;
        return v69Var2;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        v69 v69Var = this.n;
        if (v69Var != null) {
            v69Var.invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        this.b = an.x0() == 0.0f;
        q28.f(this.c).b(this, q28.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qa9 qa9Var = (qa9) obj;
            qa9Var.l.b(this);
            q99 q99Var = qa9Var.x;
            if (q99Var != null) {
                q99Var.a.b(this);
            }
        }
        c();
        d();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        q28.f(this.c).n(this, q28.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qa9 qa9Var = (qa9) obj;
            qa9Var.l.o(this);
            q99 q99Var = qa9Var.x;
            if (q99Var != null) {
                q99Var.a.o(this);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qa9 qa9Var;
        qa9 qa9Var2;
        if (this.h && !this.a) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.P;
                if (i >= arrayList.size()) {
                    qa9Var = null;
                    break;
                }
                if (((qa9) arrayList.get(i)).n.contains(x, y)) {
                    qa9Var = (qa9) arrayList.get(i);
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() == 0) {
                this.G0 = qa9Var;
                if (qa9Var != null) {
                    qa9Var.o.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                qa9 qa9Var3 = this.G0;
                if (qa9Var3 != qa9Var && qa9Var3 != null) {
                    qa9Var3.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 1) {
                qa9 qa9Var4 = this.G0;
                if (qa9Var4 != null) {
                    f31.u(getContext(), "https://t.me/nft/" + qa9Var4.e);
                    this.G0.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 3 && (qa9Var2 = this.G0) != null) {
                qa9Var2.o.c(false);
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
        v69 v69Var = this.n;
        if (v69Var != null) {
            v69Var.invalidate();
        }
    }

    public void setBubbles(boolean z) {
        this.a = Build.VERSION.SDK_INT >= 33 && pwa.o() >= 2 && z;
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

    public void setLensBackground(ra9 ra9Var) {
        this.t0 = ra9Var;
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.M == f) {
            return;
        }
        this.M = f;
        invalidate();
    }
}
