// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class qne extends View {
    private final Path A0;
    public final hne A1;
    public final RectF B0;
    public final rse B1;
    private final Path C0;
    public float C1;
    public final Paint D0;
    public long D1;
    public final Paint E0;
    public int E1;
    public final Paint F0;
    public final float[] F1;
    public final Paint G0;
    public int G1;
    private final Path H;
    public final Paint H0;
    public int H1;
    public boolean I;
    public final TextPaint I0;
    public int I1;
    public String J;
    public final RectF J0;
    public int J1;
    public boolean K;
    private final Path K0;
    public int K1;
    public long L;
    public final Paint L0;
    public int L1;
    public long M;
    public final pne M0;
    public float N;
    public final Paint N0;
    public float O;
    public final Drawable O0;
    public float P;
    public final TextPaint P0;
    public one Q;
    public StaticLayout Q0;
    public boolean R;
    public float R0;
    public String S;
    public float S0;
    public boolean T;
    public final TextPaint T0;
    public long U;
    public StaticLayout U0;
    public long V;
    public float V0;
    public float W;
    public float W0;
    public final LinearGradient X0;
    public final Matrix Y0;
    public final Paint Z0;
    public jne a;
    public float a0;
    public final h3a a1;
    public Runnable b;
    public boolean b0;
    public boolean b1;
    public int c;
    public float c0;
    public final n4b c1;
    public Runnable d;
    public boolean d0;
    public long d1;
    public long e;
    public ine e0;
    public long e1;
    public long f;
    public int f0;
    public final sn f1;
    public final sn g0;
    public long g1;
    public kne h;
    public final sn h0;
    public vx9 h1;
    public final sn i0;
    public long i1;
    public final sn j0;
    public long j1;
    public final sn k0;
    public float k1;
    public final sn l0;
    public int l1;
    public final sn m0;
    public int m1;
    public int n;
    public boolean n0;
    public int n1;
    public final tn0 o0;
    public int o1;
    public final xn0 p0;
    public int p1;
    public final xn0 q0;
    public int q1;
    public final ArrayList r;
    public final xn0 r0;
    public boolean r1;
    public final ArrayList s;
    public final RectF s0;
    public boolean s1;
    private final Path t0;
    public float t1;
    public final qfe u0;
    public boolean u1;
    public final Drawable v0;
    public VelocityTracker v1;
    public kne w;
    public final pne w0;
    public boolean w1;
    public final Paint x;
    public final RectF x0;
    public boolean x1;
    private final Path y;
    public final Paint y0;
    public float y1;
    private final Path z0;
    public final fne z1;

    public qne(Context context, ViewGroup viewGroup, kjb kjbVar, wie wieVar, tn0 tn0Var) {
        super(context);
        this.n = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new Paint(3);
        this.y = new Path();
        this.H = new Path();
        this.f0 = 1;
        h63 h63Var = h63.h;
        this.g0 = new sn(this, 0L, 360L, h63Var);
        this.h0 = new sn(360L, this, h63Var);
        this.i0 = new sn(this, 0L, 360L, h63Var);
        this.j0 = new sn(360L, this, h63Var);
        this.k0 = new sn(this, 0L, 360L, h63Var);
        this.l0 = new sn(this, 0L, 360L, h63Var);
        this.m0 = new sn(this, 0L, 320L, h63Var);
        this.n0 = true;
        this.s0 = new RectF();
        this.t0 = new Path();
        this.w0 = new pne();
        this.x0 = new RectF();
        this.y0 = new Paint(3);
        this.z0 = new Path();
        this.A0 = new Path();
        this.B0 = new RectF();
        this.C0 = new Path();
        Paint paint = new Paint(1);
        this.D0 = paint;
        Paint paint2 = new Paint(1);
        this.E0 = paint2;
        Paint paint3 = new Paint(1);
        this.F0 = paint3;
        Paint paint4 = new Paint(1);
        this.G0 = paint4;
        Paint paint5 = new Paint(1);
        this.H0 = paint5;
        TextPaint textPaint = new TextPaint(1);
        this.I0 = textPaint;
        this.J0 = new RectF();
        this.K0 = new Path();
        Paint paint6 = new Paint(1);
        this.L0 = paint6;
        this.M0 = new pne();
        Paint paint7 = new Paint(1);
        this.N0 = paint7;
        TextPaint textPaint2 = new TextPaint(1);
        this.P0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.T0 = textPaint3;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 16.0f, 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.X0 = linearGradient;
        this.Y0 = new Matrix();
        Paint paint8 = new Paint(1);
        this.Z0 = paint8;
        this.a1 = new h3a(getContext(), null);
        this.d1 = -1L;
        this.e1 = -1L;
        this.f1 = new sn(0.0f, this, 0L, 340L, h63Var);
        this.g1 = -1L;
        this.l1 = -1;
        this.m1 = -1;
        this.n1 = -1;
        this.o1 = -1;
        this.p1 = -1;
        this.q1 = -1;
        this.t1 = 1.0f;
        this.w1 = true;
        this.x1 = false;
        this.z1 = new fne(this, new uce((Object) this, (byte) 5));
        this.A1 = new hne(this, (byte) 0);
        this.B1 = new rse(this);
        this.F1 = new float[8];
        paint7.setColor(ConnectionsManager.DEFAULT_DATACENTER_ID);
        textPaint2.setTextSize(nm.M(12.0f));
        textPaint2.setTypeface(nm.o());
        textPaint2.setColor(-1);
        textPaint3.setTextSize(nm.M(12.0f));
        textPaint3.setColor(-1);
        paint6.setColor(1090519039);
        paint8.setShader(linearGradient);
        paint8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        paint.setShadowLayer(nm.M(1.0f), 0.0f, nm.M(1.0f), 436207616);
        textPaint.setTextSize(nm.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(nm.M(2.0f), 0.0f, nm.M(2.0f), TLObject.FLAG_30);
        textPaint.setTypeface(nm.o());
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint3.setColor(-16777216);
        paint5.setColor(-1);
        paint4.setColor(637534208);
        this.u0 = new qfe(ki6.M0(2131743906, null), 12.0f, nm.o());
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.timeline).mutate();
        this.v0 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.filled_widget_music).mutate();
        this.O0 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0 = tn0Var;
        this.p0 = new xn0(tn0Var, this, 0, false);
        this.q0 = new xn0(tn0Var, this, 3, false);
        this.r0 = new xn0(tn0Var, this, 4, false);
        this.c1 = new n4b(this, viewGroup, wieVar, tn0Var, kjbVar, (byte) 9);
    }

    private float getAudioHeight() {
        return nm.Y1(this.j0.e(this.T), nm.M(28.0f), nm.M(38.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getBaseDuration() {
        kne kneVar = this.h;
        if (kneVar != null) {
            return Math.max(1L, kneVar.e);
        }
        kne kneVar2 = this.w;
        return kneVar2 != null ? Math.max(1L, kneVar2.e) : this.I ? Math.max(1L, this.L) : Math.max(1L, this.V);
    }

    private float getCollageHeight() {
        ArrayList arrayList = this.s;
        if (arrayList.isEmpty()) {
            return 0.0f;
        }
        float f = 0.0f;
        for (int i = 0; i < arrayList.size(); i++) {
            if (f > 0.0f) {
                f += nm.M(4.0f);
            }
            f += nm.Y1(((kne) arrayList.get(i)).k.c, nm.M(28.0f), nm.M(38.0f));
        }
        return f;
    }

    private float getRoundHeight() {
        if (this.I) {
            return nm.Y1(this.h0.e(this.K), nm.M(28.0f), nm.M(38.0f));
        }
        return 0.0f;
    }

    private float getVideoHeight() {
        if (this.h == null) {
            return 0.0f;
        }
        return nm.Y1(r2.k.c, nm.M(28.0f), nm.M(38.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:165:0x0513, code lost:
    
        if (r24.x1 != false) goto L183;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x07a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(float f, float f2, boolean z) {
        float B;
        float v;
        float B2;
        boolean z2;
        float v2;
        boolean z3;
        jne jneVar;
        long j;
        long j2;
        long j3;
        long j4;
        long k;
        boolean z4;
        long k2;
        int i;
        boolean z5;
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        kne kneVar = this.h;
        if (kneVar != null) {
            int i2 = this.l1;
            if (i2 == 1) {
                this.f = (long) Utilities.i(this.f - ((f2 / this.G1) * min), kneVar.e - min, 0.0f);
                invalidate();
                if (!this.s1) {
                    this.t1 = 1.0f;
                }
                this.s1 = true;
                this.r1 = false;
                return;
            }
            if (i2 == 2 || i2 == 3 || i2 == 4) {
                float f3 = kneVar.e;
                float f4 = (min / f3) * (f2 / this.G1);
                if (i2 == 2) {
                    kneVar.g = Utilities.i(kneVar.g + f4, kneVar.h - (1000.0f / f3), 0.0f);
                    jne jneVar2 = this.a;
                    if (jneVar2 != null) {
                        jneVar2.z(false, this.h.g);
                    }
                    kne kneVar2 = this.h;
                    float f5 = kneVar2.h - kneVar2.g;
                    float l = l();
                    kne kneVar3 = this.h;
                    if (f5 > l / kneVar3.e) {
                        kneVar3.h = ss6.B(l(), this.h.e, kneVar3.g, 1.0f);
                        jne jneVar3 = this.a;
                        if (jneVar3 != null) {
                            jneVar3.f0(this.h.h);
                        }
                    }
                } else if (i2 == 3) {
                    kneVar.h = Utilities.i(kneVar.h + f4, 1.0f, (1000.0f / f3) + kneVar.g);
                    jne jneVar4 = this.a;
                    if (jneVar4 != null) {
                        jneVar4.f0(this.h.h);
                    }
                    kne kneVar4 = this.h;
                    float f6 = kneVar4.h - kneVar4.g;
                    float l2 = l();
                    kne kneVar5 = this.h;
                    if (f6 > l2 / kneVar5.e) {
                        kneVar5.g = mq1.v(l(), this.h.e, kneVar5.h, 0.0f);
                        jne jneVar5 = this.a;
                        if (jneVar5 != null) {
                            jneVar5.z(false, this.h.g);
                        }
                    }
                } else if (i2 == 4) {
                    float min2 = f4 > 0.0f ? Math.min(1.0f - kneVar.h, f4) : Math.max(-kneVar.g, f4);
                    kne kneVar6 = this.h;
                    float f7 = kneVar6.g + min2;
                    kneVar6.g = f7;
                    kneVar6.h += min2;
                    jne jneVar6 = this.a;
                    if (jneVar6 != null) {
                        jneVar6.z(false, f7);
                        this.a.f0(this.h.h);
                    }
                }
                float f8 = this.e;
                kne kneVar7 = this.h;
                float f9 = kneVar7.e;
                float f10 = f8 / f9;
                float f11 = kneVar7.g;
                if (f10 < f11 || f10 > kneVar7.h) {
                    long j5 = (long) (f11 * f9);
                    this.e = j5;
                    jne jneVar7 = this.a;
                    if (jneVar7 != null) {
                        jneVar7.r(j5, false);
                    }
                }
                invalidate();
                if (!this.s1) {
                    this.t1 = 1.0f;
                }
                this.s1 = true;
                this.r1 = false;
                return;
            }
        }
        int i3 = this.l1;
        fne fneVar = this.z1;
        if (i3 == 6 || i3 == 7 || i3 == 8) {
            float f12 = (min / this.V) * (f2 / this.G1);
            if (i3 == 6) {
                float m = this.a0 - (m() / this.V);
                float max = Math.max(0L, this.f - this.U);
                float f13 = this.V;
                float f14 = max / f13;
                kne kneVar8 = this.h;
                if (kneVar8 != null) {
                    v = du2.C((kneVar8.g * kneVar8.e) + this.f, this.U, f13, f14);
                } else {
                    kne kneVar9 = this.w;
                    if (kneVar9 != null) {
                        v = du2.C((kneVar9.g * kneVar9.e) + this.f, this.U, f13, f14);
                    } else if (this.I) {
                        v = du2.C((this.N * this.L) + this.f, this.U, f13, f14);
                    } else {
                        v = mq1.v(l(), this.V, this.a0, f14);
                        if (!this.u1 && !fneVar.d && f12 < 0.0f && this.W <= this.a0 - (l() / this.V)) {
                            this.l1 = 8;
                        }
                    }
                }
                float f15 = this.W;
                float i4 = Utilities.i(f15 + f12, m, v);
                this.W = i4;
                if (Math.abs(f15 - i4) > 0.01f) {
                    this.u1 = true;
                }
                jne jneVar8 = this.a;
                if (jneVar8 != null) {
                    jneVar8.s0(this.U + ((long) (this.W * this.V)));
                }
                jne jneVar9 = this.a;
                if (jneVar9 != null) {
                    jneVar9.c0(this.W);
                }
            } else if (i3 == 7) {
                float min3 = Math.min(1.0f, Math.max(0L, (this.f - this.U) + min) / this.V);
                float f16 = this.W;
                float m2 = m();
                float f17 = this.V;
                float f18 = (m2 / f17) + f16;
                kne kneVar10 = this.h;
                if (kneVar10 != null) {
                    B = Math.min(min3, (((kneVar10.h * kneVar10.e) + this.f) - this.U) / f17);
                } else {
                    kne kneVar11 = this.w;
                    if (kneVar11 != null) {
                        B = Math.min(min3, (((kneVar11.h * kneVar11.e) + this.f) - this.U) / f17);
                    } else if (this.I) {
                        B = Math.min(min3, (((this.O * this.L) + this.f) - this.U) / f17);
                    } else {
                        B = ss6.B(l(), this.V, this.W, min3);
                        if (!this.u1 && !fneVar.d && f12 > 0.0f) {
                            if (this.a0 >= (l() / this.V) + this.W) {
                                this.l1 = 8;
                            }
                        }
                    }
                }
                float f19 = this.a0;
                float i5 = Utilities.i(f19 + f12, B, f18);
                this.a0 = i5;
                if (Math.abs(f19 - i5) > 0.01f) {
                    this.u1 = true;
                }
                jne jneVar10 = this.a;
                if (jneVar10 != null) {
                    jneVar10.Z(this.a0);
                }
            }
            if (this.l1 == 8) {
                float min4 = f12 > 0.0f ? Math.min(Math.max(0.0f, Math.min(1.0f, Math.max(0L, (this.f - this.U) + min) / this.V) - this.a0), f12) : Math.max(Math.min(0.0f, (Math.max(0L, this.f - this.U) / this.V) - this.W), f12);
                float f20 = this.W + min4;
                this.W = f20;
                this.a0 += min4;
                jne jneVar11 = this.a;
                if (jneVar11 != null) {
                    jneVar11.c0(f20);
                    this.a.s0(this.U + ((long) (this.W * this.V)));
                    this.a.Z(this.a0);
                }
                jne jneVar12 = this.a;
                if (jneVar12 != null) {
                    jneVar12.H(true);
                }
            }
            if (this.h == null && !this.I) {
                this.e = (long) (this.W * this.V);
                jne jneVar13 = this.a;
                if (jneVar13 != null) {
                    jneVar13.H(true);
                    this.a.r(this.e, false);
                }
            }
            invalidate();
            if (!this.s1) {
                this.t1 = 1.0f;
            }
            this.s1 = true;
            this.r1 = false;
            return;
        }
        if (i3 == 10 || i3 == 11 || i3 == 12) {
            float f21 = (min / this.L) * (f2 / this.G1);
            if (i3 == 10) {
                float m3 = this.O - (m() / this.L);
                float max2 = Math.max(0L, this.f - this.M);
                float f22 = this.L;
                float f23 = max2 / f22;
                kne kneVar12 = this.h;
                if (kneVar12 != null) {
                    v2 = du2.C((kneVar12.g * kneVar12.e) + this.f, this.M, f22, f23);
                } else {
                    kne kneVar13 = this.w;
                    if (kneVar13 != null) {
                        v2 = du2.C((kneVar13.g * kneVar13.e) + this.f, this.M, f22, f23);
                    } else {
                        v2 = mq1.v(l(), this.L, this.O, f23);
                        if (!this.u1 && !fneVar.d && f21 < 0.0f && this.N <= this.O - (l() / this.L)) {
                            this.l1 = 8;
                        }
                    }
                }
                float f24 = this.N;
                float i6 = Utilities.i(f24 + f21, m3, v2);
                this.N = i6;
                if (Math.abs(f24 - i6) > 0.01f) {
                    this.u1 = true;
                }
                jne jneVar14 = this.a;
                if (jneVar14 != null) {
                    jneVar14.T(this.M + ((long) (this.N * this.L)));
                }
                jne jneVar15 = this.a;
                if (jneVar15 != null) {
                    jneVar15.F(this.N);
                }
            } else if (i3 == 11) {
                float min5 = Math.min(1.0f, Math.max(0L, (this.f - this.M) + min) / this.L);
                float f25 = this.N;
                float m4 = m();
                float f26 = this.L;
                float f27 = (m4 / f26) + f25;
                kne kneVar14 = this.h;
                if (kneVar14 != null) {
                    min5 = Math.min(min5, (((kneVar14.h * kneVar14.e) + this.f) - this.M) / f26);
                }
                kne kneVar15 = this.w;
                if (kneVar15 != null) {
                    B2 = Math.min(min5, (((kneVar15.h * kneVar15.e) + this.f) - this.M) / this.L);
                } else {
                    B2 = ss6.B(l(), this.L, this.N, min5);
                    if (!this.u1 && !fneVar.d && f21 > 0.0f) {
                        if (this.O >= (l() / this.L) + this.N) {
                            this.l1 = 8;
                        }
                    }
                }
                float f28 = this.O;
                float i7 = Utilities.i(f28 + f21, B2, f27);
                this.O = i7;
                if (Math.abs(f28 - i7) > 0.01f) {
                    this.u1 = true;
                }
                jne jneVar16 = this.a;
                if (jneVar16 != null) {
                    jneVar16.k0(this.O);
                }
            }
            if (this.l1 == 12) {
                float min6 = f21 > 0.0f ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - this.M) + min) / this.L) - this.O, f21) : Math.max((Math.max(0L, this.f - this.M) / this.L) - this.N, f21);
                float f29 = this.N + min6;
                this.N = f29;
                this.O += min6;
                jne jneVar17 = this.a;
                if (jneVar17 != null) {
                    jneVar17.F(f29);
                    this.a.T(this.M + ((long) (this.N * this.L)));
                    this.a.k0(this.O);
                }
                jne jneVar18 = this.a;
                if (jneVar18 != null) {
                    jneVar18.H(true);
                }
            }
            if (this.h == null) {
                this.e = (long) (this.N * this.L);
                jne jneVar19 = this.a;
                if (jneVar19 != null) {
                    jneVar19.H(true);
                    z2 = false;
                    this.a.r(this.e, false);
                    invalidate();
                    if (!this.s1) {
                        this.t1 = 1.0f;
                    }
                    this.s1 = true;
                    this.r1 = z2;
                    return;
                }
            }
            z2 = false;
            invalidate();
            if (!this.s1) {
            }
            this.s1 = true;
            this.r1 = z2;
            return;
        }
        int i8 = this.o1;
        ArrayList arrayList = this.s;
        if (i8 >= 0 && i8 < arrayList.size() && ((i = this.l1) == 13 || i == 14 || i == 15)) {
            kne kneVar16 = (kne) arrayList.get(this.o1);
            float f30 = (min / kneVar16.e) * (f2 / this.G1);
            int i9 = this.l1;
            if (i9 == 13) {
                float m5 = kneVar16.h - (m() / kneVar16.e);
                float max3 = Math.max(0L, this.f - kneVar16.f) / kneVar16.e;
                if (kneVar16 == this.w) {
                    max3 = mq1.v(l(), kneVar16.e, kneVar16.h, max3);
                    if (!this.u1 && !fneVar.d && f30 < 0.0f && kneVar16.g <= kneVar16.h - (l() / kneVar16.e)) {
                        this.l1 = 15;
                    }
                }
                float f31 = kneVar16.g;
                float i10 = Utilities.i(f31 + f30, m5, max3);
                kneVar16.g = i10;
                if (Math.abs(f31 - i10) > 0.01f) {
                    this.u1 = true;
                }
                jne jneVar20 = this.a;
                if (jneVar20 != null) {
                    jneVar20.m0(kneVar16.a, kneVar16.f);
                }
                jne jneVar21 = this.a;
                if (jneVar21 != null) {
                    jneVar21.Y(kneVar16.g, kneVar16.a);
                }
            } else if (i9 == 14) {
                float min7 = Math.min(1.0f, Math.max(0L, (this.f - kneVar16.f) + min) / kneVar16.e);
                float m6 = (m() / kneVar16.e) + kneVar16.g;
                if (kneVar16 == this.w) {
                    min7 = ss6.B(l(), kneVar16.e, kneVar16.g, min7);
                    if (!this.u1 && !fneVar.d && f30 > 0.0f) {
                        if (kneVar16.h >= (l() / kneVar16.e) + kneVar16.g) {
                            this.l1 = 15;
                        }
                    }
                }
                float f32 = kneVar16.h;
                float i11 = Utilities.i(f32 + f30, min7, m6);
                kneVar16.h = i11;
                if (Math.abs(f32 - i11) > 0.01f) {
                    this.u1 = true;
                }
                jne jneVar22 = this.a;
                if (jneVar22 != null) {
                    jneVar22.d0(kneVar16.h, kneVar16.a);
                }
            }
            if (this.l1 == 15) {
                float min8 = f30 > 0.0f ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - kneVar16.f) + min) / kneVar16.e) - kneVar16.h, f30) : Math.max((Math.max(0L, this.f - kneVar16.f) / kneVar16.e) - kneVar16.g, f30);
                float f33 = kneVar16.g + min8;
                kneVar16.g = f33;
                kneVar16.h += min8;
                jne jneVar23 = this.a;
                if (jneVar23 != null) {
                    jneVar23.Y(f33, kneVar16.a);
                    this.a.m0(kneVar16.a, kneVar16.f);
                    this.a.d0(kneVar16.h, kneVar16.a);
                }
                jne jneVar24 = this.a;
                if (jneVar24 != null) {
                    z5 = true;
                    jneVar24.H(true);
                    invalidate();
                    if (!this.s1) {
                        this.t1 = 1.0f;
                    }
                    this.s1 = z5;
                    this.r1 = false;
                    return;
                }
            }
            z5 = true;
            invalidate();
            if (!this.s1) {
            }
            this.s1 = z5;
            this.r1 = false;
            return;
        }
        int i12 = this.l1;
        if (i12 == 5) {
            n((f2 / this.G1) * min);
            if (!this.s1) {
                this.t1 = 1.0f;
            }
            this.s1 = true;
            this.r1 = false;
            return;
        }
        if (i12 != 9) {
            int i13 = this.o1;
            if (i13 >= 0 && i13 < arrayList.size() && this.l1 == 16) {
                o((kne) arrayList.get(this.o1), (f2 / this.G1) * min);
                if (!this.s1) {
                    this.t1 = 1.0f;
                }
                this.s1 = true;
                this.r1 = false;
                return;
            }
            if (this.r1) {
                s(z, f);
                if (this.s1 || (jneVar = this.a) == null) {
                    z3 = true;
                } else {
                    z3 = true;
                    jneVar.H(true);
                }
                if (!this.s1) {
                    this.t1 = 1.0f;
                }
                this.s1 = z3;
                return;
            }
            return;
        }
        float f34 = (f2 / this.G1) * min;
        kne kneVar17 = this.h;
        if (kneVar17 == null) {
            long j6 = this.M;
            long k3 = Utilities.k(j6 + ((long) f34), 0L, -(this.L - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.M = k3;
            float f35 = k3 - j6;
            this.N = Utilities.i(this.N - (f35 / this.L), 1.0f, 0.0f);
            this.O = Utilities.i(this.O - (f35 / this.L), 1.0f, 0.0f);
            jne jneVar25 = this.a;
            if (jneVar25 != null) {
                jneVar25.F(this.N);
                this.a.k0(this.O);
            }
        } else if (this.K) {
            float f36 = kneVar17.h;
            float f37 = kneVar17.e;
            float f38 = this.O;
            float f39 = this.L;
            long j7 = (long) ((f36 * f37) - (f38 * f39));
            float f40 = kneVar17.g;
            float f41 = this.N;
            long j8 = (long) ((f40 * f37) - (f41 * f39));
            float min9 = Math.min(f38 - f41, ((f36 - f40) * f37) / f39);
            long j9 = this.M;
            long j10 = (long) f34;
            long j11 = j9 + j10;
            if (j11 > j7) {
                float i14 = Utilities.i((((this.h.h * r4.e) - j9) - j10) / this.L, 1.0f, min9);
                this.O = i14;
                float i15 = Utilities.i(i14 - min9, 1.0f, 0.0f);
                this.N = i15;
                kne kneVar18 = this.h;
                float f42 = kneVar18.h;
                float f43 = kneVar18.e;
                float f44 = this.O;
                float f45 = this.L;
                long j12 = (long) ((f42 * f43) - (f44 * f45));
                long j13 = (long) ((kneVar18.g * f43) - (i15 * f45));
                if (j12 < j13) {
                    j4 = j13;
                    j3 = j12;
                } else {
                    j3 = j13;
                    j4 = j12;
                }
                this.M = Utilities.k(this.M + j10, j4, j3);
                jne jneVar26 = this.a;
                if (jneVar26 != null) {
                    jneVar26.F(this.N);
                    this.a.k0(this.O);
                }
            } else if (j11 < j8) {
                float i16 = Utilities.i((((this.h.g * r4.e) - j9) - j10) / this.L, 1.0f - min9, 0.0f);
                this.N = i16;
                float i17 = Utilities.i(i16 + min9, 1.0f, 0.0f);
                this.O = i17;
                kne kneVar19 = this.h;
                float f46 = kneVar19.h;
                float f47 = kneVar19.e;
                float f48 = this.L;
                long j14 = (long) ((f46 * f47) - (i17 * f48));
                long j15 = (long) ((kneVar19.g * f47) - (this.N * f48));
                if (j14 < j15) {
                    j2 = j15;
                    j = j14;
                } else {
                    j = j15;
                    j2 = j14;
                }
                this.M = Utilities.k(this.M + j10, j2, j);
                jne jneVar27 = this.a;
                if (jneVar27 != null) {
                    jneVar27.F(this.N);
                    this.a.k0(this.O);
                }
            } else {
                this.M = j11;
            }
        } else {
            long j16 = this.M + ((long) f34);
            float baseDuration = getBaseDuration();
            float f49 = this.L;
            this.M = Utilities.k(j16, (long) (baseDuration - (this.O * f49)), (long) ((-this.N) * f49));
        }
        invalidate();
        jne jneVar28 = this.a;
        if (jneVar28 != null) {
            jneVar28.T(this.M + ((long) (this.N * this.L)));
        }
        if (!this.s1) {
            jne jneVar29 = this.a;
            if (jneVar29 != null) {
                jneVar29.H(true);
                kne kneVar20 = this.h;
                if (kneVar20 != null) {
                    long j17 = this.M + ((long) (this.N * this.L));
                    float f50 = kneVar20.h;
                    float f51 = kneVar20.e;
                    k2 = Utilities.k(j17, (long) (f50 * f51), (long) (kneVar20.g * f51));
                } else {
                    float f52 = this.N;
                    long j18 = this.L;
                    k2 = Utilities.k((long) (f52 * j18), j18, 0L);
                }
                if (this.h != null && Math.abs(this.e - k2) > 400) {
                    this.g1 = this.e;
                    this.f1.f(true, 1.0f);
                }
                jne jneVar30 = this.a;
                this.e = k2;
                z4 = false;
                jneVar30.r(k2, false);
                if (!this.s1) {
                    this.t1 = 1.0f;
                }
                this.s1 = true;
                this.r1 = z4;
            }
        }
        kne kneVar21 = this.h;
        if (kneVar21 != null) {
            long j19 = this.M + ((long) (this.N * this.L));
            float f53 = kneVar21.h;
            float f54 = kneVar21.e;
            k = Utilities.k(j19, (long) (f53 * f54), (long) (kneVar21.g * f54));
            this.e = k;
        } else {
            float f55 = this.N;
            long j20 = this.L;
            k = Utilities.k((long) (f55 * j20), j20, 0L);
            this.e = k;
        }
        jne jneVar31 = this.a;
        if (jneVar31 != null) {
            z4 = false;
            jneVar31.r(k, false);
            if (!this.s1) {
            }
            this.s1 = true;
            this.r1 = z4;
        }
        z4 = false;
        if (!this.s1) {
        }
        this.s1 = true;
        this.r1 = z4;
    }

    public final void c() {
        long k;
        kne kneVar;
        kne kneVar2;
        float f;
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        if (!this.s1) {
            this.t1 = 1.0f;
            return;
        }
        float f2 = 1.0f / (1000.0f / nm.r);
        float f3 = this.t1;
        long M = (long) ((nm.M(32.0f) / this.G1) * min * f2 * f3);
        if (this.b1) {
            this.t1 = (f2 * 0.25f) + f3;
        }
        int i = this.l1;
        int i2 = -1;
        if (i == 4 && (kneVar2 = this.h) != null) {
            float f4 = kneVar2.g;
            long j = this.f;
            long j2 = kneVar2.e;
            float f5 = j2;
            if (f4 < j / f5) {
                f = 0.0f;
            } else {
                f = 0.0f;
                if (kneVar2.h > (j + min) / f5) {
                    i2 = 1;
                } else {
                    this.t1 = 1.0f;
                    i2 = 0;
                }
            }
            long j3 = i2 * M;
            this.f = Utilities.k(j + j3, j2 - min, 0L);
            this.e += j3;
            kne kneVar3 = this.h;
            float f6 = (r1 - j) / kneVar3.e;
            float min2 = f6 > f ? Math.min(1.0f - kneVar3.h, f6) : Math.max(f - kneVar3.g, f6);
            kne kneVar4 = this.h;
            kneVar4.g = Utilities.i(kneVar4.g + min2, 1.0f, f);
            kne kneVar5 = this.h;
            kneVar5.h = Utilities.i(kneVar5.h + min2, 1.0f, f);
            jne jneVar = this.a;
            if (jneVar != null) {
                jneVar.z(false, this.h.g);
                this.a.f0(this.h.h);
            }
            invalidate();
            return;
        }
        if (i != 8) {
            this.t1 = 1.0f;
            return;
        }
        float f7 = this.W;
        long j4 = this.U;
        long j5 = -j4;
        long j6 = this.V;
        float f8 = j6;
        if (f7 >= (j5 + 100) / f8) {
            if (this.a0 >= ((j5 + min) - 100) / f8) {
                i2 = 1;
            } else {
                this.t1 = 1.0f;
                i2 = 0;
            }
        }
        if (i2 == 0) {
            this.t1 = 1.0f;
            return;
        }
        if (this.T && (kneVar = this.h) != null) {
            float f9 = kneVar.h;
            float f10 = kneVar.e;
            k = Utilities.k(j4 - (i2 * M), (long) ((f9 * f10) - (f7 * f8)), (long) ((kneVar.g * f10) - (this.a0 * f8)));
            this.U = k;
        } else if (this.K && this.I) {
            float f11 = this.O;
            float f12 = this.L;
            k = Utilities.k(j4 - (i2 * M), (long) ((f11 * f12) - (f7 * f8)), (long) ((this.N * f12) - (this.a0 * f8)));
            this.U = k;
        } else {
            k = Utilities.k(j4 - (i2 * M), 0L, -(j6 - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.U = k;
        }
        float f13 = (-(k - j4)) / this.V;
        float min3 = f13 > 0.0f ? Math.min(1.0f - this.a0, f13) : Math.max(0.0f - this.W, f13);
        if (this.h == null) {
            float f14 = this.e;
            float f15 = this.V;
            this.e = (long) Utilities.i((min3 * f15) + f14, f15, 0.0f);
        }
        this.W = Utilities.i(this.W + min3, 1.0f, 0.0f);
        this.a0 = Utilities.i(this.a0 + min3, 1.0f, 0.0f);
        jne jneVar2 = this.a;
        if (jneVar2 != null) {
            jneVar2.c0(this.W);
            this.a.Z(this.a0);
            this.a.r(this.e, false);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void computeScroll() {
        h3a h3aVar = this.a1;
        if (!h3aVar.b()) {
            if (this.x1) {
                this.x1 = false;
                jne jneVar = this.a;
                if (jneVar != null) {
                    jneVar.H(false);
                    return;
                }
                return;
            }
            return;
        }
        int i = h3aVar.j;
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        if (this.w1) {
            this.f = (long) Math.max(0.0f, (((i - this.K1) - this.J1) / this.G1) * min);
        } else {
            if (!this.T) {
                h3aVar.a();
                return;
            }
            int i2 = this.K1;
            int i3 = this.J1;
            float f = this.G1;
            float f2 = min;
            n(((((i - i2) - i3) / f) * f2) - ((((this.E1 - i2) - i3) / f) * f2));
        }
        invalidate();
        this.E1 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x013e A[LOOP:0: B:40:0x013e->B:44:0x01eb, LOOP_START, PHI: r4
      0x013e: PHI (r4v27 int) = (r4v3 int), (r4v28 int) binds: [B:39:0x013c, B:44:0x01eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03c4 A[PHI: r20
      0x03c4: PHI (r20v2 int) = (r20v1 int), (r20v1 int), (r20v3 int) binds: [B:91:0x0238, B:93:0x0242, B:79:0x03c2] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(MotionEvent motionEvent, boolean z) {
        boolean z2;
        int i;
        kne kneVar;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = Utilities.k(this.e, getBaseDuration(), 0L);
        kne kneVar2 = this.w;
        float f = min;
        float f2 = (this.G1 * (((k + (kneVar2 != null ? (kneVar2.g * kneVar2.e) + kneVar2.f : this.h == null ? this.U : 0L)) - this.f) / f)) + this.K1 + this.J1;
        if (!z && !this.b1 && x >= f2 - nm.M(12.0f) && x <= f2 + nm.M(12.0f)) {
            return 0;
        }
        boolean z3 = this.h != null && y > (((float) (this.I1 - this.L1)) - getVideoHeight()) - ((float) nm.M(2.0f));
        ArrayList arrayList = this.s;
        boolean z4 = !arrayList.isEmpty() && y > ((((((float) (this.I1 - this.L1)) - getVideoHeight()) - ((float) nm.M(4.0f))) - getCollageHeight()) - ((float) nm.M(4.0f))) - ((float) nm.M(2.0f)) && y < (((float) (this.I1 - this.L1)) - getVideoHeight()) - ((float) nm.M(2.0f));
        if (this.I) {
            if (y > (((((((this.I1 - this.L1) - getVideoHeight()) - nm.M(4.0f)) - getCollageHeight()) - nm.M(arrayList.isEmpty() ? 0.0f : 4.0f)) - getRoundHeight()) - nm.M(4.0f)) - nm.M(2.0f)) {
                if (y < ((((this.I1 - this.L1) - getVideoHeight()) - nm.M(2.0f)) - getCollageHeight()) - nm.M(arrayList.isEmpty() ? 0.0f : 4.0f)) {
                    z2 = true;
                    if (z4) {
                        i = 1;
                        if (z3) {
                            float f3 = this.K1 + this.J1;
                            kne kneVar3 = this.h;
                            float f4 = kneVar3.g;
                            float f5 = kneVar3.e;
                            float f6 = this.f;
                            float f7 = this.G1;
                            float f8 = ((((f4 * f5) - f6) / f) * f7) + f3;
                            float f9 = ((((kneVar3.h * f5) - f6) / f) * f7) + f3;
                            if (this.b1) {
                                if (getBaseDuration() < getMaxScrollDuration()) {
                                    return 4;
                                }
                                if (x < f8 - nm.M(15.0f) || x > f9 + nm.M(15.0f)) {
                                    return i;
                                }
                                return 4;
                            }
                            if (x >= f8 - nm.M(15.0f) && x <= nm.M(5.0f) + f8) {
                                return 2;
                            }
                            if (x >= f9 - nm.M(5.0f) && x <= nm.M(15.0f) + f9) {
                                return 3;
                            }
                            if (x >= f8 && x <= f9) {
                                kne kneVar4 = this.h;
                                if (kneVar4.g > 0.01f || kneVar4.h < 0.99f) {
                                    return 4;
                                }
                            }
                        } else if (z2) {
                            float f10 = this.K1 + this.J1;
                            float f11 = this.M;
                            float f12 = this.N;
                            float f13 = this.L;
                            float f14 = this.f;
                            float f15 = this.G1;
                            float f16 = (((((f12 * f13) + f11) - f14) / f) * f15) + f10;
                            float f17 = (((((this.O * f13) + f11) - f14) / f) * f15) + f10;
                            if (this.K || this.h == null) {
                                if (x >= f16 - nm.M(15.0f) && x <= nm.M(5.0f) + f16) {
                                    return 10;
                                }
                                if (x >= f17 - nm.M(5.0f) && x <= nm.M(15.0f) + f17) {
                                    return 11;
                                }
                                if (x >= f16 && x <= f17) {
                                    return this.h == null ? 12 : 9;
                                }
                                float f18 = this.K1 + this.J1;
                                long j = this.M;
                                long j2 = this.f;
                                float f19 = this.G1;
                                float f20 = (((j - j2) / f) * f19) + f18;
                                f17 = h50.B((j + this.L) - j2, f, f19, f18);
                                f16 = f20;
                            }
                            if (x >= f16 && x <= f17) {
                                return 9;
                            }
                        } else if (this.R) {
                            float f21 = this.K1 + this.J1;
                            float f22 = this.U;
                            float f23 = this.W;
                            float f24 = this.V;
                            float f25 = this.f;
                            float f26 = this.G1;
                            float f27 = (((((f23 * f24) + f22) - f25) / f) * f26) + f21;
                            float f28 = (((((this.a0 * f24) + f22) - f25) / f) * f26) + f21;
                            if (this.T || (this.h == null && !this.I)) {
                                if (x >= f27 - nm.M(15.0f) && x <= nm.M(5.0f) + f27) {
                                    return 6;
                                }
                                if (x >= f28 - nm.M(5.0f) && x <= nm.M(15.0f) + f28) {
                                    return 7;
                                }
                                if (x >= f27 && x <= f28) {
                                    return this.h == null ? 8 : 5;
                                }
                                float f29 = this.K1 + this.J1;
                                long j3 = this.U;
                                long j4 = this.f;
                                float f30 = this.G1;
                                float f31 = (((j3 - j4) / f) * f30) + f29;
                                f28 = h50.B((j3 + this.V) - j4, f, f30, f29);
                                f27 = f31;
                            }
                            if (x >= f27 && x <= f28) {
                                return 5;
                            }
                        }
                    } else {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            kne kneVar5 = (kne) arrayList.get(i2);
                            RectF rectF = nm.P;
                            rectF.set(kneVar5.j);
                            rectF.inset(-nm.M(2.0f), -nm.M(2.0f));
                            if (rectF.contains(x, y)) {
                                float f32 = this.K1 + this.J1;
                                float f33 = kneVar5.f;
                                float f34 = this.G1;
                                float f35 = ((f33 / f) * f34) + f32;
                                float f36 = kneVar5.g;
                                float f37 = kneVar5.e;
                                float f38 = ((((f36 * f37) + f33) / f) * f34) + f32;
                                float f39 = ((((kneVar5.h * f37) + f33) / f) * f34) + f32;
                                float B = h50.B(r5 + r11, f, f34, f32);
                                this.o1 = i2;
                                if (x >= f38 - nm.M(15.0f) && x <= nm.M(5.0f) + f38) {
                                    return 13;
                                }
                                if (x >= f39 - nm.M(5.0f) && x <= nm.M(15.0f) + f39) {
                                    return 14;
                                }
                                if (x < f38 || x > f39 || (kneVar5.g <= 0.01f && kneVar5.h >= 0.99f)) {
                                    return (x < f35 || x > B) ? -1 : 16;
                                }
                                return 15;
                            }
                        }
                        i = 1;
                    }
                    kneVar = this.h;
                    if (kneVar != null || kneVar.e <= getMaxScrollDuration() || !z3) {
                        return -1;
                    }
                }
            }
        }
        z2 = false;
        if (z4) {
        }
        kneVar = this.h;
        return kneVar != null ? -1 : -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0b6e  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0d3d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x039a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        Canvas canvas2;
        boolean z2;
        float f3;
        float f4;
        float f5;
        Paint paint;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        qne qneVar;
        float f16;
        float f17;
        float f18;
        Paint paint2;
        float f19;
        float f20;
        float f21;
        float f22;
        Canvas canvas3;
        float f23;
        float f24;
        float f25;
        kne kneVar;
        float f26;
        float f27;
        float f28;
        float f29;
        float A;
        float f30;
        float f31;
        float f32;
        float f33;
        float f34;
        float f35;
        tn0 tn0Var;
        float f36;
        float f37;
        boolean z3;
        int i;
        float f38;
        Paint paint3;
        float f39;
        float f40;
        float f41;
        float f42;
        Paint paint4;
        kne kneVar2;
        long j;
        float f43;
        float f44;
        float f45;
        boolean z4;
        int i2;
        boolean z5;
        float f46;
        float f47;
        tn0 tn0Var2;
        qne qneVar2 = this;
        Paint c = qneVar2.p0.c(1.0f);
        float e = qneVar2.m0.e(qneVar2.n0);
        fne fneVar = qneVar2.z1;
        fneVar.c.e(fneVar.d);
        long min = Math.min(qneVar2.getBaseDuration(), qneVar2.getMaxScrollDuration());
        float a = qneVar2.z1.a();
        float f48 = min / a;
        float f49 = qneVar2.f;
        fne fneVar2 = qneVar2.z1;
        float f50 = mq1.f(fneVar2.f, fneVar2.c.c, f48, f49);
        if (e < 1.0f) {
            f2 = 2.0f;
            f = 1.0f;
            qneVar2.s0.set(qneVar2.K1, (qneVar2.I1 - qneVar2.L1) - nm.M(28.0f), qneVar2.H1 - qneVar2.K1, qneVar2.I1 - qneVar2.L1);
            qneVar2.t0.rewind();
            qneVar2.t0.addRoundRect(qneVar2.s0, nm.M(8.0f), nm.M(8.0f), Path.Direction.CW);
            canvas.saveLayerAlpha(qneVar2.s0, (int) ((1.0f - e) * 255.0f), 31);
            canvas.clipPath(qneVar2.t0);
            if (qneVar2.o0.c()) {
                qneVar2.p0.a(canvas);
                canvas.drawColor(855638016);
            } else if (c == null) {
                canvas.drawColor(TLObject.FLAG_30);
            } else {
                canvas.drawRect(qneVar2.s0, c);
                canvas.drawColor(855638016);
            }
            if (!qneVar2.r.isEmpty() && (tn0Var2 = qneVar2.o0) != null && tn0Var2.c()) {
                float d = qneVar2.l0.d(pne.c(qneVar2.r));
                pne pneVar = qneVar2.w0;
                RectF rectF = qneVar2.s0;
                pneVar.b((((qneVar2.U - f50) / f48) * qneVar2.G1) + qneVar2.K1 + qneVar2.J1, rectF.left, rectF.right, nm.M(28.0f), d, qneVar2.s0.bottom, qneVar2.r);
                canvas.saveLayerAlpha(qneVar2.s0, yv7.m1, 31);
                canvas.clipPath(qneVar2.w0);
                qneVar2.r0.a(canvas);
                canvas.restore();
            } else if (!qneVar2.r.isEmpty()) {
                Paint c2 = qneVar2.r0.c(0.4f);
                if (c2 == null) {
                    c2 = qneVar2.L0;
                    c2.setAlpha(64);
                }
                float d2 = qneVar2.l0.d(pne.c(qneVar2.r));
                pne pneVar2 = qneVar2.w0;
                RectF rectF2 = qneVar2.s0;
                pneVar2.b((((qneVar2.U - f50) / f48) * qneVar2.G1) + qneVar2.K1 + qneVar2.J1, rectF2.left, rectF2.right, nm.M(28.0f), d2, qneVar2.s0.bottom, qneVar2.r);
                canvas.drawPath(qneVar2.w0, c2);
            }
            float M = ((qneVar2.u0.c + nm.M(3.66f)) + qneVar2.v0.getIntrinsicWidth()) / 2.0f;
            int centerX = (int) (qneVar2.s0.centerX() - M);
            int centerY = (int) qneVar2.s0.centerY();
            Drawable drawable = qneVar2.v0;
            drawable.setBounds(centerX, mq1.y(2, centerY, drawable), qneVar2.v0.getIntrinsicWidth() + centerX, mq1.j(2, centerY, qneVar2.v0));
            qneVar2.v0.setAlpha(yv7.U2);
            qneVar2.v0.draw(canvas);
            qneVar2.u0.c(nm.M(3.66f) + (qneVar2.s0.centerX() - M) + qneVar2.v0.getIntrinsicWidth(), centerY, 0.75f, -1, canvas);
            canvas.restore();
        } else {
            f = 1.0f;
            f2 = 2.0f;
        }
        if (e > 0.0f) {
            if (e < 1.0f) {
                z = true;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, qneVar2.getWidth(), qneVar2.getHeight(), (int) (e * 255.0f), 31);
                z2 = true;
            } else {
                z = true;
                canvas2 = canvas;
                z2 = false;
            }
            kne kneVar3 = qneVar2.h;
            float f51 = kneVar3 != null ? f : 0.0f;
            float e2 = kneVar3 != null ? kneVar3.k.e((qneVar2.T || qneVar2.K) ? false : z) : 0.0f;
            float f52 = qneVar2.I1 - qneVar2.L1;
            float M2 = nm.M(4.0f);
            if (qneVar2.h != null) {
                canvas2.save();
                float videoHeight = qneVar2.getVideoHeight();
                kne kneVar4 = qneVar2.h;
                float f53 = kneVar4.g;
                long j2 = kneVar4.e;
                float f54 = j2;
                f9 = h50.y(f53, f54, e2, 0.0f);
                f10 = h50.y(kneVar4.h, f54, e2, 0.0f);
                float f55 = j2 <= 0 ? 0.0f : (qneVar2.K1 + qneVar2.J1) - ((f50 / f48) * qneVar2.G1);
                float f56 = qneVar2.J1;
                float f57 = f55 - f56;
                qneVar2.x0.set(f57, f52 - videoHeight, (j2 <= 0 ? 0.0f : (((f54 - f50) / f48) * qneVar2.G1) + qneVar2.K1 + r9) + f56, f52);
                float f58 = f52 - ((M2 * f51) + videoHeight);
                RectF rectF3 = qneVar2.x0;
                float f59 = (rectF3.top * e2) + 0.0f;
                f11 = (rectF3.bottom * e2) + 0.0f;
                qneVar2.z0.rewind();
                f5 = 0.0f;
                f3 = e2;
                qneVar2.z0.addRoundRect(qneVar2.x0, nm.M(8.0f), nm.M(8.0f), Path.Direction.CW);
                canvas2.clipPath(qneVar2.z0);
                one oneVar = qneVar2.h.c;
                if (oneVar != null) {
                    int i3 = oneVar.f;
                    float f60 = i3;
                    f4 = f51;
                    int max = (int) Math.max(0.0d, Math.floor((f57 - qneVar2.K1) / f60));
                    int min2 = (int) Math.min(qneVar2.h.c.c, Math.ceil(((r15 - f57) - qneVar2.K1) / f60) + 1.0d);
                    int i4 = (int) qneVar2.x0.top;
                    boolean z6 = qneVar2.h.c.d.size() >= min2;
                    boolean z7 = (i3 == 0 || !z6 || qneVar2.h.b) ? false : true;
                    if (z7) {
                        int i5 = max;
                        while (true) {
                            if (i5 >= Math.min(qneVar2.h.c.d.size(), min2)) {
                                break;
                            }
                            if (((nne) qneVar2.h.c.d.get(i5)).a == null) {
                                z7 = false;
                                break;
                            }
                            i5++;
                        }
                    }
                    if (!z7) {
                        if (qneVar2.o0.c()) {
                            qneVar2.p0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (c == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            paint = c;
                            canvas2.drawRect(qneVar2.x0, paint);
                            canvas2.drawColor(855638016);
                            f6 = M2;
                            f46 = f58;
                            canvas2 = canvas;
                            qneVar2.g(canvas2, qneVar2.h.c, max, min2, rh4.z(f, a, qneVar2.J1, f57), i4, videoHeight, qneVar2.y0);
                            if (!z6) {
                                qneVar2.h.c.b();
                            }
                        }
                    }
                    paint = c;
                    f6 = M2;
                    f46 = f58;
                    canvas2 = canvas;
                    qneVar2.g(canvas2, qneVar2.h.c, max, min2, rh4.z(f, a, qneVar2.J1, f57), i4, videoHeight, qneVar2.y0);
                    if (!z6) {
                    }
                } else {
                    f4 = f51;
                    f6 = M2;
                    paint = c;
                    f46 = f58;
                }
                qneVar2.A0.rewind();
                if (qneVar2.b1) {
                    f47 = f59;
                } else {
                    RectF rectF4 = nm.P;
                    int i6 = qneVar2.K1;
                    int i7 = qneVar2.J1;
                    float f61 = i6 + i7;
                    kne kneVar5 = qneVar2.h;
                    float f62 = kneVar5.g;
                    f47 = f59;
                    float f63 = kneVar5.e;
                    float f64 = qneVar2.G1;
                    float f65 = (((((f62 * f63) - f50) / f48) * f64) + f61) - (f62 <= 0.0f ? i7 : 0);
                    float f66 = qneVar2.I1 - qneVar2.L1;
                    float f67 = f66 - videoHeight;
                    float f68 = kneVar5.h;
                    float f69 = ((((f63 * f68) - f50) / f48) * f64) + f61;
                    if (f68 < 1.0f) {
                        i7 = 0;
                    }
                    rectF4.set(f65, f67, f69 + i7, f66);
                    qneVar2.A0.addRoundRect(rectF4, qneVar2.F1, Path.Direction.CW);
                    canvas2.clipPath(qneVar2.A0, Region.Op.DIFFERENCE);
                    canvas2.drawColor(1342177280);
                }
                canvas2.restore();
                f7 = videoHeight;
                f8 = f47;
                f52 = f46;
            } else {
                f3 = e2;
                f4 = f51;
                f5 = 0.0f;
                paint = c;
                f6 = M2;
                f7 = 0.0f;
                f8 = 0.0f;
                f9 = 0.0f;
                f10 = 0.0f;
                f11 = 0.0f;
            }
            if (qneVar2.s.isEmpty()) {
                f12 = f7;
                f13 = f9;
                f14 = f10;
                f15 = 0.0f;
            } else {
                qneVar2.getCollageHeight();
                float f70 = f8;
                int i8 = 0;
                f13 = f9;
                float f71 = f52;
                float f72 = f10;
                while (i8 < qneVar2.s.size()) {
                    kne kneVar6 = (kne) qneVar2.s.get(i8);
                    float e3 = kneVar6.k.e((qneVar2.T || qneVar2.K || qneVar2.n != i8) ? false : true);
                    kne kneVar7 = qneVar2.w;
                    int i9 = qneVar2.K1;
                    float f73 = f70;
                    int i10 = qneVar2.J1;
                    if (kneVar6 != kneVar7) {
                        i = i8;
                        f38 = f6;
                        f40 = (h50.A(nm.V1(kneVar6.g, f5, e3), kneVar6.e, kneVar6.f - f50, f48) * qneVar2.G1) + i9 + i10;
                        paint3 = paint;
                        f39 = (h50.A(nm.V1(kneVar6.h, 1.0f, e3), kneVar6.e, kneVar6.f - f50, f48) * qneVar2.G1) + qneVar2.K1 + qneVar2.J1;
                    } else {
                        i = i8;
                        f38 = f6;
                        paint3 = paint;
                        float f74 = i9 + i10;
                        float f75 = kneVar6.f - f50;
                        float f76 = qneVar2.G1;
                        f39 = f74 + (((f75 + kneVar6.e) / f48) * f76);
                        f40 = ((f75 / f48) * f76) + f74;
                    }
                    canvas2.save();
                    float Y1 = nm.Y1(e3, nm.M(28.0f), nm.M(38.0f));
                    RectF rectF5 = kneVar6.j;
                    float f77 = qneVar2.J1;
                    rectF5.set(f40 - f77, f71 - Y1, f39 + f77, f71);
                    RectF rectF6 = kneVar6.j;
                    float f78 = (rectF6.top * e3) + f73;
                    f11 = (rectF6.bottom * e3) + f11;
                    float f79 = kneVar6.f;
                    float f80 = kneVar6.g;
                    float f81 = kneVar6.e;
                    float g = mq1.g(f80, f81, f79, e3, f13);
                    float g2 = mq1.g(kneVar6.h, f81, f79, e3, f72);
                    qneVar2.y.rewind();
                    qneVar2.y.addRoundRect(kneVar6.j, nm.M(8.0f), nm.M(8.0f), Path.Direction.CW);
                    canvas2.clipPath(qneVar2.y);
                    one oneVar2 = kneVar6.c;
                    if (oneVar2 != null) {
                        long j3 = kneVar6.e;
                        if (j3 <= 0) {
                            j = j3;
                            f43 = 0.0f;
                        } else {
                            j = j3;
                            f43 = (((kneVar6.f - f50) / f48) * qneVar2.G1) + qneVar2.K1 + qneVar2.J1;
                        }
                        float f82 = f43 - qneVar2.J1;
                        if (j3 <= 0) {
                            f44 = Y1;
                            f45 = 0.0f;
                        } else {
                            f44 = Y1;
                            f45 = qneVar2.K1 + r4 + ((((kneVar6.f + j) - f50) / f48) * qneVar2.G1);
                        }
                        float f83 = oneVar2.f;
                        f41 = f7;
                        int max2 = (int) Math.max(0.0d, Math.floor((f82 - ((((kneVar6.f - f50) / f48) * qneVar2.G1) + (qneVar2.K1 + qneVar2.J1))) / f83));
                        f42 = f71;
                        int min3 = (int) Math.min(kneVar6.c.c, Math.ceil(((f45 + r8) - f82) / f83) + 1.0d);
                        int i11 = (int) kneVar6.j.top;
                        boolean z8 = kneVar6.c.d.size() >= min3;
                        if (z8) {
                            for (int i12 = max2; i12 < Math.min(kneVar6.c.d.size(), min3); i12++) {
                                if (((nne) kneVar6.c.d.get(i12)).a == null) {
                                    z4 = false;
                                    break;
                                }
                            }
                        }
                        z4 = z8;
                        if (z4) {
                            paint4 = paint3;
                        } else {
                            if (qneVar2.o0.c()) {
                                qneVar2.p0.a(canvas2);
                                canvas2.drawColor(855638016);
                            } else if (paint3 == null) {
                                canvas2.drawColor(TLObject.FLAG_30);
                            } else {
                                paint4 = paint3;
                                canvas2.drawRect(kneVar6.j, paint4);
                                canvas2.drawColor(855638016);
                            }
                            i2 = max2;
                            paint4 = paint3;
                            canvas2 = canvas;
                            z5 = z8;
                            kneVar2 = kneVar6;
                            int i13 = i2;
                            Y1 = f44;
                            qneVar2.g(canvas2, kneVar6.c, i13, min3, rh4.z(1.0f, a, qneVar2.J1, f82), i11, Y1, qneVar2.x);
                            if (!z5) {
                                kneVar2.c.b();
                            }
                        }
                        i2 = max2;
                        canvas2 = canvas;
                        z5 = z8;
                        kneVar2 = kneVar6;
                        int i132 = i2;
                        Y1 = f44;
                        qneVar2.g(canvas2, kneVar6.c, i132, min3, rh4.z(1.0f, a, qneVar2.J1, f82), i11, Y1, qneVar2.x);
                        if (!z5) {
                        }
                    } else {
                        f41 = f7;
                        f42 = f71;
                        paint4 = paint3;
                        kneVar2 = kneVar6;
                    }
                    qneVar2.H.rewind();
                    if (!qneVar2.b1) {
                        RectF rectF7 = nm.P;
                        int i14 = qneVar2.K1;
                        int i15 = qneVar2.J1;
                        float f84 = i14 + i15;
                        float f85 = kneVar2.g;
                        int i16 = i15;
                        float f86 = kneVar2.e;
                        float f87 = (f85 * f86) - f50;
                        float f88 = kneVar2.f;
                        float f89 = (f87 + f88) / f48;
                        float f90 = qneVar2.G1;
                        float f91 = ((f89 * f90) + f84) - (f85 <= 0.0f ? i16 : 0);
                        RectF rectF8 = kneVar2.j;
                        float f92 = rectF8.top;
                        float f93 = kneVar2.h;
                        float f94 = (((((f86 * f93) - f50) + f88) / f48) * f90) + f84;
                        if (f93 < 1.0f) {
                            i16 = 0;
                        }
                        rectF7.set(f91, f92, f94 + i16, rectF8.bottom);
                        qneVar2.H.addRoundRect(rectF7, qneVar2.F1, Path.Direction.CW);
                        canvas2.clipPath(qneVar2.H, Region.Op.DIFFERENCE);
                        canvas2.drawColor(1342177280);
                    }
                    canvas2.restore();
                    Paint paint5 = paint4;
                    f71 = f42 - ((f38 * 1.0f) + Y1);
                    f70 = f78;
                    i8 = i + 1;
                    f13 = g;
                    paint = paint5;
                    f72 = g2;
                    f6 = f38;
                    f7 = f41;
                    f5 = 0.0f;
                }
                float f95 = f70;
                f12 = f7;
                float f96 = f71;
                f14 = f72;
                f8 = f95;
                f52 = f96;
                f15 = 1.0f;
            }
            float f97 = f6;
            float e4 = qneVar2.g0.e(qneVar2.I);
            float e5 = qneVar2.h0.e(qneVar2.I && qneVar2.K);
            float roundHeight = qneVar2.getRoundHeight() * e4;
            float f98 = ((qneVar2.h == null && !qneVar2.R && qneVar2.s.isEmpty()) ? 1.0f : e5) * e4;
            if (e4 > 0.0f) {
                float f99 = qneVar2.M;
                float f100 = qneVar2.N;
                f16 = f15;
                float f101 = qneVar2.L;
                float g3 = mq1.g(f100, f101, f99, f98, f13);
                float g4 = mq1.g(qneVar2.O, f101, f99, f98, f14);
                kne kneVar8 = qneVar2.h;
                float f102 = qneVar2.K1 + qneVar2.J1;
                float f103 = f99 - f50;
                if (kneVar8 != null) {
                    float A2 = (h50.A(nm.V1(f100, 0.0f, e5), qneVar2.L, f103, f48) * qneVar2.G1) + f102;
                    f36 = (h50.A(nm.V1(qneVar2.O, 1.0f, e5), qneVar2.L, qneVar2.M - f50, f48) * qneVar2.G1) + qneVar2.K1 + qneVar2.J1;
                    f37 = A2;
                } else {
                    float f104 = qneVar2.G1;
                    f36 = f102 + (((f103 + f101) / f48) * f104);
                    f37 = ((f103 / f48) * f104) + f102;
                }
                RectF rectF9 = qneVar2.B0;
                float f105 = qneVar2.J1;
                rectF9.set(f37 - f105, f52 - roundHeight, f36 + f105, f52);
                float f106 = f52 - ((f97 * e4) + roundHeight);
                RectF rectF10 = qneVar2.B0;
                f8 += rectF10.top * f98;
                f11 = (rectF10.bottom * f98) + f11;
                qneVar2.C0.rewind();
                qneVar2.C0.addRoundRect(qneVar2.B0, nm.M(8.0f), nm.M(8.0f), Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(qneVar2.C0);
                one oneVar3 = qneVar2.Q;
                if (oneVar3 != null) {
                    long j4 = qneVar2.L;
                    float f107 = j4 <= 0 ? 0.0f : qneVar2.K1 + qneVar2.J1 + (((qneVar2.M - f50) / f48) * qneVar2.G1);
                    float f108 = qneVar2.J1;
                    float f109 = f107 - f108;
                    float f110 = (j4 <= 0 ? 0.0f : ((((qneVar2.M + j4) - f50) / f48) * qneVar2.G1) + qneVar2.K1 + r7) + f108;
                    int i17 = oneVar3.f;
                    kne kneVar9 = qneVar2.h;
                    int i18 = qneVar2.K1;
                    float f111 = i17;
                    int max3 = (int) Math.max(0.0d, Math.floor((f109 - (kneVar9 != null ? (((qneVar2.M - f50) / f48) * qneVar2.G1) + (i18 + qneVar2.J1) : i18)) / f111));
                    int min4 = (int) Math.min(qneVar2.Q.c, Math.ceil((f110 - f109) / f111) + 1.0d);
                    int i19 = (int) qneVar2.B0.top;
                    boolean z9 = qneVar2.Q.d.size() >= min4;
                    if (z9) {
                        for (int i20 = max3; i20 < Math.min(qneVar2.Q.d.size(), min4); i20++) {
                            if (((nne) qneVar2.Q.d.get(i20)).a == null) {
                                z3 = false;
                                break;
                            }
                        }
                    }
                    z3 = z9;
                    if (!z3) {
                        if (qneVar2.o0.c()) {
                            qneVar2.p0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (paint == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            canvas2.drawRect(qneVar2.B0, paint);
                            canvas2.drawColor(855638016);
                        }
                    }
                    qneVar2.g(canvas2, qneVar2.Q, max3, min4, rh4.z(1.0f, a, qneVar2.J1, f109), i19, roundHeight, qneVar2.y0);
                    qneVar = qneVar2;
                    if (!z9) {
                        qneVar.Q.b();
                    }
                } else {
                    qneVar = qneVar2;
                }
                qneVar.A0.rewind();
                RectF rectF11 = nm.P;
                int i21 = qneVar.K1;
                int i22 = qneVar.J1;
                float f112 = i21 + i22;
                float f113 = qneVar.N;
                float f114 = qneVar.L;
                float f115 = (f113 * f114) - f50;
                float f116 = qneVar.M;
                float f117 = qneVar.G1;
                float f118 = (1.0f - e5) * i22;
                float f119 = (((((f115 + f116) / f48) * f117) + f112) - (f113 <= 0.0f ? i22 : 0)) - f118;
                RectF rectF12 = qneVar.B0;
                float f120 = rectF12.top;
                float f121 = qneVar.O;
                rectF11.set(f119, f120, (((((f114 * f121) - f50) + f116) / f48) * f117) + f112 + (f121 >= 1.0f ? i22 : 0) + f118, rectF12.bottom);
                qneVar.A0.addRoundRect(rectF11, qneVar.F1, Path.Direction.CW);
                canvas2.clipPath(qneVar.A0, Region.Op.DIFFERENCE);
                canvas2.drawColor(1342177280);
                canvas2.restore();
                f13 = g3;
                f14 = g4;
                f52 = f106;
            } else {
                qneVar = qneVar2;
                f16 = f15;
            }
            float e6 = qneVar.i0.e(qneVar.R);
            float e7 = qneVar.j0.e(qneVar.R && qneVar.T);
            float audioHeight = qneVar.getAudioHeight() * e6;
            float f122 = ((qneVar.h == null && !qneVar.I && qneVar.s.isEmpty()) ? 1.0f : e7) * e6;
            float f123 = f8;
            if (e6 > 0.0f) {
                float f124 = qneVar.U;
                float f125 = qneVar.W;
                float f126 = qneVar.V;
                float g5 = mq1.g(f125, f126, f124, f122, f13);
                float g6 = mq1.g(qneVar.a0, f126, f124, f122, f14);
                Paint c3 = qneVar.q0.c(e6);
                canvas2.save();
                if (qneVar.h == null && !qneVar.I && qneVar.s.isEmpty()) {
                    float f127 = qneVar.K1 + qneVar.J1;
                    float f128 = qneVar.U - f50;
                    float f129 = qneVar.G1;
                    f26 = audioHeight;
                    f27 = f122;
                    A = (((f128 + qneVar.V) / f48) * f129) + f127;
                    f30 = ((f128 / f48) * f129) + f127;
                    f28 = g6;
                    f29 = g5;
                } else {
                    f26 = audioHeight;
                    f27 = f122;
                    float A3 = (h50.A(nm.V1(qneVar.W, 0.0f, e7), qneVar.V, qneVar.U - f50, f48) * qneVar.G1) + qneVar.K1 + qneVar.J1;
                    f28 = g6;
                    f29 = g5;
                    A = (h50.A(nm.V1(qneVar.a0, 1.0f, e7), qneVar.V, qneVar.U - f50, f48) * qneVar.G1) + qneVar.K1 + qneVar.J1;
                    f30 = A3;
                }
                RectF rectF13 = qneVar.J0;
                float f130 = qneVar.J1;
                rectF13.set(f30 - f130, f52 - f26, f130 + A, f52);
                RectF rectF14 = qneVar.J0;
                float f131 = (rectF14.top * f27) + f123;
                f11 = (rectF14.bottom * f27) + f11;
                qneVar.K0.rewind();
                qneVar.K0.addRoundRect(qneVar.J0, nm.M(8.0f), nm.M(8.0f), Path.Direction.CW);
                canvas2.clipPath(qneVar.K0);
                tn0 tn0Var3 = qneVar.o0;
                if (tn0Var3 != null && tn0Var3.c()) {
                    qneVar.p0.a(canvas2);
                    canvas2.drawColor(aje.q1(e6, 855638016));
                } else if (c3 == null) {
                    canvas2.drawColor(aje.q1(e6, TLObject.FLAG_30));
                } else {
                    canvas2.drawRect(qneVar.J0, c3);
                    canvas2.drawColor(aje.q1(e6, 855638016));
                }
                if (qneVar.e0 == null || (tn0Var = qneVar.o0) == null || !tn0Var.c()) {
                    f31 = f48;
                    paint2 = paint;
                    f32 = f2;
                    f33 = e4;
                    float f132 = f26;
                    f21 = e7;
                    f18 = e5;
                    f34 = 0.0f;
                    if (qneVar.e0 != null && c3 != null) {
                        Paint c4 = qneVar.r0.c(e6 * 0.4f);
                        if (c4 == null) {
                            c4 = qneVar.L0;
                            c4.setAlpha((int) (64.0f * e6));
                        }
                        float f133 = qneVar.k0.f(!qneVar.b0, qneVar.e0.e);
                        ine ineVar = qneVar.e0;
                        qneVar.b0 = ineVar.c > 0;
                        f35 = f131;
                        qneVar.M0.a((((qneVar.U - f50) / f31) * qneVar.G1) + qneVar.K1 + qneVar.J1, f30, A, f21, a, f132, f133, qneVar.J0.bottom, ineVar);
                        canvas2.drawPath(qneVar.M0, c4);
                        if (f21 >= 1.0f) {
                            int i23 = qneVar.K1;
                            float f134 = qneVar.J1 + i23;
                            float f135 = qneVar.U - f50;
                            float f136 = qneVar.W;
                            float f137 = qneVar.V;
                            float A4 = h50.A(f136, f137, f135, f31);
                            float f138 = qneVar.G1;
                            float f139 = (A4 * f138) + f134;
                            float f140 = ((((qneVar.a0 * f137) + f135) / f31) * f138) + f134;
                            float min5 = (Math.min(qneVar.H1 - qneVar.K1, f140) + Math.max(i23, f139)) / f32;
                            float centerY2 = qneVar.J0.centerY();
                            float max4 = Math.max(f34, (Math.min(qneVar.H1 - qneVar.K1, f140) - Math.max(qneVar.K1, f139)) - nm.M(24.0f));
                            float O = nm.O(13.0f) + ((qneVar.Q0 == null && qneVar.U0 == null) ? f34 : nm.O(9.66f) + nm.O(3.11f) + qneVar.R0 + qneVar.V0);
                            boolean z10 = O < max4;
                            float min6 = min5 - (Math.min(O, max4) / f32);
                            qneVar.O0.setBounds((int) min6, (int) (centerY2 - (nm.M(13.0f) / f32)), (int) (nm.M(13.0f) + min6), (int) ((nm.M(13.0f) / f32) + centerY2));
                            float f141 = 1.0f - f21;
                            float f142 = f141 * 255.0f;
                            qneVar.O0.setAlpha((int) f142);
                            qneVar.O0.draw(canvas2);
                            float O2 = nm.O(16.11f) + min6;
                            f17 = f31;
                            f22 = f33;
                            f19 = f4;
                            f20 = f34;
                            canvas.saveLayerAlpha(0.0f, 0.0f, qneVar.H1, qneVar.I1, yv7.d4, 31);
                            float min7 = Math.min(f140, qneVar.H1) - nm.M(12.0f);
                            canvas.clipRect(O2, f20, min7, qneVar.I1);
                            if (qneVar.Q0 != null) {
                                canvas.save();
                                g59.m(qneVar.Q0.getHeight(), 2.0f, centerY2, O2 - qneVar.S0, canvas);
                                qneVar.P0.setAlpha((int) (f142 * e6));
                                qneVar.Q0.draw(canvas);
                                canvas.restore();
                                O2 += qneVar.R0;
                            }
                            if (qneVar.Q0 != null && qneVar.U0 != null) {
                                float O3 = nm.O(3.66f) + O2;
                                int alpha = qneVar.N0.getAlpha();
                                qneVar.N0.setAlpha((int) (alpha * f141));
                                canvas.drawCircle(nm.M(1.0f) + O3, centerY2, nm.M(1.0f), qneVar.N0);
                                qneVar.N0.setAlpha(alpha);
                                O2 = nm.O(4.0f) + nm.O(2.0f) + O3;
                            }
                            if (qneVar.U0 != null) {
                                canvas.save();
                                g59.m(qneVar.U0.getHeight(), 2.0f, centerY2, O2 - qneVar.W0, canvas);
                                qneVar.T0.setAlpha((int) (f142 * e6));
                                qneVar.U0.draw(canvas);
                                canvas.restore();
                            }
                            if (!z10) {
                                qneVar.Y0.reset();
                                qneVar.Y0.postScale(nm.O(8.0f) / 16.0f, 1.0f);
                                qneVar.Y0.postTranslate(min7 - nm.M(8.0f), f20);
                                qneVar.X0.setLocalMatrix(qneVar.Y0);
                                RectF rectF15 = qneVar.J0;
                                canvas.drawRect(min7 - nm.M(8.0f), rectF15.top, min7, rectF15.bottom, qneVar.Z0);
                            }
                            canvas.restore();
                        } else {
                            f20 = f34;
                            f17 = f31;
                            f22 = f33;
                            f19 = f4;
                        }
                        canvas.restore();
                        f13 = f29;
                        f123 = f35;
                        f14 = f28;
                    }
                } else {
                    float f143 = qneVar.k0.f(!qneVar.b0, qneVar.e0.e);
                    ine ineVar2 = qneVar.e0;
                    qneVar.b0 = ineVar2.c > 0;
                    f31 = f48;
                    f33 = e4;
                    paint2 = paint;
                    f32 = f2;
                    float f144 = f26;
                    f21 = e7;
                    f18 = e5;
                    f34 = 0.0f;
                    qneVar.M0.a((((qneVar.U - f50) / f48) * qneVar.G1) + qneVar.K1 + qneVar.J1, f30, A, f21, a, f144, f143, qneVar.J0.bottom, ineVar2);
                    canvas2.saveLayerAlpha(qneVar.J0, yv7.m1, 31);
                    canvas2.clipPath(qneVar.M0);
                    qneVar.r0.a(canvas2);
                    canvas2.restore();
                }
                f35 = f131;
                if (f21 >= 1.0f) {
                }
                canvas.restore();
                f13 = f29;
                f123 = f35;
                f14 = f28;
            } else {
                f17 = f48;
                f18 = e5;
                paint2 = paint;
                f19 = f4;
                f20 = 0.0f;
                f21 = e7;
                f22 = e4;
            }
            float f145 = f11;
            float f146 = qneVar.K1 + qneVar.J1;
            float f147 = qneVar.G1;
            float f148 = (((f13 - f50) / f17) * f147) + f146;
            float f149 = (((f14 - f50) / f17) * f147) + f146;
            float max5 = !qneVar.s.isEmpty() ? f16 : (qneVar.R && qneVar.h == null) ? e6 : Math.max(f19, f22);
            if (e6 > 0.0d || f22 > 0.0d || f19 > 0.0d || f16 > 0.0d) {
                qne qneVar3 = qneVar;
                Paint paint6 = paint2;
                qneVar3.f(canvas, paint6, f123, f145, f148, f149, ((qneVar.h == null && !qneVar.I && qneVar.s.isEmpty()) ? nm.V1(0.6f, 1.0f, f21) * e6 : 1.0f) * max5);
                kne kneVar10 = qneVar3.h;
                if (kneVar10 != null && ((qneVar3.R || qneVar3.I) && (f21 > f20 || f18 > f20))) {
                    float f150 = qneVar3.I1 - qneVar3.L1;
                    float f151 = qneVar3.J1 + qneVar3.K1;
                    float f152 = kneVar10.g;
                    float f153 = kneVar10.e;
                    float f154 = qneVar3.G1;
                    float f155 = ((((kneVar10.h * f153) - f50) / f17) * f154) + f151;
                    canvas3 = canvas;
                    qneVar3.f(canvas3, paint6, f150 - f12, f150, ((((f152 * f153) - f50) / f17) * f154) + f151, f155, 0.8f);
                } else if (qneVar3.w == null || qneVar3.s.size() <= 1) {
                    canvas3 = canvas;
                } else {
                    kne kneVar11 = qneVar3.w;
                    RectF rectF16 = kneVar11.j;
                    float f156 = rectF16.top;
                    float f157 = rectF16.bottom;
                    float f158 = qneVar3.J1 + qneVar3.K1;
                    float f159 = kneVar11.f;
                    float f160 = kneVar11.g;
                    float f161 = kneVar11.e;
                    float f162 = qneVar3.G1;
                    float f163 = (((((f160 * f161) + f159) - f50) / f17) * f162) + f158;
                    float f164 = (((((kneVar11.h * f161) + f159) - f50) / f17) * f162) + f158;
                    canvas3 = canvas;
                    qneVar3.f(canvas3, paint6, f156, f157, f163, f164, 0.8f);
                }
                if (qneVar3.f0 > 1 && (kneVar = qneVar3.h) != null) {
                    float f165 = kneVar.e;
                    float f166 = kneVar.h;
                    float f167 = kneVar.g;
                    long j5 = (long) ((f166 - f167) * f165);
                    if (j5 > 68999) {
                        float f168 = qneVar3.K1 + qneVar3.J1;
                        float f169 = qneVar3.G1;
                        float f170 = ((((f167 * f165) - f50) / f17) * f169) + f168;
                        float f171 = ((((f166 * f165) - f50) / f17) * f169) + f168;
                        canvas3.save();
                        float f172 = qneVar3.I1 - qneVar3.L1;
                        canvas3.clipRect(f170, f172 - f12, f171, f172);
                        qneVar3.D0.setAlpha((int) (nm.V1(0.8f, 1.0f, f3) * 255.0f));
                        long j6 = 59000;
                        int min8 = (int) Math.min(qneVar3.f0 - 1, j5 / 59000);
                        int i24 = 1;
                        while (i24 <= min8) {
                            if (Math.min(j6, j5 - (i24 * j6)) < 1000) {
                                break;
                            }
                            float f173 = qneVar3.K1 + qneVar3.J1;
                            kne kneVar12 = qneVar3.h;
                            float f174 = ((((((long) (kneVar12.e * kneVar12.g)) + r2) - f50) / f17) * qneVar3.G1) + f173;
                            Canvas canvas4 = canvas3;
                            canvas4.drawRect(f174, (qneVar3.I1 - qneVar3.L1) - f12, nm.M(1.0f) + f174, qneVar3.I1 - qneVar3.L1, qneVar3.D0);
                            canvas3 = canvas4;
                            StringBuilder sb = new StringBuilder("#");
                            i24++;
                            sb.append(i24);
                            canvas3.drawText(sb.toString(), f174 + nm.M(2.0f), ((qneVar3.I1 - qneVar3.L1) - f12) + nm.M(14.0f), qneVar3.I0);
                            j6 = 59000;
                        }
                        canvas3.restore();
                    }
                }
                float d3 = qneVar3.f1.d(f20);
                float contentHeight = ((qneVar3.I1 - qneVar3.getContentHeight()) + qneVar3.L1) - nm.O(2.3f);
                float O4 = (qneVar3.I1 - qneVar3.L1) + nm.O(4.3f);
                if (d3 > f20) {
                    long j7 = qneVar3.g1;
                    if (j7 == -1) {
                        kne kneVar13 = qneVar3.h;
                        if (kneVar13 != null) {
                            j7 = (long) (kneVar13.e * kneVar13.h);
                        } else {
                            kne kneVar14 = qneVar3.w;
                            if (kneVar14 != null) {
                                j7 = (long) ((kneVar14.h - kneVar14.g) * kneVar14.e);
                            } else {
                                if (qneVar3.I) {
                                    f24 = qneVar3.L;
                                    f25 = qneVar3.O;
                                } else {
                                    f24 = qneVar3.V;
                                    f25 = qneVar3.a0;
                                }
                                j7 = (long) (f24 * f25);
                            }
                        }
                    }
                    Canvas canvas5 = canvas3;
                    f23 = contentHeight;
                    qneVar2 = qneVar3;
                    qneVar2.e(f23, O4, d3 * max5, j7, canvas5);
                } else {
                    f23 = contentHeight;
                    qneVar2 = qneVar3;
                }
                qneVar2.e(f23, O4, (1.0f - d3) * max5, qneVar2.e, canvas);
            } else {
                qneVar2 = qneVar;
            }
            if (z2) {
                canvas.restore();
            }
        }
        qneVar2.c();
        int contentHeight2 = qneVar2.getContentHeight();
        if (qneVar2.c != contentHeight2) {
            qneVar2.c = contentHeight2;
            Runnable runnable = qneVar2.d;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void e(float f, float f2, float f3, long j, Canvas canvas) {
        float f4;
        if (this.b1) {
            return;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = Utilities.k(j, getBaseDuration(), 0L);
        kne kneVar = this.w;
        if (kneVar != null) {
            f4 = (kneVar.g * kneVar.e) + kneVar.f;
        } else {
            f4 = this.h == null ? this.U : 0L;
        }
        float f5 = ((k + f4) - this.f) / min;
        float f6 = this.K1 + this.J1;
        float f7 = this.G1;
        fne fneVar = this.z1;
        float g = mq1.g(fneVar.f, fneVar.c.c, fneVar.a() * f5, f7, f6);
        float f8 = (1.0f - f3) * (((f2 - f) / 2.0f) / 2.0f);
        float f9 = f + f8;
        float f10 = f2 - f8;
        Paint paint = this.G0;
        paint.setAlpha((int) (38.0f * f3));
        Paint paint2 = this.H0;
        paint2.setAlpha((int) (f3 * 255.0f));
        RectF rectF = nm.P;
        rectF.set(g - nm.O(1.5f), f9, nm.O(1.5f) + g, f10);
        rectF.inset(-nm.O(0.66f), -nm.O(0.66f));
        canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint);
        rectF.set(g - nm.O(1.5f), f9, nm.O(1.5f) + g, f10);
        canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint2);
    }

    public final void f(Canvas canvas, Paint paint, float f, float f2, float f3, float f4, float f5) {
        if (f5 <= 0.0f) {
            return;
        }
        RectF rectF = nm.P;
        rectF.set(f3 - nm.M(10.0f), f, nm.M(10.0f) + f4, f2);
        canvas.saveLayerAlpha(0.0f, 0.0f, this.H1, this.I1, yv7.d4, 31);
        int i = (int) (255.0f * f5);
        Paint paint2 = this.D0;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint2);
        rectF.inset(nm.M(this.b1 ? 2.5f : 10.0f), nm.M(2.0f));
        boolean z = this.b1;
        Paint paint3 = this.E0;
        if (z) {
            canvas.drawRoundRect(rectF, nm.M(3.0f), nm.M(3.0f), paint3);
        } else {
            canvas.drawRect(rectF, paint3);
        }
        float M = nm.M(2.0f);
        float M2 = nm.M(10.0f);
        Paint paint4 = this.F0;
        Paint paint5 = paint != null ? paint : paint4;
        paint4.setAlpha(yv7.d4);
        paint5.setAlpha(i);
        float f6 = f + f2;
        float f7 = (f6 - M2) / 2.0f;
        float f8 = (f6 + M2) / 2.0f;
        rectF.set(rh4.y(nm.M(this.b1 ? 2.0f : 10.0f), M, 2.0f, f3), f7, du2.B(nm.M(this.b1 ? 2.0f : 10.0f), M, 2.0f, f3), f8);
        if (!this.b1) {
            canvas.drawRoundRect(rectF, nm.M(1.0f), nm.M(1.0f), paint5);
            if (paint != null && !this.b1) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, nm.M(1.0f), nm.M(1.0f), paint4);
            }
        }
        rectF.set(mq1.x(nm.M(this.b1 ? 2.5f : 10.0f), M, 2.0f, f4), f7, rh4.x(nm.M(this.b1 ? 2.5f : 10.0f), M, 2.0f, f4), f8);
        if (!this.b1) {
            canvas.drawRoundRect(rectF, nm.M(1.0f), nm.M(1.0f), paint5);
            if (paint != null) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, nm.M(1.0f), nm.M(1.0f), paint4);
            }
        }
        canvas.restore();
    }

    public final void g(Canvas canvas, one oneVar, int i, int i2, float f, int i3, float f2, Paint paint) {
        ene eneVar;
        int i4;
        ene eneVar2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i5;
        float f7;
        one oneVar2 = oneVar;
        int i6 = oneVar2.f;
        if (i6 != 0) {
            float a = this.z1.a();
            float f8 = i6;
            float f9 = f8 * a;
            int min = Math.min(oneVar2.d.size(), i2);
            if (a > 1.0f) {
                if (oneVar2.k == null && !oneVar2.l && oneVar2.i != null && oneVar2.f > 0 && oneVar2.b > 0) {
                    oneVar2.k = new ene(oneVar2.q, oneVar2.i, 0L, oneVar2.f, oneVar2.g, oneVar2.h);
                }
                eneVar = oneVar2.k;
            } else {
                eneVar = null;
            }
            int i7 = (int) this.z1.e;
            if (eneVar != null) {
                long j = oneVar2.j;
                if (j == -1) {
                    j = 0;
                }
                float f10 = oneVar2.b / i7;
                i4 = i7;
                if (eneVar.l != j || eneVar.m != f10) {
                    eneVar.a();
                    eneVar.l = j;
                    eneVar.m = f10;
                }
            } else {
                i4 = i7;
                if (a <= 1.0f && (eneVar2 = oneVar2.k) != null) {
                    eneVar2.g();
                    oneVar2.k = null;
                }
            }
            int i8 = -1;
            float f11 = Float.MAX_VALUE;
            int i9 = 0;
            int i10 = i;
            float f12 = f;
            while (i10 < min) {
                nne nneVar = (nne) oneVar2.d.get(i10);
                if (nneVar.a != null && f12 < this.H1) {
                    float f13 = f12 + f9;
                    if (f13 > 0.0f) {
                        f3 = f8;
                        paint.setAlpha((int) (nneVar.b.f(false, 1.0f) * 255.0f));
                        float height = i3 - ((int) ((nneVar.a.getHeight() - f2) / 2.0f));
                        if (a <= 1.0f) {
                            canvas.drawBitmap(nneVar.a, f12, height, paint);
                            f5 = a;
                            f4 = f9;
                            i10++;
                            f12 += f4;
                            oneVar2 = oneVar;
                            f8 = f3;
                            a = f5;
                            f9 = f4;
                            min = min;
                        } else {
                            int alpha = paint.getAlpha();
                            float min2 = Math.min(f13, this.H1);
                            f5 = a;
                            f4 = f9;
                            float max = Math.max(f12, (((float) Math.floor((-f12) / f3)) * f3) + f12);
                            while (max < min2) {
                                float f14 = max + f3;
                                boolean z = f14 > f13;
                                if (z) {
                                    canvas.save();
                                    f6 = f14;
                                    i5 = min;
                                    canvas.clipRect(max, 0.0f, f13, this.I1);
                                } else {
                                    f6 = f14;
                                    i5 = min;
                                }
                                int min3 = Math.min(i4 - 1, (int) ((Math.round((max - f12) / f3) * i4) / f5)) + (i10 * i4);
                                i9++;
                                float d = eneVar == null ? 0.0f : eneVar.d(min3);
                                if (d < 1.0f) {
                                    paint.setAlpha(alpha);
                                    f7 = d;
                                    canvas.drawBitmap(nneVar.a, max, height, paint);
                                } else {
                                    f7 = d;
                                }
                                if (f7 > 0.0f) {
                                    paint.setAlpha((int) (alpha * f7));
                                    dne dneVar = (dne) eneVar.g.get(min3);
                                    canvas.drawBitmap(dneVar == null ? null : dneVar.a, max, height, paint);
                                } else if (eneVar != null && this.z1.d && eneVar.h(min3)) {
                                    float abs = Math.abs(((f3 / 2.0f) + max) - this.k1);
                                    if (abs < f11) {
                                        f11 = abs;
                                        i8 = min3;
                                    }
                                }
                                if (z) {
                                    canvas.restore();
                                }
                                max = f6;
                                min = i5;
                            }
                            i10++;
                            f12 += f4;
                            oneVar2 = oneVar;
                            f8 = f3;
                            a = f5;
                            f9 = f4;
                            min = min;
                        }
                    }
                }
                f3 = f8;
                f5 = a;
                f4 = f9;
                i10++;
                f12 += f4;
                oneVar2 = oneVar;
                f8 = f3;
                a = f5;
                f9 = f4;
                min = min;
            }
            if (eneVar != null) {
                eneVar.i = Math.max(eneVar.i, (i9 / 2) + i9);
                if (i8 >= 0) {
                    eneVar.f(i8);
                }
            }
        }
    }

    public int getContentHeight() {
        return (int) (this.L1 + (this.h != null ? getVideoHeight() + nm.M(4.0f) : 0.0f) + (this.s.isEmpty() ? 0.0f : getCollageHeight() + nm.M(4.0f)) + (this.I ? getRoundHeight() + nm.M(4.0f) : 0.0f) + (this.R ? nm.M(4.0f) + getAudioHeight() : 0.0f) + this.L1);
    }

    public int getMaxCount() {
        return this.f0;
    }

    public long getMaxScrollDuration() {
        if (this.s.isEmpty()) {
            return Math.max(120000L, (long) (l() * 1.5f));
        }
        return 70000L;
    }

    public int getTimelineHeight() {
        return nm.Y1(this.m0.c, nm.M(28.0f) + this.L1 + this.L1, getContentHeight());
    }

    public final float h(int i) {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float f = this.K1 + this.J1;
        float f2 = this.G1;
        float f3 = (this.C1 - this.f) / min;
        fne fneVar = this.z1;
        float g = mq1.g(fneVar.f, fneVar.c.c, fneVar.a() * f3, f2, f);
        if (i != 2) {
            if (i != 3) {
                if (i != 6) {
                    if (i != 7) {
                        if (i != 10) {
                            if (i != 11) {
                                if (i != 13) {
                                    if (i != 14) {
                                        return g;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return nm.O(5.0f) + g;
        }
        return g - nm.O(5.0f);
    }

    public final boolean i(int i) {
        if (this.b1 || !this.n0) {
            return false;
        }
        return i == 2 || i == 3 || i == 6 || i == 7 || i == 10 || i == 11 || i == 13 || i == 14;
    }

    public final void j() {
        fne fneVar = this.z1;
        if (fneVar.d) {
            if (q(this.r1 ? 0 : this.l1)) {
                fneVar.b((this.C1 - this.f) / Math.min(getBaseDuration(), getMaxScrollDuration()));
            }
        }
    }

    public final void k(ViewGroup viewGroup, wie wieVar, tn0 tn0Var, kjb kjbVar) {
        int i;
        int i2 = this.p1;
        final byte b = 1;
        try {
            if (i2 == 2 && this.R) {
                hva hvaVar = new hva(getContext(), 0);
                hvaVar.b = 0.0f;
                hvaVar.c = 1.5f;
                hvaVar.c(this.c0);
                hvaVar.h = new d8f(this) { // from class: gne
                    public final /* synthetic */ qne b;

                    {
                        this.b = this;
                    }

                    @Override // d8f
                    public final void a(Object obj) {
                        byte b2 = b;
                        qne qneVar = this.b;
                        Float f = (Float) obj;
                        switch (b2) {
                            case 0:
                                qneVar.h.i = f.floatValue();
                                jne jneVar = qneVar.a;
                                if (jneVar != null) {
                                    jneVar.O(f.floatValue());
                                    break;
                                }
                                break;
                            case 1:
                                qneVar.getClass();
                                qneVar.c0 = f.floatValue();
                                jne jneVar2 = qneVar.a;
                                if (jneVar2 != null) {
                                    jneVar2.n(f.floatValue());
                                    break;
                                }
                                break;
                            default:
                                qneVar.getClass();
                                qneVar.P = f.floatValue();
                                jne jneVar3 = qneVar.a;
                                if (jneVar3 != null) {
                                    jneVar3.g(f.floatValue());
                                    break;
                                }
                                break;
                        }
                    }
                };
                long min = Math.min(getBaseDuration(), getMaxScrollDuration());
                int i3 = this.H1;
                int i4 = this.K1;
                int i5 = this.J1;
                float min2 = Math.min((i3 - i4) - i5, ((((nm.V1(this.a0, 1.0f, this.j0.c) * this.V) + (this.U - this.f)) / min) * this.G1) + i4 + i5);
                g16 I = g16.I(viewGroup, wieVar, this);
                I.q(hvaVar);
                I.o(true);
                I.b(R.drawable.msg_delete, ki6.M0(2131744173, null), new hne(this, (byte) 2), false);
                I.Y(5);
                I.l0 = true;
                I.d0((-(this.H1 - min2)) + nm.M(18.0f), this.J0.top);
                I.c0();
                I.U(tn0Var, -kjbVar.getX(), -kjbVar.getY());
                performHapticFeedback(0, 1);
            } else {
                byte b2 = 3;
                if (i2 == 1 && this.I) {
                    hva hvaVar2 = new hva(getContext(), 0);
                    hvaVar2.b = 0.0f;
                    hvaVar2.c = 1.5f;
                    hvaVar2.c(this.P);
                    final byte b3 = 2;
                    hvaVar2.h = new d8f(this) { // from class: gne
                        public final /* synthetic */ qne b;

                        {
                            this.b = this;
                        }

                        @Override // d8f
                        public final void a(Object obj) {
                            byte b22 = b3;
                            qne qneVar = this.b;
                            Float f = (Float) obj;
                            switch (b22) {
                                case 0:
                                    qneVar.h.i = f.floatValue();
                                    jne jneVar = qneVar.a;
                                    if (jneVar != null) {
                                        jneVar.O(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    qneVar.getClass();
                                    qneVar.c0 = f.floatValue();
                                    jne jneVar2 = qneVar.a;
                                    if (jneVar2 != null) {
                                        jneVar2.n(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    qneVar.getClass();
                                    qneVar.P = f.floatValue();
                                    jne jneVar3 = qneVar.a;
                                    if (jneVar3 != null) {
                                        jneVar3.g(f.floatValue());
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    long min3 = Math.min(getBaseDuration(), getMaxScrollDuration());
                    int i6 = this.H1;
                    int i7 = this.K1;
                    int i8 = this.J1;
                    float min4 = Math.min((i6 - i7) - i8, ((((nm.V1(this.O, 1.0f, this.h0.c) * this.L) + (this.M - this.f)) / min3) * this.G1) + i7 + i8);
                    g16 I2 = g16.I(viewGroup, wieVar, this);
                    I2.q(hvaVar2);
                    I2.o(true);
                    I2.b(R.drawable.msg_delete, ki6.M0(2131743937, null), new hne(this, b2), false);
                    I2.Y(5);
                    I2.l0 = true;
                    I2.d0((-(this.H1 - min4)) + nm.M(18.0f), this.B0.top);
                    I2.c0();
                    I2.U(tn0Var, -kjbVar.getX(), -kjbVar.getY());
                    performHapticFeedback(0, 1);
                } else if (i2 == 0 && this.h != null) {
                    final byte b4 = 0;
                    hva hvaVar3 = new hva(getContext(), 0);
                    hvaVar3.b = 0.0f;
                    hvaVar3.c = 1.5f;
                    hvaVar3.c(this.h.i);
                    hvaVar3.h = new d8f(this) { // from class: gne
                        public final /* synthetic */ qne b;

                        {
                            this.b = this;
                        }

                        @Override // d8f
                        public final void a(Object obj) {
                            byte b22 = b4;
                            qne qneVar = this.b;
                            Float f = (Float) obj;
                            switch (b22) {
                                case 0:
                                    qneVar.h.i = f.floatValue();
                                    jne jneVar = qneVar.a;
                                    if (jneVar != null) {
                                        jneVar.O(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    qneVar.getClass();
                                    qneVar.c0 = f.floatValue();
                                    jne jneVar2 = qneVar.a;
                                    if (jneVar2 != null) {
                                        jneVar2.n(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    qneVar.getClass();
                                    qneVar.P = f.floatValue();
                                    jne jneVar3 = qneVar.a;
                                    if (jneVar3 != null) {
                                        jneVar3.g(f.floatValue());
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    g16 I3 = g16.I(viewGroup, wieVar, this);
                    I3.q(hvaVar3);
                    I3.Y(5);
                    I3.l0 = true;
                    I3.d0(nm.M(18.0f), this.x0.top);
                    I3.c0();
                    I3.U(tn0Var, -kjbVar.getX(), -kjbVar.getY());
                    performHapticFeedback(0, 1);
                } else {
                    if (i2 != 3 || (i = this.q1) < 0) {
                        return;
                    }
                    ArrayList arrayList = this.s;
                    if (i >= arrayList.size()) {
                        return;
                    }
                    kne kneVar = (kne) arrayList.get(this.q1);
                    hva hvaVar4 = new hva(getContext(), 0);
                    hvaVar4.b = 0.0f;
                    hvaVar4.c = 1.5f;
                    hvaVar4.c(kneVar.i);
                    hvaVar4.h = new jl9(this, kneVar, (byte) 27);
                    g16 I4 = g16.I(viewGroup, wieVar, this);
                    I4.q(hvaVar4);
                    I4.Y(5);
                    I4.l0 = true;
                    I4.d0(nm.M(18.0f), kneVar.j.top);
                    I4.c0();
                    I4.U(tn0Var, -kjbVar.getX(), -kjbVar.getY());
                    performHapticFeedback(0, 1);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final long l() {
        return this.f0 * 59000;
    }

    public final long m() {
        return (long) Math.max(1000.0f, Math.min(getBaseDuration(), 59000L) * 0.15f);
    }

    public final void n(float f) {
        float f2;
        float f3;
        float f4;
        long j;
        long j2;
        long j3;
        long j4;
        long k;
        long k2;
        kne kneVar = this.h;
        if (kneVar == null && !this.I) {
            long j5 = this.U;
            long k3 = Utilities.k(j5 + ((long) f), 0L, -(this.V - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.U = k3;
            float f5 = k3 - j5;
            this.W = Utilities.i(this.W - (f5 / this.V), 1.0f, 0.0f);
            this.a0 = Utilities.i(this.a0 - (f5 / this.V), 1.0f, 0.0f);
            jne jneVar = this.a;
            if (jneVar != null) {
                jneVar.c0(this.W);
                this.a.Z(this.a0);
            }
        } else if (this.T) {
            if (kneVar != null) {
                float f6 = kneVar.g;
                long j6 = kneVar.e;
                f2 = j6 * f6;
                float f7 = kneVar.h;
                f3 = j6 * f7;
                f4 = (f7 - f6) * j6;
            } else {
                float f8 = this.N;
                long j7 = this.L;
                f2 = f8 * j7;
                float f9 = this.O;
                f3 = j7 * f9;
                f4 = j7 * (f9 - f8);
            }
            float f10 = this.a0;
            float f11 = this.V;
            long j8 = (long) (f3 - (f10 * f11));
            float f12 = this.W;
            long j9 = (long) (f2 - (f12 * f11));
            float min = Math.min(f10 - f12, f4 / f11);
            long j10 = this.U;
            long j11 = (long) f;
            long j12 = j10 + j11;
            if (j12 > j8) {
                float i = Utilities.i(((f3 - j10) - j11) / this.V, 1.0f, min);
                this.a0 = i;
                float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                this.W = i2;
                float f13 = this.a0;
                float f14 = this.V;
                long j13 = (long) (f3 - (f13 * f14));
                long j14 = (long) (f2 - (i2 * f14));
                if (j13 < j14) {
                    j4 = j14;
                    j3 = j13;
                } else {
                    j3 = j14;
                    j4 = j13;
                }
                this.U = Utilities.k(this.U + j11, j4, j3);
                jne jneVar2 = this.a;
                if (jneVar2 != null) {
                    jneVar2.c0(this.W);
                    this.a.Z(this.a0);
                }
            } else if (j12 < j9) {
                float i3 = Utilities.i(((f2 - j10) - j11) / this.V, 1.0f - min, 0.0f);
                this.W = i3;
                float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                this.a0 = i4;
                float f15 = this.V;
                long j15 = (long) (f3 - (i4 * f15));
                long j16 = (long) (f2 - (this.W * f15));
                if (j15 < j16) {
                    j2 = j16;
                    j = j15;
                } else {
                    j = j16;
                    j2 = j15;
                }
                this.U = Utilities.k(this.U + j11, j2, j);
                jne jneVar3 = this.a;
                if (jneVar3 != null) {
                    jneVar3.c0(this.W);
                    this.a.Z(this.a0);
                }
            } else {
                this.U = j12;
            }
        } else {
            long j17 = this.U + ((long) f);
            float baseDuration = getBaseDuration();
            float f16 = this.V;
            this.U = Utilities.k(j17, (long) (baseDuration - (this.a0 * f16)), (long) ((-this.W) * f16));
        }
        invalidate();
        jne jneVar4 = this.a;
        if (jneVar4 != null) {
            jneVar4.s0(this.U + ((long) (this.W * this.V)));
        }
        if (!this.s1) {
            jne jneVar5 = this.a;
            if (jneVar5 != null) {
                jneVar5.H(true);
                kne kneVar2 = this.h;
                if (kneVar2 != null) {
                    long j18 = this.U + ((long) (this.W * this.V));
                    float f17 = kneVar2.h;
                    float f18 = kneVar2.e;
                    k2 = Utilities.k(j18, (long) (f17 * f18), (long) (kneVar2.g * f18));
                } else if (this.I) {
                    long j19 = this.U + ((long) (this.W * this.V));
                    float f19 = this.O;
                    float f20 = this.L;
                    k2 = Utilities.k(j19, (long) (f19 * f20), (long) (this.N * f20));
                } else {
                    float f21 = this.W;
                    long j20 = this.V;
                    k2 = Utilities.k((long) (f21 * j20), j20, 0L);
                }
                if (this.h != null && Math.abs(this.e - k2) > 400) {
                    this.g1 = this.e;
                    this.f1.f(true, 1.0f);
                }
                jne jneVar6 = this.a;
                this.e = k2;
                jneVar6.r(k2, false);
                return;
            }
            if (!this.x1) {
                return;
            }
        }
        kne kneVar3 = this.h;
        if (kneVar3 != null) {
            long j21 = this.U + ((long) (this.W * this.V));
            float f22 = kneVar3.h;
            float f23 = kneVar3.e;
            k = Utilities.k(j21, (long) (f22 * f23), (long) (kneVar3.g * f23));
            this.e = k;
        } else if (!this.I || kneVar3 == null) {
            float f24 = this.W;
            long j22 = this.V;
            k = Utilities.k((long) (f24 * j22), j22, 0L);
            this.e = k;
        } else {
            long j23 = this.U + ((long) (this.W * this.V));
            float f25 = this.O;
            float f26 = kneVar3.e;
            k = Utilities.k(j23, (long) (f25 * f26), (long) (this.N * f26));
            this.e = k;
        }
        jne jneVar7 = this.a;
        if (jneVar7 != null) {
            jneVar7.r(k, false);
        }
    }

    public final void o(kne kneVar, float f) {
        long k;
        long k2;
        long j;
        long j2;
        long j3;
        long j4;
        if (kneVar != null) {
            kne kneVar2 = this.w;
            if (kneVar2 != kneVar && kneVar2 != null) {
                if (this.n == this.s.indexOf(kneVar)) {
                    kne kneVar3 = this.w;
                    float f2 = kneVar3.e;
                    float f3 = kneVar.h;
                    float f4 = kneVar.e;
                    long j5 = (long) ((f2 * 1.0f) - (f3 * f4));
                    float f5 = kneVar.g;
                    long j6 = (long) ((f2 * 0.0f) - (f5 * f4));
                    float min = Math.min(f3 - f5, ((kneVar3.h - kneVar3.g) * f2) / f4);
                    long j7 = kneVar.f;
                    long j8 = (long) f;
                    long j9 = j7 + j8;
                    if (j9 > j5) {
                        float i = Utilities.i((((this.w.h * r2.e) - j7) - j8) / kneVar.e, 1.0f, min);
                        kneVar.h = i;
                        float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                        kneVar.g = i2;
                        kne kneVar4 = this.w;
                        float f6 = kneVar4.h;
                        float f7 = kneVar4.e;
                        float f8 = kneVar.h;
                        float f9 = kneVar.e;
                        long j10 = (long) ((f6 * f7) - (f8 * f9));
                        long j11 = (long) ((kneVar4.g * f7) - (i2 * f9));
                        if (j10 < j11) {
                            j4 = j11;
                            j3 = j10;
                        } else {
                            j3 = j11;
                            j4 = j10;
                        }
                        kneVar.f = Utilities.k(kneVar.f + j8, j4, j3);
                        jne jneVar = this.a;
                        if (jneVar != null) {
                            jneVar.Y(kneVar.g, kneVar.a);
                            this.a.d0(kneVar.h, kneVar.a);
                        }
                    } else if (j9 < j6) {
                        float i3 = Utilities.i((((this.w.g * r2.e) - j7) - j8) / kneVar.e, 1.0f - min, 0.0f);
                        kneVar.g = i3;
                        float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                        kneVar.h = i4;
                        kne kneVar5 = this.w;
                        float f10 = kneVar5.h;
                        float f11 = kneVar5.e;
                        float f12 = kneVar.e;
                        long j12 = (long) ((f10 * f11) - (i4 * f12));
                        long j13 = (long) ((kneVar5.g * f11) - (kneVar.g * f12));
                        if (j12 < j13) {
                            j2 = j13;
                            j = j12;
                        } else {
                            j = j13;
                            j2 = j12;
                        }
                        kneVar.f = Utilities.k(kneVar.f + j8, j2, j);
                        jne jneVar2 = this.a;
                        if (jneVar2 != null) {
                            jneVar2.Y(kneVar.g, kneVar.a);
                            this.a.d0(kneVar.h, kneVar.a);
                        }
                    } else {
                        kneVar.f = j9;
                    }
                } else {
                    long j14 = kneVar.f + ((long) f);
                    float baseDuration = getBaseDuration();
                    float f13 = kneVar.e;
                    kneVar.f = Utilities.k(j14, (long) (baseDuration - (kneVar.h * f13)), (long) ((-kneVar.g) * f13));
                }
            }
            invalidate();
            jne jneVar3 = this.a;
            if (jneVar3 != null) {
                jneVar3.m0(kneVar.a, kneVar.f);
            }
            if (!this.s1) {
                jne jneVar4 = this.a;
                if (jneVar4 != null) {
                    jneVar4.H(true);
                    kne kneVar6 = this.w;
                    if (kneVar6 == kneVar || kneVar6 == null) {
                        float f14 = kneVar.g;
                        long j15 = kneVar.e;
                        k2 = Utilities.k((long) (f14 * j15), j15, 0L);
                    } else {
                        long j16 = kneVar.f + ((long) (kneVar.g * kneVar.e));
                        float f15 = kneVar6.h;
                        float f16 = kneVar6.e;
                        k2 = Utilities.k(j16, (long) (f15 * f16), (long) (kneVar6.g * f16));
                    }
                    kne kneVar7 = this.w;
                    if (kneVar7 != kneVar && kneVar7 != null && Math.abs(this.e - k2) > 400) {
                        this.g1 = this.e;
                        this.f1.f(true, 1.0f);
                    }
                    jne jneVar5 = this.a;
                    this.e = k2;
                    jneVar5.r(k2, false);
                    return;
                }
                if (!this.x1) {
                    return;
                }
            }
            kne kneVar8 = this.w;
            if (kneVar8 == kneVar || kneVar8 == null) {
                float f17 = kneVar.g;
                long j17 = kneVar.e;
                k = Utilities.k((long) (f17 * j17), j17, 0L);
                this.e = k;
            } else {
                long j18 = kneVar.f + ((long) (kneVar.g * kneVar.e));
                float f18 = kneVar8.h;
                float f19 = kneVar8.e;
                k = Utilities.k(j18, (long) (f18 * f19), (long) (kneVar8.g * f19));
                this.e = k;
            }
            jne jneVar6 = this.a;
            if (jneVar6 != null) {
                jneVar6.r(k, false);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.P0.setTextSize(nm.M(12.0f));
        this.T0.setTextSize(nm.M(12.0f));
        int M = nm.M(12.0f);
        this.K1 = M;
        int M2 = nm.M(5.0f);
        this.L1 = M2;
        setPadding(M, M2, nm.M(12.0f), nm.M(5.0f));
        int size = View.MeasureSpec.getSize(i);
        this.H1 = size;
        int M3 = nm.M(388.0f);
        this.I1 = M3;
        setMeasuredDimension(size, M3);
        int M4 = nm.M(10.0f);
        this.J1 = M4;
        this.G1 = (this.H1 - (M4 << 1)) - (this.K1 << 1);
        kne kneVar = this.h;
        if (kneVar != null && kneVar.d != null && kneVar.c == null) {
            kneVar.a(false);
        }
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                kne kneVar2 = (kne) obj;
                if (kneVar2.d != null && kneVar2.c == null) {
                    kneVar2.a(false);
                    kneVar2.b();
                }
            }
        }
        if (this.S == null || this.e0 != null) {
            return;
        }
        v();
    }

    /* JADX WARN: Removed duplicated region for block: B:260:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x06d5  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        vx9 vx9Var;
        VelocityTracker velocityTracker;
        jne jneVar;
        VelocityTracker velocityTracker2;
        long j;
        long j2;
        VelocityTracker velocityTracker3;
        long j3;
        long j4;
        VelocityTracker velocityTracker4;
        VelocityTracker velocityTracker5;
        Runnable runnable;
        VelocityTracker velocityTracker6;
        float f;
        kne kneVar = this.h;
        ArrayList arrayList = this.s;
        if (kneVar != null || !arrayList.isEmpty() || this.R || this.I) {
            float timelineHeight = this.I1 - getTimelineHeight();
            if (motionEvent.getAction() != 0 || motionEvent.getY() >= timelineHeight) {
                long currentTimeMillis = System.currentTimeMillis();
                int action = motionEvent.getAction();
                h3a h3aVar = this.a1;
                rse rseVar = this.B1;
                hne hneVar = this.A1;
                n4b n4bVar = this.c1;
                fne fneVar = this.z1;
                if (action == 0) {
                    vx9 vx9Var2 = this.h1;
                    if (vx9Var2 != null) {
                        nm.r(vx9Var2);
                        this.h1 = null;
                    }
                    h3aVar.a();
                    fneVar.d = false;
                    if (fneVar.j) {
                        fneVar.j = false;
                        fneVar.a.removeCallbacks(fneVar.r);
                    }
                    fneVar.c.f(true, 0.0f);
                    this.o1 = -1;
                    this.l1 = d(motionEvent, false);
                    this.p1 = -1;
                    this.q1 = -1;
                    int i = this.I1 - this.L1;
                    if (!this.n0) {
                        if (this.s0.contains(motionEvent.getX(), motionEvent.getY())) {
                            this.p1 = 10;
                            this.l1 = -1;
                        }
                    }
                    float f2 = 2.0f;
                    if (this.p1 == -1 && this.h != null) {
                        float f3 = i;
                        if (motionEvent.getY() < f3 && motionEvent.getY() > (f3 - getVideoHeight()) - nm.M(2.0f)) {
                            this.p1 = 0;
                        }
                        i = (int) (f3 - (getVideoHeight() + nm.M(4.0f)));
                    }
                    if (this.p1 == -1 && !arrayList.isEmpty()) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            float Y1 = nm.Y1(((kne) arrayList.get(i2)).k.c, nm.M(28.0f), nm.M(38.0f));
                            float f4 = i;
                            if (motionEvent.getY() < f4) {
                                f = f2;
                                if (motionEvent.getY() > (f4 - Y1) - nm.M(f)) {
                                    this.p1 = 3;
                                    this.q1 = i2;
                                    break;
                                }
                            } else {
                                f = f2;
                            }
                            i = (int) (f4 - (Y1 + nm.M(4.0f)));
                            i2++;
                            f2 = f;
                        }
                    }
                    f = f2;
                    if (this.p1 == -1 && this.I) {
                        float f5 = i;
                        if (motionEvent.getY() < f5 && motionEvent.getY() > (f5 - getRoundHeight()) - nm.M(f)) {
                            this.p1 = 1;
                        }
                        i = (int) (f5 - (getRoundHeight() + nm.M(4.0f)));
                    }
                    if (this.p1 == -1 && this.R) {
                        float f6 = i;
                        if (motionEvent.getY() < f6 && motionEvent.getY() > (f6 - getAudioHeight()) - nm.M(f)) {
                            this.p1 = 2;
                        }
                        getAudioHeight();
                        Typeface typeface = nm.a;
                    }
                    this.j1 = System.currentTimeMillis();
                    int i3 = this.l1;
                    this.r1 = i3 == 0 || i3 == -1 || i3 == 1;
                    this.u1 = false;
                    if (i3 == 1 || i3 == 5 || i3 == 8) {
                        this.v1 = VelocityTracker.obtain();
                    } else {
                        VelocityTracker velocityTracker7 = this.v1;
                        if (velocityTracker7 != null) {
                            velocityTracker7.recycle();
                            this.v1 = null;
                        }
                    }
                    this.t1 = 1.0f;
                    this.s1 = false;
                    float x = motionEvent.getX();
                    this.k1 = x;
                    this.y1 = x;
                    nm.r(n4bVar);
                    nm.r(hneVar);
                    rseVar.c();
                    this.m1 = -1;
                    if (this.l1 == 0) {
                        int i4 = this.o1;
                        this.m1 = d(motionEvent, true);
                        this.n1 = this.o1;
                        this.o1 = i4;
                    }
                    if (i(this.l1) || i(this.m1)) {
                        nm.i3(hneVar, ViewConfiguration.getLongPressTimeout());
                    } else if (!this.b1) {
                        nm.i3(n4bVar, ViewConfiguration.getLongPressTimeout());
                    }
                } else if (motionEvent.getAction() == 2) {
                    float x2 = motionEvent.getX() - this.k1;
                    if (!fneVar.d && Math.abs(motionEvent.getX() - this.y1) > nm.e) {
                        nm.r(hneVar);
                    }
                    if (this.n0 && (this.s1 || fneVar.d || Math.abs(x2) > nm.e)) {
                        b(motionEvent.getX(), x2 / fneVar.a(), currentTimeMillis - this.i1 < 350);
                        this.k1 = motionEvent.getX();
                        j();
                        boolean z2 = x2 != 0.0f;
                        if (fneVar.d && q(this.l1)) {
                            fneVar.d(this.D1, z2);
                        }
                        y();
                    }
                    if (fneVar.d) {
                        fneVar.f(motionEvent.getX(), this.K1 + this.J1, this.G1);
                    }
                    if (this.s1) {
                        nm.r(n4bVar);
                    }
                    int i5 = this.l1;
                    if ((i5 == 1 || i5 == 5 || i5 == 8) && (velocityTracker6 = this.v1) != null) {
                        velocityTracker6.addMovement(motionEvent);
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    nm.r(n4bVar);
                    nm.r(hneVar);
                    if (motionEvent.getAction() == 1 && !fneVar.d && this.s1 && i(this.l1) && !gj7.g1().getBoolean("timelinePrecisionTipShown", false) && q(this.l1)) {
                        fne.c();
                        rseVar.j(h(this.l1), ((this.I1 - getContentHeight()) + this.L1) - nm.O(4.0f), ki6.M0(2131743585, null));
                    }
                    View view = fneVar.a;
                    if (fneVar.d) {
                        fneVar.d = false;
                        if (fneVar.j) {
                            fneVar.j = false;
                            view.removeCallbacks(fneVar.r);
                        }
                        view.invalidate();
                    }
                    rseVar.b();
                    h3aVar.a();
                    if (motionEvent.getAction() == 1) {
                        if ((System.currentTimeMillis() - this.j1 > ViewConfiguration.getTapTimeout() || this.s1) && this.n0) {
                            int i6 = this.l1;
                            if (i6 == 16 && (velocityTracker5 = this.v1) != null) {
                                velocityTracker5.computeCurrentVelocity(1000);
                                int xVelocity = (int) this.v1.getXVelocity();
                                this.w1 = true;
                                if (this.h != null && Math.abs(xVelocity) > nm.M(100.0f)) {
                                    long min = Math.min(this.h.e, getMaxScrollDuration());
                                    int i7 = this.K1;
                                    float f7 = i7;
                                    float f8 = this.f;
                                    float f9 = min;
                                    float f10 = this.G1;
                                    int i8 = (int) (((f8 / f9) * f10) + f7);
                                    int B = (int) h50.B(this.h.e - min, f9, f10, f7);
                                    this.x1 = true;
                                    this.E1 = i8;
                                    this.a1.c(i8, 0, -xVelocity, 0, i7, B, 0, 0);
                                    z = false;
                                }
                            } else if (i6 == 1 && (velocityTracker4 = this.v1) != null) {
                                velocityTracker4.computeCurrentVelocity(1000);
                                int xVelocity2 = (int) this.v1.getXVelocity();
                                this.w1 = true;
                                if (this.h != null && Math.abs(xVelocity2) > nm.M(100.0f)) {
                                    long min2 = Math.min(this.h.e, getMaxScrollDuration());
                                    int i9 = this.K1;
                                    float f11 = i9;
                                    float f12 = this.f;
                                    float f13 = min2;
                                    float f14 = this.G1;
                                    int i10 = (int) (((f12 / f13) * f14) + f11);
                                    int B2 = (int) h50.B(this.h.e - min2, f13, f14, f11);
                                    this.x1 = true;
                                    this.E1 = i10;
                                    this.a1.c(i10, 0, -xVelocity2, 0, i9, B2, 0, 0);
                                    z = false;
                                }
                            } else if ((i6 == 5 || (i6 == 8 && !this.s1)) && this.T && (velocityTracker2 = this.v1) != null) {
                                velocityTracker2.computeCurrentVelocity(this.h == null ? 1500 : 1000);
                                int xVelocity3 = (int) this.v1.getXVelocity();
                                this.w1 = false;
                                if (Math.abs(xVelocity3) > nm.M(100.0f)) {
                                    float min3 = Math.min(getBaseDuration(), getMaxScrollDuration());
                                    int i11 = (int) (((this.U / min3) * this.G1) + this.K1 + this.J1);
                                    kne kneVar2 = this.h;
                                    if (kneVar2 != null) {
                                        float f15 = kneVar2.h;
                                        float f16 = kneVar2.e;
                                        j2 = (long) ((f15 * f16) - 0.0f);
                                        j = (long) ((kneVar2.g * f16) - this.V);
                                    } else if (this.I) {
                                        float f17 = this.O;
                                        float f18 = this.L;
                                        j = (long) ((this.N * f18) - this.V);
                                        j2 = (long) ((f17 * f18) - 0.0f);
                                    } else {
                                        j = -(this.V - Math.min(getBaseDuration(), getMaxScrollDuration()));
                                        j2 = 0;
                                    }
                                    this.x1 = true;
                                    this.E1 = i11;
                                    float f19 = this.K1 + this.J1;
                                    float f20 = this.G1;
                                    this.a1.c(i11, 0, xVelocity3, 0, (int) (((j / min3) * f20) + f19), (int) h50.B(j2, min3, f20, f19), 0, 0);
                                    z = false;
                                }
                            } else if ((i6 == 9 || (i6 == 12 && !this.s1)) && this.K && (velocityTracker3 = this.v1) != null) {
                                velocityTracker3.computeCurrentVelocity(this.h == null ? 1500 : 1000);
                                int xVelocity4 = (int) this.v1.getXVelocity();
                                this.w1 = false;
                                if (Math.abs(xVelocity4) > nm.M(100.0f)) {
                                    float min4 = Math.min(getBaseDuration(), getMaxScrollDuration());
                                    int i12 = (int) (((this.M / min4) * this.G1) + this.K1 + this.J1);
                                    kne kneVar3 = this.h;
                                    if (kneVar3 != null) {
                                        float f21 = kneVar3.h;
                                        float f22 = kneVar3.e;
                                        j4 = (long) ((f21 * f22) - 0.0f);
                                        j3 = (long) ((kneVar3.g * f22) - this.L);
                                    } else {
                                        j3 = -(this.L - Math.min(getBaseDuration(), getMaxScrollDuration()));
                                        j4 = 0;
                                    }
                                    this.x1 = true;
                                    this.E1 = i12;
                                    float f23 = this.K1 + this.J1;
                                    float f24 = this.G1;
                                    this.a1.c(i12, 0, xVelocity4, 0, (int) (((j3 / min4) * f24) + f23), (int) h50.B(j4, min4, f24, f23), 0, 0);
                                    z = false;
                                }
                            }
                            vx9Var = this.h1;
                            if (vx9Var != null) {
                                nm.r(vx9Var);
                                this.h1 = null;
                            }
                            if (this.s1 && z && (jneVar = this.a) != null) {
                                jneVar.H(false);
                            }
                            this.t1 = 1.0f;
                            this.s1 = false;
                            this.r1 = false;
                            this.j1 = -1L;
                            this.l1 = -1;
                            velocityTracker = this.v1;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                this.v1 = null;
                            }
                        } else if (this.n0) {
                            if (!this.b1 || this.h == null) {
                                int i13 = this.p1;
                                if (i13 == 3) {
                                    int i14 = (this.T || this.K) ? -1 : this.n;
                                    int i15 = this.q1;
                                    if (i14 != i15) {
                                        this.T = false;
                                        this.K = false;
                                        this.n = i15;
                                        if (this.a != null && i15 >= 0 && i15 < arrayList.size()) {
                                            this.a.d(((kne) arrayList.get(this.q1)).a);
                                        }
                                        invalidate();
                                    }
                                }
                                if (i13 == 2 && !this.T) {
                                    this.T = true;
                                    this.K = false;
                                    jne jneVar2 = this.a;
                                    if (jneVar2 != null) {
                                        jneVar2.X(false);
                                    }
                                    invalidate();
                                } else if (i13 == 1 && !this.K) {
                                    this.T = false;
                                    this.K = true;
                                    jne jneVar3 = this.a;
                                    if (jneVar3 != null) {
                                        jneVar3.X(true);
                                    }
                                    invalidate();
                                } else if (i13 != 2 && this.T) {
                                    this.T = false;
                                    this.K = false;
                                    jne jneVar4 = this.a;
                                    if (jneVar4 != null) {
                                        jneVar4.X(false);
                                    }
                                    invalidate();
                                } else if (i13 == 1 || !this.K) {
                                    long j5 = this.e;
                                    if (s(false, motionEvent.getX()) && Math.abs(this.e - j5) > 400) {
                                        this.g1 = j5;
                                        this.f1.f(true, 1.0f);
                                        invalidate();
                                    }
                                } else {
                                    this.T = false;
                                    this.K = false;
                                    jne jneVar5 = this.a;
                                    if (jneVar5 != null) {
                                        jneVar5.X(false);
                                    }
                                    invalidate();
                                }
                            } else {
                                long i16 = (long) Utilities.i(((((motionEvent.getX() - this.K1) - this.J1) / this.G1) * Math.min(getBaseDuration(), getMaxScrollDuration())) + this.f, getBaseDuration(), 0.0f);
                                kne kneVar4 = this.h;
                                float f25 = kneVar4.h - kneVar4.g;
                                kneVar4.g = (1.0f - f25) * (i16 / getBaseDuration());
                                kne kneVar5 = this.h;
                                float f26 = kneVar5.g;
                                kneVar5.h = f25 + f26;
                                jne jneVar6 = this.a;
                                if (jneVar6 != null) {
                                    jneVar6.z(true, f26);
                                    this.a.f0(this.h.h);
                                }
                                invalidate();
                            }
                        } else if (this.p1 == 10 && (runnable = this.b) != null) {
                            runnable.run();
                        }
                    }
                    z = true;
                    vx9Var = this.h1;
                    if (vx9Var != null) {
                    }
                    if (this.s1) {
                        jneVar.H(false);
                    }
                    this.t1 = 1.0f;
                    this.s1 = false;
                    this.r1 = false;
                    this.j1 = -1L;
                    this.l1 = -1;
                    velocityTracker = this.v1;
                    if (velocityTracker != null) {
                    }
                }
                this.i1 = System.currentTimeMillis();
                return true;
            }
        }
        return false;
    }

    public final void p() {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        kne kneVar = this.h;
        float f = (kneVar.h + kneVar.g) / 2.0f;
        long j = kneVar.e;
        this.f = Utilities.k((long) ((f * j) - (min / 2.0f)), j - min, 0L);
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q(int i) {
        kne kneVar;
        float f;
        float f2;
        float f3;
        if (i == 0) {
            if (this.b1 || !this.n0) {
                return false;
            }
        } else if (!i(i)) {
            return false;
        }
        int i2 = this.o1;
        if (i2 >= 0) {
            ArrayList arrayList = this.s;
            if (i2 < arrayList.size()) {
                kneVar = (kne) arrayList.get(this.o1);
                if (i != 0) {
                    long k = Utilities.k(this.e, getBaseDuration(), 0L);
                    this.D1 = k;
                    float f4 = k;
                    kne kneVar2 = this.w;
                    if (kneVar2 != null) {
                        f = (kneVar2.g * kneVar2.e) + kneVar2.f;
                    } else {
                        f = this.h == null ? this.U : 0L;
                    }
                    this.C1 = f4 + f;
                    return true;
                }
                if (i == 2 || i == 3) {
                    kne kneVar3 = this.h;
                    if (kneVar3 == null) {
                        return false;
                    }
                    float f5 = (i == 2 ? kneVar3.g : kneVar3.h) * kneVar3.e;
                    this.C1 = f5;
                    this.D1 = (long) f5;
                    return true;
                }
                if (i == 6) {
                    f2 = this.W;
                } else {
                    if (i != 7) {
                        if (i == 10) {
                            f3 = this.N;
                        } else {
                            if (i != 11) {
                                if ((i != 13 && i != 14) || kneVar == null) {
                                    return false;
                                }
                                this.D1 = (long) ((i == 13 ? kneVar.g : kneVar.h) * kneVar.e);
                                this.C1 = kneVar.f + r2;
                                return true;
                            }
                            f3 = this.O;
                        }
                        this.D1 = (long) (f3 * this.L);
                        this.C1 = this.M + r2;
                        return true;
                    }
                    f2 = this.a0;
                }
                this.D1 = (long) (f2 * this.V);
                this.C1 = this.U + r2;
                return true;
            }
        }
        kneVar = null;
        if (i != 0) {
        }
    }

    public final void r(boolean z) {
        if (z && this.I) {
            this.K = true;
            this.T = false;
        } else {
            this.K = false;
            this.T = this.R && this.h == null;
        }
        invalidate();
    }

    public final boolean s(boolean z, float f) {
        kne kneVar = this.h;
        ArrayList arrayList = this.s;
        if (kneVar == null && !this.R && arrayList.isEmpty()) {
            return false;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        fne fneVar = this.z1;
        float a = ((((f - this.K1) - this.J1) / this.G1) - (fneVar.f * fneVar.c.c)) / fneVar.a();
        kne kneVar2 = this.w;
        long j = kneVar2 != null ? (long) ((kneVar2.g * kneVar2.e) + kneVar2.f) : 0L;
        float f2 = a * min;
        if (kneVar2 == null) {
            j = this.h == null ? this.U : 0L;
        }
        long i = (long) Utilities.i((f2 - j) + this.f, getBaseDuration(), 0.0f);
        kne kneVar3 = this.h;
        if (kneVar3 != null) {
            float f3 = i / kneVar3.e;
            if (f3 < kneVar3.g || f3 > kneVar3.h) {
                return false;
            }
        }
        kne kneVar4 = this.w;
        if (kneVar4 != null && (i < 0 || i >= ((long) ((kneVar4.h - kneVar4.g) * kneVar4.e)))) {
            return false;
        }
        if (this.R && kneVar3 == null && arrayList.isEmpty()) {
            float f4 = i / this.V;
            if (f4 < this.W || f4 > this.a0) {
                return false;
            }
        }
        this.e = i;
        invalidate();
        jne jneVar = this.a;
        if (jneVar != null) {
            jneVar.r(i, z);
        }
        vx9 vx9Var = this.h1;
        if (vx9Var != null) {
            nm.r(vx9Var);
            this.h1 = null;
        }
        if (!z) {
            return true;
        }
        vx9 vx9Var2 = new vx9(this, i, (byte) 10);
        this.h1 = vx9Var2;
        nm.i3(vx9Var2, 150L);
        return true;
    }

    public void setCollage(ArrayList<kgb> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        one oneVar;
        int i = 0;
        while (true) {
            arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            kne kneVar = (kne) arrayList2.get(i);
            if (kneVar != null && (oneVar = kneVar.c) != null) {
                oneVar.a();
            }
            i++;
        }
        arrayList2.clear();
        int i2 = 0;
        while (true) {
            arrayList3 = this.r;
            if (i2 >= arrayList3.size()) {
                break;
            }
            ine ineVar = (ine) arrayList3.get(i2);
            if (ineVar != null) {
                ineVar.a();
            }
            i2++;
        }
        arrayList3.clear();
        this.l0.f(true, 1.0f);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(null);
                kgb kgbVar = arrayList.get(i3);
                if (kgbVar.K) {
                    kne kneVar2 = new kne(this);
                    kneVar2.a = i3;
                    kneVar2.b = false;
                    kneVar2.d = kgbVar.L.getAbsolutePath();
                    kneVar2.e = kgbVar.h0;
                    kneVar2.f = kgbVar.X;
                    kneVar2.i = kgbVar.P;
                    kneVar2.g = kgbVar.V;
                    kneVar2.h = kgbVar.W;
                    kneVar2.a(false);
                    kneVar2.b();
                    arrayList2.add(kneVar2);
                }
            }
        }
        w();
        this.n = 0;
    }

    public void setDelegate(jne jneVar) {
        this.a = jneVar;
    }

    public void setMaxCount(int i) {
        this.f0 = i;
    }

    public void setOnHeightChange(Runnable runnable) {
        this.d = runnable;
    }

    public void setOnTimelineClick(Runnable runnable) {
        this.b = runnable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
    
        if ((r4 + 240) >= (r7 * r9.a0)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0067, code lost:
    
        if ((r4 + 240) >= (r6 * r9.a0)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r4 + 240) >= (r7 * r0.h)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0069, code lost:
    
        r9.g1 = -1;
        r9.f1.f(true, 1.0f);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setProgress(long j) {
        kne kneVar = this.h;
        if (kneVar != null) {
            if (j < this.e) {
                float f = j;
                float f2 = kneVar.e;
                if (f <= (kneVar.g * f2) + 240.0f) {
                }
            }
        }
        if (this.R && !this.I && kneVar == null) {
            if (j < this.e) {
                float f3 = j;
                float f4 = this.V;
                if (f3 <= (this.W * f4) + 240.0f) {
                }
            }
        }
        if (this.I && kneVar == null) {
            if (j < this.e) {
                float f5 = j;
                float f6 = this.L;
                if (f5 <= (this.W * f6) + 240.0f) {
                }
            }
        }
        this.e = j;
        invalidate();
    }

    public void setRoundNull(boolean z) {
        t(null, 0L, 0L, 0.0f, 0.0f, 0.0f, z);
    }

    public void setTimeHintContainer(ViewGroup viewGroup) {
        this.B1.h(viewGroup);
    }

    public void setVideoLeft(float f) {
        kne kneVar = this.h;
        if (kneVar == null) {
            return;
        }
        kneVar.g = f;
        invalidate();
    }

    public void setVideoRight(float f) {
        kne kneVar = this.h;
        if (kneVar == null) {
            return;
        }
        kneVar.h = f;
        invalidate();
    }

    public final void t(String str, long j, long j2, float f, float f2, float f3, boolean z) {
        boolean z2;
        long j3;
        boolean z3;
        kne kneVar;
        if (TextUtils.equals(this.J, str)) {
            return;
        }
        one oneVar = this.Q;
        if (oneVar != null) {
            oneVar.a();
            this.Q = null;
        }
        long j4 = this.L;
        byte b = 1;
        if (str != null) {
            this.J = str;
            this.L = j;
            this.M = j2 - ((long) (j * f));
            this.N = f;
            this.O = f2;
            this.P = f3;
            if (getMeasuredWidth() <= 0 || this.Q != null || ((kneVar = this.h) != null && kneVar.e < 1)) {
                z2 = false;
                j3 = j4;
                z3 = true;
            } else {
                String str2 = this.J;
                int i = this.H1;
                int i2 = this.K1;
                int i3 = (i - i2) - i2;
                int M = nm.M(38.0f);
                long j5 = this.L;
                Long valueOf = j5 > 2 ? Long.valueOf(j5) : null;
                kne kneVar2 = this.h;
                j3 = j4;
                z2 = false;
                z3 = true;
                this.Q = new one(this, false, str2, i3, M, valueOf, kneVar2 != null ? kneVar2.e : getMaxScrollDuration(), -1L, -1L, new hne(this, b));
            }
            if (this.h == null) {
                this.T = z2;
                this.K = z3;
            }
        } else {
            z2 = false;
            j3 = j4;
            z3 = true;
            this.J = null;
            this.L = 1L;
            this.K = false;
        }
        this.I = this.J != null ? z3 : z2;
        if (j3 != j && this.h == null && this.e0 != null) {
            this.d0 = z3;
            v();
        }
        if (this.R && this.I && this.h == null) {
            this.W = 0.0f;
            this.a0 = Utilities.i(j / this.V, 1.0f, 0.0f);
        }
        if (!z) {
            this.h0.g(this.K, z3);
            this.j0.g(this.T, z3);
            this.g0.g(this.I, z3);
        }
        invalidate();
    }

    public final void u(boolean z, String str, long j, float f) {
        kne kneVar = this.h;
        if (TextUtils.equals(kneVar == null ? null : kneVar.d, str)) {
            return;
        }
        kne kneVar2 = this.h;
        if (kneVar2 != null) {
            one oneVar = kneVar2.c;
            if (oneVar != null) {
                oneVar.a();
                this.h.c = null;
            }
            this.h = null;
        }
        if (str != null) {
            this.f = 0L;
            kne kneVar3 = new kne(this);
            this.h = kneVar3;
            kneVar3.b = z;
            kneVar3.d = str;
            kneVar3.e = j;
            kneVar3.i = f;
            kneVar3.a(false);
        } else {
            this.h = null;
            this.f = 0L;
        }
        if (!this.I) {
            this.K = false;
        }
        this.e = 0L;
        invalidate();
    }

    public final void v() {
        if (getMeasuredWidth() > 0) {
            if (this.e0 == null || this.d0) {
                this.e0 = new ine(this, this.S, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                this.b0 = false;
                this.k0.f(true, 1.0f);
            }
        }
    }

    public final void w() {
        v5a v5aVar = new v5a((byte) 20);
        ArrayList arrayList = this.s;
        Collections.sort(arrayList, v5aVar);
        kne kneVar = arrayList.isEmpty() ? null : (kne) arrayList.get(0);
        this.w = kneVar;
        if (kneVar != null) {
            long j = kneVar.f;
        }
    }

    public final void x() {
        int i = this.l1;
        if (i == 0) {
            if (!i(this.m1)) {
                return;
            }
            i = this.m1;
            this.l1 = i;
            this.o1 = this.n1;
            this.r1 = false;
        }
        if (i(i) && q(this.l1)) {
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            this.B1.c();
            float f = min;
            float f2 = (this.C1 - this.f) / f;
            float round = Math.round(Utilities.i(f / 2500.0f, 12.0f, 2.0f));
            fne fneVar = this.z1;
            fneVar.g(f2, round);
            fneVar.f(this.k1, this.K1 + this.J1, this.G1);
            fneVar.d(this.D1, false);
            y();
        }
    }

    public final void y() {
        float f;
        long j;
        float f2;
        long j2;
        int i;
        int i2 = this.r1 ? 0 : this.l1;
        fne fneVar = this.z1;
        if ((!fneVar.d && !this.s1) || !q(i2)) {
            this.B1.b();
            return;
        }
        float h = h(i2);
        float contentHeight = ((this.I1 - getContentHeight()) + this.L1) - nm.O(4.0f);
        long j3 = this.D1;
        long j4 = -1;
        if (fneVar.d) {
            if (i2 == 2 || i2 == 3) {
                kne kneVar = this.h;
                if (kneVar != null) {
                    f = kneVar.h - kneVar.g;
                    j = kneVar.e;
                    j4 = (long) (f * j);
                }
            } else {
                if (i2 == 6 || i2 == 7) {
                    f2 = this.a0 - this.W;
                    j2 = this.V;
                } else if (i2 == 10 || i2 == 11) {
                    f2 = this.O - this.N;
                    j2 = this.L;
                } else if ((i2 == 13 || i2 == 14) && (i = this.o1) >= 0) {
                    ArrayList arrayList = this.s;
                    if (i < arrayList.size()) {
                        kne kneVar2 = (kne) arrayList.get(this.o1);
                        f = kneVar2.h - kneVar2.g;
                        j = kneVar2.e;
                        j4 = (long) (f * j);
                    }
                }
                j4 = (long) (f2 * j2);
            }
        }
        this.B1.i(h, contentHeight, j3, j4);
    }
}
