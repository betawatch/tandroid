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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class gh0 extends View implements jl1 {
    public static final boolean E1;
    public static final boolean F1;
    public static final x84 G1;
    public boolean A0;
    public boolean B0;
    public byte C0;
    public y9f D0;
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
    public final dh0 N0;
    public final Paint O;
    public final dh0 O0;
    public final Paint P;
    public final bh0 P0;
    public final Paint Q;
    public final bh0 Q0;
    public final TextPaint R;
    public final dh0 R0;
    public final TextPaint S;
    public final g0 S0;
    public final TextPaint T;
    public boolean T0;
    public final Paint U;
    public eh0 U0;
    public final Paint V;
    public float V0;
    public final Paint W;
    public float W0;
    public float X0;
    public float Y0;
    public float Z0;
    public fh0 a;
    public final Paint a0;
    public final ave a1;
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
    public final kl1 k0;
    public long k1;
    public el1 l0;
    public boolean l1;
    public cl1 m0;
    public boolean m1;
    public int n;
    public float n0;
    public gl1 n1;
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
    public z36 x0;
    public float y;
    public boolean y0;
    public float z0;
    public static final float o1 = pm.O(16.0f);
    public static final float p1 = pm.O(1.5f);
    public static final float q1 = pm.O(12.0f);
    public static final int r1 = pm.M(18.0f);
    public static final int s1 = pm.M(14.0f);
    public static final int t1 = pm.M(10.0f);
    public static final int u1 = pm.M(16.0f);
    public static final int v1 = pm.M(24.0f);
    public static final int w1 = pm.M(16.0f);
    public static final int x1 = pm.M(10.0f);
    public static final int y1 = pm.M(12.0f);
    public static final int z1 = pm.M(8.0f);
    public static final int A1 = pm.M(6.0f);
    public static final int B1 = pm.M(5.0f);
    public static final int C1 = pm.M(2.0f);
    public static final int D1 = pm.M(1.0f);

    static {
        E1 = Build.VERSION.SDK_INT < 28;
        F1 = true;
        G1 = new x84((byte) 1);
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [bh0] */
    /* JADX WARN: Type inference failed for: r1v9, types: [bh0] */
    public gh0(Context context, ave aveVar) {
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
        kl1 kl1Var = new kl1();
        kl1Var.h = new Rect();
        kl1Var.i = new Rect();
        kl1Var.j = new Rect();
        kl1Var.k = 0.7f;
        kl1Var.l = 1.0f;
        kl1Var.m = 0.1f;
        kl1Var.n = new il1[]{null, null};
        kl1Var.a = this;
        this.k0 = kl1Var;
        this.v0 = false;
        this.w0 = -1;
        this.y0 = false;
        this.z0 = 0.0f;
        this.A0 = false;
        this.B0 = false;
        this.C0 = (byte) 0;
        this.F0 = pm.M(46.0f);
        this.L0 = new RectF();
        this.N0 = new dh0(this, b2);
        this.O0 = new dh0(this, b);
        this.P0 = new ValueAnimator.AnimatorUpdateListener(this) { // from class: bh0
            public final /* synthetic */ gh0 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b3 = b2;
                gh0 gh0Var = this.b;
                switch (b3) {
                    case 0:
                        gh0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        gh0Var.invalidate();
                        break;
                    default:
                        gh0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        gh0Var.invalidate();
                        break;
                }
            }
        };
        this.Q0 = new ValueAnimator.AnimatorUpdateListener(this) { // from class: bh0
            public final /* synthetic */ gh0 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b3 = b;
                gh0 gh0Var = this.b;
                switch (b3) {
                    case 0:
                        gh0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        gh0Var.invalidate();
                        break;
                    default:
                        gh0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        gh0Var.invalidate();
                        break;
                }
            }
        };
        this.R0 = new dh0(this, (byte) 2);
        this.S0 = new g0(this, (byte) 22);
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
        this.a1 = aveVar;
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
        kl1 kl1Var = this.k0;
        this.K0 = f / (kl1Var.l - kl1Var.k);
        H();
        E(r(this.J, this.K), this.T0 ? s(this.J, this.K) : 0L, z, z2, z3);
        if (this.y0 && !z2) {
            c(false);
            x((this.K0 * kl1Var.k) - o1);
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
        el1 el1Var = this.l0;
        if (el1Var != null) {
            float f = this.K0;
            float f2 = (this.k0.k * f) - o1;
            float f3 = (i + f2) / f;
            if (f3 < 0.0f) {
                this.w0 = 0;
            } else if (f3 > 1.0f) {
                this.w0 = el1Var.a.length - 1;
            } else {
                int b = el1Var.b(f3, this.J, this.K);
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
                eh0 eh0Var = this.U0;
                if (eh0Var != null) {
                    getSelectedDate();
                    gza gzaVar = (gza) ((mr9) eh0Var).b;
                    gzaVar.f();
                    gzaVar.b.x0.d(false, false);
                }
                B();
                invalidate();
            }
        }
    }

    public boolean D(el1 el1Var) {
        boolean z;
        el1 el1Var2 = this.l0;
        kl1 kl1Var = this.k0;
        ArrayList arrayList = this.d;
        if (el1Var2 != el1Var) {
            invalidate();
            arrayList.clear();
            if (el1Var != null && el1Var.d != null) {
                for (int i = 0; i < el1Var.d.size(); i++) {
                    arrayList.add(h((dl1) el1Var.d.get(i)));
                }
            }
            d();
            this.l0 = el1Var;
            if (el1Var != null) {
                if (el1Var.a[0] == 0) {
                    kl1Var.k = 0.0f;
                    kl1Var.l = 1.0f;
                } else {
                    float minDistance = getMinDistance();
                    kl1Var.m = minDistance;
                    float f = kl1Var.l;
                    if (f - kl1Var.k < minDistance) {
                        float f2 = f - minDistance;
                        kl1Var.k = f2;
                        if (f2 < 0.0f) {
                            kl1Var.k = 0.0f;
                            kl1Var.l = 1.0f;
                        }
                    }
                }
            }
            z = true;
        } else {
            z = false;
        }
        w();
        if (el1Var != null) {
            H();
            E(r(this.J, this.K), this.T0 ? s(this.J, this.K) : 0L, false, false, false);
            this.n0 = 0.0f;
            this.o0 = 2.1474836E9f;
            u();
            int i2 = el1Var.j;
            if (i2 == 1 || i2 == 2) {
                this.x0.setSize(arrayList.size() << 1);
            } else {
                this.x0.setSize(arrayList.size());
            }
            this.L = true;
            I();
            return z;
        }
        kl1Var.k = 0.7f;
        kl1Var.l = 1.0f;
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
        hl1 f = f(j, this.l0.i, j2);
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
                f.f = jq7.d4;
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
                hl1 hl1Var = (hl1) arrayList.get(i);
                if (hl1Var != f) {
                    hl1Var.g = hl1Var.f;
                }
            }
            ValueAnimator e = e(0.0f, 255.0f, new tl(this, f, (byte) 2));
            this.f0 = e;
            e.addListener(new w5((Object) this, (Object) f, (byte) 4));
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
                    this.w = (q33.g.getInterpolation(f4) * (f3 - f5)) + f5;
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
                        this.x = (q33.g.getInterpolation(f8) * (f7 - f9)) + f9;
                    }
                    invalidate();
                }
            }
        }
    }

    public final void G() {
        int i = this.B0 ? eve.Ij : eve.Hj;
        ave aveVar = this.a1;
        int u0 = eve.u0(i, aveVar);
        this.R.setColor(u0);
        this.S.setColor(eve.u0(this.B0 ? eve.Ij : eve.Hj, aveVar));
        int u02 = eve.u0(eve.Hj, aveVar);
        this.T.setColor(u02);
        int u03 = eve.u0(eve.Jj, aveVar);
        Paint paint = this.P;
        paint.setColor(u03);
        int u04 = eve.u0(eve.Kj, aveVar);
        Paint paint2 = this.Q;
        paint2.setColor(u04);
        this.U.setColor(eve.u0(eve.Mj, aveVar));
        this.V.setColor(eve.u0(eve.Lj, aveVar));
        this.W.setColor(eve.u0(eve.X5, aveVar));
        this.a0.setColor(eve.u0(eve.Nj, aveVar));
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
            ((x56) obj).a();
        }
        if (this.y0) {
            int i3 = this.w0;
            el1 el1Var = this.l0;
            long[] jArr = el1Var.a;
            if (i3 < jArr.length) {
                this.x0.c(i3, jArr[i3], arrayList, false, el1Var.j, el1Var.h);
            }
        }
        this.L = true;
    }

    public final void H() {
        el1 el1Var = this.l0;
        if (el1Var == null) {
            return;
        }
        kl1 kl1Var = this.k0;
        int c = el1Var.c(Math.max(kl1Var.k, 0.0f));
        this.J = c;
        int a = this.l0.a(Math.min(kl1Var.l, 1.0f), c);
        this.K = a;
        int i = this.J;
        if (a < i) {
            this.K = i;
            a = i;
        }
        gl1 gl1Var = this.n1;
        if (gl1Var != null) {
            long[] jArr = this.l0.a;
            gl1Var.b(jArr[i], jArr[a]);
        }
        I();
    }

    public final void I() {
        el1 el1Var = this.l0;
        if (el1Var != null) {
            float f = this.J0;
            if (f != 0.0f) {
                int i = (int) ((f / (this.K0 * el1Var.g)) / 6.0f);
                cl1 cl1Var = this.m0;
                if (cl1Var == null || i >= cl1Var.b || i <= cl1Var.c) {
                    int highestOneBit = Integer.highestOneBit(i) << 1;
                    cl1 cl1Var2 = this.m0;
                    if (cl1Var2 == null || cl1Var2.a != highestOneBit) {
                        ValueAnimator valueAnimator = this.g0;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllListeners();
                            this.g0.cancel();
                        }
                        double d = highestOneBit;
                        double d2 = 0.2d * d;
                        cl1 cl1Var3 = new cl1(highestOneBit, (int) (d + d2), (int) (d - d2));
                        cl1Var3.d = jq7.d4;
                        cl1 cl1Var4 = this.m0;
                        ArrayList arrayList = this.c;
                        if (cl1Var4 == null) {
                            this.m0 = cl1Var3;
                            cl1Var3.d = jq7.d4;
                            arrayList.add(cl1Var3);
                            return;
                        }
                        this.m0 = cl1Var3;
                        this.q0 = arrayList.size();
                        for (int i2 = 0; i2 < this.q0; i2++) {
                            cl1 cl1Var5 = (cl1) arrayList.get(i2);
                            cl1Var5.e = cl1Var5.d;
                        }
                        arrayList.add(cl1Var3);
                        if (arrayList.size() > 2) {
                            arrayList.remove(0);
                        }
                        ValueAnimator duration = e(0.0f, 1.0f, new tl(this, cl1Var3, (byte) 3)).setDuration(200L);
                        this.g0 = duration;
                        duration.addListener(new w5((Object) this, (Object) cl1Var3, (byte) 5));
                        this.g0.start();
                    }
                }
            }
        }
    }

    public void J(el1 el1Var, long j) {
        int length = el1Var.a.length;
        long j2 = j - (j % 86400000);
        long j3 = 86399999 + j2;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            long j4 = el1Var.a[i3];
            if (j2 > j4) {
                i = i3;
            }
            if (j3 > j4) {
                i2 = i3;
            }
        }
        float[] fArr = el1Var.b;
        float f = fArr[i];
        kl1 kl1Var = this.k0;
        kl1Var.k = f;
        kl1Var.l = fArr[i2];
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
                x56 x56Var = (x56) obj;
                boolean z = x56Var.n;
                dl1 dl1Var = x56Var.a;
                if (z) {
                    long j3 = dl1Var.e;
                    if (j3 > j2) {
                        j2 = j3;
                    }
                }
                if (z) {
                    long j4 = dl1Var.f;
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

    @Override // jl1
    public void a(float f, float f2, boolean z) {
        el1 el1Var = this.l0;
        if (el1Var == null) {
            return;
        }
        if (!z) {
            H();
            invalidate();
        } else {
            int c = el1Var.c(Math.max(f, 0.0f));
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

    public hl1 f(long j, int i, long j2) {
        return new hl1(j, j2, this.T0, this.l0.h, i, this.R, this.S);
    }

    public z36 g() {
        return new z36(getContext(), this.a1);
    }

    public long getEndDate() {
        return this.l0.a[this.K];
    }

    public float getMinDistance() {
        el1 el1Var = this.l0;
        if (el1Var == null) {
            return 0.1f;
        }
        int length = el1Var.a.length;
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

    public x56 h(dl1 dl1Var) {
        return new eg0(dl1Var, this.a1);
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
            int i5 = ((cl1) arrayList.get(i4)).d;
            int i6 = ((cl1) arrayList.get(this.r0)).a;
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
                                    textPaint.setAlpha((int) (i2 * vd4.z(f9, f7, f9, f) * this.h * f2));
                                    i = i12;
                                } else {
                                    i = i12;
                                    float f10 = this.h;
                                    if (f7 > f8) {
                                        textPaint.setAlpha((int) dja.B(i2, vd4.z(f7, f8, f4, f), f10, f2));
                                    } else {
                                        textPaint.setAlpha((int) (i2 * f10 * f2));
                                    }
                                }
                                el1 el1Var = this.l0;
                                String[] strArr = el1Var.c;
                                long[] jArr2 = el1Var.a;
                                canvas.drawText(strArr[(int) ((jArr2[i10] - jArr2[c]) / el1Var.k)], f6, pm.M(3.0f) + (getMeasuredHeight() - this.s) + s1, textPaint);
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
        kl1 kl1Var = this.k0;
        float f9 = kl1Var.l;
        float f10 = kl1Var.k;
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
            y9f y9fVar = this.D0;
            float f16 = y9fVar.f;
            f = f16 > 0.5f ? 0.0f : 1.0f - (f16 * 2.0f);
            canvas.scale((f16 * 2.0f) + 1.0f, 1.0f, y9fVar.d, y9fVar.e);
        } else if (b == 1) {
            float f17 = this.D0.f;
            f = f17 < 0.3f ? 0.0f : f17;
            canvas.save();
            y9f y9fVar2 = this.D0;
            float f18 = y9fVar2.f;
            canvas.scale(f18, f18, y9fVar2.d, y9fVar2.e);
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
            x56 x56Var = (x56) arrayList.get(i5);
            boolean z2 = x56Var.n;
            float[] fArr = x56Var.k;
            float f19 = f14;
            Paint paint2 = x56Var.c;
            if (z2 || x56Var.o != f15) {
                long[] jArr = x56Var.a.a;
                x56Var.f.reset();
                float[] fArr2 = ((iq3) this.l0).b;
                int i6 = ((int) (f12 / (fArr2.length < i2 ? 1.0f : fArr2[i3] * f11))) + i3;
                int max = Math.max(i4, this.J - i6);
                int min = Math.min(((iq3) this.l0).b.length - i3, this.K + i6);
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
                        iq3 iq3Var = (iq3) this.l0;
                        f6 = f13;
                        float f20 = (iq3Var.b[max] * f5) - f6;
                        float f21 = j * iq3Var.l[i5];
                        float f22 = this.x;
                        float f23 = (f21 - f22) / (this.w - f22);
                        float strokeWidth = paint3.getStrokeWidth() / f19;
                        f7 = f12;
                        float t = s98.t((getMeasuredHeight() - this.s) - r1, strokeWidth, f23, (getMeasuredHeight() - this.s) - strokeWidth);
                        if (z) {
                            int i8 = i7 + 1;
                            if (i7 == 0) {
                                fArr[i7] = f20;
                                i7 += 2;
                                fArr[i8] = t;
                            } else {
                                fArr[i7] = f20;
                                fArr[i8] = t;
                                int i9 = i7 + 3;
                                fArr[i7 + 2] = f20;
                                i7 += 4;
                                fArr[i9] = t;
                            }
                        } else {
                            Path path = x56Var.f;
                            if (z3) {
                                path.moveTo(f20, t);
                                z3 = false;
                            } else {
                                path.lineTo(f20, t);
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
                paint.setAlpha((int) (x56Var.o * 255.0f * f));
                if (z) {
                    i = 0;
                    canvas.drawLines(fArr, 0, i7, paint);
                } else {
                    canvas.drawPath(x56Var.f, paint);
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
    public void l(Canvas canvas, hl1 hl1Var) {
        float f;
        byte b;
        int i;
        int length = hl1Var.a.length;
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
                paint.setAlpha((int) ((this.n / 255.0f) * hl1Var.f * f2 * f));
                this.R.setAlpha((int) dja.B(hl1Var.f, this.f, f2, f));
                this.S.setAlpha((int) dja.B(hl1Var.f, this.f, f2, f));
                int measuredHeight = (getMeasuredHeight() - this.s) - r1;
                for (i = !this.T0 ? 1 : 0; i < length; i++) {
                    float measuredHeight2 = getMeasuredHeight() - this.s;
                    float f4 = hl1Var.a[i];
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
        paint2.setAlpha((int) ((this.n / 255.0f) * hl1Var.f * f2 * f));
        this.R.setAlpha((int) dja.B(hl1Var.f, this.f, f2, f));
        this.S.setAlpha((int) dja.B(hl1Var.f, this.f, f2, f));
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
        el1 el1Var;
        int i3;
        int i4;
        Canvas canvas2;
        byte b2;
        il1 il1Var;
        il1 il1Var2;
        int i5;
        float f2;
        byte b3;
        Paint paint;
        ValueAnimator valueAnimator;
        if (this.l0 == null) {
            return;
        }
        float f3 = this.G0;
        kl1 kl1Var = this.k0;
        kl1Var.b = f3;
        int measuredHeight = getMeasuredHeight();
        int i6 = u1;
        int i7 = measuredHeight - i6;
        int measuredHeight2 = getMeasuredHeight();
        int i8 = this.F0;
        int i9 = (measuredHeight2 - i8) - i6;
        float f4 = this.G0;
        float f5 = kl1Var.k * f4;
        float f6 = o1;
        int i10 = (int) (f5 + f6);
        int i11 = (int) ((kl1Var.l * f4) + f6);
        byte b4 = this.C0;
        if (b4 == 1) {
            y9f y9fVar = this.D0;
            int i12 = (int) ((y9fVar.a * f4) + f6);
            b = 1;
            int i13 = (int) ((f4 * y9fVar.b) + f6);
            float f7 = 1.0f - y9fVar.f;
            i10 = (int) (((i12 - i10) * f7) + i10);
            i11 = (int) ((f7 * (i13 - i11)) + i11);
        } else {
            b = 1;
            if (b4 == 3) {
                f = this.D0.f;
                i = i10;
                i2 = i11;
                el1Var = this.l0;
                int i14 = y1;
                Paint paint2 = this.V;
                Paint paint3 = this.O;
                if (el1Var == null) {
                    if (b4 == 0) {
                        int i15 = 0;
                        while (true) {
                            ArrayList arrayList = this.d;
                            f2 = f;
                            if (i15 >= arrayList.size()) {
                                break;
                            }
                            x56 x56Var = (x56) arrayList.get(i15);
                            ValueAnimator valueAnimator2 = x56Var.h;
                            if ((valueAnimator2 == null || !valueAnimator2.isRunning()) && ((valueAnimator = x56Var.i) == null || !valueAnimator.isRunning())) {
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
                            y9f y9fVar2 = this.D0;
                            float f9 = (y9fVar2.c * f8) + f6;
                            paint3.setAlpha((int) ((1.0f - y9fVar2.f) * 255.0f));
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
                                y9f y9fVar3 = this.D0;
                                float f12 = y9fVar3.c;
                                float f13 = f11 * f12;
                                float f14 = f13 + f6;
                                if (f12 <= 0.5f) {
                                    f13 = (1.0f - f12) * f11;
                                }
                                float f15 = f13 * y9fVar3.f;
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
                    kl1Var.j.set(rect);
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
                    il1[] il1VarArr = kl1Var.n;
                    il1 il1Var3 = il1VarArr[0];
                    if (il1Var3 == null || il1Var3.a != 4) {
                        b2 = 1;
                        il1Var = il1VarArr[1];
                        if (il1Var == null || il1Var.a != 4) {
                            il1Var = null;
                        }
                    } else {
                        il1Var = il1Var3;
                        b2 = 1;
                    }
                    int i20 = rect.bottom;
                    int i21 = rect.top;
                    int i22 = (i20 - i21) >> b2;
                    int i23 = i21 + i22;
                    if (il1Var == null) {
                        if (il1Var3 == null || il1Var3.a != b2) {
                            il1Var2 = il1VarArr[b2];
                            if (il1Var2 == null || il1Var2.a != b2) {
                                il1Var2 = null;
                            }
                        } else {
                            il1Var2 = il1Var3;
                        }
                        byte b8 = il1Var3 != null ? (byte) 2 : (byte) 2;
                        il1Var3 = il1VarArr[b2];
                        if (il1Var3 == null || il1Var3.a != b8) {
                            il1Var3 = null;
                        }
                        Paint paint7 = this.a0;
                        int i24 = C1;
                        int i25 = B1;
                        if (il1Var2 != null) {
                            i5 = i25;
                            canvas.drawCircle(rect.left + i25, i23, (i22 * il1Var2.f) - i24, paint7);
                        } else {
                            i5 = i25;
                        }
                        if (il1Var3 != null) {
                            canvas.drawCircle(rect.right - i5, i23, (i22 * il1Var3.f) - i24, paint7);
                        }
                    }
                    Rect rect2 = kl1Var.h;
                    int i26 = v1;
                    int i27 = i26 >> 1;
                    rect2.set(i - i26, i9, i + i27, i7);
                    kl1Var.i.set(i2 - i27, i9, i2 + i26, i7);
                    return;
                }
                return;
            }
        }
        i = i10;
        i2 = i11;
        f = 1.0f;
        el1Var = this.l0;
        int i142 = y1;
        Paint paint22 = this.V;
        Paint paint32 = this.O;
        if (el1Var == null) {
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
                eg0 eg0Var = (eg0) arrayList3.get(i6);
                boolean z = eg0Var.n;
                Paint paint = eg0Var.c;
                float[] fArr = eg0Var.k;
                if (z || eg0Var.o != 0.0f) {
                    eg0Var.e.reset();
                    float[] fArr2 = this.l0.b;
                    int length = fArr2.length;
                    float f3 = fArr2.length < 2 ? 1.0f : fArr2[1] * this.G0;
                    long[] jArr = eg0Var.a.a;
                    float f4 = eg0Var.o;
                    int i7 = 0;
                    int i8 = 0;
                    while (i7 < length) {
                        int i9 = i6;
                        long j = jArr[i7];
                        if (j < 0) {
                            i3 = i5;
                            arrayList2 = arrayList3;
                        } else {
                            el1 el1Var = this.l0;
                            i3 = i5;
                            float f5 = this.G0 * el1Var.b[i7];
                            if (F1) {
                                f2 = this.n0;
                                f = f5;
                                arrayList2 = arrayList3;
                            } else {
                                f = f5;
                                arrayList2 = arrayList3;
                                f2 = el1Var.e;
                            }
                            float w = dja.w(j, f2, f4, 1.0f) * (i3 - measuredHeight2);
                            fArr[i8] = f;
                            fArr[i8 + 1] = w;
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
        el1 el1Var;
        int i = this.w0;
        if (i < 0 || !this.y0 || (el1Var = this.l0) == null) {
            return;
        }
        int i2 = (int) (this.r * this.z0);
        float f = this.J0;
        kl1 kl1Var = this.k0;
        float f2 = kl1Var.l;
        float f3 = kl1Var.k;
        float f4 = f / (f2 - f3);
        float f5 = (f3 * f4) - o1;
        float[] fArr = el1Var.b;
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
            x56 x56Var = (x56) arrayList.get(i4);
            boolean z = x56Var.n;
            Paint paint2 = x56Var.d;
            if (z || x56Var.o != 0.0f) {
                float f7 = x56Var.a.a[this.w0];
                float f8 = this.x;
                float measuredHeight = (getMeasuredHeight() - this.s) - (((f7 - f8) / (this.w - f8)) * ((getMeasuredHeight() - this.s) - r1));
                paint2.setAlpha((int) (x56Var.o * 255.0f * this.z0));
                int i5 = (int) (x56Var.o * 255.0f * this.z0);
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
            l(canvas, (hl1) arrayList.get(i2));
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
            p(canvas, (hl1) arrayList.get(i3));
            i = this.r0 + 1;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.M) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), pm.q.y - pm.M(56.0f));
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
            kl1 kl1Var = this.k0;
            if (!z) {
                kl1Var.c(motionEvent.getActionIndex(), motionEvent);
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
                if (!kl1Var.a(x, y, motionEvent.getActionIndex())) {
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
                    if (kl1Var.n[0] != null || kl1Var.c) {
                        boolean b = kl1Var.b(x, motionEvent.getActionIndex());
                        if (motionEvent.getPointerCount() > 1) {
                            int x2 = (int) motionEvent.getX(1);
                            motionEvent.getY(1);
                            kl1Var.b(x2, 1);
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
                        return kl1Var.a(x, y, motionEvent.getActionIndex());
                    }
                    if (actionMasked == 6) {
                        kl1Var.c(motionEvent.getActionIndex(), motionEvent);
                        return true;
                    }
                }
            }
            if (!kl1Var.c(motionEvent.getActionIndex(), motionEvent)) {
                if (rectF.contains(this.i1, this.j1) && !this.v0) {
                    c(false);
                }
                il1[] il1VarArr = kl1Var.n;
                il1 il1Var = il1VarArr[0];
                if (il1Var != null && (valueAnimator2 = il1Var.e) != null) {
                    valueAnimator2.cancel();
                }
                il1 il1Var2 = il1VarArr[1];
                if (il1Var2 != null && (valueAnimator = il1Var2.e) != null) {
                    valueAnimator.cancel();
                }
                il1VarArr[0] = null;
                il1VarArr[1] = null;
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
    public void p(Canvas canvas, hl1 hl1Var) {
        float f;
        byte b;
        int i;
        TextPaint textPaint;
        hl1 hl1Var2;
        int length = hl1Var.a.length;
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
                this.P.setAlpha((int) ((this.n / 255.0f) * hl1Var.f * f2 * f));
                int B = (int) dja.B(hl1Var.f, this.f, f2, f);
                TextPaint textPaint2 = this.R;
                textPaint2.setAlpha(B);
                int B2 = (int) dja.B(hl1Var.f, this.f, f2, f);
                TextPaint textPaint3 = this.S;
                textPaint3.setAlpha(B2);
                int measuredHeight = getMeasuredHeight() - this.s;
                int i2 = r1;
                int i3 = measuredHeight - i2;
                int textSize = (int) (i2 - textPaint2.getTextSize());
                i = !this.T0 ? 1 : 0;
                while (i < length) {
                    float measuredHeight2 = getMeasuredHeight() - this.s;
                    float f4 = hl1Var.a[i];
                    float f5 = this.x;
                    float f6 = ((int) (measuredHeight2 - (((f4 - f5) / (this.w - f5)) * i3))) - textSize;
                    float f7 = o1;
                    hl1 hl1Var3 = hl1Var;
                    int i4 = i;
                    Canvas canvas2 = canvas;
                    hl1Var3.a(canvas2, 0, i4, f7, f6, textPaint2);
                    if (hl1Var3.c != null) {
                        float measuredWidth = getMeasuredWidth() - f7;
                        textPaint = textPaint3;
                        hl1Var2 = hl1Var3;
                        hl1Var2.a(canvas2, 1, i4, measuredWidth, f6, textPaint);
                    } else {
                        textPaint = textPaint3;
                        hl1Var2 = hl1Var3;
                    }
                    i = i4 + 1;
                    hl1Var = hl1Var2;
                    canvas = canvas2;
                    textPaint3 = textPaint;
                }
            }
        }
        f = 1.0f;
        b = this.C0;
        if (b != 2) {
        }
        this.P.setAlpha((int) ((this.n / 255.0f) * hl1Var.f * f2 * f));
        int B3 = (int) dja.B(hl1Var.f, this.f, f2, f);
        TextPaint textPaint22 = this.R;
        textPaint22.setAlpha(B3);
        int B22 = (int) dja.B(hl1Var.f, this.f, f2, f);
        TextPaint textPaint32 = this.S;
        textPaint32.setAlpha(B22);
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
            if (((x56) arrayList.get(i3)).n) {
                long W = ((x56) arrayList.get(i3)).a.b.W(i, i2);
                if (W > j) {
                    j = W;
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
            if (((x56) arrayList.get(i3)).n) {
                long a0 = ((x56) arrayList.get(i3)).a.b.a0(i, i2);
                if (a0 < j) {
                    j = a0;
                }
            }
        }
        return j;
    }

    public void setDateSelectionListener(eh0 eh0Var) {
        this.U0 = eh0Var;
    }

    public void setHeader(gl1 gl1Var) {
        this.n1 = gl1Var;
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
        float O = pm.O(6.0f);
        Paint paint = this.W;
        paint.setStrokeWidth(O);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        setLayerType(2, null);
        setWillNotDraw(false);
        z36 g = g();
        this.x0 = g;
        g.setVisibility(8);
        Paint paint2 = this.b0;
        paint2.setColor(-1);
        paint2.setStrokeWidth(pm.O(3.0f));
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
            x56 x56Var = (x56) obj;
            boolean z = x56Var.n;
            dl1 dl1Var = x56Var.a;
            if (z) {
                long j = dl1Var.e;
                if (j > this.n0) {
                    this.n0 = j;
                }
            }
            if (z) {
                long j2 = dl1Var.f;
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
        kl1 kl1Var = this.k0;
        this.K0 = f2 / (kl1Var.l - kl1Var.k);
        I();
        this.s = pm.M(100.0f);
        this.L0.set(this.H0 - f, 0.0f, this.I0 + f, getMeasuredHeight() - this.s);
        if (this.l0 != null) {
            this.s0 = (int) (pm.M(20.0f) / (this.G0 / this.l0.a.length));
        }
        v();
    }

    public final void x(float f) {
        int i;
        el1 el1Var = this.l0;
        if (el1Var == null || (i = this.w0) < 0) {
            return;
        }
        long[] jArr = el1Var.a;
        if (i >= jArr.length || !this.y0) {
            return;
        }
        this.x0.c(i, jArr[i], this.d, false, el1Var.j, el1Var.h);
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
            final x56 x56Var = (x56) arrayList.get(i);
            if (x56Var.n && (valueAnimator3 = x56Var.i) != null) {
                valueAnimator3.cancel();
            }
            if (!x56Var.n && (valueAnimator2 = x56Var.h) != null) {
                valueAnimator2.cancel();
            }
            if (x56Var.n && x56Var.o != 1.0f) {
                ValueAnimator valueAnimator4 = x56Var.h;
                if (valueAnimator4 == null || !valueAnimator4.isRunning()) {
                    ValueAnimator e = e(x56Var.o, 1.0f, new ValueAnimator.AnimatorUpdateListener(this) { // from class: ch0
                        public final /* synthetic */ gh0 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator5) {
                            byte b3 = b2;
                            x56 x56Var2 = x56Var;
                            gh0 gh0Var = this.b;
                            switch (b3) {
                                case 0:
                                    x56Var2.o = ((Float) valueAnimator5.getAnimatedValue()).floatValue();
                                    gh0Var.L = true;
                                    gh0Var.invalidate();
                                    break;
                                default:
                                    x56Var2.o = ((Float) valueAnimator5.getAnimatedValue()).floatValue();
                                    gh0Var.L = true;
                                    gh0Var.invalidate();
                                    break;
                            }
                        }
                    });
                    x56Var.h = e;
                    e.start();
                } else {
                    this.r0++;
                }
            }
            if (!x56Var.n && x56Var.o != 0.0f && ((valueAnimator = x56Var.i) == null || !valueAnimator.isRunning())) {
                ValueAnimator e2 = e(x56Var.o, 0.0f, new ValueAnimator.AnimatorUpdateListener(this) { // from class: ch0
                    public final /* synthetic */ gh0 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator5) {
                        byte b3 = b;
                        x56 x56Var2 = x56Var;
                        gh0 gh0Var = this.b;
                        switch (b3) {
                            case 0:
                                x56Var2.o = ((Float) valueAnimator5.getAnimatedValue()).floatValue();
                                gh0Var.L = true;
                                gh0Var.invalidate();
                                break;
                            default:
                                x56Var2.o = ((Float) valueAnimator5.getAnimatedValue()).floatValue();
                                gh0Var.L = true;
                                gh0Var.invalidate();
                                break;
                        }
                    }
                });
                x56Var.i = e2;
                e2.start();
            }
            this.r0++;
        }
        K();
        if (this.y0) {
            z36 z36Var = this.x0;
            int i2 = this.w0;
            el1 el1Var = this.l0;
            z36Var.c(i2, el1Var.a[i2], arrayList, true, el1Var.j, el1Var.h);
        }
    }

    public void y() {
    }

    public void q(y9f y9fVar) {
    }
}
