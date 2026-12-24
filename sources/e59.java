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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class e59 extends View implements tw7 {
    public static final float[] E0 = new float[128];
    public float A0;
    public float B0;
    public VelocityTracker C0;
    public c59 D0;
    public float E;
    public float F;
    public float G;
    public float H;
    public final gn I;
    public float J;
    public r8b K;
    public final ArrayList L;
    public final ArrayList M;
    public final HashSet N;
    public int O;
    public final DecelerateInterpolator P;
    public final LinearInterpolator Q;
    public final ArrayList R;
    public boolean S;
    public final a49 T;
    public final float[] U;
    public long V;
    public float W;
    public boolean a;
    public float a0;
    public boolean b;
    public final u59 b0;
    public final int c;
    public boolean c0;
    public final long d;
    public IntSupplier d0;
    public final bm6 e;
    public double e0;
    public final z09 f;
    public double f0;
    public float g0;
    public boolean h;
    public float h0;
    public float i0;
    public float j0;
    public float k0;
    public float l0;
    public Object m0;
    public g19 n;
    public final float[] n0;
    public final float[] o0;
    public int p0;
    public d59 q0;
    public float r;
    public o05 r0;
    public float s;
    public o05 s0;
    public float t0;
    public float u0;
    public float v0;
    public boolean w;
    public float w0;
    public float x;
    public boolean x0;
    public float y;
    public boolean y0;
    public boolean z0;

    public e59(Context context, int i, long j, bm6 bm6Var, z09 z09Var) {
        super(context);
        this.a = Build.VERSION.SDK_INT >= 33 && hqa.o() >= 2;
        this.h = true;
        this.I = new gn(this, 0L, 350L, a73.h);
        this.J = 1.0f;
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.N = new HashSet();
        this.P = new DecelerateInterpolator();
        this.Q = new LinearInterpolator();
        this.R = new ArrayList();
        this.T = new a49();
        this.U = new float[2];
        this.b0 = u59.x;
        this.i0 = 1.0f;
        this.n0 = new float[xw7.w1];
        this.o0 = new float[xw7.w1];
        this.c = i;
        this.d = j;
        this.e = bm6Var;
        this.f = z09Var;
    }

    private void setAvatarBeat(float f) {
        if (this.i0 != f) {
            this.i0 = f;
            z09 z09Var = this.f;
            z09Var.setPivotX(f == 1.0f ? 0.0f : z09Var.getWidth() / 2.0f);
            z09Var.setPivotY(f != 1.0f ? z09Var.getHeight() / 2.0f : 0.0f);
            z09Var.setScaleX(f);
            z09Var.setScaleY(f);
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
        o05 o05Var;
        float f;
        o05 o05Var2;
        int i;
        boolean z2;
        float f2;
        int i2;
        boolean z3;
        float f3;
        float f4;
        int i3;
        o05 o05Var3;
        float f5;
        c59 c59Var;
        float f6;
        float f7;
        float f8;
        float B;
        float f9;
        Canvas canvas2;
        double d;
        double d2;
        c49 c49Var;
        Bitmap a;
        float f10;
        float f11;
        Canvas canvas3 = canvas;
        boolean z4 = z;
        if (!this.S) {
            return;
        }
        int i4 = 33;
        boolean z5 = true;
        if (this.q0 == null || !canvas3.isHardwareAccelerated() || Build.VERSION.SDK_INT < 33) {
            o05Var = null;
        } else {
            bm6 bm6Var = this.e;
            o05 o05Var4 = z4 ? this.s0 : this.r0;
            if (o05Var4 == null) {
                o05Var4 = new o05();
                if (z4) {
                    this.s0 = o05Var4;
                } else {
                    this.r0 = o05Var4;
                }
            }
            Canvas a2 = o05Var4.a(getWidth(), getHeight());
            ProfileActivity profileActivity = ((oz8) this.q0).b;
            RectF rectF = ProfileActivity.g7;
            float[] fArr = profileActivity.n6;
            if (profileActivity.d1 != null) {
                profileActivity.h2(fArr);
                a2.save();
                a2.translate(profileActivity.d1.getX() - fArr[0], profileActivity.d1.getY() - fArr[1]);
                b39 b39Var = profileActivity.d1;
                b39Var.Q = true;
                b39Var.draw(a2);
                b39Var.Q = false;
                a2.restore();
            }
            if (z4 && bm6Var.getVisibility() == 0 && bm6Var.getAlpha() > 0.0f) {
                a2.save();
                a2.translate(bm6Var.getLeft(), bm6Var.getTop());
                a2.concat(bm6Var.getMatrix());
                bm6Var.draw(a2);
                a2.restore();
            }
            o05Var4.b();
            o05Var = o05Var4;
        }
        canvas3.save();
        canvas3.clipRect(0.0f, 0.0f, getWidth(), this.G);
        float f12 = 0.001f;
        float f13 = 1.0f;
        if (canvas3.isHardwareAccelerated() && Build.VERSION.SDK_INT >= 33) {
            if (z4) {
                float l = Utilities.l((this.r - 0.0f) / 0.1f);
                float f14 = (1.0f - this.x) * (1.0f - ((3.0f - (l * 2.0f)) * (l * l)));
                if (this.p0 != 0 && f14 > 0.01f && this.l0 > 1.0f) {
                    if (this.m0 == null) {
                        v05 a3 = v05.a();
                        this.m0 = a3;
                        if (a3 == null) {
                            this.m0 = Boolean.FALSE;
                        }
                    }
                    Object obj = this.m0;
                    v05 v05Var = obj instanceof v05 ? (v05) obj : null;
                    if (v05Var != null) {
                        v05Var.d(this.j0, this.k0, this.l0, f14, this.p0, this.o0);
                        float f15 = bm.p;
                        float f16 = (this.l0 * 1.04f) + 4.0f;
                        canvas3.save();
                        canvas3.scale(f15, f15);
                        float f17 = this.j0;
                        float f18 = this.k0;
                        canvas3.drawRect(f17 - f16, f18 - f16, f17 + f16, f18 + f16, v05Var.b);
                        canvas3.restore();
                    }
                }
            } else if (this.h0 > 0.001f) {
                if (this.m0 == null) {
                    v05 a4 = v05.a();
                    this.m0 = a4;
                    if (a4 == null) {
                        this.m0 = Boolean.FALSE;
                    }
                }
                Object obj2 = this.m0;
                v05 v05Var2 = obj2 instanceof v05 ? (v05) obj2 : null;
                if (v05Var2 != null) {
                    int s = p0c.s(this.d0.getAsInt(), 1308622847);
                    boolean e = nf6.e(131072);
                    u59 u59Var = this.b0;
                    float f19 = (float) u59Var.t;
                    float f20 = this.j0;
                    float f21 = this.k0;
                    float f22 = this.l0;
                    float f23 = this.h0;
                    if (e) {
                        s59 s59Var = u59Var.u;
                        f = 0.0f;
                        o05Var2 = o05Var;
                        float f24 = ((float) s59Var.a) * f19;
                        f11 = ((float) s59Var.b) * f19;
                        f10 = f24;
                    } else {
                        f = 0.0f;
                        o05Var2 = o05Var;
                        f10 = 0.0f;
                        f11 = 0.0f;
                    }
                    v05Var2.c(f20, f21, f22, f23, f10, f11, s, this.n0, this.p0);
                    v05Var2.b(canvas3, getWidth(), this.G, bm.p);
                    i = 0;
                    while (i < this.R.size()) {
                        c59 c59Var2 = (c59) this.R.get(i);
                        if ((c59Var2.t >= f ? z5 : false) == z4) {
                            e59 e59Var = c59Var2.z;
                            if (c59Var2.u > f) {
                                float f25 = c59Var2.r;
                                if (f25 >= 0.5f) {
                                    float f26 = bm.p;
                                    f3 = f12;
                                    float f27 = f25 * f26;
                                    RectF rectF2 = c59Var2.n;
                                    float f28 = c59Var2.p;
                                    f2 = f13;
                                    float f29 = c59Var2.q;
                                    rectF2.set(f28 - f27, f29 - f27, f28 + f27, f29 + f27);
                                    boolean z6 = (c59Var2.k == null || !canvas3.isHardwareAccelerated()) ? false : z5;
                                    if (!z6 || Build.VERSION.SDK_INT < i4) {
                                        f5 = f25;
                                        i2 = i;
                                        z3 = z5;
                                        c59Var = c59Var2;
                                        f6 = f26;
                                        o05Var3 = o05Var2;
                                        f7 = 0.5f;
                                        canvas3.save();
                                        canvas3.translate(c59Var.p, c59Var.q);
                                        float f30 = f5 / 21.0f;
                                        canvas3.scale(f30, f30);
                                        Paint paint = c59Var.j;
                                        if (paint != null) {
                                            paint.setAlpha((int) (c59Var.u * 255.0f));
                                            f4 = 0.0f;
                                            canvas3.drawCircle(0.0f, 0.0f, bm.M(10.0f) + bm.M(21.0f), c59Var.j);
                                        } else {
                                            f4 = 0.0f;
                                        }
                                        c59Var.g.d();
                                        c59Var.g.b(canvas3, p0c.p1(0.9f, -1), c59Var.u);
                                        canvas3.restore();
                                    } else {
                                        z39 z39Var = c59Var2.v;
                                        float f31 = z39Var == null ? f : (float) z39Var.m;
                                        if (!c59Var2.y && (c49Var = c59Var2.x) != null && (a = c49Var.a()) != null) {
                                            c59Var2.k.d(a);
                                            c59Var2.y = z5;
                                        }
                                        p05 p05Var = c59Var2.k;
                                        float[] fArr2 = E0;
                                        b49 b49Var = c59Var2.w;
                                        i2 = i;
                                        double d3 = f25;
                                        z3 = z5;
                                        double d4 = e59Var.W;
                                        f5 = f25;
                                        double d5 = f31;
                                        double d6 = e59Var.T.l;
                                        float f32 = f31;
                                        boolean[] zArr = b49Var.l;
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
                                                double min2 = Math.min(((Math.sin((b49Var.i[i5] * d4) + b49Var.f[i5]) * 0.5d) + 0.5d) * d9 * ((d6 * 0.8d) + d7), d7);
                                                double d10 = ((0.2d * min2) + 0.8d) * b49Var.e[i5] * d;
                                                if (zArr[i5]) {
                                                    d7 = 1.0d;
                                                    d2 = (2.0d * min) + 1.0d;
                                                } else {
                                                    d7 = 1.0d;
                                                    d2 = 1.0d;
                                                }
                                                double d11 = d10 * d2 * ((0.45d * d6) + d7);
                                                double d12 = ((0.1d * d6) + d7) * d;
                                                double d13 = -((b49Var.h[i5] * d4) + b49Var.g[i5]);
                                                int i7 = i6 << 3;
                                                fArr2[i7] = (float) (b49Var.a[i5] * d12);
                                                fArr2[i7 + 1] = (float) (b49Var.b[i5] * d12);
                                                fArr2[i7 + 2] = (float) d11;
                                                fArr2[i7 + 3] = (float) Math.cos(d13);
                                                fArr2[i7 + 4] = (float) Math.sin(d13);
                                                fArr2[i7 + 5] = (float) (((0.55d * min2) + 0.35d) * d9);
                                                fArr2[i7 + 6] = (float) (0.4d * min2);
                                                fArr2[i7 + 7] = b49Var.k[i5] ? f2 : f;
                                                i6++;
                                            }
                                            i5++;
                                            d3 = d;
                                        }
                                        p05Var.e(i6, fArr2);
                                        c59Var = c59Var2;
                                        float l2 = Utilities.l((-c59Var.s) / 100.0f) * 0.08f;
                                        float l3 = (f2 - (Utilities.l(f32) * 0.45f)) * 1.05f * (z39Var == null ? f2 : (float) z39Var.J);
                                        float min3 = (float) Math.min(z39Var == null ? 0.0d : z39Var.I, 1.4d);
                                        float f33 = e59Var.h0;
                                        float z7 = (f33 * 0.25f) + m0c.z(f33, 1.3f, f2, min3);
                                        p05 p05Var2 = c59Var.k;
                                        float f34 = e59Var.W;
                                        float f35 = e59Var.a0;
                                        if (z39Var != null) {
                                            p05Var2.c(f5, f2 / f26, f34, f35, l3, l2, z7, f32 + f2, (float) z39Var.p, (float) z39Var.q, (float) z39Var.y, (float) z39Var.z, c59Var.u);
                                            f2 = 1.0f;
                                        } else {
                                            f2 = f2;
                                            p05Var2.c(f5, f2 / f26, f34, f35, l3, l2, z7, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, c59Var.u);
                                        }
                                        if (o05Var2 != null) {
                                            p05 p05Var3 = c59Var.k;
                                            o05Var3 = o05Var2;
                                            RenderNode renderNode = o05Var3.a;
                                            float f36 = c59Var.p;
                                            float f37 = c59Var.q;
                                            if (e59Var.h0 <= f3) {
                                                B = f;
                                                f7 = 0.5f;
                                                canvas2 = canvas;
                                                f6 = f26;
                                                f9 = f5;
                                            } else {
                                                if (nf6.e(131072)) {
                                                    u59 u59Var2 = e59Var.b0;
                                                    f8 = (float) (u59Var2.t * u59Var2.u.b);
                                                } else {
                                                    f8 = f;
                                                }
                                                f7 = 0.5f;
                                                B = m0c.B(f8, 0.14f, 0.5f, e59Var.h0);
                                                f6 = f26;
                                                f9 = f5;
                                                canvas2 = canvas;
                                            }
                                            p05Var3.b(canvas2, renderNode, f36, f37, f9, f6, B);
                                            canvas3 = canvas2;
                                            f5 = f9;
                                        } else {
                                            canvas3 = canvas;
                                            f6 = f26;
                                            o05Var3 = o05Var2;
                                            f7 = 0.5f;
                                        }
                                        canvas3.save();
                                        canvas3.translate(c59Var.p, c59Var.q);
                                        canvas3.scale(f6, f6);
                                        p05 p05Var4 = c59Var.k;
                                        float f38 = f;
                                        canvas3.drawCircle(f38, f38, p05Var4.a + p05Var4.b, p05Var4.c);
                                        canvas3.restore();
                                        f4 = 0.0f;
                                    }
                                    if (c59Var.l != null) {
                                        canvas3.save();
                                        canvas3.translate(c59Var.p, c59Var.q);
                                        int i8 = (int) ((26.0f * f27) / 21.0f);
                                        if (z6) {
                                            float f39 = e59Var.W;
                                            canvas3.translate(0.07f * f27 * ((float) Math.sin(0.43f * f39)), m0c.z((float) Math.sin(f39 * 1.1f), 0.03f, ((float) Math.sin((0.61f * f39) + f2)) * 0.06f, f27));
                                            canvas3.rotate(((float) Math.sin(f39 * f7)) * 5.0f);
                                        }
                                        int i9 = (-i8) / 2;
                                        int i10 = i8 / 2;
                                        c59Var.l.setBounds(i9, i9, i10, i10);
                                        c59Var.l.setAlpha((int) (c59Var.u * 255.0f));
                                        c59Var.l.draw(canvas3);
                                        canvas3.restore();
                                    }
                                    if (z6) {
                                        i3 = 33;
                                        if (Build.VERSION.SDK_INT >= 33) {
                                            canvas3.save();
                                            canvas3.translate(c59Var.p, c59Var.q);
                                            canvas3.scale(f6, f6);
                                            float f40 = f5 * 1.1f;
                                            float f41 = -f40;
                                            canvas3.drawRect(f41, f41, f40, f40, c59Var.k.d);
                                            canvas.restore();
                                        }
                                    } else {
                                        i3 = 33;
                                    }
                                    z4 = z;
                                    f = f4;
                                    o05Var2 = o05Var3;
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
                        o05Var3 = o05Var2;
                        z4 = z;
                        f = f4;
                        o05Var2 = o05Var3;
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
                        if (!nf6.e(131072)) {
                            a49 a49Var = this.T;
                            if (a49Var.n == 0) {
                                double d14 = a49Var.h;
                                ArrayList arrayList = a49Var.m;
                                if (d14 != 0.0d) {
                                    z2 = !arrayList.isEmpty();
                                } else {
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    while (i11 < size) {
                                        Object obj3 = arrayList.get(i11);
                                        i11++;
                                        z39 z39Var2 = (z39) obj3;
                                        if (Math.abs(z39Var2.f) <= 0.001d) {
                                            if (Math.abs(z39Var2.i) + Math.abs(z39Var2.h) + Math.abs(z39Var2.g) <= 0.05d) {
                                                if (Math.abs(z39Var2.l) + Math.abs(z39Var2.k) + Math.abs(z39Var2.j) <= 0.5d && Math.abs(z39Var2.m) <= 0.001d && Math.abs(z39Var2.n) <= 0.01d && Math.abs(z39Var2.L - (!z39Var2.N ? 1 : 0)) <= 0.001d && Math.abs(z39Var2.M) <= 0.01d && Math.hypot(z39Var2.p, z39Var2.q) <= 0.05d && Math.hypot(z39Var2.r, z39Var2.s) <= 0.5d && Double.isNaN(z39Var2.o) && Math.hypot(z39Var2.y, z39Var2.z) <= 0.001d && Math.abs(z39Var2.G) <= 0.001d) {
                                                }
                                            }
                                        }
                                    }
                                    z2 = false;
                                }
                                if (!z2) {
                                    u59 u59Var3 = this.b0;
                                    if (u59Var3.t <= 0.001d && ((u59Var3.b <= 0 || !u59Var3.w) && this.e0 == 0.0d && this.f0 == 0.0d)) {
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
        o05Var2 = o05Var;
        i = 0;
        while (i < this.R.size()) {
        }
        boolean z82 = z5;
        canvas.restore();
        if (z) {
        }
    }

    public final boolean b(float f, float f2) {
        return this.a && this.h && this.S && getVisibility() == 0 && getAlpha() >= 1.0f && this.r <= 0.0f && this.s >= 1.0f && f2 <= this.G && Math.abs(f - this.t0) <= this.v0 && Math.abs(f2 - this.u0) <= this.w0;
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
        c59 c59Var;
        c59 c59Var2;
        if (!pk7.u1(this.c).n4.a2.f) {
            return;
        }
        this.O = pk7.u1(this.c).n4.Y1.f();
        this.L.clear();
        this.L.addAll(this.M);
        this.M.clear();
        this.N.clear();
        long j = this.d;
        int i6 = this.c;
        if (j >= 0) {
            TLRPC.User Z1 = pk7.u1(i6).Z1(Long.valueOf(this.d));
            if (Z1 != null) {
                emojiStatus = Z1.emoji_status;
            }
            emojiStatus = null;
        } else {
            TLRPC.User Z12 = pk7.u1(i6).Z1(Long.valueOf(-this.d));
            if (Z12 != null) {
                emojiStatus = Z12.emoji_status;
            }
            emojiStatus = null;
        }
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            this.N.add(Long.valueOf(((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id));
        }
        int i7 = 0;
        r8b D = a9b.v(this.c, false).D(this.d, true);
        this.K = D;
        if (D != null) {
            for (int i8 = 0; i8 < this.K.l.size(); i8++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.K.l.get(i8);
                if (!savedStarGift.unsaved && savedStarGift.pinned_to_top) {
                    TL_stars.StarGift starGift = savedStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        c59 c59Var3 = new c59(this, (TL_stars.TL_starGiftUnique) starGift);
                        if (!this.N.contains(Long.valueOf(c59Var3.a))) {
                            this.M.add(c59Var3);
                            this.N.add(Long.valueOf(c59Var3.a));
                        }
                    }
                }
            }
        }
        if (this.M.size() == this.L.size()) {
            for (int i9 = 0; i9 < this.M.size(); i9++) {
                c59 c59Var4 = (c59) this.M.get(i9);
                c59 c59Var5 = (c59) this.L.get(i9);
                if (c59Var5 == null) {
                    c59Var4.getClass();
                } else if (c59Var5.a == c59Var4.a) {
                }
            }
            z = false;
            for (i = 0; i < this.M.size(); i++) {
                c59 c59Var6 = (c59) this.M.get(i);
                int i10 = 0;
                while (true) {
                    if (i10 >= this.L.size()) {
                        c59Var2 = null;
                        break;
                    } else {
                        if (((c59) this.L.get(i10)).a == c59Var6.a) {
                            c59Var2 = (c59) this.L.get(i10);
                            break;
                        }
                        i10++;
                    }
                }
                if (c59Var2 != null) {
                    c59Var6.getClass();
                    c59Var6.i = c59Var2.i;
                    c59Var6.l = c59Var2.l;
                    c59Var6.j = c59Var2.j;
                    c59Var6.k = c59Var2.k;
                    c59Var6.w = c59Var2.w;
                    c59Var6.x = c59Var2.x;
                    c59Var6.y = c59Var2.y;
                    c59Var6.m = c59Var2.m;
                    c59Var6.g = c59Var2.g;
                    c59Var6.h = c59Var2.h;
                } else {
                    float M = bm.M(22.5f);
                    int i11 = c59Var6.d;
                    c59Var6.i = new RadialGradient(0.0f, 0.0f, M, new int[]{i11, p0c.p1(0.0f, i11)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                    Paint paint = new Paint(1);
                    c59Var6.j = paint;
                    paint.setShader(c59Var6.i);
                    if (this.a && Build.VERSION.SDK_INT >= 33) {
                        c59Var6.k = p05.a(c59Var6.d);
                        c59Var6.w = new b49(c59Var6.a);
                        TLRPC.Document document = c59Var6.f;
                        if (document != null) {
                            c59Var6.x = new c49(this.c, document);
                            if (isAttachedToWindow()) {
                                c59Var6.x.a.b(this);
                            }
                        }
                    }
                    TLRPC.Document document2 = c59Var6.b;
                    int i12 = this.c;
                    if (document2 != null) {
                        c59Var6.l = qm.l(i12, 0, document2);
                    } else {
                        c59Var6.l = qm.m(i12, c59Var6.c, null, 0);
                    }
                    gn gnVar = new gn(this, 0L, 320L, (Interpolator) null);
                    c59Var6.m = gnVar;
                    gnVar.f(true, 0.0f);
                    if (isAttachedToWindow()) {
                        c59Var6.l.b(this);
                    }
                }
            }
            arrayList = new ArrayList();
            for (i2 = 0; i2 < this.O; i2 = ho4.g(i2, i2, 1, arrayList)) {
            }
            for (i3 = 0; i3 < this.L.size(); i3++) {
                c59 c59Var7 = (c59) this.L.get(i3);
                int i13 = 0;
                while (true) {
                    if (i13 >= this.M.size()) {
                        c59Var = null;
                        break;
                    } else {
                        if (((c59) this.M.get(i13)).a == c59Var7.a) {
                            c59Var = (c59) this.M.get(i13);
                            break;
                        }
                        i13++;
                    }
                }
                if (c59Var == null) {
                    c59Var7.l.o(this);
                    c59Var7.l = null;
                    c59Var7.i = null;
                    c49 c49Var = c59Var7.x;
                    if (c49Var != null) {
                        c49Var.a.o(this);
                        c59Var7.x = null;
                    }
                } else {
                    arrayList.remove(Integer.valueOf(c59Var7.h));
                }
            }
            if (!arrayList.isEmpty()) {
                pf0 pf0Var = new pf0(arrayList);
                for (int i14 = 0; i14 < this.M.size(); i14++) {
                    c59 c59Var8 = (c59) this.M.get(i14);
                    if (c59Var8.h == -1) {
                        c59Var8.h = ((Integer) pf0Var.b()).intValue();
                    }
                }
            }
            if (this.a) {
                int size = this.M.size();
                long[] jArr = new long[size];
                for (int i15 = 0; i15 < size; i15++) {
                    jArr[i15] = ((c59) this.M.get(i15)).a;
                }
                a49 a49Var = this.T;
                ArrayList arrayList2 = a49Var.m;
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
                    z39 z39Var = (z39) obj;
                    Integer num = (Integer) hashMap.get(Long.valueOf(z39Var.a));
                    if (num != null) {
                        z39Var.b = num.intValue();
                        z39Var.N = false;
                    } else {
                        z39Var.N = true;
                    }
                }
                int size3 = arrayList2.size();
                z39 z39Var2 = null;
                int i18 = 0;
                while (i18 < size3) {
                    Object obj2 = arrayList2.get(i18);
                    i18++;
                    z39 z39Var3 = (z39) obj2;
                    if (!z39Var3.N && (z39Var2 == null || z39Var3.b == 0)) {
                        z39Var2 = z39Var3;
                    }
                }
                double d = z39Var2 != null ? z39Var2.e : 0.6d;
                int i19 = 0;
                while (i19 < size) {
                    if (((Integer) hashMap.get(Long.valueOf(jArr[i19]))).intValue() == i19 && a49Var.c(jArr[i19]) == null) {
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
                            z39 z39Var4 = (z39) obj3;
                            if (!z39Var4.N) {
                                i4 = size;
                                if (z39Var4.b == i19 - 3) {
                                    d2 = 3.141592653589793d + z39Var4.e;
                                    break;
                                }
                            } else {
                                i4 = size;
                            }
                            size = i4;
                        }
                        i5 = i19;
                        arrayList2.add(new z39(jArr[i19], i5, d2, a49Var.h * a49Var.i));
                    } else {
                        i4 = size;
                        i5 = i19;
                    }
                    i19 = i5 + 1;
                    size = i4;
                    i7 = 0;
                }
                z39 z39Var5 = a49Var.o;
                if (z39Var5 != null && z39Var5.N) {
                    a49Var.o = null;
                    a49Var.n = (byte) 0;
                }
                Collections.sort(arrayList2, new wt7((byte) 12));
            }
            if (z) {
                return;
            }
            invalidate();
            return;
        }
        z = true;
        while (i < this.M.size()) {
        }
        arrayList = new ArrayList();
        while (i2 < this.O) {
        }
        while (i3 < this.L.size()) {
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
        if (this.c0 != z) {
            this.c0 = z;
            u59 u59Var = this.b0;
            if (z) {
                u59Var.b++;
                return;
            }
            u59Var.b = Math.max(0, u59Var.b - 1);
            if (u59Var.b == 0) {
                u59Var.t = 0.0d;
                s59 s59Var = u59Var.u;
                s59Var.c = 0.0d;
                s59Var.b = 0.0d;
                s59Var.a = 0.0d;
                s59Var.f = 0;
            }
            setAvatarBeat(1.0f);
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.M3 && ((Long) objArr[0]).longValue() == this.d) {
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
        c59 c59Var;
        float f6;
        float f7;
        float f8;
        double d;
        double d2;
        double d3;
        float f9;
        int i;
        float f10;
        b49 b49Var;
        double d4;
        double d5;
        double d6;
        double min;
        boolean z;
        double exp;
        double d7;
        double d8;
        double d9;
        e59 e59Var = this;
        if (!e59Var.a) {
            float f11 = 0.5f;
            if (e59Var.M.isEmpty() || e59Var.r >= 1.0f || e59Var.s <= 0.0f) {
                return;
            }
            float x = e59Var.e.getX();
            float y = e59Var.e.getY();
            float scaleX = e59Var.e.getScaleX() * e59Var.e.getWidth();
            float scaleY = e59Var.e.getScaleY() * e59Var.e.getHeight();
            float O = bm.O(96.0f);
            float min2 = Math.min(x, (e59Var.getWidth() - O) / 2.0f);
            float B = xu2.B(e59Var.H, O, 2.0f, y);
            float max = Math.max(scaleX, O);
            float max2 = Math.max(scaleY, O);
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, e59Var.getWidth(), e59Var.G);
            float f12 = (max / 2.0f) + min2;
            float f13 = (max2 / 2.0f) + B;
            float f14 = (scaleX / 2.0f) + x;
            float f15 = (scaleY / 2.0f) + y;
            float f16 = e59Var.G;
            float f17 = f16 / e59Var.H;
            float l2 = Utilities.l((f16 - (a.getCurrentActionBarHeight() + bm.m)) / bm.M(50.0f));
            int i2 = 0;
            while (i2 < e59Var.M.size()) {
                c59 c59Var2 = (c59) e59Var.M.get(i2);
                float f18 = c59Var2.m.f(false, 1.0f);
                float V1 = bm.V1(f11, 1.0f, f18);
                float f19 = f13;
                float f20 = ho4.f(1.0f, e59Var.x, (1.0f - e59Var.r) * f18, l2);
                int i3 = c59Var2.h;
                float f21 = B;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            M = ((f12 * 2.0f) / 3.0f) - (bm.M(12.0f) * f17);
                            f = (f21 + max2) - bm.M(16.0f);
                        } else if (i3 == 3) {
                            M = (bm.M(20.0f) * f17) + (1.5f * f12);
                            M2 = bm.M(13.0f);
                        } else if (i3 != 4) {
                            M = (bm.M(12.0f) * f17) + ((f12 * 4.0f) / 3.0f);
                            f = (f21 + max2) - bm.M(16.0f);
                        } else {
                            M = (bm.M(12.0f) * f17) + ((f12 * 4.0f) / 3.0f);
                            f = f21 - bm.M(4.0f);
                        }
                        f2 = 0.9f;
                        float min3 = (!e59Var.w || f18 >= 1.0f) ? e59Var.s : Math.min(f18, e59Var.s);
                        float f22 = f2 * 0.2f;
                        l = min3 >= 1.0f - f22 ? 1.0f : Utilities.l(((min3 - 0.32000002f) + f22) / 0.67999995f);
                        if (l < 1.0f) {
                            M = bm.V1(f14, M, e59Var.P.getInterpolation(l));
                            f = bm.V1(f15, f, e59Var.Q.getInterpolation(l));
                            f3 = 2.0f;
                            V1 = bm.V1(V1 / 2.0f, V1, l);
                        } else {
                            f3 = 2.0f;
                        }
                        if (f20 <= 0.0f) {
                            f4 = f15;
                            f5 = f12;
                            f11 = 0.5f;
                        } else {
                            float M3 = bm.M(45.0f);
                            float f23 = V1;
                            float f24 = M3 / f3;
                            f4 = f15;
                            f5 = f12;
                            c59Var2.n.set(M - f24, f - f24, M + f24, f + f24);
                            canvas.save();
                            canvas.translate(M, f);
                            canvas.rotate(0.0f);
                            float a = c59Var2.o.a(0.1f) * f23;
                            canvas.scale(a, a);
                            c59Var2.g.d();
                            c59Var2.g.b(canvas, c59Var2.d, f20);
                            Paint paint = c59Var2.j;
                            if (paint != null) {
                                paint.setAlpha((int) (f20 * 255.0f * 1.0f));
                                float f25 = (-M3) / 2.0f;
                                c59Var = c59Var2;
                                f11 = 0.5f;
                                canvas.drawRect(f25, f25, f24, f24, c59Var2.j);
                            } else {
                                c59Var = c59Var2;
                                f11 = 0.5f;
                            }
                            if (c59Var.l != null) {
                                int M4 = bm.M(24.0f);
                                int i4 = (-M4) / 2;
                                int i5 = M4 / 2;
                                c59Var.l.setBounds(i4, i4, i5, i5);
                                c59Var.l.setAlpha((int) (f20 * 255.0f));
                                c59Var.l.draw(canvas);
                            }
                            canvas.restore();
                        }
                        i2++;
                        e59Var = this;
                        f13 = f19;
                        B = f21;
                        f15 = f4;
                        f12 = f5;
                    } else {
                        M = ((f12 * 2.0f) / 3.0f) - (bm.M(6.0f) * f17);
                        f = f21 - bm.M(4.0f);
                    }
                    f2 = 0.0f;
                    if (e59Var.w) {
                    }
                    float f222 = f2 * 0.2f;
                    if (min3 >= 1.0f - f222) {
                    }
                    if (l < 1.0f) {
                    }
                    if (f20 <= 0.0f) {
                    }
                    i2++;
                    e59Var = this;
                    f13 = f19;
                    B = f21;
                    f15 = f4;
                    f12 = f5;
                } else {
                    M = (f12 / 2.0f) - (bm.M(20.0f) * f17);
                    M2 = bm.M(13.0f);
                }
                f = f19 - M2;
                f2 = 1.6f;
                if (e59Var.w) {
                }
                float f2222 = f2 * 0.2f;
                if (min3 >= 1.0f - f2222) {
                }
                if (l < 1.0f) {
                }
                if (f20 <= 0.0f) {
                }
                i2++;
                e59Var = this;
                f13 = f19;
                B = f21;
                f15 = f4;
                f12 = f5;
            }
            canvas.restore();
            return;
        }
        e59Var.R.clear();
        boolean z2 = !e59Var.M.isEmpty() && e59Var.r < 1.0f && e59Var.s > 0.0f;
        e59Var.S = z2;
        if (z2) {
            float x2 = e59Var.e.getX();
            float y2 = e59Var.e.getY();
            float scaleX2 = e59Var.e.getScaleX() * e59Var.e.getWidth();
            float scaleY2 = e59Var.e.getScaleY() * e59Var.e.getHeight();
            float O2 = bm.O(96.0f);
            float min4 = Math.min(x2, (e59Var.getWidth() - O2) / 2.0f);
            float B2 = xu2.B(e59Var.H, O2, 2.0f, y2);
            float max3 = min4 + (Math.max(scaleX2, O2) / 2.0f);
            float max4 = (Math.max(scaleY2, O2) / 2.0f) + B2;
            float f26 = scaleX2 / 2.0f;
            float f27 = x2 + f26;
            float f28 = (scaleY2 / 2.0f) + y2;
            float f29 = bm.p;
            boolean e = nf6.e(131072);
            a49 a49Var = e59Var.T;
            float f30 = 1.0f;
            a49Var.a = max3 / f29;
            a49Var.b = max4 / f29;
            a49Var.c = r17 / f29;
            a49Var.d = Math.min(1.0d, (((e59Var.getWidth() / 2.0f) / f29) - 4.0f) / 206.8d);
            a49 a49Var2 = e59Var.T;
            a49Var2.getClass();
            a49Var2.e = bm.m / f29;
            a49Var2.f = e59Var.getWidth() / f29;
            a49 a49Var3 = e59Var.T;
            a49Var3.g = e59Var.G / f29;
            double d10 = 1.0d;
            double d11 = e59Var.b ? 0.0d : 0.3499999940395355d;
            boolean z3 = true;
            if (a49Var3.h == d11) {
                f6 = 2.0f;
            } else {
                a49Var3.h = d11;
                ArrayList arrayList = a49Var3.m;
                int size = arrayList.size();
                f6 = 2.0f;
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    ((z39) obj).f = a49Var3.i * d11;
                }
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            long j = e59Var.V;
            if (j != uptimeMillis) {
                if (j == 0) {
                    min = 0.0d;
                    d = 6.283185307179586d;
                } else {
                    d = 6.283185307179586d;
                    min = Math.min(uptimeMillis - j, 100L) / 1000.0d;
                }
                e59Var.V = uptimeMillis;
                u59 u59Var = e59Var.b0;
                int i7 = e59Var.c;
                d2 = 0.001d;
                long j2 = e59Var.d;
                if (u59Var.b > 0) {
                    MediaController y3 = MediaController.y();
                    f7 = f29;
                    kk7 kk7Var = y3.R0;
                    f8 = f26;
                    fc7 fc7Var = y3.v0;
                    if (kk7Var != null && kk7Var.a == i7 && kk7Var.b == j2 && fc7Var != null && !y3.G()) {
                        if (u59Var.a.tryLock()) {
                            try {
                                if (u59Var.f == null || Double.isNaN(u59Var.i)) {
                                    z = false;
                                } else {
                                    z = u59Var.f.d(((MediaController.y().v0 == null ? -1L : r3.A(r5)) / 1000.0d) - u59Var.i, u59Var.v);
                                }
                            } finally {
                                u59Var.a.unlock();
                            }
                        } else {
                            z = u59Var.w;
                        }
                        u59Var.w = z;
                        double d12 = !z ? 1.0d : 0.0d;
                        double d13 = u59Var.t;
                        exp = ((1.0d - Math.exp((-Math.min(Math.max(min, 0.0d), 0.1d)) / 0.35d)) * (d12 - d13)) + d13;
                        u59Var.t = exp;
                        if (exp >= 0.001d) {
                            d7 = 0.0d;
                            u59Var.t = 0.0d;
                        } else if (z) {
                            s59 s59Var = u59Var.u;
                            s59 s59Var2 = u59Var.v;
                            s59Var.a = s59Var2.a;
                            s59Var.b = s59Var2.b;
                            s59Var.c = s59Var2.c;
                            s59Var.f = s59Var2.f;
                            int i8 = 0;
                            while (true) {
                                s59 s59Var3 = u59Var.v;
                                if (i8 >= s59Var3.f) {
                                    break;
                                }
                                s59 s59Var4 = u59Var.u;
                                s59Var4.d[i8] = s59Var3.d[i8];
                                s59Var4.e[i8] = s59Var3.e[i8];
                                i8++;
                            }
                            d7 = 0.0d;
                            double d14 = e59Var.b0.w ? 1.0d : d7;
                            double d15 = d / (d14 > d7 ? 0.9d : 0.6d);
                            if (min > d7) {
                                double d16 = e59Var.f0;
                                d8 = min;
                                double d17 = e59Var.e0;
                                double d18 = ((((d14 - d17) * (d15 * d15)) - ((d15 * 2.0d) * d16)) * d8) + d16;
                                e59Var.f0 = d18;
                                double d19 = (d18 * d8) + d17;
                                e59Var.e0 = d19;
                                if (Math.abs(d19 - d14) < 0.001d && Math.abs(e59Var.f0) < 0.001d) {
                                    e59Var.e0 = d14;
                                    e59Var.f0 = 0.0d;
                                }
                            } else {
                                d8 = min;
                            }
                            d9 = d8;
                            e59Var.T.h(d9, uptimeMillis / 1000.0d, e59Var.b, e59Var.b0);
                            if (e && min > d7) {
                                e59Var.W = (float) ((e59Var.W + d9) % 3600.0d);
                                e59Var.a0 = (float) (((0.8999999761581421d * d9) + e59Var.a0) % 3600.0d);
                            }
                            d3 = d9;
                        } else {
                            d7 = 0.0d;
                        }
                        s59 s59Var5 = u59Var.u;
                        s59Var5.c = d7;
                        s59Var5.b = d7;
                        s59Var5.a = d7;
                        s59Var5.f = 0;
                        if (e59Var.b0.w) {
                        }
                        double d152 = d / (d14 > d7 ? 0.9d : 0.6d);
                        if (min > d7) {
                        }
                        d9 = d8;
                        e59Var.T.h(d9, uptimeMillis / 1000.0d, e59Var.b, e59Var.b0);
                        if (e) {
                            e59Var.W = (float) ((e59Var.W + d9) % 3600.0d);
                            e59Var.a0 = (float) (((0.8999999761581421d * d9) + e59Var.a0) % 3600.0d);
                        }
                        d3 = d9;
                    }
                } else {
                    f7 = f29;
                    f8 = f26;
                }
                z = false;
                u59Var.w = z;
                if (!z) {
                }
                double d132 = u59Var.t;
                exp = ((1.0d - Math.exp((-Math.min(Math.max(min, 0.0d), 0.1d)) / 0.35d)) * (d12 - d132)) + d132;
                u59Var.t = exp;
                if (exp >= 0.001d) {
                }
                s59 s59Var52 = u59Var.u;
                s59Var52.c = d7;
                s59Var52.b = d7;
                s59Var52.a = d7;
                s59Var52.f = 0;
                if (e59Var.b0.w) {
                }
                double d1522 = d / (d14 > d7 ? 0.9d : 0.6d);
                if (min > d7) {
                }
                d9 = d8;
                e59Var.T.h(d9, uptimeMillis / 1000.0d, e59Var.b, e59Var.b0);
                if (e) {
                }
                d3 = d9;
            } else {
                f7 = f29;
                f8 = f26;
                d = 6.283185307179586d;
                d2 = 0.001d;
                d3 = 0.0d;
            }
            a49 a49Var4 = e59Var.T;
            float[] fArr = e59Var.U;
            double[] dArr = a49Var4.t;
            r66[] r66VarArr = a49.y;
            int length = r66VarArr.length;
            double d20 = 0.0d;
            int i9 = 0;
            double d21 = 0.0d;
            while (i9 < length) {
                r66[] r66VarArr2 = r66VarArr;
                r66 r66Var = r66VarArr2[i9];
                int i10 = length;
                int i11 = i9;
                double d22 = a49Var4.d * r66Var.e * 1.4d;
                int i12 = 0;
                while (i12 < 36) {
                    a49Var4.f(r66Var, (i12 * d) / 36.0d, dArr);
                    d21 = Math.max(d21, Math.abs(dArr[0] - a49Var4.a) + d22);
                    d20 = Math.max(d20, Math.abs(dArr[1] - a49Var4.b) + d22);
                    i12++;
                    f27 = f27;
                }
                r66VarArr = r66VarArr2;
                length = i10;
                i9 = i11 + 1;
            }
            float f31 = f27;
            fArr[0] = (float) d21;
            fArr[1] = (float) d20;
            e59Var.t0 = max3;
            e59Var.u0 = max4;
            float[] fArr2 = e59Var.U;
            e59Var.v0 = fArr2[0] * f7;
            e59Var.w0 = fArr2[1] * f7;
            float l3 = Utilities.l((e59Var.G - (a.getCurrentActionBarHeight() + bm.m)) / bm.M(50.0f));
            int i13 = 0;
            while (i13 < e59Var.M.size()) {
                c59 c59Var3 = (c59) e59Var.M.get(i13);
                z39 c = e59Var.T.c(c59Var3.a);
                c59Var3.v = c;
                if (c == null) {
                    f10 = l3;
                    i = i13;
                } else {
                    if (d3 <= 0.0d || (b49Var = c59Var3.w) == null) {
                        f9 = l3;
                        i = i13;
                    } else {
                        double d23 = c.A;
                        double d24 = c.B;
                        double d25 = c.D;
                        double d26 = c.m;
                        i = i13;
                        boolean[] zArr = b49Var.l;
                        double[] dArr2 = b49Var.d;
                        double[] dArr3 = b49Var.c;
                        double[] dArr4 = b49Var.f;
                        double[] dArr5 = b49Var.n;
                        double[] dArr6 = b49Var.m;
                        double[] dArr7 = b49Var.b;
                        double[] dArr8 = b49Var.a;
                        f9 = l3;
                        double min5 = Math.min(Math.max(d3, 0.0d), 0.03333333333333333d);
                        boolean z4 = b49Var.o;
                        double d27 = b49Var.p;
                        double d28 = b49Var.q;
                        b49Var.o = z3;
                        b49Var.p = d23;
                        b49Var.q = d24;
                        if (min5 > 0.0d && z4 && d25 > d10) {
                            double d29 = (d23 - d27) / min5;
                            double d30 = (d24 - d28) / min5;
                            double d31 = b49Var.r;
                            double d32 = b49Var.s;
                            double d33 = -min5;
                            double exp2 = d10 - Math.exp(d33 / 0.03d);
                            double d34 = b49Var.r;
                            b49Var.r = ((d29 - d34) * exp2) + d34;
                            double d35 = b49Var.s;
                            b49Var.s = ((d30 - d35) * exp2) + d35;
                            double exp3 = d10 - Math.exp(d33 / 0.05d);
                            double d36 = b49Var.t;
                            double d37 = ((((b49Var.r - d31) / min5) - d36) * exp3) + d36;
                            b49Var.t = d37;
                            double d38 = b49Var.u;
                            double d39 = ((((b49Var.s - d32) / min5) - d38) * exp3) + d38;
                            b49Var.u = d39;
                            double d40 = 0.9d / d25;
                            double d41 = (-d37) * d40;
                            double d42 = (-d39) * d40;
                            double hypot = ((Math.hypot(d37, d39) / d25) * min5 * 0.08d) + b49Var.v;
                            double d43 = d10;
                            double min6 = Math.min(hypot, d43);
                            b49Var.v = min6;
                            b49Var.v = min6 * Math.exp(d33 / 1.6d);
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
                                double d55 = b49Var.v;
                                double d56 = (d55 * 0.9d) + 0.08d;
                                double d57 = d55;
                                double d58 = (-d54) * d56;
                                double d59 = d56 * d53;
                                if (d57 > 0.02d) {
                                    double cos = (Math.cos((d54 * 4.0d) - dArr4[i19]) * Math.sin((dArr4[i19] * 3.0d) + (d53 * 5.0d)) * 1.2d * b49Var.v) + d58;
                                    double cos2 = Math.cos((4.0d * d53) + dArr4[i19]) * 1.2d;
                                    double d60 = b49Var.v;
                                    d59 = (cos2 * d60) + d59;
                                    d57 = d60;
                                    d58 = cos;
                                }
                                double d61 = 3.0d - (1.8d * d57);
                                double d62 = b49Var.j[i19];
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
                    float f32 = ((float) c.A) * f7;
                    float f33 = ((float) c.B) * f7;
                    float f34 = (float) c.D;
                    float l4 = Utilities.l((float) c.L);
                    float min8 = (e59Var.w || l4 >= f30) ? e59Var.s : Math.min(l4, e59Var.s);
                    float f35 = c.d * 0.16f;
                    float l5 = min8 >= f30 - f35 ? f30 : Utilities.l(((min8 - 0.32f) + f35) / 0.68f);
                    if (l5 < f30) {
                        f32 = bm.V1(f31, f32, e59Var.P.getInterpolation(l5));
                        f33 = bm.V1(f28, f33, e59Var.Q.getInterpolation(l5));
                        f34 = bm.V1(f34 / f6, f34, l5);
                    }
                    c59Var3.p = f32;
                    c59Var3.q = f33;
                    c59Var3.r = f34;
                    double d75 = c.C;
                    float f36 = (float) d75;
                    c59Var3.s = f36;
                    c59Var3.t = (float) (d75 + (c.F ? 500 : 0));
                    float f37 = f30;
                    f10 = f9;
                    c59Var3.u = bm.V1(0.75f, f37, (Utilities.i(f36 / 100.0f, f37, -1.0f) + f37) / f6) * ho4.f(f37, e59Var.x, f37 - e59Var.r, f10);
                    e59Var.R.add(c59Var3);
                }
                i13 = i + 1;
                l3 = f10;
                z3 = true;
                f30 = 1.0f;
            }
            Collections.sort(e59Var.R, new wt7((byte) 14));
            e59Var.j0 = f31 / f7;
            e59Var.k0 = f28 / f7;
            e59Var.l0 = f8 / f7;
            float max6 = (1.0f - e59Var.x) * ((float) Math.max(e59Var.e0, 0.0d));
            float l6 = Utilities.l((e59Var.r - 0.05f) / 0.55f);
            float l7 = Utilities.l((e59Var.s - 0.0f) / 0.5f);
            e59Var.g0 = (3.0f - (l7 * f6)) * l7 * l7 * (1.0f - ((3.0f - (l6 * f6)) * (l6 * l6))) * max6;
            IntSupplier intSupplier = e59Var.d0;
            e59Var.h0 = (intSupplier == null || intSupplier.getAsInt() == 0) ? 0.0f : e59Var.g0;
            e59Var.setAvatarBeat((!e || e59Var.g0 <= 0.001f) ? 1.0f : (((float) (e59Var.b0.b(0.0d) * 0.05d)) * e59Var.g0) + 1.0f);
            e59Var.p0 = 0;
            for (int i20 = 0; i20 < e59Var.R.size() && e59Var.p0 < 16; i20++) {
                c59 c59Var4 = (c59) e59Var.R.get(i20);
                z39 z39Var = c59Var4.v;
                if (c59Var4.k != null && z39Var != null) {
                    int i21 = e59Var.p0;
                    int i22 = i21 * 7;
                    int i23 = c59Var4.d;
                    float f38 = ((i23 >> 16) & xw7.d4) / 255.0f;
                    float f39 = ((i23 >> 8) & xw7.d4) / 255.0f;
                    float f40 = (i23 & xw7.d4) / 255.0f;
                    float[] fArr3 = e59Var.n0;
                    float[] fArr4 = e59Var.o0;
                    float f41 = c59Var4.p / f7;
                    fArr4[i22] = f41;
                    fArr3[i22] = f41;
                    int i24 = i22 + 1;
                    float f42 = c59Var4.q / f7;
                    fArr4[i24] = f42;
                    fArr3[i24] = f42;
                    int i25 = i22 + 2;
                    float f43 = c59Var4.r;
                    float f44 = c59Var4.u;
                    fArr3[i25] = f43 * f44;
                    fArr4[i25] = f43;
                    int i26 = i22 + 3;
                    fArr4[i26] = f38;
                    fArr3[i26] = f38;
                    int i27 = i22 + 4;
                    fArr4[i27] = f39;
                    fArr3[i27] = f39;
                    int i28 = i22 + 5;
                    fArr4[i28] = f40;
                    fArr3[i28] = f40;
                    int i29 = i22 + 6;
                    fArr3[i29] = (float) z39Var.I;
                    fArr4[i29] = (c59Var4.s > 0.0f ? 1.0f : 0.55f) * f44;
                    e59Var.p0 = i21 + 1;
                }
            }
        } else {
            e59Var.V = 0L;
            e59Var.setAvatarBeat(1.0f);
        }
        e59Var.a(canvas, false);
        g19 g19Var = e59Var.n;
        if (g19Var != null) {
            g19Var.invalidate();
        }
    }

    public View getFrontLayer() {
        if (!this.a) {
            return null;
        }
        g19 g19Var = this.n;
        if (g19Var != null) {
            return g19Var;
        }
        g19 g19Var2 = new g19((byte) 1, getContext(), this);
        this.n = g19Var2;
        return g19Var2;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        g19 g19Var = this.n;
        if (g19Var != null) {
            g19Var.invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        this.b = bm.x0() == 0.0f;
        xw7.f(this.c).b(this, xw7.M3);
        ArrayList arrayList = this.M;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c59 c59Var = (c59) obj;
            c59Var.l.b(this);
            c49 c49Var = c59Var.x;
            if (c49Var != null) {
                c49Var.a.b(this);
            }
        }
        c();
        d();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        xw7.f(this.c).n(this, xw7.M3);
        ArrayList arrayList = this.M;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c59 c59Var = (c59) obj;
            c59Var.l.o(this);
            c49 c49Var = c59Var.x;
            if (c49Var != null) {
                c49Var.a.o(this);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        c59 c59Var;
        c59 c59Var2;
        if (this.h && !this.a) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.M;
                if (i >= arrayList.size()) {
                    c59Var = null;
                    break;
                }
                if (((c59) arrayList.get(i)).n.contains(x, y)) {
                    c59Var = (c59) arrayList.get(i);
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() == 0) {
                this.D0 = c59Var;
                if (c59Var != null) {
                    c59Var.o.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                c59 c59Var3 = this.D0;
                if (c59Var3 != c59Var && c59Var3 != null) {
                    c59Var3.o.c(false);
                    this.D0 = null;
                }
            } else if (motionEvent.getAction() == 1) {
                c59 c59Var4 = this.D0;
                if (c59Var4 != null) {
                    s11.u(getContext(), "https://t.me/nft/" + c59Var4.e);
                    this.D0.o.c(false);
                    this.D0 = null;
                }
            } else if (motionEvent.getAction() == 3 && (c59Var2 = this.D0) != null) {
                c59Var2.o.c(false);
                this.D0 = null;
            }
            if (this.D0 != null) {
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
        g19 g19Var = this.n;
        if (g19Var != null) {
            g19Var.invalidate();
        }
    }

    public void setBubbles(boolean z) {
        this.a = Build.VERSION.SDK_INT >= 33 && hqa.o() >= 2 && z;
        d();
    }

    public void setClubColor(IntSupplier intSupplier) {
        this.d0 = intSupplier;
    }

    public void setExpandCoords(float f) {
        this.G = f;
        invalidate();
    }

    public void setExpandProgress(float f) {
        if (this.r != f) {
            this.r = f;
            invalidate();
        }
    }

    public void setLensBackground(d59 d59Var) {
        this.q0 = d59Var;
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.J == f) {
            return;
        }
        this.J = f;
        invalidate();
    }
}
