// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class ji0 extends View implements xn1 {
    public static final boolean E1;
    public static final boolean F1;
    public static final kg4 G1;
    public boolean A0;
    public boolean B0;
    public byte C0;
    public vmc D0;
    public final int E0;
    public final int F0;
    public float G0;
    public float H;
    public float H0;
    public float I;
    public float I0;
    public int J;
    public float J0;
    public int K;
    public float K0;
    public boolean L;
    public final RectF L0;
    public boolean M;
    public VibrationEffect M0;
    public boolean N;
    public final gi0 N0;
    public final Paint O;
    public final gi0 O0;
    public final Paint P;
    public final ei0 P0;
    public final Paint Q;
    public final ei0 Q0;
    public final TextPaint R;
    public final gi0 R0;
    public final TextPaint S;
    public final g0 S0;
    public final TextPaint T;
    public boolean T0;
    public final Paint U;
    public hi0 U0;
    public final Paint V;
    public float V0;
    public final Paint W;
    public float W0;
    public float X0;
    public float Y0;
    public float Z0;
    public ii0 a;
    public final Paint a0;
    public final z6c a1;
    public final ArrayList b;
    public final Paint b0;
    public int b1;
    public final ArrayList c;
    public final Rect c0;
    public int c1;
    public final ArrayList d;
    Path d0;
    public final Rect d1;
    public boolean e;
    public AnimatorSet e0;
    public final ArrayList e1;
    public float f;
    public ValueAnimator f0;
    public long f1;
    public ValueAnimator g0;
    public int g1;
    public float h;
    public Animator h0;
    public int h1;
    public ValueAnimator i0;
    public int i1;
    public boolean j0;
    public int j1;
    public final yn1 k0;
    public long k1;
    public sn1 l0;
    public boolean l1;
    public qn1 m0;
    public boolean m1;
    public int n;
    public float n0;
    public un1 n1;
    public float o0;
    public float p0;
    public int q0;
    public int r;
    public int r0;
    public int s;
    public int s0;
    public Bitmap t0;
    public Canvas u0;
    public boolean v0;
    public float w;
    public int w0;
    public float x;
    public sf6 x0;
    public float y;
    public boolean y0;
    public float z0;
    public static final float o1 = cn.O(16.0f);
    public static final float p1 = cn.O(1.5f);
    public static final float q1 = cn.O(12.0f);
    public static final int r1 = cn.M(18.0f);
    public static final int s1 = cn.M(14.0f);
    public static final int t1 = cn.M(10.0f);
    public static final int u1 = cn.M(16.0f);
    public static final int v1 = cn.M(24.0f);
    public static final int w1 = cn.M(16.0f);
    public static final int x1 = cn.M(10.0f);
    public static final int y1 = cn.M(12.0f);
    public static final int z1 = cn.M(8.0f);
    public static final int A1 = cn.M(6.0f);
    public static final int B1 = cn.M(5.0f);
    public static final int C1 = cn.M(2.0f);
    public static final int D1 = cn.M(1.0f);

    static {
        E1 = Build.VERSION.SDK_INT < 28;
        F1 = true;
        G1 = new kg4((byte) 1);
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [ei0] */
    /* JADX WARN: Type inference failed for: r1v9, types: [ei0] */
    public ji0(Context context, z6c z6cVar) {
        super(context);
        this.b = new ArrayList(10);
        this.c = new ArrayList(25);
        this.d = new ArrayList();
        final byte b = 1;
        this.e = true;
        this.w = 250.0f;
        this.x = 0.0f;
        this.y = 0.0f;
        this.H = 0.0f;
        this.I = 0.0f;
        this.L = true;
        final byte b2 = 0;
        this.M = false;
        this.N = true;
        this.O = new Paint();
        this.P = new Paint();
        this.Q = new Paint();
        this.R = new TextPaint(1);
        this.S = new TextPaint(1);
        this.T = new TextPaint(1);
        this.U = new Paint(1);
        this.V = new Paint();
        this.W = new Paint(1);
        this.a0 = new Paint(1);
        this.b0 = new Paint(1);
        this.c0 = new Rect();
        this.d0 = new Path();
        this.j0 = false;
        yn1 yn1Var = new yn1();
        yn1Var.h = new Rect();
        yn1Var.i = new Rect();
        yn1Var.j = new Rect();
        yn1Var.k = 0.7f;
        yn1Var.l = 1.0f;
        yn1Var.m = 0.1f;
        yn1Var.n = new wn1[]{null, null};
        yn1Var.a = this;
        this.k0 = yn1Var;
        this.v0 = false;
        this.w0 = -1;
        this.y0 = false;
        this.z0 = 0.0f;
        this.A0 = false;
        this.B0 = false;
        this.C0 = (byte) 0;
        this.F0 = cn.M(46.0f);
        this.L0 = new RectF();
        this.N0 = new gi0(this, b2);
        this.O0 = new gi0(this, b);
        this.P0 = new ValueAnimator.AnimatorUpdateListener(this) { // from class: ei0
            public final /* synthetic */ ji0 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b3 = b2;
                ji0 ji0Var = this.b;
                switch (b3) {
                    case 0:
                        ji0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ji0Var.invalidate();
                        break;
                    default:
                        ji0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ji0Var.invalidate();
                        break;
                }
            }
        };
        this.Q0 = new ValueAnimator.AnimatorUpdateListener(this) { // from class: ei0
            public final /* synthetic */ ji0 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b3 = b;
                ji0 ji0Var = this.b;
                switch (b3) {
                    case 0:
                        ji0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ji0Var.invalidate();
                        break;
                    default:
                        ji0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ji0Var.invalidate();
                        break;
                }
            }
        };
        this.R0 = new gi0(this, (byte) 2);
        this.S0 = new g0(this, (byte) 23);
        this.T0 = false;
        this.b1 = 0;
        this.c1 = 0;
        Rect rect = new Rect();
        this.d1 = rect;
        ArrayList arrayList = new ArrayList();
        this.e1 = arrayList;
        arrayList.add(rect);
        this.f1 = 0L;
        this.m1 = false;
        this.a1 = z6cVar;
        t();
        this.E0 = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public static void b(Path path, float f, float f2, float f3, float f4, float f5, float f6, boolean z, boolean z2, boolean z3, boolean z4) {
        path.reset();
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        float f7 = f3 - f;
        float f8 = f4 - f2;
        float f9 = f7 / 2.0f;
        if (f5 > f9) {
            f5 = f9;
        }
        float f10 = f8 / 2.0f;
        if (f6 > f10) {
            f6 = f10;
        }
        float f11 = f7 - (f5 * 2.0f);
        float f12 = f8 - (2.0f * f6);
        path.moveTo(f3, f2 + f6);
        float f13 = -f6;
        if (z2) {
            path.rQuadTo(0.0f, f13, -f5, f13);
        } else {
            path.rLineTo(0.0f, f13);
            path.rLineTo(-f5, 0.0f);
        }
        path.rLineTo(-f11, 0.0f);
        float f14 = -f5;
        if (z) {
            path.rQuadTo(f14, 0.0f, f14, f6);
        } else {
            path.rLineTo(f14, 0.0f);
            path.rLineTo(0.0f, f6);
        }
        path.rLineTo(0.0f, f12);
        if (z4) {
            path.rQuadTo(0.0f, f6, f5, f6);
        } else {
            path.rLineTo(0.0f, f6);
            path.rLineTo(f5, 0.0f);
        }
        path.rLineTo(f11, 0.0f);
        if (z3) {
            path.rQuadTo(f5, 0.0f, f5, -f6);
        } else {
            path.rLineTo(f5, 0.0f);
            path.rLineTo(0.0f, -f6);
        }
        path.rLineTo(0.0f, -f12);
        path.close();
    }

    public static ValueAnimator e(float f, float f2, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(G1);
        ofFloat.addUpdateListener(animatorUpdateListener);
        return ofFloat;
    }

    public void A(boolean z, boolean z2, boolean z3) {
        if (this.l0 == null) {
            return;
        }
        float f = this.J0;
        yn1 yn1Var = this.k0;
        this.K0 = f / (yn1Var.l - yn1Var.k);
        H();
        E(r(this.J, this.K), this.T0 ? s(this.J, this.K) : 0L, z, z2, z3);
        if (this.y0 && !z2) {
            c(false);
            x((this.K0 * yn1Var.k) - o1);
        }
        invalidate();
    }

    public final void B() {
        if (Build.VERSION.SDK_INT >= 26) {
            Vibrator vibrator = (Vibrator) getContext().getSystemService("vibrator");
            if (this.M0 == null) {
                this.M0 = VibrationEffect.createWaveform(new long[]{0, 2}, -1);
            }
            vibrator.cancel();
            vibrator.vibrate(this.M0);
        }
    }

    public void C(int i, int i2) {
        int i3 = this.w0;
        sn1 sn1Var = this.l0;
        if (sn1Var != null) {
            float f = this.K0;
            float f2 = (this.k0.k * f) - o1;
            float f3 = (i + f2) / f;
            if (f3 < 0.0f) {
                this.w0 = 0;
            } else if (f3 > 1.0f) {
                this.w0 = sn1Var.a.length - 1;
            } else {
                int b = sn1Var.b(f3, this.J, this.K);
                this.w0 = b;
                int i4 = b + 1;
                float[] fArr = this.l0.b;
                if (i4 < fArr.length) {
                    if (Math.abs(this.l0.b[this.w0 + 1] - f3) < Math.abs(fArr[b] - f3)) {
                        this.w0++;
                    }
                }
            }
            int i5 = this.w0;
            int i6 = this.K;
            if (i5 > i6) {
                this.w0 = i6;
                i5 = i6;
            }
            int i7 = this.J;
            if (i5 < i7) {
                this.w0 = i7;
                i5 = i7;
            }
            if (i3 != i5) {
                this.y0 = true;
                c(true);
                x(f2);
                hi0 hi0Var = this.U0;
                if (hi0Var != null) {
                    getSelectedDate();
                    xjb xjbVar = (xjb) ((cka) hi0Var).b;
                    xjbVar.f();
                    xjbVar.b.x0.d(false, false);
                }
                B();
                invalidate();
            }
        }
    }

    public boolean D(sn1 sn1Var) {
        boolean z;
        sn1 sn1Var2 = this.l0;
        yn1 yn1Var = this.k0;
        ArrayList arrayList = this.d;
        if (sn1Var2 != sn1Var) {
            invalidate();
            arrayList.clear();
            if (sn1Var != null && sn1Var.d != null) {
                for (int i = 0; i < sn1Var.d.size(); i++) {
                    arrayList.add(h((rn1) sn1Var.d.get(i)));
                }
            }
            d();
            this.l0 = sn1Var;
            if (sn1Var != null) {
                if (sn1Var.a[0] == 0) {
                    yn1Var.k = 0.0f;
                    yn1Var.l = 1.0f;
                } else {
                    float minDistance = getMinDistance();
                    yn1Var.m = minDistance;
                    float f = yn1Var.l;
                    if (f - yn1Var.k < minDistance) {
                        float f2 = f - minDistance;
                        yn1Var.k = f2;
                        if (f2 < 0.0f) {
                            yn1Var.k = 0.0f;
                            yn1Var.l = 1.0f;
                        }
                    }
                }
            }
            z = true;
        } else {
            z = false;
        }
        w();
        if (sn1Var != null) {
            H();
            E(r(this.J, this.K), this.T0 ? s(this.J, this.K) : 0L, false, false, false);
            this.n0 = 0.0f;
            this.o0 = 2.1474836E9f;
            u();
            int i2 = sn1Var.j;
            if (i2 == 1 || i2 == 2) {
                this.x0.setSize(arrayList.size() << 1);
            } else {
                this.x0.setSize(arrayList.size());
            }
            this.L = true;
            I();
            return z;
        }
        yn1Var.k = 0.7f;
        yn1Var.l = 1.0f;
        this.o0 = 0.0f;
        this.n0 = 0.0f;
        this.b.clear();
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f0.cancel();
        }
        return z;
    }

    public final void E(long j, long j2, boolean z, boolean z2, boolean z3) {
        if ((Math.abs((((long) Math.ceil(((j <= 100 || ((float) (j / 5)) % 10.0f == 0.0f) ? j : ((j / 10) + 1) * 10) / 5.0f)) * 5) - this.y) < this.I || j == 0) && j == this.H) {
            return;
        }
        vn1 f = f(j, this.l0.i, j2);
        long[] jArr = f.a;
        long j3 = jArr[jArr.length - 1];
        long j4 = jArr[0];
        if (!z3) {
            float f2 = this.w - this.x;
            float f3 = j3 - j4;
            float f4 = f2 / f3;
            if (f4 > 1.0f) {
                f4 = f3 / f2;
            }
            double d = f4;
            float f5 = d > 0.7d ? 0.1f : d < 0.1d ? 0.03f : 0.045f;
            boolean z4 = ((float) j3) != this.y;
            if (this.T0 && j4 != this.H) {
                z4 = true;
            }
            if (z4) {
                AnimatorSet animatorSet = this.e0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    this.e0.cancel();
                }
                this.X0 = this.w;
                this.Y0 = this.x;
                this.V0 = 0.0f;
                this.W0 = 0.0f;
                this.Z0 = f5;
            }
        }
        float f6 = j3;
        this.y = f6;
        float f7 = j4;
        this.H = f7;
        v();
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f1 >= 320 || z2) {
            this.f1 = currentTimeMillis;
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.f0.cancel();
            }
            ArrayList arrayList = this.b;
            if (!z) {
                this.w = f6;
                this.x = f7;
                arrayList.clear();
                arrayList.add(f);
                f.f = v28.d4;
                return;
            }
            arrayList.add(f);
            if (z3) {
                AnimatorSet animatorSet2 = this.e0;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    this.e0.cancel();
                }
                this.Z0 = 0.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playTogether(e(this.w, f6, this.P0));
                if (this.T0) {
                    animatorSet3.playTogether(e(this.x, f7, this.Q0));
                }
                this.e0 = animatorSet3;
                animatorSet3.start();
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                vn1 vn1Var = (vn1) arrayList.get(i);
                if (vn1Var != f) {
                    vn1Var.g = vn1Var.f;
                }
            }
            ValueAnimator e = e(0.0f, 255.0f, new gm(this, f, (byte) 2));
            this.f0 = e;
            e.addListener(new v5((Object) this, (Object) f, (byte) 4));
            this.f0.start();
        }
    }

    public final void F() {
        float f = this.Z0;
        if (f != 0.0f) {
            float f2 = this.w;
            float f3 = this.y;
            if (f2 != f3) {
                float f4 = this.V0 + f;
                this.V0 = f4;
                if (f4 > 1.0f) {
                    this.V0 = 1.0f;
                    this.w = f3;
                } else {
                    float f5 = this.X0;
                    this.w = (k93.g.getInterpolation(f4) * (f3 - f5)) + f5;
                }
                invalidate();
            }
            if (this.T0) {
                float f6 = this.x;
                float f7 = this.H;
                if (f6 != f7) {
                    float f8 = this.W0 + this.Z0;
                    this.W0 = f8;
                    if (f8 > 1.0f) {
                        this.W0 = 1.0f;
                        this.x = f7;
                    } else {
                        float f9 = this.Y0;
                        this.x = (k93.g.getInterpolation(f8) * (f7 - f9)) + f9;
                    }
                    invalidate();
                }
            }
        }
    }

    public final void G() {
        int i = this.B0 ? d7c.Ij : d7c.Hj;
        z6c z6cVar = this.a1;
        int u0 = d7c.u0(i, z6cVar);
        this.R.setColor(u0);
        this.S.setColor(d7c.u0(this.B0 ? d7c.Ij : d7c.Hj, z6cVar));
        int u02 = d7c.u0(d7c.Hj, z6cVar);
        this.T.setColor(u02);
        int u03 = d7c.u0(d7c.Jj, z6cVar);
        Paint paint = this.P;
        paint.setColor(u03);
        int u04 = d7c.u0(d7c.Kj, z6cVar);
        Paint paint2 = this.Q;
        paint2.setColor(u04);
        this.U.setColor(d7c.u0(d7c.Mj, z6cVar));
        this.V.setColor(d7c.u0(d7c.Lj, z6cVar));
        this.W.setColor(d7c.u0(d7c.X5, z6cVar));
        this.a0.setColor(d7c.u0(d7c.Nj, z6cVar));
        this.x0.b();
        this.n = paint.getAlpha();
        this.r = paint2.getAlpha();
        this.f = r2.getAlpha() / 255.0f;
        this.h = r3.getAlpha() / 255.0f;
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((sh6) obj).a();
        }
        if (this.y0) {
            int i3 = this.w0;
            sn1 sn1Var = this.l0;
            long[] jArr = sn1Var.a;
            if (i3 < jArr.length) {
                this.x0.c(i3, jArr[i3], arrayList, false, sn1Var.j, sn1Var.h);
            }
        }
        this.L = true;
    }

    public final void H() {
        sn1 sn1Var = this.l0;
        if (sn1Var == null) {
            return;
        }
        yn1 yn1Var = this.k0;
        int c = sn1Var.c(Math.max(yn1Var.k, 0.0f));
        this.J = c;
        int a = this.l0.a(Math.min(yn1Var.l, 1.0f), c);
        this.K = a;
        int i = this.J;
        if (a < i) {
            this.K = i;
            a = i;
        }
        un1 un1Var = this.n1;
        if (un1Var != null) {
            long[] jArr = this.l0.a;
            un1Var.b(jArr[i], jArr[a]);
        }
        I();
    }

    public final void I() {
        sn1 sn1Var = this.l0;
        if (sn1Var != null) {
            float f = this.J0;
            if (f != 0.0f) {
                int i = (int) ((f / (this.K0 * sn1Var.g)) / 6.0f);
                qn1 qn1Var = this.m0;
                if (qn1Var == null || i >= qn1Var.b || i <= qn1Var.c) {
                    int highestOneBit = Integer.highestOneBit(i) << 1;
                    qn1 qn1Var2 = this.m0;
                    if (qn1Var2 == null || qn1Var2.a != highestOneBit) {
                        ValueAnimator valueAnimator = this.g0;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllListeners();
                            this.g0.cancel();
                        }
                        double d = highestOneBit;
                        double d2 = 0.2d * d;
                        qn1 qn1Var3 = new qn1(highestOneBit, (int) (d + d2), (int) (d - d2));
                        qn1Var3.d = v28.d4;
                        qn1 qn1Var4 = this.m0;
                        ArrayList arrayList = this.c;
                        if (qn1Var4 == null) {
                            this.m0 = qn1Var3;
                            qn1Var3.d = v28.d4;
                            arrayList.add(qn1Var3);
                            return;
                        }
                        this.m0 = qn1Var3;
                        this.q0 = arrayList.size();
                        for (int i2 = 0; i2 < this.q0; i2++) {
                            qn1 qn1Var5 = (qn1) arrayList.get(i2);
                            qn1Var5.e = qn1Var5.d;
                        }
                        arrayList.add(qn1Var3);
                        if (arrayList.size() > 2) {
                            arrayList.remove(0);
                        }
                        ValueAnimator duration = e(0.0f, 1.0f, new gm(this, qn1Var3, (byte) 3)).setDuration(200L);
                        this.g0 = duration;
                        duration.addListener(new v5((Object) this, (Object) qn1Var3, (byte) 5));
                        this.g0.start();
                    }
                }
            }
        }
    }

    public void J(sn1 sn1Var, long j) {
        int length = sn1Var.a.length;
        long j2 = j - (j % 86400000);
        long j3 = 86399999 + j2;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            long j4 = sn1Var.a[i3];
            if (j2 > j4) {
                i = i3;
            }
            if (j3 > j4) {
                i2 = i3;
            }
        }
        float[] fArr = sn1Var.b;
        float f = fArr[i];
        yn1 yn1Var = this.k0;
        yn1Var.k = f;
        yn1Var.l = fArr[i2];
    }

    public void K() {
        if (F1) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            long j = Long.MAX_VALUE;
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                sh6 sh6Var = (sh6) obj;
                boolean z = sh6Var.n;
                rn1 rn1Var = sh6Var.a;
                if (z) {
                    long j3 = rn1Var.e;
                    if (j3 > j2) {
                        j2 = j3;
                    }
                }
                if (z) {
                    long j4 = rn1Var.f;
                    if (j4 < j) {
                        j = j4;
                    }
                }
            }
            if ((j == 2147483647L || j == 0.0f) && (j2 <= 0 || j2 == this.p0)) {
                return;
            }
            this.p0 = j2;
            Animator animator = this.h0;
            if (animator != null) {
                animator.cancel();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(e(this.n0, this.p0, this.N0), e(this.o0, 0.0f, this.O0));
            this.h0 = animatorSet;
            animatorSet.start();
        }
    }

    @Override // xn1
    public void a(float f, float f2, boolean z) {
        sn1 sn1Var = this.l0;
        if (sn1Var == null) {
            return;
        }
        if (!z) {
            H();
            invalidate();
        } else {
            int c = sn1Var.c(Math.max(f, 0.0f));
            int a = this.l0.a(Math.min(f2, 1.0f), c);
            E(r(c, a), s(c, a), true, true, false);
            c(false);
        }
    }

    public final void c(boolean z) {
        x((this.K0 * this.k0.k) - o1);
        if (this.m1 == z) {
            return;
        }
        this.m1 = z;
        ValueAnimator valueAnimator = this.i0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.i0.cancel();
        }
        ValueAnimator duration = e(this.z0, z ? 1.0f : 0.0f, this.R0).setDuration(200L);
        this.i0 = duration;
        duration.addListener(this.S0);
        this.i0.start();
    }

    public final void d() {
        this.w0 = -1;
        this.y0 = false;
        this.m1 = false;
        this.x0.setVisibility(8);
        this.z0 = 0.0f;
    }

    public vn1 f(long j, int i, long j2) {
        return new vn1(j, j2, this.T0, this.l0.h, i, this.R, this.S);
    }

    public sf6 g() {
        return new sf6(getContext(), this.a1);
    }

    public long getEndDate() {
        return this.l0.a[this.K];
    }

    public float getMinDistance() {
        sn1 sn1Var = this.l0;
        if (sn1Var == null) {
            return 0.1f;
        }
        int length = sn1Var.a.length;
        if (length < 5) {
            return 1.0f;
        }
        float f = 5.0f / length;
        if (f < 0.1f) {
            return 0.1f;
        }
        return f;
    }

    public long getSelectedDate() {
        int i = this.w0;
        if (i < 0) {
            return -1L;
        }
        return this.l0.a[i];
    }

    public long getStartDate() {
        return this.l0.a[this.J];
    }

    public sh6 h(rn1 rn1Var) {
        return new hh0(rn1Var, this.a1);
    }

    public void i(Canvas canvas) {
        if (this.l0 != null) {
            byte b = this.C0;
            float f = 1.0f;
            if (b == 2) {
                f = 1.0f - this.D0.f;
            } else if (b == 1) {
                f = this.D0.f;
            } else if (b == 3) {
                f = this.D0.f;
            }
            Paint paint = this.P;
            paint.setAlpha((int) (this.n * f));
            int i = (int) (this.f * 255.0f * f);
            TextPaint textPaint = this.R;
            textPaint.setAlpha(i);
            this.S.setAlpha((int) (this.f * 255.0f * f));
            int textSize = (int) (r1 - textPaint.getTextSize());
            float measuredHeight = (getMeasuredHeight() - this.s) - 1;
            canvas.drawLine(this.H0, measuredHeight, this.I0, measuredHeight, paint);
            if (this.T0) {
                return;
            }
            canvas.drawText("0", o1, r1 - textSize, textPaint);
        }
    }

    public void j(Canvas canvas) {
        char c;
        int i;
        int i2;
        if (this.l0 == null) {
            return;
        }
        ArrayList arrayList = this.c;
        this.q0 = arrayList.size();
        byte b = this.C0;
        float f = 1.0f;
        int i3 = 1;
        float f2 = b == 2 ? 1.0f - this.D0.f : b == 1 ? this.D0.f : b == 3 ? this.D0.f : 1.0f;
        char c2 = 0;
        this.r0 = 0;
        while (true) {
            int i4 = this.r0;
            if (i4 >= this.q0) {
                return;
            }
            int i5 = ((qn1) arrayList.get(i4)).d;
            int i6 = ((qn1) arrayList.get(this.r0)).a;
            if (i6 == 0) {
                i6 = i3;
            }
            int i7 = this.J - this.s0;
            while (i7 % i6 != 0) {
                i7--;
            }
            int i8 = this.K - this.s0;
            while (true) {
                if (i8 % i6 == 0 && i8 >= this.l0.a.length - i3) {
                    break;
                }
                i8++;
                i5 = i5;
                i3 = i3;
                c2 = c2;
                f = 1.0f;
            }
            int i9 = this.s0;
            int i10 = i7 + i9;
            int i11 = i8 + i9;
            float f3 = this.K0 * this.k0.k;
            float f4 = o1;
            float f5 = f3 - f4;
            while (i10 < i11) {
                if (i10 >= 0) {
                    long[] jArr = this.l0.a;
                    if (i10 < jArr.length - i3) {
                        long j = jArr[i10];
                        long j2 = jArr[c2];
                        long j3 = jArr[jArr.length - i3];
                        int i12 = i3;
                        i2 = i5;
                        float f6 = (((j - j2) / (j3 - j2)) * this.K0) - f5;
                        float f7 = f6 - x1;
                        if (f7 > 0.0f) {
                            float f8 = this.J0;
                            if (f7 <= f8 + f4) {
                                float f9 = t1;
                                c = c2;
                                TextPaint textPaint = this.T;
                                if (f7 < f9) {
                                    textPaint.setAlpha((int) (i2 * pl4.y(f9, f7, f9, f) * this.h * f2));
                                    i = i12;
                                } else {
                                    i = i12;
                                    float f10 = this.h;
                                    if (f7 > f8) {
                                        textPaint.setAlpha((int) bxb.C(i2, pl4.y(f7, f8, f4, f), f10, f2));
                                    } else {
                                        textPaint.setAlpha((int) (i2 * f10 * f2));
                                    }
                                }
                                sn1 sn1Var = this.l0;
                                String[] strArr = sn1Var.c;
                                long[] jArr2 = sn1Var.a;
                                canvas.drawText(strArr[(int) ((jArr2[i10] - jArr2[c]) / sn1Var.k)], f6, cn.M(3.0f) + (getMeasuredHeight() - this.s) + s1, textPaint);
                                i10 += i6;
                                i5 = i2;
                                i3 = i;
                                c2 = c;
                                f = 1.0f;
                            }
                        }
                        c = c2;
                        i = i12;
                        i10 += i6;
                        i5 = i2;
                        i3 = i;
                        c2 = c;
                        f = 1.0f;
                    }
                }
                c = c2;
                i = i3;
                i2 = i5;
                i10 += i6;
                i5 = i2;
                i3 = i;
                c2 = c;
                f = 1.0f;
            }
            this.r0++;
            c2 = c2;
            f = 1.0f;
        }
    }

    public void k(Canvas canvas) {
        float f;
        boolean z;
        float f2;
        float f3;
        float f4;
        Paint paint;
        int i;
        float f5;
        float f6;
        float f7;
        if (this.l0 == null) {
            return;
        }
        float f8 = this.J0;
        yn1 yn1Var = this.k0;
        float f9 = yn1Var.l;
        float f10 = yn1Var.k;
        float f11 = f8 / (f9 - f10);
        float f12 = o1;
        float f13 = (f10 * f11) - f12;
        canvas.save();
        byte b = this.C0;
        float f14 = 2.0f;
        float f15 = 0.0f;
        int i2 = 2;
        int i3 = 1;
        if (b == 2) {
            vmc vmcVar = this.D0;
            float f16 = vmcVar.f;
            f = f16 > 0.5f ? 0.0f : 1.0f - (f16 * 2.0f);
            canvas.scale((f16 * 2.0f) + 1.0f, 1.0f, vmcVar.d, vmcVar.e);
        } else if (b == 1) {
            float f17 = this.D0.f;
            f = f17 < 0.3f ? 0.0f : f17;
            canvas.save();
            vmc vmcVar2 = this.D0;
            float f18 = vmcVar2.f;
            canvas.scale(f18, f18, vmcVar2.d, vmcVar2.e);
        } else {
            f = b == 3 ? this.D0.f : 1.0f;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i5 >= arrayList.size()) {
                canvas.restore();
                return;
            }
            sh6 sh6Var = (sh6) arrayList.get(i5);
            boolean z2 = sh6Var.n;
            float[] fArr = sh6Var.k;
            float f19 = f14;
            Paint paint2 = sh6Var.c;
            if (z2 || sh6Var.o != f15) {
                long[] jArr = sh6Var.a.a;
                sh6Var.f.reset();
                float[] fArr2 = ((nw3) this.l0).b;
                int i6 = ((int) (f12 / (fArr2.length < i2 ? 1.0f : fArr2[i3] * f11))) + i3;
                int max = Math.max(i4, this.J - i6);
                int min = Math.min(((nw3) this.l0).b.length - i3, this.K + i6);
                int i7 = i4;
                boolean z3 = true;
                while (true) {
                    z = E1;
                    if (max > min) {
                        break;
                    }
                    Paint paint3 = paint2;
                    long j = jArr[max];
                    if (j < 0) {
                        f5 = f11;
                        f6 = f13;
                        f7 = f12;
                    } else {
                        f5 = f11;
                        nw3 nw3Var = (nw3) this.l0;
                        f6 = f13;
                        float f20 = (nw3Var.b[max] * f5) - f6;
                        float f21 = j * nw3Var.l[i5];
                        float f22 = this.x;
                        float f23 = (f21 - f22) / (this.w - f22);
                        float strokeWidth = paint3.getStrokeWidth() / f19;
                        f7 = f12;
                        float d = hd9.d((getMeasuredHeight() - this.s) - r1, strokeWidth, f23, (getMeasuredHeight() - this.s) - strokeWidth);
                        if (z) {
                            int i8 = i7 + 1;
                            if (i7 == 0) {
                                fArr[i7] = f20;
                                i7 += 2;
                                fArr[i8] = d;
                            } else {
                                fArr[i7] = f20;
                                fArr[i8] = d;
                                int i9 = i7 + 3;
                                fArr[i7 + 2] = f20;
                                i7 += 4;
                                fArr[i9] = d;
                            }
                        } else {
                            Path path = sh6Var.f;
                            if (z3) {
                                path.moveTo(f20, d);
                                z3 = false;
                            } else {
                                path.lineTo(f20, d);
                            }
                        }
                    }
                    max++;
                    paint2 = paint3;
                    f11 = f5;
                    f13 = f6;
                    f12 = f7;
                }
                f2 = f11;
                f3 = f13;
                f4 = f12;
                Paint paint4 = paint2;
                if (this.K - this.J > 100) {
                    paint = paint4;
                    paint.setStrokeCap(Paint.Cap.SQUARE);
                } else {
                    paint = paint4;
                    paint.setStrokeCap(Paint.Cap.ROUND);
                }
                paint.setAlpha((int) (sh6Var.o * 255.0f * f));
                if (z) {
                    i = 0;
                    canvas.drawLines(fArr, 0, i7, paint);
                } else {
                    canvas.drawPath(sh6Var.f, paint);
                    i = 0;
                }
            } else {
                f2 = f11;
                f3 = f13;
                f4 = f12;
                i = i4;
            }
            i5++;
            i4 = i;
            f14 = f19;
            f11 = f2;
            f13 = f3;
            f12 = f4;
            f15 = 0.0f;
            i2 = 2;
            i3 = 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x007d A[LOOP:0: B:10:0x007b->B:11:0x007d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void l(Canvas canvas, vn1 vn1Var) {
        float f;
        byte b;
        int i;
        int length = vn1Var.a.length;
        float f2 = 1.0f;
        if (length > 2) {
            float f3 = (r0[1] - r0[0]) / (this.w - this.x);
            if (f3 < 0.1d) {
                f = f3 / 0.1f;
                b = this.C0;
                if (b != 2) {
                    f2 = 1.0f - this.D0.f;
                } else if (b == 1) {
                    f2 = this.D0.f;
                } else if (b == 3) {
                    f2 = this.D0.f;
                }
                Paint paint = this.P;
                paint.setAlpha((int) ((this.n / 255.0f) * vn1Var.f * f2 * f));
                this.R.setAlpha((int) bxb.C(vn1Var.f, this.f, f2, f));
                this.S.setAlpha((int) bxb.C(vn1Var.f, this.f, f2, f));
                int measuredHeight = (getMeasuredHeight() - this.s) - r1;
                for (i = !this.T0 ? 1 : 0; i < length; i++) {
                    float measuredHeight2 = getMeasuredHeight() - this.s;
                    float f4 = vn1Var.a[i];
                    float f5 = this.x;
                    canvas.drawRect(this.H0, (int) (measuredHeight2 - (((f4 - f5) / (this.w - f5)) * measuredHeight)), this.I0, r4 + 1, paint);
                }
            }
        }
        f = 1.0f;
        b = this.C0;
        if (b != 2) {
        }
        Paint paint2 = this.P;
        paint2.setAlpha((int) ((this.n / 255.0f) * vn1Var.f * f2 * f));
        this.R.setAlpha((int) bxb.C(vn1Var.f, this.f, f2, f));
        this.S.setAlpha((int) bxb.C(vn1Var.f, this.f, f2, f));
        int measuredHeight3 = (getMeasuredHeight() - this.s) - r1;
        while (i < length) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0098, code lost:
    
        r3 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0309, code lost:
    
        if (r3.a == 2) goto L84;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(Canvas canvas) {
        byte b;
        float f;
        int i;
        int i2;
        sn1 sn1Var;
        int i3;
        int i4;
        Canvas canvas2;
        byte b2;
        wn1 wn1Var;
        wn1 wn1Var2;
        int i5;
        float f2;
        byte b3;
        Paint paint;
        ValueAnimator valueAnimator;
        if (this.l0 == null) {
            return;
        }
        float f3 = this.G0;
        yn1 yn1Var = this.k0;
        yn1Var.b = f3;
        int measuredHeight = getMeasuredHeight();
        int i6 = u1;
        int i7 = measuredHeight - i6;
        int measuredHeight2 = getMeasuredHeight();
        int i8 = this.F0;
        int i9 = (measuredHeight2 - i8) - i6;
        float f4 = this.G0;
        float f5 = yn1Var.k * f4;
        float f6 = o1;
        int i10 = (int) (f5 + f6);
        int i11 = (int) ((yn1Var.l * f4) + f6);
        byte b4 = this.C0;
        if (b4 == 1) {
            vmc vmcVar = this.D0;
            int i12 = (int) ((vmcVar.a * f4) + f6);
            b = 1;
            int i13 = (int) ((f4 * vmcVar.b) + f6);
            float f7 = 1.0f - vmcVar.f;
            i10 = (int) (((i12 - i10) * f7) + i10);
            i11 = (int) ((f7 * (i13 - i11)) + i11);
        } else {
            b = 1;
            if (b4 == 3) {
                f = this.D0.f;
                i = i10;
                i2 = i11;
                sn1Var = this.l0;
                int i14 = y1;
                Paint paint2 = this.V;
                Paint paint3 = this.O;
                if (sn1Var == null) {
                    if (b4 == 0) {
                        int i15 = 0;
                        while (true) {
                            ArrayList arrayList = this.d;
                            f2 = f;
                            if (i15 >= arrayList.size()) {
                                break;
                            }
                            sh6 sh6Var = (sh6) arrayList.get(i15);
                            ValueAnimator valueAnimator2 = sh6Var.h;
                            if ((valueAnimator2 == null || !valueAnimator2.isRunning()) && ((valueAnimator = sh6Var.i) == null || !valueAnimator.isRunning())) {
                                i15++;
                                f = f2;
                            }
                        }
                    } else {
                        f2 = f;
                    }
                    byte b5 = 0;
                    if (b5 != 0) {
                        canvas.save();
                        b3 = b5;
                        canvas.clipRect(f6, (getMeasuredHeight() - i6) - i8, getMeasuredWidth() - f6, getMeasuredHeight() - i6);
                        canvas.translate(f6, (getMeasuredHeight() - i6) - i8);
                        n(canvas);
                        canvas.restore();
                    } else {
                        b3 = b5;
                        if (this.L) {
                            this.t0.eraseColor(0);
                            n(this.u0);
                            this.L = false;
                        }
                    }
                    if (b3 == 0) {
                        byte b6 = this.C0;
                        if (b6 == 2) {
                            float f8 = this.G0;
                            vmc vmcVar2 = this.D0;
                            float f9 = (vmcVar2.c * f8) + f6;
                            paint3.setAlpha((int) ((1.0f - vmcVar2.f) * 255.0f));
                            canvas.save();
                            paint = paint2;
                            i3 = i6;
                            canvas.clipRect(f6, i9, getMeasuredWidth() - f6, i7);
                            canvas.scale((this.D0.f * 2.0f) + 1.0f, 1.0f, f9, ((i7 - i9) + i9) >> 1);
                            canvas.drawBitmap(this.t0, f6, (getMeasuredHeight() - i3) - i8, paint3);
                            canvas.restore();
                        } else {
                            paint = paint2;
                            i3 = i6;
                            byte b7 = b;
                            if (b6 == b7) {
                                float f10 = ((i7 - i9) + i9) >> b7;
                                float f11 = this.G0;
                                vmc vmcVar3 = this.D0;
                                float f12 = vmcVar3.c;
                                float f13 = f11 * f12;
                                float f14 = f13 + f6;
                                if (f12 <= 0.5f) {
                                    f13 = (1.0f - f12) * f11;
                                }
                                float f15 = f13 * vmcVar3.f;
                                canvas.save();
                                i4 = i14;
                                canvas.clipRect(f14 - f15, i9, f15 + f14, i7);
                                paint3.setAlpha((int) (this.D0.f * 255.0f));
                                canvas.scale(this.D0.f, 1.0f, f14, f10);
                                canvas.drawBitmap(this.t0, f6, (getMeasuredHeight() - i3) - i8, paint3);
                                canvas.restore();
                            } else {
                                i4 = i14;
                                paint3.setAlpha((int) (f2 * 255.0f));
                                canvas.drawBitmap(this.t0, f6, (getMeasuredHeight() - i3) - i8, paint3);
                            }
                            if (this.C0 != 2) {
                                return;
                            }
                            float f16 = i9;
                            float f17 = i7;
                            float f18 = o1;
                            Paint paint4 = paint;
                            canvas.drawRect(f18, f16, i + i4, f17, paint4);
                            canvas2 = canvas;
                            canvas2.drawRect(i2 - i4, f16, getMeasuredWidth() - f18, f17, paint4);
                            f6 = f18;
                        }
                    } else {
                        paint = paint2;
                        i3 = i6;
                    }
                    i4 = i14;
                    if (this.C0 != 2) {
                    }
                } else {
                    i3 = i6;
                    i4 = i14;
                    canvas2 = canvas;
                    canvas2.drawRect(f6, i9, getMeasuredWidth() - f6, i7, paint2);
                }
                canvas2.drawBitmap(this.a.c(i8, (int) (getMeasuredWidth() - (2.0f * f6))), f6, (getMeasuredHeight() - i3) - i8, paint3);
                if (this.l0 == null) {
                    Rect rect = this.c0;
                    rect.set(i, i9, i2, i7);
                    yn1Var.j.set(rect);
                    Path path = this.d0;
                    int i16 = rect.left;
                    int i17 = rect.top;
                    float f19 = rect.bottom + D1;
                    float f20 = z1;
                    b(path, i16, i17 - r10, i16 + i4, f19, f20, f20, true, false, false, true);
                    Paint paint5 = this.U;
                    canvas2.drawPath(path, paint5);
                    Path path2 = this.d0;
                    b(path2, r3 - i4, rect.top - r10, rect.right, rect.bottom + r10, f20, f20, false, true, true, false);
                    canvas2.drawPath(path2, paint5);
                    canvas2.drawRect(rect.left + i4, rect.bottom, rect.right - i4, r3 + r10, paint5);
                    canvas.drawRect(rect.left + i4, r1 - r10, rect.right - i4, rect.top, paint5);
                    int i18 = rect.left;
                    int i19 = A1;
                    float centerY = rect.centerY() - i19;
                    float f21 = rect.left + i19;
                    float centerY2 = rect.centerY() + i19;
                    Paint paint6 = this.b0;
                    canvas.drawLine(i18 + i19, centerY, f21, centerY2, paint6);
                    canvas.drawLine(rect.right - i19, rect.centerY() - i19, rect.right - i19, rect.centerY() + i19, paint6);
                    wn1[] wn1VarArr = yn1Var.n;
                    wn1 wn1Var3 = wn1VarArr[0];
                    if (wn1Var3 == null || wn1Var3.a != 4) {
                        b2 = 1;
                        wn1Var = wn1VarArr[1];
                        if (wn1Var == null || wn1Var.a != 4) {
                            wn1Var = null;
                        }
                    } else {
                        wn1Var = wn1Var3;
                        b2 = 1;
                    }
                    int i20 = rect.bottom;
                    int i21 = rect.top;
                    int i22 = (i20 - i21) >> b2;
                    int i23 = i21 + i22;
                    if (wn1Var == null) {
                        if (wn1Var3 == null || wn1Var3.a != b2) {
                            wn1Var2 = wn1VarArr[b2];
                            if (wn1Var2 == null || wn1Var2.a != b2) {
                                wn1Var2 = null;
                            }
                        } else {
                            wn1Var2 = wn1Var3;
                        }
                        byte b8 = wn1Var3 != null ? (byte) 2 : (byte) 2;
                        wn1Var3 = wn1VarArr[b2];
                        if (wn1Var3 == null || wn1Var3.a != b8) {
                            wn1Var3 = null;
                        }
                        Paint paint7 = this.a0;
                        int i24 = C1;
                        int i25 = B1;
                        if (wn1Var2 != null) {
                            i5 = i25;
                            canvas.drawCircle(rect.left + i25, i23, (i22 * wn1Var2.f) - i24, paint7);
                        } else {
                            i5 = i25;
                        }
                        if (wn1Var3 != null) {
                            canvas.drawCircle(rect.right - i5, i23, (i22 * wn1Var3.f) - i24, paint7);
                        }
                    }
                    Rect rect2 = yn1Var.h;
                    int i26 = v1;
                    int i27 = i26 >> 1;
                    rect2.set(i - i26, i9, i + i27, i7);
                    yn1Var.i.set(i2 - i27, i9, i2 + i26, i7);
                    return;
                }
                return;
            }
        }
        i = i10;
        i2 = i11;
        f = 1.0f;
        sn1Var = this.l0;
        int i142 = y1;
        Paint paint22 = this.V;
        Paint paint32 = this.O;
        if (sn1Var == null) {
        }
        canvas2.drawBitmap(this.a.c(i8, (int) (getMeasuredWidth() - (2.0f * f6))), f6, (getMeasuredHeight() - i3) - i8, paint32);
        if (this.l0 == null) {
        }
    }

    public void n(Canvas canvas) {
        int i;
        ArrayList arrayList;
        int i2;
        int i3;
        float f;
        ArrayList arrayList2;
        float f2;
        int measuredHeight = getMeasuredHeight();
        int i4 = u1;
        int i5 = measuredHeight - i4;
        int measuredHeight2 = (getMeasuredHeight() - this.F0) - i4;
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        if (this.l0 != null) {
            int i6 = 0;
            while (i6 < size) {
                hh0 hh0Var = (hh0) arrayList3.get(i6);
                boolean z = hh0Var.n;
                Paint paint = hh0Var.c;
                float[] fArr = hh0Var.k;
                if (z || hh0Var.o != 0.0f) {
                    hh0Var.e.reset();
                    float[] fArr2 = this.l0.b;
                    int length = fArr2.length;
                    float f3 = fArr2.length < 2 ? 1.0f : fArr2[1] * this.G0;
                    long[] jArr = hh0Var.a.a;
                    float f4 = hh0Var.o;
                    int i7 = 0;
                    int i8 = 0;
                    while (i7 < length) {
                        int i9 = i6;
                        long j = jArr[i7];
                        if (j < 0) {
                            i3 = i5;
                            arrayList2 = arrayList3;
                        } else {
                            sn1 sn1Var = this.l0;
                            i3 = i5;
                            float f5 = this.G0 * sn1Var.b[i7];
                            if (F1) {
                                f2 = this.n0;
                                f = f5;
                                arrayList2 = arrayList3;
                            } else {
                                f = f5;
                                arrayList2 = arrayList3;
                                f2 = sn1Var.e;
                            }
                            float x = bxb.x(j, f2, f4, 1.0f) * (i3 - measuredHeight2);
                            fArr[i8] = f;
                            fArr[i8 + 1] = x;
                            int i10 = i8 + 3;
                            fArr[i8 + 2] = f;
                            i8 += 4;
                            fArr[i10] = getMeasuredHeight() - this.s;
                        }
                        i7++;
                        i6 = i9;
                        i5 = i3;
                        arrayList3 = arrayList2;
                    }
                    i = i5;
                    arrayList = arrayList3;
                    i2 = i6;
                    paint.setStrokeWidth(f3 + 2.0f);
                    canvas.drawLines(fArr, 0, i8, paint);
                } else {
                    i = i5;
                    arrayList = arrayList3;
                    i2 = i6;
                }
                i6 = i2 + 1;
                i5 = i;
                arrayList3 = arrayList;
            }
        }
    }

    public void o(Canvas canvas) {
        sn1 sn1Var;
        int i = this.w0;
        if (i < 0 || !this.y0 || (sn1Var = this.l0) == null) {
            return;
        }
        int i2 = (int) (this.r * this.z0);
        float f = this.J0;
        yn1 yn1Var = this.k0;
        float f2 = yn1Var.l;
        float f3 = yn1Var.k;
        float f4 = f / (f2 - f3);
        float f5 = (f3 * f4) - o1;
        float[] fArr = sn1Var.b;
        if (i >= fArr.length) {
            return;
        }
        float f6 = (fArr[i] * f4) - f5;
        Paint paint = this.Q;
        paint.setAlpha(i2);
        canvas.drawLine(f6, 0.0f, f6, this.L0.bottom, paint);
        if (!this.e) {
            return;
        }
        ArrayList arrayList = this.d;
        this.q0 = arrayList.size();
        int i3 = 0;
        while (true) {
            this.r0 = i3;
            int i4 = this.r0;
            if (i4 >= this.q0) {
                return;
            }
            sh6 sh6Var = (sh6) arrayList.get(i4);
            boolean z = sh6Var.n;
            Paint paint2 = sh6Var.d;
            if (z || sh6Var.o != 0.0f) {
                float f7 = sh6Var.a.a[this.w0];
                float f8 = this.x;
                float measuredHeight = (getMeasuredHeight() - this.s) - (((f7 - f8) / (this.w - f8)) * ((getMeasuredHeight() - this.s) - r1));
                paint2.setAlpha((int) (sh6Var.o * 255.0f * this.z0));
                int i5 = (int) (sh6Var.o * 255.0f * this.z0);
                Paint paint3 = this.W;
                paint3.setAlpha(i5);
                canvas.drawPoint(f6, measuredHeight, paint2);
                canvas.drawPoint(f6, measuredHeight, paint3);
            }
            i3 = this.r0 + 1;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.A0) {
            super.onDraw(canvas);
            return;
        }
        F();
        int save = canvas.save();
        RectF rectF = this.L0;
        canvas.clipRect(0.0f, rectF.top, getMeasuredWidth(), rectF.bottom);
        i(canvas);
        ArrayList arrayList = this.b;
        this.q0 = arrayList.size();
        int i = 0;
        this.r0 = 0;
        while (true) {
            int i2 = this.r0;
            if (i2 >= this.q0) {
                break;
            }
            l(canvas, (vn1) arrayList.get(i2));
            this.r0++;
        }
        k(canvas);
        while (true) {
            this.r0 = i;
            int i3 = this.r0;
            if (i3 >= this.q0) {
                canvas.restoreToCount(save);
                j(canvas);
                m(canvas);
                o(canvas);
                super.onDraw(canvas);
                return;
            }
            p(canvas, (vn1) arrayList.get(i3));
            i = this.r0 + 1;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.M) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), cn.q.y - cn.M(56.0f));
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i));
        }
        int measuredWidth = getMeasuredWidth();
        int i3 = this.b1;
        int i4 = this.F0;
        if (measuredWidth != i3 || getMeasuredHeight() != this.c1) {
            this.b1 = getMeasuredWidth();
            this.c1 = getMeasuredHeight();
            float measuredWidth2 = getMeasuredWidth();
            float f = o1;
            float f2 = 2.0f * f;
            this.t0 = Bitmap.createBitmap((int) (measuredWidth2 - f2), i4, Bitmap.Config.ARGB_4444);
            this.u0 = new Canvas(this.t0);
            this.a.c(i4, (int) (getMeasuredWidth() - f2));
            w();
            if (this.y0) {
                x((this.K0 * this.k0.k) - f);
            }
            A(false, true, false);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            int measuredHeight = getMeasuredHeight();
            int i5 = u1;
            this.d1.set(0, measuredHeight - ((i4 + i5) + i5), getMeasuredWidth(), getMeasuredHeight());
            setSystemGestureExclusionRects(this.e1);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        if (this.l0 != null) {
            boolean z = this.N;
            yn1 yn1Var = this.k0;
            if (!z) {
                yn1Var.c(motionEvent.getActionIndex(), motionEvent);
                getParent().requestDisallowInterceptTouchEvent(false);
                this.v0 = false;
                return false;
            }
            int x = (int) motionEvent.getX(motionEvent.getActionIndex());
            int y = (int) motionEvent.getY(motionEvent.getActionIndex());
            int actionMasked = motionEvent.getActionMasked();
            RectF rectF = this.L0;
            if (actionMasked == 0) {
                this.k1 = System.currentTimeMillis();
                getParent().requestDisallowInterceptTouchEvent(true);
                if (!yn1Var.a(x, y, motionEvent.getActionIndex())) {
                    this.g1 = x;
                    this.i1 = x;
                    this.h1 = y;
                    this.j1 = y;
                    if (rectF.contains(x, y)) {
                        if (this.w0 < 0 || !this.m1) {
                            this.v0 = true;
                            C(x, y);
                            return true;
                        }
                    }
                }
                return true;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i = x - this.g1;
                    int i2 = y - this.h1;
                    if (yn1Var.n[0] != null || yn1Var.c) {
                        boolean b = yn1Var.b(x, motionEvent.getActionIndex());
                        if (motionEvent.getPointerCount() > 1) {
                            int x2 = (int) motionEvent.getX(1);
                            motionEvent.getY(1);
                            yn1Var.b(x2, 1);
                        }
                        getParent().requestDisallowInterceptTouchEvent(b);
                        return true;
                    }
                    boolean z2 = this.v0;
                    int i3 = this.E0;
                    if (z2) {
                        boolean z3 = (this.l1 && System.currentTimeMillis() - this.k1 > 200) || Math.abs(i) > Math.abs(i2) || Math.abs(i2) < i3;
                        this.g1 = x;
                        this.h1 = y;
                        getParent().requestDisallowInterceptTouchEvent(z3);
                        C(x, y);
                        return true;
                    }
                    if (rectF.contains(this.i1, this.j1)) {
                        int i4 = this.i1 - x;
                        int i5 = this.j1 - y;
                        if (Math.sqrt((i5 * i5) + (i4 * i4)) > i3 || System.currentTimeMillis() - this.k1 > 200) {
                            this.v0 = true;
                            C(x, y);
                            return true;
                        }
                    }
                    return true;
                }
                if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        return yn1Var.a(x, y, motionEvent.getActionIndex());
                    }
                    if (actionMasked == 6) {
                        yn1Var.c(motionEvent.getActionIndex(), motionEvent);
                        return true;
                    }
                }
            }
            if (!yn1Var.c(motionEvent.getActionIndex(), motionEvent)) {
                if (rectF.contains(this.i1, this.j1) && !this.v0) {
                    c(false);
                }
                wn1[] wn1VarArr = yn1Var.n;
                wn1 wn1Var = wn1VarArr[0];
                if (wn1Var != null && (valueAnimator2 = wn1Var.e) != null) {
                    valueAnimator2.cancel();
                }
                wn1 wn1Var2 = wn1VarArr[1];
                if (wn1Var2 != null && (valueAnimator = wn1Var2.e) != null) {
                    valueAnimator.cancel();
                }
                wn1VarArr[0] = null;
                wn1VarArr[1] = null;
                I();
                getParent().requestDisallowInterceptTouchEvent(false);
                this.v0 = false;
                y();
                invalidate();
                E(r(this.J, this.K), this.T0 ? s(this.J, this.K) : 0L, true, true, false);
                return true;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void p(Canvas canvas, vn1 vn1Var) {
        float f;
        byte b;
        int i;
        TextPaint textPaint;
        vn1 vn1Var2;
        int length = vn1Var.a.length;
        float f2 = 1.0f;
        if (length > 2) {
            float f3 = (r0[1] - r0[0]) / (this.w - this.x);
            if (f3 < 0.1d) {
                f = f3 / 0.1f;
                b = this.C0;
                if (b != 2) {
                    f2 = 1.0f - this.D0.f;
                } else if (b == 1) {
                    f2 = this.D0.f;
                } else if (b == 3) {
                    f2 = this.D0.f;
                }
                this.P.setAlpha((int) ((this.n / 255.0f) * vn1Var.f * f2 * f));
                int C = (int) bxb.C(vn1Var.f, this.f, f2, f);
                TextPaint textPaint2 = this.R;
                textPaint2.setAlpha(C);
                int C2 = (int) bxb.C(vn1Var.f, this.f, f2, f);
                TextPaint textPaint3 = this.S;
                textPaint3.setAlpha(C2);
                int measuredHeight = getMeasuredHeight() - this.s;
                int i2 = r1;
                int i3 = measuredHeight - i2;
                int textSize = (int) (i2 - textPaint2.getTextSize());
                i = !this.T0 ? 1 : 0;
                while (i < length) {
                    float measuredHeight2 = getMeasuredHeight() - this.s;
                    float f4 = vn1Var.a[i];
                    float f5 = this.x;
                    float f6 = ((int) (measuredHeight2 - (((f4 - f5) / (this.w - f5)) * i3))) - textSize;
                    float f7 = o1;
                    vn1 vn1Var3 = vn1Var;
                    int i4 = i;
                    Canvas canvas2 = canvas;
                    vn1Var3.a(canvas2, 0, i4, f7, f6, textPaint2);
                    if (vn1Var3.c != null) {
                        float measuredWidth = getMeasuredWidth() - f7;
                        textPaint = textPaint3;
                        vn1Var2 = vn1Var3;
                        vn1Var2.a(canvas2, 1, i4, measuredWidth, f6, textPaint);
                    } else {
                        textPaint = textPaint3;
                        vn1Var2 = vn1Var3;
                    }
                    i = i4 + 1;
                    vn1Var = vn1Var2;
                    canvas = canvas2;
                    textPaint3 = textPaint;
                }
            }
        }
        f = 1.0f;
        b = this.C0;
        if (b != 2) {
        }
        this.P.setAlpha((int) ((this.n / 255.0f) * vn1Var.f * f2 * f));
        int C3 = (int) bxb.C(vn1Var.f, this.f, f2, f);
        TextPaint textPaint22 = this.R;
        textPaint22.setAlpha(C3);
        int C22 = (int) bxb.C(vn1Var.f, this.f, f2, f);
        TextPaint textPaint32 = this.S;
        textPaint32.setAlpha(C22);
        int measuredHeight3 = getMeasuredHeight() - this.s;
        int i22 = r1;
        int i32 = measuredHeight3 - i22;
        int textSize2 = (int) (i22 - textPaint22.getTextSize());
        i = !this.T0 ? 1 : 0;
        while (i < length) {
        }
    }

    public long r(int i, int i2) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        long j = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (((sh6) arrayList.get(i3)).n) {
                long t = ((sh6) arrayList.get(i3)).a.b.t(i, i2);
                if (t > j) {
                    j = t;
                }
            }
        }
        return j;
    }

    public long s(int i, int i2) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        long j = Long.MAX_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            if (((sh6) arrayList.get(i3)).n) {
                long v = ((sh6) arrayList.get(i3)).a.b.v(i, i2);
                if (v < j) {
                    j = v;
                }
            }
        }
        return j;
    }

    public void setDateSelectionListener(hi0 hi0Var) {
        this.U0 = hi0Var;
    }

    public void setHeader(un1 un1Var) {
        this.n1 = un1Var;
    }

    public void setLandscape(boolean z) {
        this.M = z;
    }

    public void t() {
        this.P.setStrokeWidth(1.0f);
        this.Q.setStrokeWidth(p1);
        TextPaint textPaint = this.R;
        float f = q1;
        textPaint.setTextSize(f);
        TextPaint textPaint2 = this.S;
        textPaint2.setTextSize(f);
        textPaint2.setTextAlign(Paint.Align.RIGHT);
        TextPaint textPaint3 = this.T;
        textPaint3.setTextSize(f);
        textPaint3.setTextAlign(Paint.Align.CENTER);
        float O = cn.O(6.0f);
        Paint paint = this.W;
        paint.setStrokeWidth(O);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        setLayerType(2, null);
        setWillNotDraw(false);
        sf6 g = g();
        this.x0 = g;
        g.setVisibility(8);
        Paint paint2 = this.b0;
        paint2.setColor(-1);
        paint2.setStrokeWidth(cn.O(3.0f));
        paint2.setStrokeCap(cap);
        G();
    }

    public void u() {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sh6 sh6Var = (sh6) obj;
            boolean z = sh6Var.n;
            rn1 rn1Var = sh6Var.a;
            if (z) {
                long j = rn1Var.e;
                if (j > this.n0) {
                    this.n0 = j;
                }
            }
            if (z) {
                long j2 = rn1Var.f;
                if (j2 < this.o0) {
                    this.o0 = j2;
                }
            }
            float f = this.n0;
            float f2 = this.o0;
            if (f == f2) {
                this.n0 = f + 1.0f;
                this.o0 = f2 - 1.0f;
            }
        }
    }

    public final void v() {
        int measuredHeight = getMeasuredHeight() - this.s;
        float f = this.y;
        if (f == 0.0f || measuredHeight == 0) {
            return;
        }
        this.I = (f / measuredHeight) * q1;
    }

    public final void w() {
        if (getMeasuredHeight() <= 0 || getMeasuredWidth() <= 0) {
            return;
        }
        float measuredWidth = getMeasuredWidth();
        float f = o1;
        this.G0 = measuredWidth - (2.0f * f);
        this.H0 = f;
        float measuredWidth2 = getMeasuredWidth() - (this.M ? w1 : f);
        this.I0 = measuredWidth2;
        float f2 = measuredWidth2 - this.H0;
        this.J0 = f2;
        yn1 yn1Var = this.k0;
        this.K0 = f2 / (yn1Var.l - yn1Var.k);
        I();
        this.s = cn.M(100.0f);
        this.L0.set(this.H0 - f, 0.0f, this.I0 + f, getMeasuredHeight() - this.s);
        if (this.l0 != null) {
            this.s0 = (int) (cn.M(20.0f) / (this.G0 / this.l0.a.length));
        }
        v();
    }

    public final void x(float f) {
        int i;
        sn1 sn1Var = this.l0;
        if (sn1Var == null || (i = this.w0) < 0) {
            return;
        }
        long[] jArr = sn1Var.a;
        if (i >= jArr.length || !this.y0) {
            return;
        }
        this.x0.c(i, jArr[i], this.d, false, sn1Var.j, sn1Var.h);
        this.x0.setVisibility(0);
        this.x0.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
        float f2 = (this.l0.b[this.w0] * this.K0) - f;
        float width = f2 > (this.H0 + this.J0) / 2.0f ? f2 - (this.x0.getWidth() + r1) : f2 + B1;
        if (width < 0.0f) {
            width = 0.0f;
        } else if (this.x0.getMeasuredWidth() + width > getMeasuredWidth()) {
            width = getMeasuredWidth() - this.x0.getMeasuredWidth();
        }
        this.x0.setTranslationX(width);
    }

    public void z() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        ValueAnimator valueAnimator3;
        final byte b = 1;
        A(true, true, true);
        ArrayList arrayList = this.d;
        this.q0 = arrayList.size();
        final byte b2 = 0;
        this.r0 = 0;
        while (true) {
            int i = this.r0;
            if (i >= this.q0) {
                break;
            }
            final sh6 sh6Var = (sh6) arrayList.get(i);
            if (sh6Var.n && (valueAnimator3 = sh6Var.i) != null) {
                valueAnimator3.cancel();
            }
            if (!sh6Var.n && (valueAnimator2 = sh6Var.h) != null) {
                valueAnimator2.cancel();
            }
            if (sh6Var.n && sh6Var.o != 1.0f) {
                ValueAnimator valueAnimator4 = sh6Var.h;
                if (valueAnimator4 == null || !valueAnimator4.isRunning()) {
                    ValueAnimator e = e(sh6Var.o, 1.0f, new ValueAnimator.AnimatorUpdateListener(this) { // from class: fi0
                        public final /* synthetic */ ji0 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator5) {
                            byte b3 = b2;
                            sh6 sh6Var2 = sh6Var;
                            ji0 ji0Var = this.b;
                            switch (b3) {
                                case 0:
                                    sh6Var2.o = ((Float) valueAnimator5.getAnimatedValue()).floatValue();
                                    ji0Var.L = true;
                                    ji0Var.invalidate();
                                    break;
                                default:
                                    sh6Var2.o = ((Float) valueAnimator5.getAnimatedValue()).floatValue();
                                    ji0Var.L = true;
                                    ji0Var.invalidate();
                                    break;
                            }
                        }
                    });
                    sh6Var.h = e;
                    e.start();
                } else {
                    this.r0++;
                }
            }
            if (!sh6Var.n && sh6Var.o != 0.0f && ((valueAnimator = sh6Var.i) == null || !valueAnimator.isRunning())) {
                ValueAnimator e2 = e(sh6Var.o, 0.0f, new ValueAnimator.AnimatorUpdateListener(this) { // from class: fi0
                    public final /* synthetic */ ji0 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator5) {
                        byte b3 = b;
                        sh6 sh6Var2 = sh6Var;
                        ji0 ji0Var = this.b;
                        switch (b3) {
                            case 0:
                                sh6Var2.o = ((Float) valueAnimator5.getAnimatedValue()).floatValue();
                                ji0Var.L = true;
                                ji0Var.invalidate();
                                break;
                            default:
                                sh6Var2.o = ((Float) valueAnimator5.getAnimatedValue()).floatValue();
                                ji0Var.L = true;
                                ji0Var.invalidate();
                                break;
                        }
                    }
                });
                sh6Var.i = e2;
                e2.start();
            }
            this.r0++;
        }
        K();
        if (this.y0) {
            sf6 sf6Var = this.x0;
            int i2 = this.w0;
            sn1 sn1Var = this.l0;
            sf6Var.c(i2, sn1Var.a[i2], arrayList, true, sn1Var.j, sn1Var.h);
        }
    }

    public void y() {
    }

    public void q(vmc vmcVar) {
    }
}
