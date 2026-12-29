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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class rqe extends View {
    private final Path A0;
    public final iqe A1;
    public final RectF B0;
    public final sve B1;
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
    public final qqe M0;
    public float N;
    public final Paint N0;
    public float O;
    public final Drawable O0;
    public float P;
    public final TextPaint P0;
    public pqe Q;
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
    public kqe a;
    public float a0;
    public final c5a a1;
    public Runnable b;
    public boolean b0;
    public boolean b1;
    public int c;
    public float c0;
    public final g6b c1;
    public Runnable d;
    public boolean d0;
    public long d1;
    public long e;
    public jqe e0;
    public long e1;
    public long f;
    public int f0;
    public final sn f1;
    public final sn g0;
    public long g1;
    public lqe h;
    public final sn h0;
    public xy9 h1;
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
    public final mie u0;
    public boolean u1;
    public final Drawable v0;
    public VelocityTracker v1;
    public lqe w;
    public final qqe w0;
    public boolean w1;
    public final Paint x;
    public final RectF x0;
    public boolean x1;
    private final Path y;
    public final Paint y0;
    public float y1;
    private final Path z0;
    public final gqe z1;

    public rqe(Context context, ViewGroup viewGroup, flb flbVar, ule uleVar, tn0 tn0Var) {
        super(context);
        this.n = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new Paint(3);
        this.y = new Path();
        this.H = new Path();
        this.f0 = 1;
        i63 i63Var = i63.h;
        this.g0 = new sn(this, 0L, 360L, i63Var);
        this.h0 = new sn(360L, this, i63Var);
        this.i0 = new sn(this, 0L, 360L, i63Var);
        this.j0 = new sn(360L, this, i63Var);
        this.k0 = new sn(this, 0L, 360L, i63Var);
        this.l0 = new sn(this, 0L, 360L, i63Var);
        this.m0 = new sn(this, 0L, 320L, i63Var);
        this.n0 = true;
        this.s0 = new RectF();
        this.t0 = new Path();
        this.w0 = new qqe();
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
        this.M0 = new qqe();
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
        this.a1 = new c5a(getContext(), null);
        this.d1 = -1L;
        this.e1 = -1L;
        this.f1 = new sn(0.0f, this, 0L, 340L, i63Var);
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
        this.z1 = new gqe(this, new tlb((Object) this, (byte) 8));
        this.A1 = new iqe(this, (byte) 0);
        this.B1 = new sve(this);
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
        this.u0 = new mie(fj6.M0(2131743872, null), 12.0f, nm.o());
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
        this.c1 = new g6b(this, viewGroup, uleVar, tn0Var, flbVar, (byte) 9);
    }

    private float getAudioHeight() {
        return nm.Y1(this.j0.e(this.T), nm.M(28.0f), nm.M(38.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getBaseDuration() {
        lqe lqeVar = this.h;
        if (lqeVar != null) {
            return Math.max(1L, lqeVar.e);
        }
        lqe lqeVar2 = this.w;
        return lqeVar2 != null ? Math.max(1L, lqeVar2.e) : this.I ? Math.max(1L, this.L) : Math.max(1L, this.V);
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
            f += nm.Y1(((lqe) arrayList.get(i)).k.c, nm.M(28.0f), nm.M(38.0f));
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
        kqe kqeVar;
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
        lqe lqeVar = this.h;
        if (lqeVar != null) {
            int i2 = this.l1;
            if (i2 == 1) {
                this.f = (long) Utilities.i(this.f - ((f2 / this.G1) * min), lqeVar.e - min, 0.0f);
                invalidate();
                if (!this.s1) {
                    this.t1 = 1.0f;
                }
                this.s1 = true;
                this.r1 = false;
                return;
            }
            if (i2 == 2 || i2 == 3 || i2 == 4) {
                float f3 = lqeVar.e;
                float f4 = (min / f3) * (f2 / this.G1);
                if (i2 == 2) {
                    lqeVar.g = Utilities.i(lqeVar.g + f4, lqeVar.h - (1000.0f / f3), 0.0f);
                    kqe kqeVar2 = this.a;
                    if (kqeVar2 != null) {
                        kqeVar2.z(false, this.h.g);
                    }
                    lqe lqeVar2 = this.h;
                    float f5 = lqeVar2.h - lqeVar2.g;
                    float l = l();
                    lqe lqeVar3 = this.h;
                    if (f5 > l / lqeVar3.e) {
                        lqeVar3.h = zt6.B(l(), this.h.e, lqeVar3.g, 1.0f);
                        kqe kqeVar3 = this.a;
                        if (kqeVar3 != null) {
                            kqeVar3.e0(this.h.h);
                        }
                    }
                } else if (i2 == 3) {
                    lqeVar.h = Utilities.i(lqeVar.h + f4, 1.0f, (1000.0f / f3) + lqeVar.g);
                    kqe kqeVar4 = this.a;
                    if (kqeVar4 != null) {
                        kqeVar4.e0(this.h.h);
                    }
                    lqe lqeVar4 = this.h;
                    float f6 = lqeVar4.h - lqeVar4.g;
                    float l2 = l();
                    lqe lqeVar5 = this.h;
                    if (f6 > l2 / lqeVar5.e) {
                        lqeVar5.g = oq1.v(l(), this.h.e, lqeVar5.h, 0.0f);
                        kqe kqeVar5 = this.a;
                        if (kqeVar5 != null) {
                            kqeVar5.z(false, this.h.g);
                        }
                    }
                } else if (i2 == 4) {
                    float min2 = f4 > 0.0f ? Math.min(1.0f - lqeVar.h, f4) : Math.max(-lqeVar.g, f4);
                    lqe lqeVar6 = this.h;
                    float f7 = lqeVar6.g + min2;
                    lqeVar6.g = f7;
                    lqeVar6.h += min2;
                    kqe kqeVar6 = this.a;
                    if (kqeVar6 != null) {
                        kqeVar6.z(false, f7);
                        this.a.e0(this.h.h);
                    }
                }
                float f8 = this.e;
                lqe lqeVar7 = this.h;
                float f9 = lqeVar7.e;
                float f10 = f8 / f9;
                float f11 = lqeVar7.g;
                if (f10 < f11 || f10 > lqeVar7.h) {
                    long j5 = (long) (f11 * f9);
                    this.e = j5;
                    kqe kqeVar7 = this.a;
                    if (kqeVar7 != null) {
                        kqeVar7.r(j5, false);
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
        gqe gqeVar = this.z1;
        if (i3 == 6 || i3 == 7 || i3 == 8) {
            float f12 = (min / this.V) * (f2 / this.G1);
            if (i3 == 6) {
                float m = this.a0 - (m() / this.V);
                float max = Math.max(0L, this.f - this.U);
                float f13 = this.V;
                float f14 = max / f13;
                lqe lqeVar8 = this.h;
                if (lqeVar8 != null) {
                    v = eu2.C((lqeVar8.g * lqeVar8.e) + this.f, this.U, f13, f14);
                } else {
                    lqe lqeVar9 = this.w;
                    if (lqeVar9 != null) {
                        v = eu2.C((lqeVar9.g * lqeVar9.e) + this.f, this.U, f13, f14);
                    } else if (this.I) {
                        v = eu2.C((this.N * this.L) + this.f, this.U, f13, f14);
                    } else {
                        v = oq1.v(l(), this.V, this.a0, f14);
                        if (!this.u1 && !gqeVar.d && f12 < 0.0f && this.W <= this.a0 - (l() / this.V)) {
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
                kqe kqeVar8 = this.a;
                if (kqeVar8 != null) {
                    kqeVar8.r0(this.U + ((long) (this.W * this.V)));
                }
                kqe kqeVar9 = this.a;
                if (kqeVar9 != null) {
                    kqeVar9.Z(this.W);
                }
            } else if (i3 == 7) {
                float min3 = Math.min(1.0f, Math.max(0L, (this.f - this.U) + min) / this.V);
                float f16 = this.W;
                float m2 = m();
                float f17 = this.V;
                float f18 = (m2 / f17) + f16;
                lqe lqeVar10 = this.h;
                if (lqeVar10 != null) {
                    B = Math.min(min3, (((lqeVar10.h * lqeVar10.e) + this.f) - this.U) / f17);
                } else {
                    lqe lqeVar11 = this.w;
                    if (lqeVar11 != null) {
                        B = Math.min(min3, (((lqeVar11.h * lqeVar11.e) + this.f) - this.U) / f17);
                    } else if (this.I) {
                        B = Math.min(min3, (((this.O * this.L) + this.f) - this.U) / f17);
                    } else {
                        B = zt6.B(l(), this.V, this.W, min3);
                        if (!this.u1 && !gqeVar.d && f12 > 0.0f) {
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
                kqe kqeVar10 = this.a;
                if (kqeVar10 != null) {
                    kqeVar10.Y(this.a0);
                }
            }
            if (this.l1 == 8) {
                float min4 = f12 > 0.0f ? Math.min(Math.max(0.0f, Math.min(1.0f, Math.max(0L, (this.f - this.U) + min) / this.V) - this.a0), f12) : Math.max(Math.min(0.0f, (Math.max(0L, this.f - this.U) / this.V) - this.W), f12);
                float f20 = this.W + min4;
                this.W = f20;
                this.a0 += min4;
                kqe kqeVar11 = this.a;
                if (kqeVar11 != null) {
                    kqeVar11.Z(f20);
                    this.a.r0(this.U + ((long) (this.W * this.V)));
                    this.a.Y(this.a0);
                }
                kqe kqeVar12 = this.a;
                if (kqeVar12 != null) {
                    kqeVar12.H(true);
                }
            }
            if (this.h == null && !this.I) {
                this.e = (long) (this.W * this.V);
                kqe kqeVar13 = this.a;
                if (kqeVar13 != null) {
                    kqeVar13.H(true);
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
                lqe lqeVar12 = this.h;
                if (lqeVar12 != null) {
                    v2 = eu2.C((lqeVar12.g * lqeVar12.e) + this.f, this.M, f22, f23);
                } else {
                    lqe lqeVar13 = this.w;
                    if (lqeVar13 != null) {
                        v2 = eu2.C((lqeVar13.g * lqeVar13.e) + this.f, this.M, f22, f23);
                    } else {
                        v2 = oq1.v(l(), this.L, this.O, f23);
                        if (!this.u1 && !gqeVar.d && f21 < 0.0f && this.N <= this.O - (l() / this.L)) {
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
                kqe kqeVar14 = this.a;
                if (kqeVar14 != null) {
                    kqeVar14.S(this.M + ((long) (this.N * this.L)));
                }
                kqe kqeVar15 = this.a;
                if (kqeVar15 != null) {
                    kqeVar15.F(this.N);
                }
            } else if (i3 == 11) {
                float min5 = Math.min(1.0f, Math.max(0L, (this.f - this.M) + min) / this.L);
                float f25 = this.N;
                float m4 = m();
                float f26 = this.L;
                float f27 = (m4 / f26) + f25;
                lqe lqeVar14 = this.h;
                if (lqeVar14 != null) {
                    min5 = Math.min(min5, (((lqeVar14.h * lqeVar14.e) + this.f) - this.M) / f26);
                }
                lqe lqeVar15 = this.w;
                if (lqeVar15 != null) {
                    B2 = Math.min(min5, (((lqeVar15.h * lqeVar15.e) + this.f) - this.M) / this.L);
                } else {
                    B2 = zt6.B(l(), this.L, this.N, min5);
                    if (!this.u1 && !gqeVar.d && f21 > 0.0f) {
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
                kqe kqeVar16 = this.a;
                if (kqeVar16 != null) {
                    kqeVar16.j0(this.O);
                }
            }
            if (this.l1 == 12) {
                float min6 = f21 > 0.0f ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - this.M) + min) / this.L) - this.O, f21) : Math.max((Math.max(0L, this.f - this.M) / this.L) - this.N, f21);
                float f29 = this.N + min6;
                this.N = f29;
                this.O += min6;
                kqe kqeVar17 = this.a;
                if (kqeVar17 != null) {
                    kqeVar17.F(f29);
                    this.a.S(this.M + ((long) (this.N * this.L)));
                    this.a.j0(this.O);
                }
                kqe kqeVar18 = this.a;
                if (kqeVar18 != null) {
                    kqeVar18.H(true);
                }
            }
            if (this.h == null) {
                this.e = (long) (this.N * this.L);
                kqe kqeVar19 = this.a;
                if (kqeVar19 != null) {
                    kqeVar19.H(true);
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
            lqe lqeVar16 = (lqe) arrayList.get(this.o1);
            float f30 = (min / lqeVar16.e) * (f2 / this.G1);
            int i9 = this.l1;
            if (i9 == 13) {
                float m5 = lqeVar16.h - (m() / lqeVar16.e);
                float max3 = Math.max(0L, this.f - lqeVar16.f) / lqeVar16.e;
                if (lqeVar16 == this.w) {
                    max3 = oq1.v(l(), lqeVar16.e, lqeVar16.h, max3);
                    if (!this.u1 && !gqeVar.d && f30 < 0.0f && lqeVar16.g <= lqeVar16.h - (l() / lqeVar16.e)) {
                        this.l1 = 15;
                    }
                }
                float f31 = lqeVar16.g;
                float i10 = Utilities.i(f31 + f30, m5, max3);
                lqeVar16.g = i10;
                if (Math.abs(f31 - i10) > 0.01f) {
                    this.u1 = true;
                }
                kqe kqeVar20 = this.a;
                if (kqeVar20 != null) {
                    kqeVar20.l0(lqeVar16.a, lqeVar16.f);
                }
                kqe kqeVar21 = this.a;
                if (kqeVar21 != null) {
                    kqeVar21.X(lqeVar16.g, lqeVar16.a);
                }
            } else if (i9 == 14) {
                float min7 = Math.min(1.0f, Math.max(0L, (this.f - lqeVar16.f) + min) / lqeVar16.e);
                float m6 = (m() / lqeVar16.e) + lqeVar16.g;
                if (lqeVar16 == this.w) {
                    min7 = zt6.B(l(), lqeVar16.e, lqeVar16.g, min7);
                    if (!this.u1 && !gqeVar.d && f30 > 0.0f) {
                        if (lqeVar16.h >= (l() / lqeVar16.e) + lqeVar16.g) {
                            this.l1 = 15;
                        }
                    }
                }
                float f32 = lqeVar16.h;
                float i11 = Utilities.i(f32 + f30, min7, m6);
                lqeVar16.h = i11;
                if (Math.abs(f32 - i11) > 0.01f) {
                    this.u1 = true;
                }
                kqe kqeVar22 = this.a;
                if (kqeVar22 != null) {
                    kqeVar22.d0(lqeVar16.h, lqeVar16.a);
                }
            }
            if (this.l1 == 15) {
                float min8 = f30 > 0.0f ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - lqeVar16.f) + min) / lqeVar16.e) - lqeVar16.h, f30) : Math.max((Math.max(0L, this.f - lqeVar16.f) / lqeVar16.e) - lqeVar16.g, f30);
                float f33 = lqeVar16.g + min8;
                lqeVar16.g = f33;
                lqeVar16.h += min8;
                kqe kqeVar23 = this.a;
                if (kqeVar23 != null) {
                    kqeVar23.X(f33, lqeVar16.a);
                    this.a.l0(lqeVar16.a, lqeVar16.f);
                    this.a.d0(lqeVar16.h, lqeVar16.a);
                }
                kqe kqeVar24 = this.a;
                if (kqeVar24 != null) {
                    z5 = true;
                    kqeVar24.H(true);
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
                o((lqe) arrayList.get(this.o1), (f2 / this.G1) * min);
                if (!this.s1) {
                    this.t1 = 1.0f;
                }
                this.s1 = true;
                this.r1 = false;
                return;
            }
            if (this.r1) {
                s(z, f);
                if (this.s1 || (kqeVar = this.a) == null) {
                    z3 = true;
                } else {
                    z3 = true;
                    kqeVar.H(true);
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
        lqe lqeVar17 = this.h;
        if (lqeVar17 == null) {
            long j6 = this.M;
            long k3 = Utilities.k(j6 + ((long) f34), 0L, -(this.L - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.M = k3;
            float f35 = k3 - j6;
            this.N = Utilities.i(this.N - (f35 / this.L), 1.0f, 0.0f);
            this.O = Utilities.i(this.O - (f35 / this.L), 1.0f, 0.0f);
            kqe kqeVar25 = this.a;
            if (kqeVar25 != null) {
                kqeVar25.F(this.N);
                this.a.j0(this.O);
            }
        } else if (this.K) {
            float f36 = lqeVar17.h;
            float f37 = lqeVar17.e;
            float f38 = this.O;
            float f39 = this.L;
            long j7 = (long) ((f36 * f37) - (f38 * f39));
            float f40 = lqeVar17.g;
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
                lqe lqeVar18 = this.h;
                float f42 = lqeVar18.h;
                float f43 = lqeVar18.e;
                float f44 = this.O;
                float f45 = this.L;
                long j12 = (long) ((f42 * f43) - (f44 * f45));
                long j13 = (long) ((lqeVar18.g * f43) - (i15 * f45));
                if (j12 < j13) {
                    j4 = j13;
                    j3 = j12;
                } else {
                    j3 = j13;
                    j4 = j12;
                }
                this.M = Utilities.k(this.M + j10, j4, j3);
                kqe kqeVar26 = this.a;
                if (kqeVar26 != null) {
                    kqeVar26.F(this.N);
                    this.a.j0(this.O);
                }
            } else if (j11 < j8) {
                float i16 = Utilities.i((((this.h.g * r4.e) - j9) - j10) / this.L, 1.0f - min9, 0.0f);
                this.N = i16;
                float i17 = Utilities.i(i16 + min9, 1.0f, 0.0f);
                this.O = i17;
                lqe lqeVar19 = this.h;
                float f46 = lqeVar19.h;
                float f47 = lqeVar19.e;
                float f48 = this.L;
                long j14 = (long) ((f46 * f47) - (i17 * f48));
                long j15 = (long) ((lqeVar19.g * f47) - (this.N * f48));
                if (j14 < j15) {
                    j2 = j15;
                    j = j14;
                } else {
                    j = j15;
                    j2 = j14;
                }
                this.M = Utilities.k(this.M + j10, j2, j);
                kqe kqeVar27 = this.a;
                if (kqeVar27 != null) {
                    kqeVar27.F(this.N);
                    this.a.j0(this.O);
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
        kqe kqeVar28 = this.a;
        if (kqeVar28 != null) {
            kqeVar28.S(this.M + ((long) (this.N * this.L)));
        }
        if (!this.s1) {
            kqe kqeVar29 = this.a;
            if (kqeVar29 != null) {
                kqeVar29.H(true);
                lqe lqeVar20 = this.h;
                if (lqeVar20 != null) {
                    long j17 = this.M + ((long) (this.N * this.L));
                    float f50 = lqeVar20.h;
                    float f51 = lqeVar20.e;
                    k2 = Utilities.k(j17, (long) (f50 * f51), (long) (lqeVar20.g * f51));
                } else {
                    float f52 = this.N;
                    long j18 = this.L;
                    k2 = Utilities.k((long) (f52 * j18), j18, 0L);
                }
                if (this.h != null && Math.abs(this.e - k2) > 400) {
                    this.g1 = this.e;
                    this.f1.f(true, 1.0f);
                }
                kqe kqeVar30 = this.a;
                this.e = k2;
                z4 = false;
                kqeVar30.r(k2, false);
                if (!this.s1) {
                    this.t1 = 1.0f;
                }
                this.s1 = true;
                this.r1 = z4;
            }
        }
        lqe lqeVar21 = this.h;
        if (lqeVar21 != null) {
            long j19 = this.M + ((long) (this.N * this.L));
            float f53 = lqeVar21.h;
            float f54 = lqeVar21.e;
            k = Utilities.k(j19, (long) (f53 * f54), (long) (lqeVar21.g * f54));
            this.e = k;
        } else {
            float f55 = this.N;
            long j20 = this.L;
            k = Utilities.k((long) (f55 * j20), j20, 0L);
            this.e = k;
        }
        kqe kqeVar31 = this.a;
        if (kqeVar31 != null) {
            z4 = false;
            kqeVar31.r(k, false);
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
        lqe lqeVar;
        lqe lqeVar2;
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
        if (i == 4 && (lqeVar2 = this.h) != null) {
            float f4 = lqeVar2.g;
            long j = this.f;
            long j2 = lqeVar2.e;
            float f5 = j2;
            if (f4 < j / f5) {
                f = 0.0f;
            } else {
                f = 0.0f;
                if (lqeVar2.h > (j + min) / f5) {
                    i2 = 1;
                } else {
                    this.t1 = 1.0f;
                    i2 = 0;
                }
            }
            long j3 = i2 * M;
            this.f = Utilities.k(j + j3, j2 - min, 0L);
            this.e += j3;
            lqe lqeVar3 = this.h;
            float f6 = (r1 - j) / lqeVar3.e;
            float min2 = f6 > f ? Math.min(1.0f - lqeVar3.h, f6) : Math.max(f - lqeVar3.g, f6);
            lqe lqeVar4 = this.h;
            lqeVar4.g = Utilities.i(lqeVar4.g + min2, 1.0f, f);
            lqe lqeVar5 = this.h;
            lqeVar5.h = Utilities.i(lqeVar5.h + min2, 1.0f, f);
            kqe kqeVar = this.a;
            if (kqeVar != null) {
                kqeVar.z(false, this.h.g);
                this.a.e0(this.h.h);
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
        if (this.T && (lqeVar = this.h) != null) {
            float f9 = lqeVar.h;
            float f10 = lqeVar.e;
            k = Utilities.k(j4 - (i2 * M), (long) ((f9 * f10) - (f7 * f8)), (long) ((lqeVar.g * f10) - (this.a0 * f8)));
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
        kqe kqeVar2 = this.a;
        if (kqeVar2 != null) {
            kqeVar2.Z(this.W);
            this.a.Y(this.a0);
            this.a.r(this.e, false);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void computeScroll() {
        c5a c5aVar = this.a1;
        if (!c5aVar.b()) {
            if (this.x1) {
                this.x1 = false;
                kqe kqeVar = this.a;
                if (kqeVar != null) {
                    kqeVar.H(false);
                    return;
                }
                return;
            }
            return;
        }
        int i = c5aVar.j;
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        if (this.w1) {
            this.f = (long) Math.max(0.0f, (((i - this.K1) - this.J1) / this.G1) * min);
        } else {
            if (!this.T) {
                c5aVar.a();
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
        lqe lqeVar;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = Utilities.k(this.e, getBaseDuration(), 0L);
        lqe lqeVar2 = this.w;
        float f = min;
        float f2 = (this.G1 * (((k + (lqeVar2 != null ? (lqeVar2.g * lqeVar2.e) + lqeVar2.f : this.h == null ? this.U : 0L)) - this.f) / f)) + this.K1 + this.J1;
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
                            lqe lqeVar3 = this.h;
                            float f4 = lqeVar3.g;
                            float f5 = lqeVar3.e;
                            float f6 = this.f;
                            float f7 = this.G1;
                            float f8 = ((((f4 * f5) - f6) / f) * f7) + f3;
                            float f9 = ((((lqeVar3.h * f5) - f6) / f) * f7) + f3;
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
                                lqe lqeVar4 = this.h;
                                if (lqeVar4.g > 0.01f || lqeVar4.h < 0.99f) {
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
                            lqe lqeVar5 = (lqe) arrayList.get(i2);
                            RectF rectF = nm.P;
                            rectF.set(lqeVar5.j);
                            rectF.inset(-nm.M(2.0f), -nm.M(2.0f));
                            if (rectF.contains(x, y)) {
                                float f32 = this.K1 + this.J1;
                                float f33 = lqeVar5.f;
                                float f34 = this.G1;
                                float f35 = ((f33 / f) * f34) + f32;
                                float f36 = lqeVar5.g;
                                float f37 = lqeVar5.e;
                                float f38 = ((((f36 * f37) + f33) / f) * f34) + f32;
                                float f39 = ((((lqeVar5.h * f37) + f33) / f) * f34) + f32;
                                float B = h50.B(r5 + r11, f, f34, f32);
                                this.o1 = i2;
                                if (x >= f38 - nm.M(15.0f) && x <= nm.M(5.0f) + f38) {
                                    return 13;
                                }
                                if (x >= f39 - nm.M(5.0f) && x <= nm.M(15.0f) + f39) {
                                    return 14;
                                }
                                if (x < f38 || x > f39 || (lqeVar5.g <= 0.01f && lqeVar5.h >= 0.99f)) {
                                    return (x < f35 || x > B) ? -1 : 16;
                                }
                                return 15;
                            }
                        }
                        i = 1;
                    }
                    lqeVar = this.h;
                    if (lqeVar != null || lqeVar.e <= getMaxScrollDuration() || !z3) {
                        return -1;
                    }
                }
            }
        }
        z2 = false;
        if (z4) {
        }
        lqeVar = this.h;
        return lqeVar != null ? -1 : -1;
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
        rqe rqeVar;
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
        lqe lqeVar;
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
        lqe lqeVar2;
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
        rqe rqeVar2 = this;
        Paint c = rqeVar2.p0.c(1.0f);
        float e = rqeVar2.m0.e(rqeVar2.n0);
        gqe gqeVar = rqeVar2.z1;
        gqeVar.c.e(gqeVar.d);
        long min = Math.min(rqeVar2.getBaseDuration(), rqeVar2.getMaxScrollDuration());
        float a = rqeVar2.z1.a();
        float f48 = min / a;
        float f49 = rqeVar2.f;
        gqe gqeVar2 = rqeVar2.z1;
        float f50 = oq1.f(gqeVar2.f, gqeVar2.c.c, f48, f49);
        if (e < 1.0f) {
            f2 = 2.0f;
            f = 1.0f;
            rqeVar2.s0.set(rqeVar2.K1, (rqeVar2.I1 - rqeVar2.L1) - nm.M(28.0f), rqeVar2.H1 - rqeVar2.K1, rqeVar2.I1 - rqeVar2.L1);
            rqeVar2.t0.rewind();
            rqeVar2.t0.addRoundRect(rqeVar2.s0, nm.M(8.0f), nm.M(8.0f), Path.Direction.CW);
            canvas.saveLayerAlpha(rqeVar2.s0, (int) ((1.0f - e) * 255.0f), 31);
            canvas.clipPath(rqeVar2.t0);
            if (rqeVar2.o0.c()) {
                rqeVar2.p0.a(canvas);
                canvas.drawColor(855638016);
            } else if (c == null) {
                canvas.drawColor(TLObject.FLAG_30);
            } else {
                canvas.drawRect(rqeVar2.s0, c);
                canvas.drawColor(855638016);
            }
            if (!rqeVar2.r.isEmpty() && (tn0Var2 = rqeVar2.o0) != null && tn0Var2.c()) {
                float d = rqeVar2.l0.d(qqe.c(rqeVar2.r));
                qqe qqeVar = rqeVar2.w0;
                RectF rectF = rqeVar2.s0;
                qqeVar.b((((rqeVar2.U - f50) / f48) * rqeVar2.G1) + rqeVar2.K1 + rqeVar2.J1, rectF.left, rectF.right, nm.M(28.0f), d, rqeVar2.s0.bottom, rqeVar2.r);
                canvas.saveLayerAlpha(rqeVar2.s0, ex7.m1, 31);
                canvas.clipPath(rqeVar2.w0);
                rqeVar2.r0.a(canvas);
                canvas.restore();
            } else if (!rqeVar2.r.isEmpty()) {
                Paint c2 = rqeVar2.r0.c(0.4f);
                if (c2 == null) {
                    c2 = rqeVar2.L0;
                    c2.setAlpha(64);
                }
                float d2 = rqeVar2.l0.d(qqe.c(rqeVar2.r));
                qqe qqeVar2 = rqeVar2.w0;
                RectF rectF2 = rqeVar2.s0;
                qqeVar2.b((((rqeVar2.U - f50) / f48) * rqeVar2.G1) + rqeVar2.K1 + rqeVar2.J1, rectF2.left, rectF2.right, nm.M(28.0f), d2, rqeVar2.s0.bottom, rqeVar2.r);
                canvas.drawPath(rqeVar2.w0, c2);
            }
            float M = ((rqeVar2.u0.c + nm.M(3.66f)) + rqeVar2.v0.getIntrinsicWidth()) / 2.0f;
            int centerX = (int) (rqeVar2.s0.centerX() - M);
            int centerY = (int) rqeVar2.s0.centerY();
            Drawable drawable = rqeVar2.v0;
            drawable.setBounds(centerX, oq1.y(2, centerY, drawable), rqeVar2.v0.getIntrinsicWidth() + centerX, oq1.j(2, centerY, rqeVar2.v0));
            rqeVar2.v0.setAlpha(ex7.U2);
            rqeVar2.v0.draw(canvas);
            rqeVar2.u0.c(nm.M(3.66f) + (rqeVar2.s0.centerX() - M) + rqeVar2.v0.getIntrinsicWidth(), centerY, 0.75f, -1, canvas);
            canvas.restore();
        } else {
            f = 1.0f;
            f2 = 2.0f;
        }
        if (e > 0.0f) {
            if (e < 1.0f) {
                z = true;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, rqeVar2.getWidth(), rqeVar2.getHeight(), (int) (e * 255.0f), 31);
                z2 = true;
            } else {
                z = true;
                canvas2 = canvas;
                z2 = false;
            }
            lqe lqeVar3 = rqeVar2.h;
            float f51 = lqeVar3 != null ? f : 0.0f;
            float e2 = lqeVar3 != null ? lqeVar3.k.e((rqeVar2.T || rqeVar2.K) ? false : z) : 0.0f;
            float f52 = rqeVar2.I1 - rqeVar2.L1;
            float M2 = nm.M(4.0f);
            if (rqeVar2.h != null) {
                canvas2.save();
                float videoHeight = rqeVar2.getVideoHeight();
                lqe lqeVar4 = rqeVar2.h;
                float f53 = lqeVar4.g;
                long j2 = lqeVar4.e;
                float f54 = j2;
                f9 = h50.y(f53, f54, e2, 0.0f);
                f10 = h50.y(lqeVar4.h, f54, e2, 0.0f);
                float f55 = j2 <= 0 ? 0.0f : (rqeVar2.K1 + rqeVar2.J1) - ((f50 / f48) * rqeVar2.G1);
                float f56 = rqeVar2.J1;
                float f57 = f55 - f56;
                rqeVar2.x0.set(f57, f52 - videoHeight, (j2 <= 0 ? 0.0f : (((f54 - f50) / f48) * rqeVar2.G1) + rqeVar2.K1 + r9) + f56, f52);
                float f58 = f52 - ((M2 * f51) + videoHeight);
                RectF rectF3 = rqeVar2.x0;
                float f59 = (rectF3.top * e2) + 0.0f;
                f11 = (rectF3.bottom * e2) + 0.0f;
                rqeVar2.z0.rewind();
                f5 = 0.0f;
                f3 = e2;
                rqeVar2.z0.addRoundRect(rqeVar2.x0, nm.M(8.0f), nm.M(8.0f), Path.Direction.CW);
                canvas2.clipPath(rqeVar2.z0);
                pqe pqeVar = rqeVar2.h.c;
                if (pqeVar != null) {
                    int i3 = pqeVar.f;
                    float f60 = i3;
                    f4 = f51;
                    int max = (int) Math.max(0.0d, Math.floor((f57 - rqeVar2.K1) / f60));
                    int min2 = (int) Math.min(rqeVar2.h.c.c, Math.ceil(((r15 - f57) - rqeVar2.K1) / f60) + 1.0d);
                    int i4 = (int) rqeVar2.x0.top;
                    boolean z6 = rqeVar2.h.c.d.size() >= min2;
                    boolean z7 = (i3 == 0 || !z6 || rqeVar2.h.b) ? false : true;
                    if (z7) {
                        int i5 = max;
                        while (true) {
                            if (i5 >= Math.min(rqeVar2.h.c.d.size(), min2)) {
                                break;
                            }
                            if (((oqe) rqeVar2.h.c.d.get(i5)).a == null) {
                                z7 = false;
                                break;
                            }
                            i5++;
                        }
                    }
                    if (!z7) {
                        if (rqeVar2.o0.c()) {
                            rqeVar2.p0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (c == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            paint = c;
                            canvas2.drawRect(rqeVar2.x0, paint);
                            canvas2.drawColor(855638016);
                            f6 = M2;
                            f46 = f58;
                            canvas2 = canvas;
                            rqeVar2.g(canvas2, rqeVar2.h.c, max, min2, sh4.z(f, a, rqeVar2.J1, f57), i4, videoHeight, rqeVar2.y0);
                            if (!z6) {
                                rqeVar2.h.c.b();
                            }
                        }
                    }
                    paint = c;
                    f6 = M2;
                    f46 = f58;
                    canvas2 = canvas;
                    rqeVar2.g(canvas2, rqeVar2.h.c, max, min2, sh4.z(f, a, rqeVar2.J1, f57), i4, videoHeight, rqeVar2.y0);
                    if (!z6) {
                    }
                } else {
                    f4 = f51;
                    f6 = M2;
                    paint = c;
                    f46 = f58;
                }
                rqeVar2.A0.rewind();
                if (rqeVar2.b1) {
                    f47 = f59;
                } else {
                    RectF rectF4 = nm.P;
                    int i6 = rqeVar2.K1;
                    int i7 = rqeVar2.J1;
                    float f61 = i6 + i7;
                    lqe lqeVar5 = rqeVar2.h;
                    float f62 = lqeVar5.g;
                    f47 = f59;
                    float f63 = lqeVar5.e;
                    float f64 = rqeVar2.G1;
                    float f65 = (((((f62 * f63) - f50) / f48) * f64) + f61) - (f62 <= 0.0f ? i7 : 0);
                    float f66 = rqeVar2.I1 - rqeVar2.L1;
                    float f67 = f66 - videoHeight;
                    float f68 = lqeVar5.h;
                    float f69 = ((((f63 * f68) - f50) / f48) * f64) + f61;
                    if (f68 < 1.0f) {
                        i7 = 0;
                    }
                    rectF4.set(f65, f67, f69 + i7, f66);
                    rqeVar2.A0.addRoundRect(rectF4, rqeVar2.F1, Path.Direction.CW);
                    canvas2.clipPath(rqeVar2.A0, Region.Op.DIFFERENCE);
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
            if (rqeVar2.s.isEmpty()) {
                f12 = f7;
                f13 = f9;
                f14 = f10;
                f15 = 0.0f;
            } else {
                rqeVar2.getCollageHeight();
                float f70 = f8;
                int i8 = 0;
                f13 = f9;
                float f71 = f52;
                float f72 = f10;
                while (i8 < rqeVar2.s.size()) {
                    lqe lqeVar6 = (lqe) rqeVar2.s.get(i8);
                    float e3 = lqeVar6.k.e((rqeVar2.T || rqeVar2.K || rqeVar2.n != i8) ? false : true);
                    lqe lqeVar7 = rqeVar2.w;
                    int i9 = rqeVar2.K1;
                    float f73 = f70;
                    int i10 = rqeVar2.J1;
                    if (lqeVar6 != lqeVar7) {
                        i = i8;
                        f38 = f6;
                        f40 = (h50.A(nm.V1(lqeVar6.g, f5, e3), lqeVar6.e, lqeVar6.f - f50, f48) * rqeVar2.G1) + i9 + i10;
                        paint3 = paint;
                        f39 = (h50.A(nm.V1(lqeVar6.h, 1.0f, e3), lqeVar6.e, lqeVar6.f - f50, f48) * rqeVar2.G1) + rqeVar2.K1 + rqeVar2.J1;
                    } else {
                        i = i8;
                        f38 = f6;
                        paint3 = paint;
                        float f74 = i9 + i10;
                        float f75 = lqeVar6.f - f50;
                        float f76 = rqeVar2.G1;
                        f39 = f74 + (((f75 + lqeVar6.e) / f48) * f76);
                        f40 = ((f75 / f48) * f76) + f74;
                    }
                    canvas2.save();
                    float Y1 = nm.Y1(e3, nm.M(28.0f), nm.M(38.0f));
                    RectF rectF5 = lqeVar6.j;
                    float f77 = rqeVar2.J1;
                    rectF5.set(f40 - f77, f71 - Y1, f39 + f77, f71);
                    RectF rectF6 = lqeVar6.j;
                    float f78 = (rectF6.top * e3) + f73;
                    f11 = (rectF6.bottom * e3) + f11;
                    float f79 = lqeVar6.f;
                    float f80 = lqeVar6.g;
                    float f81 = lqeVar6.e;
                    float g = oq1.g(f80, f81, f79, e3, f13);
                    float g2 = oq1.g(lqeVar6.h, f81, f79, e3, f72);
                    rqeVar2.y.rewind();
                    rqeVar2.y.addRoundRect(lqeVar6.j, nm.M(8.0f), nm.M(8.0f), Path.Direction.CW);
                    canvas2.clipPath(rqeVar2.y);
                    pqe pqeVar2 = lqeVar6.c;
                    if (pqeVar2 != null) {
                        long j3 = lqeVar6.e;
                        if (j3 <= 0) {
                            j = j3;
                            f43 = 0.0f;
                        } else {
                            j = j3;
                            f43 = (((lqeVar6.f - f50) / f48) * rqeVar2.G1) + rqeVar2.K1 + rqeVar2.J1;
                        }
                        float f82 = f43 - rqeVar2.J1;
                        if (j3 <= 0) {
                            f44 = Y1;
                            f45 = 0.0f;
                        } else {
                            f44 = Y1;
                            f45 = rqeVar2.K1 + r4 + ((((lqeVar6.f + j) - f50) / f48) * rqeVar2.G1);
                        }
                        float f83 = pqeVar2.f;
                        f41 = f7;
                        int max2 = (int) Math.max(0.0d, Math.floor((f82 - ((((lqeVar6.f - f50) / f48) * rqeVar2.G1) + (rqeVar2.K1 + rqeVar2.J1))) / f83));
                        f42 = f71;
                        int min3 = (int) Math.min(lqeVar6.c.c, Math.ceil(((f45 + r8) - f82) / f83) + 1.0d);
                        int i11 = (int) lqeVar6.j.top;
                        boolean z8 = lqeVar6.c.d.size() >= min3;
                        if (z8) {
                            for (int i12 = max2; i12 < Math.min(lqeVar6.c.d.size(), min3); i12++) {
                                if (((oqe) lqeVar6.c.d.get(i12)).a == null) {
                                    z4 = false;
                                    break;
                                }
                            }
                        }
                        z4 = z8;
                        if (z4) {
                            paint4 = paint3;
                        } else {
                            if (rqeVar2.o0.c()) {
                                rqeVar2.p0.a(canvas2);
                                canvas2.drawColor(855638016);
                            } else if (paint3 == null) {
                                canvas2.drawColor(TLObject.FLAG_30);
                            } else {
                                paint4 = paint3;
                                canvas2.drawRect(lqeVar6.j, paint4);
                                canvas2.drawColor(855638016);
                            }
                            i2 = max2;
                            paint4 = paint3;
                            canvas2 = canvas;
                            z5 = z8;
                            lqeVar2 = lqeVar6;
                            int i13 = i2;
                            Y1 = f44;
                            rqeVar2.g(canvas2, lqeVar6.c, i13, min3, sh4.z(1.0f, a, rqeVar2.J1, f82), i11, Y1, rqeVar2.x);
                            if (!z5) {
                                lqeVar2.c.b();
                            }
                        }
                        i2 = max2;
                        canvas2 = canvas;
                        z5 = z8;
                        lqeVar2 = lqeVar6;
                        int i132 = i2;
                        Y1 = f44;
                        rqeVar2.g(canvas2, lqeVar6.c, i132, min3, sh4.z(1.0f, a, rqeVar2.J1, f82), i11, Y1, rqeVar2.x);
                        if (!z5) {
                        }
                    } else {
                        f41 = f7;
                        f42 = f71;
                        paint4 = paint3;
                        lqeVar2 = lqeVar6;
                    }
                    rqeVar2.H.rewind();
                    if (!rqeVar2.b1) {
                        RectF rectF7 = nm.P;
                        int i14 = rqeVar2.K1;
                        int i15 = rqeVar2.J1;
                        float f84 = i14 + i15;
                        float f85 = lqeVar2.g;
                        int i16 = i15;
                        float f86 = lqeVar2.e;
                        float f87 = (f85 * f86) - f50;
                        float f88 = lqeVar2.f;
                        float f89 = (f87 + f88) / f48;
                        float f90 = rqeVar2.G1;
                        float f91 = ((f89 * f90) + f84) - (f85 <= 0.0f ? i16 : 0);
                        RectF rectF8 = lqeVar2.j;
                        float f92 = rectF8.top;
                        float f93 = lqeVar2.h;
                        float f94 = (((((f86 * f93) - f50) + f88) / f48) * f90) + f84;
                        if (f93 < 1.0f) {
                            i16 = 0;
                        }
                        rectF7.set(f91, f92, f94 + i16, rectF8.bottom);
                        rqeVar2.H.addRoundRect(rectF7, rqeVar2.F1, Path.Direction.CW);
                        canvas2.clipPath(rqeVar2.H, Region.Op.DIFFERENCE);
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
            float e4 = rqeVar2.g0.e(rqeVar2.I);
            float e5 = rqeVar2.h0.e(rqeVar2.I && rqeVar2.K);
            float roundHeight = rqeVar2.getRoundHeight() * e4;
            float f98 = ((rqeVar2.h == null && !rqeVar2.R && rqeVar2.s.isEmpty()) ? 1.0f : e5) * e4;
            if (e4 > 0.0f) {
                float f99 = rqeVar2.M;
                float f100 = rqeVar2.N;
                f16 = f15;
                float f101 = rqeVar2.L;
                float g3 = oq1.g(f100, f101, f99, f98, f13);
                float g4 = oq1.g(rqeVar2.O, f101, f99, f98, f14);
                lqe lqeVar8 = rqeVar2.h;
                float f102 = rqeVar2.K1 + rqeVar2.J1;
                float f103 = f99 - f50;
                if (lqeVar8 != null) {
                    float A2 = (h50.A(nm.V1(f100, 0.0f, e5), rqeVar2.L, f103, f48) * rqeVar2.G1) + f102;
                    f36 = (h50.A(nm.V1(rqeVar2.O, 1.0f, e5), rqeVar2.L, rqeVar2.M - f50, f48) * rqeVar2.G1) + rqeVar2.K1 + rqeVar2.J1;
                    f37 = A2;
                } else {
                    float f104 = rqeVar2.G1;
                    f36 = f102 + (((f103 + f101) / f48) * f104);
                    f37 = ((f103 / f48) * f104) + f102;
                }
                RectF rectF9 = rqeVar2.B0;
                float f105 = rqeVar2.J1;
                rectF9.set(f37 - f105, f52 - roundHeight, f36 + f105, f52);
                float f106 = f52 - ((f97 * e4) + roundHeight);
                RectF rectF10 = rqeVar2.B0;
                f8 += rectF10.top * f98;
                f11 = (rectF10.bottom * f98) + f11;
                rqeVar2.C0.rewind();
                rqeVar2.C0.addRoundRect(rqeVar2.B0, nm.M(8.0f), nm.M(8.0f), Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(rqeVar2.C0);
                pqe pqeVar3 = rqeVar2.Q;
                if (pqeVar3 != null) {
                    long j4 = rqeVar2.L;
                    float f107 = j4 <= 0 ? 0.0f : rqeVar2.K1 + rqeVar2.J1 + (((rqeVar2.M - f50) / f48) * rqeVar2.G1);
                    float f108 = rqeVar2.J1;
                    float f109 = f107 - f108;
                    float f110 = (j4 <= 0 ? 0.0f : ((((rqeVar2.M + j4) - f50) / f48) * rqeVar2.G1) + rqeVar2.K1 + r7) + f108;
                    int i17 = pqeVar3.f;
                    lqe lqeVar9 = rqeVar2.h;
                    int i18 = rqeVar2.K1;
                    float f111 = i17;
                    int max3 = (int) Math.max(0.0d, Math.floor((f109 - (lqeVar9 != null ? (((rqeVar2.M - f50) / f48) * rqeVar2.G1) + (i18 + rqeVar2.J1) : i18)) / f111));
                    int min4 = (int) Math.min(rqeVar2.Q.c, Math.ceil((f110 - f109) / f111) + 1.0d);
                    int i19 = (int) rqeVar2.B0.top;
                    boolean z9 = rqeVar2.Q.d.size() >= min4;
                    if (z9) {
                        for (int i20 = max3; i20 < Math.min(rqeVar2.Q.d.size(), min4); i20++) {
                            if (((oqe) rqeVar2.Q.d.get(i20)).a == null) {
                                z3 = false;
                                break;
                            }
                        }
                    }
                    z3 = z9;
                    if (!z3) {
                        if (rqeVar2.o0.c()) {
                            rqeVar2.p0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (paint == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            canvas2.drawRect(rqeVar2.B0, paint);
                            canvas2.drawColor(855638016);
                        }
                    }
                    rqeVar2.g(canvas2, rqeVar2.Q, max3, min4, sh4.z(1.0f, a, rqeVar2.J1, f109), i19, roundHeight, rqeVar2.y0);
                    rqeVar = rqeVar2;
                    if (!z9) {
                        rqeVar.Q.b();
                    }
                } else {
                    rqeVar = rqeVar2;
                }
                rqeVar.A0.rewind();
                RectF rectF11 = nm.P;
                int i21 = rqeVar.K1;
                int i22 = rqeVar.J1;
                float f112 = i21 + i22;
                float f113 = rqeVar.N;
                float f114 = rqeVar.L;
                float f115 = (f113 * f114) - f50;
                float f116 = rqeVar.M;
                float f117 = rqeVar.G1;
                float f118 = (1.0f - e5) * i22;
                float f119 = (((((f115 + f116) / f48) * f117) + f112) - (f113 <= 0.0f ? i22 : 0)) - f118;
                RectF rectF12 = rqeVar.B0;
                float f120 = rectF12.top;
                float f121 = rqeVar.O;
                rectF11.set(f119, f120, (((((f114 * f121) - f50) + f116) / f48) * f117) + f112 + (f121 >= 1.0f ? i22 : 0) + f118, rectF12.bottom);
                rqeVar.A0.addRoundRect(rectF11, rqeVar.F1, Path.Direction.CW);
                canvas2.clipPath(rqeVar.A0, Region.Op.DIFFERENCE);
                canvas2.drawColor(1342177280);
                canvas2.restore();
                f13 = g3;
                f14 = g4;
                f52 = f106;
            } else {
                rqeVar = rqeVar2;
                f16 = f15;
            }
            float e6 = rqeVar.i0.e(rqeVar.R);
            float e7 = rqeVar.j0.e(rqeVar.R && rqeVar.T);
            float audioHeight = rqeVar.getAudioHeight() * e6;
            float f122 = ((rqeVar.h == null && !rqeVar.I && rqeVar.s.isEmpty()) ? 1.0f : e7) * e6;
            float f123 = f8;
            if (e6 > 0.0f) {
                float f124 = rqeVar.U;
                float f125 = rqeVar.W;
                float f126 = rqeVar.V;
                float g5 = oq1.g(f125, f126, f124, f122, f13);
                float g6 = oq1.g(rqeVar.a0, f126, f124, f122, f14);
                Paint c3 = rqeVar.q0.c(e6);
                canvas2.save();
                if (rqeVar.h == null && !rqeVar.I && rqeVar.s.isEmpty()) {
                    float f127 = rqeVar.K1 + rqeVar.J1;
                    float f128 = rqeVar.U - f50;
                    float f129 = rqeVar.G1;
                    f26 = audioHeight;
                    f27 = f122;
                    A = (((f128 + rqeVar.V) / f48) * f129) + f127;
                    f30 = ((f128 / f48) * f129) + f127;
                    f28 = g6;
                    f29 = g5;
                } else {
                    f26 = audioHeight;
                    f27 = f122;
                    float A3 = (h50.A(nm.V1(rqeVar.W, 0.0f, e7), rqeVar.V, rqeVar.U - f50, f48) * rqeVar.G1) + rqeVar.K1 + rqeVar.J1;
                    f28 = g6;
                    f29 = g5;
                    A = (h50.A(nm.V1(rqeVar.a0, 1.0f, e7), rqeVar.V, rqeVar.U - f50, f48) * rqeVar.G1) + rqeVar.K1 + rqeVar.J1;
                    f30 = A3;
                }
                RectF rectF13 = rqeVar.J0;
                float f130 = rqeVar.J1;
                rectF13.set(f30 - f130, f52 - f26, f130 + A, f52);
                RectF rectF14 = rqeVar.J0;
                float f131 = (rectF14.top * f27) + f123;
                f11 = (rectF14.bottom * f27) + f11;
                rqeVar.K0.rewind();
                rqeVar.K0.addRoundRect(rqeVar.J0, nm.M(8.0f), nm.M(8.0f), Path.Direction.CW);
                canvas2.clipPath(rqeVar.K0);
                tn0 tn0Var3 = rqeVar.o0;
                if (tn0Var3 != null && tn0Var3.c()) {
                    rqeVar.p0.a(canvas2);
                    canvas2.drawColor(yle.q1(e6, 855638016));
                } else if (c3 == null) {
                    canvas2.drawColor(yle.q1(e6, TLObject.FLAG_30));
                } else {
                    canvas2.drawRect(rqeVar.J0, c3);
                    canvas2.drawColor(yle.q1(e6, 855638016));
                }
                if (rqeVar.e0 == null || (tn0Var = rqeVar.o0) == null || !tn0Var.c()) {
                    f31 = f48;
                    paint2 = paint;
                    f32 = f2;
                    f33 = e4;
                    float f132 = f26;
                    f21 = e7;
                    f18 = e5;
                    f34 = 0.0f;
                    if (rqeVar.e0 != null && c3 != null) {
                        Paint c4 = rqeVar.r0.c(e6 * 0.4f);
                        if (c4 == null) {
                            c4 = rqeVar.L0;
                            c4.setAlpha((int) (64.0f * e6));
                        }
                        float f133 = rqeVar.k0.f(!rqeVar.b0, rqeVar.e0.e);
                        jqe jqeVar = rqeVar.e0;
                        rqeVar.b0 = jqeVar.c > 0;
                        f35 = f131;
                        rqeVar.M0.a((((rqeVar.U - f50) / f31) * rqeVar.G1) + rqeVar.K1 + rqeVar.J1, f30, A, f21, a, f132, f133, rqeVar.J0.bottom, jqeVar);
                        canvas2.drawPath(rqeVar.M0, c4);
                        if (f21 >= 1.0f) {
                            int i23 = rqeVar.K1;
                            float f134 = rqeVar.J1 + i23;
                            float f135 = rqeVar.U - f50;
                            float f136 = rqeVar.W;
                            float f137 = rqeVar.V;
                            float A4 = h50.A(f136, f137, f135, f31);
                            float f138 = rqeVar.G1;
                            float f139 = (A4 * f138) + f134;
                            float f140 = ((((rqeVar.a0 * f137) + f135) / f31) * f138) + f134;
                            float min5 = (Math.min(rqeVar.H1 - rqeVar.K1, f140) + Math.max(i23, f139)) / f32;
                            float centerY2 = rqeVar.J0.centerY();
                            float max4 = Math.max(f34, (Math.min(rqeVar.H1 - rqeVar.K1, f140) - Math.max(rqeVar.K1, f139)) - nm.M(24.0f));
                            float O = nm.O(13.0f) + ((rqeVar.Q0 == null && rqeVar.U0 == null) ? f34 : nm.O(9.66f) + nm.O(3.11f) + rqeVar.R0 + rqeVar.V0);
                            boolean z10 = O < max4;
                            float min6 = min5 - (Math.min(O, max4) / f32);
                            rqeVar.O0.setBounds((int) min6, (int) (centerY2 - (nm.M(13.0f) / f32)), (int) (nm.M(13.0f) + min6), (int) ((nm.M(13.0f) / f32) + centerY2));
                            float f141 = 1.0f - f21;
                            float f142 = f141 * 255.0f;
                            rqeVar.O0.setAlpha((int) f142);
                            rqeVar.O0.draw(canvas2);
                            float O2 = nm.O(16.11f) + min6;
                            f17 = f31;
                            f22 = f33;
                            f19 = f4;
                            f20 = f34;
                            canvas.saveLayerAlpha(0.0f, 0.0f, rqeVar.H1, rqeVar.I1, ex7.d4, 31);
                            float min7 = Math.min(f140, rqeVar.H1) - nm.M(12.0f);
                            canvas.clipRect(O2, f20, min7, rqeVar.I1);
                            if (rqeVar.Q0 != null) {
                                canvas.save();
                                y69.m(rqeVar.Q0.getHeight(), 2.0f, centerY2, O2 - rqeVar.S0, canvas);
                                rqeVar.P0.setAlpha((int) (f142 * e6));
                                rqeVar.Q0.draw(canvas);
                                canvas.restore();
                                O2 += rqeVar.R0;
                            }
                            if (rqeVar.Q0 != null && rqeVar.U0 != null) {
                                float O3 = nm.O(3.66f) + O2;
                                int alpha = rqeVar.N0.getAlpha();
                                rqeVar.N0.setAlpha((int) (alpha * f141));
                                canvas.drawCircle(nm.M(1.0f) + O3, centerY2, nm.M(1.0f), rqeVar.N0);
                                rqeVar.N0.setAlpha(alpha);
                                O2 = nm.O(4.0f) + nm.O(2.0f) + O3;
                            }
                            if (rqeVar.U0 != null) {
                                canvas.save();
                                y69.m(rqeVar.U0.getHeight(), 2.0f, centerY2, O2 - rqeVar.W0, canvas);
                                rqeVar.T0.setAlpha((int) (f142 * e6));
                                rqeVar.U0.draw(canvas);
                                canvas.restore();
                            }
                            if (!z10) {
                                rqeVar.Y0.reset();
                                rqeVar.Y0.postScale(nm.O(8.0f) / 16.0f, 1.0f);
                                rqeVar.Y0.postTranslate(min7 - nm.M(8.0f), f20);
                                rqeVar.X0.setLocalMatrix(rqeVar.Y0);
                                RectF rectF15 = rqeVar.J0;
                                canvas.drawRect(min7 - nm.M(8.0f), rectF15.top, min7, rectF15.bottom, rqeVar.Z0);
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
                    float f143 = rqeVar.k0.f(!rqeVar.b0, rqeVar.e0.e);
                    jqe jqeVar2 = rqeVar.e0;
                    rqeVar.b0 = jqeVar2.c > 0;
                    f31 = f48;
                    f33 = e4;
                    paint2 = paint;
                    f32 = f2;
                    float f144 = f26;
                    f21 = e7;
                    f18 = e5;
                    f34 = 0.0f;
                    rqeVar.M0.a((((rqeVar.U - f50) / f48) * rqeVar.G1) + rqeVar.K1 + rqeVar.J1, f30, A, f21, a, f144, f143, rqeVar.J0.bottom, jqeVar2);
                    canvas2.saveLayerAlpha(rqeVar.J0, ex7.m1, 31);
                    canvas2.clipPath(rqeVar.M0);
                    rqeVar.r0.a(canvas2);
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
            float f146 = rqeVar.K1 + rqeVar.J1;
            float f147 = rqeVar.G1;
            float f148 = (((f13 - f50) / f17) * f147) + f146;
            float f149 = (((f14 - f50) / f17) * f147) + f146;
            float max5 = !rqeVar.s.isEmpty() ? f16 : (rqeVar.R && rqeVar.h == null) ? e6 : Math.max(f19, f22);
            if (e6 > 0.0d || f22 > 0.0d || f19 > 0.0d || f16 > 0.0d) {
                rqe rqeVar3 = rqeVar;
                Paint paint6 = paint2;
                rqeVar3.f(canvas, paint6, f123, f145, f148, f149, ((rqeVar.h == null && !rqeVar.I && rqeVar.s.isEmpty()) ? nm.V1(0.6f, 1.0f, f21) * e6 : 1.0f) * max5);
                lqe lqeVar10 = rqeVar3.h;
                if (lqeVar10 != null && ((rqeVar3.R || rqeVar3.I) && (f21 > f20 || f18 > f20))) {
                    float f150 = rqeVar3.I1 - rqeVar3.L1;
                    float f151 = rqeVar3.J1 + rqeVar3.K1;
                    float f152 = lqeVar10.g;
                    float f153 = lqeVar10.e;
                    float f154 = rqeVar3.G1;
                    float f155 = ((((lqeVar10.h * f153) - f50) / f17) * f154) + f151;
                    canvas3 = canvas;
                    rqeVar3.f(canvas3, paint6, f150 - f12, f150, ((((f152 * f153) - f50) / f17) * f154) + f151, f155, 0.8f);
                } else if (rqeVar3.w == null || rqeVar3.s.size() <= 1) {
                    canvas3 = canvas;
                } else {
                    lqe lqeVar11 = rqeVar3.w;
                    RectF rectF16 = lqeVar11.j;
                    float f156 = rectF16.top;
                    float f157 = rectF16.bottom;
                    float f158 = rqeVar3.J1 + rqeVar3.K1;
                    float f159 = lqeVar11.f;
                    float f160 = lqeVar11.g;
                    float f161 = lqeVar11.e;
                    float f162 = rqeVar3.G1;
                    float f163 = (((((f160 * f161) + f159) - f50) / f17) * f162) + f158;
                    float f164 = (((((lqeVar11.h * f161) + f159) - f50) / f17) * f162) + f158;
                    canvas3 = canvas;
                    rqeVar3.f(canvas3, paint6, f156, f157, f163, f164, 0.8f);
                }
                if (rqeVar3.f0 > 1 && (lqeVar = rqeVar3.h) != null) {
                    float f165 = lqeVar.e;
                    float f166 = lqeVar.h;
                    float f167 = lqeVar.g;
                    long j5 = (long) ((f166 - f167) * f165);
                    if (j5 > 68999) {
                        float f168 = rqeVar3.K1 + rqeVar3.J1;
                        float f169 = rqeVar3.G1;
                        float f170 = ((((f167 * f165) - f50) / f17) * f169) + f168;
                        float f171 = ((((f166 * f165) - f50) / f17) * f169) + f168;
                        canvas3.save();
                        float f172 = rqeVar3.I1 - rqeVar3.L1;
                        canvas3.clipRect(f170, f172 - f12, f171, f172);
                        rqeVar3.D0.setAlpha((int) (nm.V1(0.8f, 1.0f, f3) * 255.0f));
                        long j6 = 59000;
                        int min8 = (int) Math.min(rqeVar3.f0 - 1, j5 / 59000);
                        int i24 = 1;
                        while (i24 <= min8) {
                            if (Math.min(j6, j5 - (i24 * j6)) < 1000) {
                                break;
                            }
                            float f173 = rqeVar3.K1 + rqeVar3.J1;
                            lqe lqeVar12 = rqeVar3.h;
                            float f174 = ((((((long) (lqeVar12.e * lqeVar12.g)) + r2) - f50) / f17) * rqeVar3.G1) + f173;
                            Canvas canvas4 = canvas3;
                            canvas4.drawRect(f174, (rqeVar3.I1 - rqeVar3.L1) - f12, nm.M(1.0f) + f174, rqeVar3.I1 - rqeVar3.L1, rqeVar3.D0);
                            canvas3 = canvas4;
                            StringBuilder sb = new StringBuilder("#");
                            i24++;
                            sb.append(i24);
                            canvas3.drawText(sb.toString(), f174 + nm.M(2.0f), ((rqeVar3.I1 - rqeVar3.L1) - f12) + nm.M(14.0f), rqeVar3.I0);
                            j6 = 59000;
                        }
                        canvas3.restore();
                    }
                }
                float d3 = rqeVar3.f1.d(f20);
                float contentHeight = ((rqeVar3.I1 - rqeVar3.getContentHeight()) + rqeVar3.L1) - nm.O(2.3f);
                float O4 = (rqeVar3.I1 - rqeVar3.L1) + nm.O(4.3f);
                if (d3 > f20) {
                    long j7 = rqeVar3.g1;
                    if (j7 == -1) {
                        lqe lqeVar13 = rqeVar3.h;
                        if (lqeVar13 != null) {
                            j7 = (long) (lqeVar13.e * lqeVar13.h);
                        } else {
                            lqe lqeVar14 = rqeVar3.w;
                            if (lqeVar14 != null) {
                                j7 = (long) ((lqeVar14.h - lqeVar14.g) * lqeVar14.e);
                            } else {
                                if (rqeVar3.I) {
                                    f24 = rqeVar3.L;
                                    f25 = rqeVar3.O;
                                } else {
                                    f24 = rqeVar3.V;
                                    f25 = rqeVar3.a0;
                                }
                                j7 = (long) (f24 * f25);
                            }
                        }
                    }
                    Canvas canvas5 = canvas3;
                    f23 = contentHeight;
                    rqeVar2 = rqeVar3;
                    rqeVar2.e(f23, O4, d3 * max5, j7, canvas5);
                } else {
                    f23 = contentHeight;
                    rqeVar2 = rqeVar3;
                }
                rqeVar2.e(f23, O4, (1.0f - d3) * max5, rqeVar2.e, canvas);
            } else {
                rqeVar2 = rqeVar;
            }
            if (z2) {
                canvas.restore();
            }
        }
        rqeVar2.c();
        int contentHeight2 = rqeVar2.getContentHeight();
        if (rqeVar2.c != contentHeight2) {
            rqeVar2.c = contentHeight2;
            Runnable runnable = rqeVar2.d;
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
        lqe lqeVar = this.w;
        if (lqeVar != null) {
            f4 = (lqeVar.g * lqeVar.e) + lqeVar.f;
        } else {
            f4 = this.h == null ? this.U : 0L;
        }
        float f5 = ((k + f4) - this.f) / min;
        float f6 = this.K1 + this.J1;
        float f7 = this.G1;
        gqe gqeVar = this.z1;
        float g = oq1.g(gqeVar.f, gqeVar.c.c, gqeVar.a() * f5, f7, f6);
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
        canvas.saveLayerAlpha(0.0f, 0.0f, this.H1, this.I1, ex7.d4, 31);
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
        paint4.setAlpha(ex7.d4);
        paint5.setAlpha(i);
        float f6 = f + f2;
        float f7 = (f6 - M2) / 2.0f;
        float f8 = (f6 + M2) / 2.0f;
        rectF.set(sh4.y(nm.M(this.b1 ? 2.0f : 10.0f), M, 2.0f, f3), f7, eu2.B(nm.M(this.b1 ? 2.0f : 10.0f), M, 2.0f, f3), f8);
        if (!this.b1) {
            canvas.drawRoundRect(rectF, nm.M(1.0f), nm.M(1.0f), paint5);
            if (paint != null && !this.b1) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, nm.M(1.0f), nm.M(1.0f), paint4);
            }
        }
        rectF.set(oq1.x(nm.M(this.b1 ? 2.5f : 10.0f), M, 2.0f, f4), f7, sh4.x(nm.M(this.b1 ? 2.5f : 10.0f), M, 2.0f, f4), f8);
        if (!this.b1) {
            canvas.drawRoundRect(rectF, nm.M(1.0f), nm.M(1.0f), paint5);
            if (paint != null) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, nm.M(1.0f), nm.M(1.0f), paint4);
            }
        }
        canvas.restore();
    }

    public final void g(Canvas canvas, pqe pqeVar, int i, int i2, float f, int i3, float f2, Paint paint) {
        fqe fqeVar;
        int i4;
        fqe fqeVar2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i5;
        float f7;
        pqe pqeVar2 = pqeVar;
        int i6 = pqeVar2.f;
        if (i6 != 0) {
            float a = this.z1.a();
            float f8 = i6;
            float f9 = f8 * a;
            int min = Math.min(pqeVar2.d.size(), i2);
            if (a > 1.0f) {
                if (pqeVar2.k == null && !pqeVar2.l && pqeVar2.i != null && pqeVar2.f > 0 && pqeVar2.b > 0) {
                    pqeVar2.k = new fqe(pqeVar2.q, pqeVar2.i, 0L, pqeVar2.f, pqeVar2.g, pqeVar2.h);
                }
                fqeVar = pqeVar2.k;
            } else {
                fqeVar = null;
            }
            int i7 = (int) this.z1.e;
            if (fqeVar != null) {
                long j = pqeVar2.j;
                if (j == -1) {
                    j = 0;
                }
                float f10 = pqeVar2.b / i7;
                i4 = i7;
                if (fqeVar.l != j || fqeVar.m != f10) {
                    fqeVar.a();
                    fqeVar.l = j;
                    fqeVar.m = f10;
                }
            } else {
                i4 = i7;
                if (a <= 1.0f && (fqeVar2 = pqeVar2.k) != null) {
                    fqeVar2.g();
                    pqeVar2.k = null;
                }
            }
            int i8 = -1;
            float f11 = Float.MAX_VALUE;
            int i9 = 0;
            int i10 = i;
            float f12 = f;
            while (i10 < min) {
                oqe oqeVar = (oqe) pqeVar2.d.get(i10);
                if (oqeVar.a != null && f12 < this.H1) {
                    float f13 = f12 + f9;
                    if (f13 > 0.0f) {
                        f3 = f8;
                        paint.setAlpha((int) (oqeVar.b.f(false, 1.0f) * 255.0f));
                        float height = i3 - ((int) ((oqeVar.a.getHeight() - f2) / 2.0f));
                        if (a <= 1.0f) {
                            canvas.drawBitmap(oqeVar.a, f12, height, paint);
                            f5 = a;
                            f4 = f9;
                            i10++;
                            f12 += f4;
                            pqeVar2 = pqeVar;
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
                                float d = fqeVar == null ? 0.0f : fqeVar.d(min3);
                                if (d < 1.0f) {
                                    paint.setAlpha(alpha);
                                    f7 = d;
                                    canvas.drawBitmap(oqeVar.a, max, height, paint);
                                } else {
                                    f7 = d;
                                }
                                if (f7 > 0.0f) {
                                    paint.setAlpha((int) (alpha * f7));
                                    eqe eqeVar = (eqe) fqeVar.g.get(min3);
                                    canvas.drawBitmap(eqeVar == null ? null : eqeVar.a, max, height, paint);
                                } else if (fqeVar != null && this.z1.d && fqeVar.h(min3)) {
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
                            pqeVar2 = pqeVar;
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
                pqeVar2 = pqeVar;
                f8 = f3;
                a = f5;
                f9 = f4;
                min = min;
            }
            if (fqeVar != null) {
                fqeVar.i = Math.max(fqeVar.i, (i9 / 2) + i9);
                if (i8 >= 0) {
                    fqeVar.f(i8);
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
        gqe gqeVar = this.z1;
        float g = oq1.g(gqeVar.f, gqeVar.c.c, gqeVar.a() * f3, f2, f);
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
        gqe gqeVar = this.z1;
        if (gqeVar.d) {
            if (q(this.r1 ? 0 : this.l1)) {
                gqeVar.b((this.C1 - this.f) / Math.min(getBaseDuration(), getMaxScrollDuration()));
            }
        }
    }

    public final void k(ViewGroup viewGroup, ule uleVar, tn0 tn0Var, flb flbVar) {
        int i;
        int i2 = this.p1;
        final byte b = 1;
        try {
            if (i2 == 2 && this.R) {
                cxa cxaVar = new cxa(getContext(), 0);
                cxaVar.b = 0.0f;
                cxaVar.c = 1.5f;
                cxaVar.c(this.c0);
                cxaVar.h = new ubf(this) { // from class: hqe
                    public final /* synthetic */ rqe b;

                    {
                        this.b = this;
                    }

                    @Override // ubf
                    public final void a(Object obj) {
                        byte b2 = b;
                        rqe rqeVar = this.b;
                        Float f = (Float) obj;
                        switch (b2) {
                            case 0:
                                rqeVar.h.i = f.floatValue();
                                kqe kqeVar = rqeVar.a;
                                if (kqeVar != null) {
                                    kqeVar.O(f.floatValue());
                                    break;
                                }
                                break;
                            case 1:
                                rqeVar.getClass();
                                rqeVar.c0 = f.floatValue();
                                kqe kqeVar2 = rqeVar.a;
                                if (kqeVar2 != null) {
                                    kqeVar2.n(f.floatValue());
                                    break;
                                }
                                break;
                            default:
                                rqeVar.getClass();
                                rqeVar.P = f.floatValue();
                                kqe kqeVar3 = rqeVar.a;
                                if (kqeVar3 != null) {
                                    kqeVar3.g(f.floatValue());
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
                h16 I = h16.I(viewGroup, uleVar, this);
                I.q(cxaVar);
                I.o(true);
                I.b(R.drawable.msg_delete, fj6.M0(2131744140, null), new iqe(this, (byte) 2), false);
                I.Y(5);
                I.l0 = true;
                I.d0((-(this.H1 - min2)) + nm.M(18.0f), this.J0.top);
                I.c0();
                I.U(tn0Var, -flbVar.getX(), -flbVar.getY());
                performHapticFeedback(0, 1);
            } else {
                byte b2 = 3;
                if (i2 == 1 && this.I) {
                    cxa cxaVar2 = new cxa(getContext(), 0);
                    cxaVar2.b = 0.0f;
                    cxaVar2.c = 1.5f;
                    cxaVar2.c(this.P);
                    final byte b3 = 2;
                    cxaVar2.h = new ubf(this) { // from class: hqe
                        public final /* synthetic */ rqe b;

                        {
                            this.b = this;
                        }

                        @Override // ubf
                        public final void a(Object obj) {
                            byte b22 = b3;
                            rqe rqeVar = this.b;
                            Float f = (Float) obj;
                            switch (b22) {
                                case 0:
                                    rqeVar.h.i = f.floatValue();
                                    kqe kqeVar = rqeVar.a;
                                    if (kqeVar != null) {
                                        kqeVar.O(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    rqeVar.getClass();
                                    rqeVar.c0 = f.floatValue();
                                    kqe kqeVar2 = rqeVar.a;
                                    if (kqeVar2 != null) {
                                        kqeVar2.n(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    rqeVar.getClass();
                                    rqeVar.P = f.floatValue();
                                    kqe kqeVar3 = rqeVar.a;
                                    if (kqeVar3 != null) {
                                        kqeVar3.g(f.floatValue());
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
                    h16 I2 = h16.I(viewGroup, uleVar, this);
                    I2.q(cxaVar2);
                    I2.o(true);
                    I2.b(R.drawable.msg_delete, fj6.M0(2131743903, null), new iqe(this, b2), false);
                    I2.Y(5);
                    I2.l0 = true;
                    I2.d0((-(this.H1 - min4)) + nm.M(18.0f), this.B0.top);
                    I2.c0();
                    I2.U(tn0Var, -flbVar.getX(), -flbVar.getY());
                    performHapticFeedback(0, 1);
                } else if (i2 == 0 && this.h != null) {
                    final byte b4 = 0;
                    cxa cxaVar3 = new cxa(getContext(), 0);
                    cxaVar3.b = 0.0f;
                    cxaVar3.c = 1.5f;
                    cxaVar3.c(this.h.i);
                    cxaVar3.h = new ubf(this) { // from class: hqe
                        public final /* synthetic */ rqe b;

                        {
                            this.b = this;
                        }

                        @Override // ubf
                        public final void a(Object obj) {
                            byte b22 = b4;
                            rqe rqeVar = this.b;
                            Float f = (Float) obj;
                            switch (b22) {
                                case 0:
                                    rqeVar.h.i = f.floatValue();
                                    kqe kqeVar = rqeVar.a;
                                    if (kqeVar != null) {
                                        kqeVar.O(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    rqeVar.getClass();
                                    rqeVar.c0 = f.floatValue();
                                    kqe kqeVar2 = rqeVar.a;
                                    if (kqeVar2 != null) {
                                        kqeVar2.n(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    rqeVar.getClass();
                                    rqeVar.P = f.floatValue();
                                    kqe kqeVar3 = rqeVar.a;
                                    if (kqeVar3 != null) {
                                        kqeVar3.g(f.floatValue());
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    h16 I3 = h16.I(viewGroup, uleVar, this);
                    I3.q(cxaVar3);
                    I3.Y(5);
                    I3.l0 = true;
                    I3.d0(nm.M(18.0f), this.x0.top);
                    I3.c0();
                    I3.U(tn0Var, -flbVar.getX(), -flbVar.getY());
                    performHapticFeedback(0, 1);
                } else {
                    if (i2 != 3 || (i = this.q1) < 0) {
                        return;
                    }
                    ArrayList arrayList = this.s;
                    if (i >= arrayList.size()) {
                        return;
                    }
                    lqe lqeVar = (lqe) arrayList.get(this.q1);
                    cxa cxaVar4 = new cxa(getContext(), 0);
                    cxaVar4.b = 0.0f;
                    cxaVar4.c = 1.5f;
                    cxaVar4.c(lqeVar.i);
                    cxaVar4.h = new yn9(this, lqeVar, (byte) 26);
                    h16 I4 = h16.I(viewGroup, uleVar, this);
                    I4.q(cxaVar4);
                    I4.Y(5);
                    I4.l0 = true;
                    I4.d0(nm.M(18.0f), lqeVar.j.top);
                    I4.c0();
                    I4.U(tn0Var, -flbVar.getX(), -flbVar.getY());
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
        lqe lqeVar = this.h;
        if (lqeVar == null && !this.I) {
            long j5 = this.U;
            long k3 = Utilities.k(j5 + ((long) f), 0L, -(this.V - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.U = k3;
            float f5 = k3 - j5;
            this.W = Utilities.i(this.W - (f5 / this.V), 1.0f, 0.0f);
            this.a0 = Utilities.i(this.a0 - (f5 / this.V), 1.0f, 0.0f);
            kqe kqeVar = this.a;
            if (kqeVar != null) {
                kqeVar.Z(this.W);
                this.a.Y(this.a0);
            }
        } else if (this.T) {
            if (lqeVar != null) {
                float f6 = lqeVar.g;
                long j6 = lqeVar.e;
                f2 = j6 * f6;
                float f7 = lqeVar.h;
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
                kqe kqeVar2 = this.a;
                if (kqeVar2 != null) {
                    kqeVar2.Z(this.W);
                    this.a.Y(this.a0);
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
                kqe kqeVar3 = this.a;
                if (kqeVar3 != null) {
                    kqeVar3.Z(this.W);
                    this.a.Y(this.a0);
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
        kqe kqeVar4 = this.a;
        if (kqeVar4 != null) {
            kqeVar4.r0(this.U + ((long) (this.W * this.V)));
        }
        if (!this.s1) {
            kqe kqeVar5 = this.a;
            if (kqeVar5 != null) {
                kqeVar5.H(true);
                lqe lqeVar2 = this.h;
                if (lqeVar2 != null) {
                    long j18 = this.U + ((long) (this.W * this.V));
                    float f17 = lqeVar2.h;
                    float f18 = lqeVar2.e;
                    k2 = Utilities.k(j18, (long) (f17 * f18), (long) (lqeVar2.g * f18));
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
                kqe kqeVar6 = this.a;
                this.e = k2;
                kqeVar6.r(k2, false);
                return;
            }
            if (!this.x1) {
                return;
            }
        }
        lqe lqeVar3 = this.h;
        if (lqeVar3 != null) {
            long j21 = this.U + ((long) (this.W * this.V));
            float f22 = lqeVar3.h;
            float f23 = lqeVar3.e;
            k = Utilities.k(j21, (long) (f22 * f23), (long) (lqeVar3.g * f23));
            this.e = k;
        } else if (!this.I || lqeVar3 == null) {
            float f24 = this.W;
            long j22 = this.V;
            k = Utilities.k((long) (f24 * j22), j22, 0L);
            this.e = k;
        } else {
            long j23 = this.U + ((long) (this.W * this.V));
            float f25 = this.O;
            float f26 = lqeVar3.e;
            k = Utilities.k(j23, (long) (f25 * f26), (long) (this.N * f26));
            this.e = k;
        }
        kqe kqeVar7 = this.a;
        if (kqeVar7 != null) {
            kqeVar7.r(k, false);
        }
    }

    public final void o(lqe lqeVar, float f) {
        long k;
        long k2;
        long j;
        long j2;
        long j3;
        long j4;
        if (lqeVar != null) {
            lqe lqeVar2 = this.w;
            if (lqeVar2 != lqeVar && lqeVar2 != null) {
                if (this.n == this.s.indexOf(lqeVar)) {
                    lqe lqeVar3 = this.w;
                    float f2 = lqeVar3.e;
                    float f3 = lqeVar.h;
                    float f4 = lqeVar.e;
                    long j5 = (long) ((f2 * 1.0f) - (f3 * f4));
                    float f5 = lqeVar.g;
                    long j6 = (long) ((f2 * 0.0f) - (f5 * f4));
                    float min = Math.min(f3 - f5, ((lqeVar3.h - lqeVar3.g) * f2) / f4);
                    long j7 = lqeVar.f;
                    long j8 = (long) f;
                    long j9 = j7 + j8;
                    if (j9 > j5) {
                        float i = Utilities.i((((this.w.h * r2.e) - j7) - j8) / lqeVar.e, 1.0f, min);
                        lqeVar.h = i;
                        float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                        lqeVar.g = i2;
                        lqe lqeVar4 = this.w;
                        float f6 = lqeVar4.h;
                        float f7 = lqeVar4.e;
                        float f8 = lqeVar.h;
                        float f9 = lqeVar.e;
                        long j10 = (long) ((f6 * f7) - (f8 * f9));
                        long j11 = (long) ((lqeVar4.g * f7) - (i2 * f9));
                        if (j10 < j11) {
                            j4 = j11;
                            j3 = j10;
                        } else {
                            j3 = j11;
                            j4 = j10;
                        }
                        lqeVar.f = Utilities.k(lqeVar.f + j8, j4, j3);
                        kqe kqeVar = this.a;
                        if (kqeVar != null) {
                            kqeVar.X(lqeVar.g, lqeVar.a);
                            this.a.d0(lqeVar.h, lqeVar.a);
                        }
                    } else if (j9 < j6) {
                        float i3 = Utilities.i((((this.w.g * r2.e) - j7) - j8) / lqeVar.e, 1.0f - min, 0.0f);
                        lqeVar.g = i3;
                        float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                        lqeVar.h = i4;
                        lqe lqeVar5 = this.w;
                        float f10 = lqeVar5.h;
                        float f11 = lqeVar5.e;
                        float f12 = lqeVar.e;
                        long j12 = (long) ((f10 * f11) - (i4 * f12));
                        long j13 = (long) ((lqeVar5.g * f11) - (lqeVar.g * f12));
                        if (j12 < j13) {
                            j2 = j13;
                            j = j12;
                        } else {
                            j = j13;
                            j2 = j12;
                        }
                        lqeVar.f = Utilities.k(lqeVar.f + j8, j2, j);
                        kqe kqeVar2 = this.a;
                        if (kqeVar2 != null) {
                            kqeVar2.X(lqeVar.g, lqeVar.a);
                            this.a.d0(lqeVar.h, lqeVar.a);
                        }
                    } else {
                        lqeVar.f = j9;
                    }
                } else {
                    long j14 = lqeVar.f + ((long) f);
                    float baseDuration = getBaseDuration();
                    float f13 = lqeVar.e;
                    lqeVar.f = Utilities.k(j14, (long) (baseDuration - (lqeVar.h * f13)), (long) ((-lqeVar.g) * f13));
                }
            }
            invalidate();
            kqe kqeVar3 = this.a;
            if (kqeVar3 != null) {
                kqeVar3.l0(lqeVar.a, lqeVar.f);
            }
            if (!this.s1) {
                kqe kqeVar4 = this.a;
                if (kqeVar4 != null) {
                    kqeVar4.H(true);
                    lqe lqeVar6 = this.w;
                    if (lqeVar6 == lqeVar || lqeVar6 == null) {
                        float f14 = lqeVar.g;
                        long j15 = lqeVar.e;
                        k2 = Utilities.k((long) (f14 * j15), j15, 0L);
                    } else {
                        long j16 = lqeVar.f + ((long) (lqeVar.g * lqeVar.e));
                        float f15 = lqeVar6.h;
                        float f16 = lqeVar6.e;
                        k2 = Utilities.k(j16, (long) (f15 * f16), (long) (lqeVar6.g * f16));
                    }
                    lqe lqeVar7 = this.w;
                    if (lqeVar7 != lqeVar && lqeVar7 != null && Math.abs(this.e - k2) > 400) {
                        this.g1 = this.e;
                        this.f1.f(true, 1.0f);
                    }
                    kqe kqeVar5 = this.a;
                    this.e = k2;
                    kqeVar5.r(k2, false);
                    return;
                }
                if (!this.x1) {
                    return;
                }
            }
            lqe lqeVar8 = this.w;
            if (lqeVar8 == lqeVar || lqeVar8 == null) {
                float f17 = lqeVar.g;
                long j17 = lqeVar.e;
                k = Utilities.k((long) (f17 * j17), j17, 0L);
                this.e = k;
            } else {
                long j18 = lqeVar.f + ((long) (lqeVar.g * lqeVar.e));
                float f18 = lqeVar8.h;
                float f19 = lqeVar8.e;
                k = Utilities.k(j18, (long) (f18 * f19), (long) (lqeVar8.g * f19));
                this.e = k;
            }
            kqe kqeVar6 = this.a;
            if (kqeVar6 != null) {
                kqeVar6.r(k, false);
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
        lqe lqeVar = this.h;
        if (lqeVar != null && lqeVar.d != null && lqeVar.c == null) {
            lqeVar.a(false);
        }
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                lqe lqeVar2 = (lqe) obj;
                if (lqeVar2.d != null && lqeVar2.c == null) {
                    lqeVar2.a(false);
                    lqeVar2.b();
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
        xy9 xy9Var;
        VelocityTracker velocityTracker;
        kqe kqeVar;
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
        lqe lqeVar = this.h;
        ArrayList arrayList = this.s;
        if (lqeVar != null || !arrayList.isEmpty() || this.R || this.I) {
            float timelineHeight = this.I1 - getTimelineHeight();
            if (motionEvent.getAction() != 0 || motionEvent.getY() >= timelineHeight) {
                long currentTimeMillis = System.currentTimeMillis();
                int action = motionEvent.getAction();
                c5a c5aVar = this.a1;
                sve sveVar = this.B1;
                iqe iqeVar = this.A1;
                g6b g6bVar = this.c1;
                gqe gqeVar = this.z1;
                if (action == 0) {
                    xy9 xy9Var2 = this.h1;
                    if (xy9Var2 != null) {
                        nm.r(xy9Var2);
                        this.h1 = null;
                    }
                    c5aVar.a();
                    gqeVar.d = false;
                    if (gqeVar.j) {
                        gqeVar.j = false;
                        gqeVar.a.removeCallbacks(gqeVar.r);
                    }
                    gqeVar.c.f(true, 0.0f);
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
                            float Y1 = nm.Y1(((lqe) arrayList.get(i2)).k.c, nm.M(28.0f), nm.M(38.0f));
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
                    nm.r(g6bVar);
                    nm.r(iqeVar);
                    sveVar.c();
                    this.m1 = -1;
                    if (this.l1 == 0) {
                        int i4 = this.o1;
                        this.m1 = d(motionEvent, true);
                        this.n1 = this.o1;
                        this.o1 = i4;
                    }
                    if (i(this.l1) || i(this.m1)) {
                        nm.i3(iqeVar, ViewConfiguration.getLongPressTimeout());
                    } else if (!this.b1) {
                        nm.i3(g6bVar, ViewConfiguration.getLongPressTimeout());
                    }
                } else if (motionEvent.getAction() == 2) {
                    float x2 = motionEvent.getX() - this.k1;
                    if (!gqeVar.d && Math.abs(motionEvent.getX() - this.y1) > nm.e) {
                        nm.r(iqeVar);
                    }
                    if (this.n0 && (this.s1 || gqeVar.d || Math.abs(x2) > nm.e)) {
                        b(motionEvent.getX(), x2 / gqeVar.a(), currentTimeMillis - this.i1 < 350);
                        this.k1 = motionEvent.getX();
                        j();
                        boolean z2 = x2 != 0.0f;
                        if (gqeVar.d && q(this.l1)) {
                            gqeVar.d(this.D1, z2);
                        }
                        y();
                    }
                    if (gqeVar.d) {
                        gqeVar.f(motionEvent.getX(), this.K1 + this.J1, this.G1);
                    }
                    if (this.s1) {
                        nm.r(g6bVar);
                    }
                    int i5 = this.l1;
                    if ((i5 == 1 || i5 == 5 || i5 == 8) && (velocityTracker6 = this.v1) != null) {
                        velocityTracker6.addMovement(motionEvent);
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    nm.r(g6bVar);
                    nm.r(iqeVar);
                    if (motionEvent.getAction() == 1 && !gqeVar.d && this.s1 && i(this.l1) && !mk7.g1().getBoolean("timelinePrecisionTipShown", false) && q(this.l1)) {
                        gqe.c();
                        sveVar.j(h(this.l1), ((this.I1 - getContentHeight()) + this.L1) - nm.O(4.0f), fj6.M0(2131743551, null));
                    }
                    View view = gqeVar.a;
                    if (gqeVar.d) {
                        gqeVar.d = false;
                        if (gqeVar.j) {
                            gqeVar.j = false;
                            view.removeCallbacks(gqeVar.r);
                        }
                        view.invalidate();
                    }
                    sveVar.b();
                    c5aVar.a();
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
                                    lqe lqeVar2 = this.h;
                                    if (lqeVar2 != null) {
                                        float f15 = lqeVar2.h;
                                        float f16 = lqeVar2.e;
                                        j2 = (long) ((f15 * f16) - 0.0f);
                                        j = (long) ((lqeVar2.g * f16) - this.V);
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
                                    lqe lqeVar3 = this.h;
                                    if (lqeVar3 != null) {
                                        float f21 = lqeVar3.h;
                                        float f22 = lqeVar3.e;
                                        j4 = (long) ((f21 * f22) - 0.0f);
                                        j3 = (long) ((lqeVar3.g * f22) - this.L);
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
                            xy9Var = this.h1;
                            if (xy9Var != null) {
                                nm.r(xy9Var);
                                this.h1 = null;
                            }
                            if (this.s1 && z && (kqeVar = this.a) != null) {
                                kqeVar.H(false);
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
                                            this.a.d(((lqe) arrayList.get(this.q1)).a);
                                        }
                                        invalidate();
                                    }
                                }
                                if (i13 == 2 && !this.T) {
                                    this.T = true;
                                    this.K = false;
                                    kqe kqeVar2 = this.a;
                                    if (kqeVar2 != null) {
                                        kqeVar2.W(false);
                                    }
                                    invalidate();
                                } else if (i13 == 1 && !this.K) {
                                    this.T = false;
                                    this.K = true;
                                    kqe kqeVar3 = this.a;
                                    if (kqeVar3 != null) {
                                        kqeVar3.W(true);
                                    }
                                    invalidate();
                                } else if (i13 != 2 && this.T) {
                                    this.T = false;
                                    this.K = false;
                                    kqe kqeVar4 = this.a;
                                    if (kqeVar4 != null) {
                                        kqeVar4.W(false);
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
                                    kqe kqeVar5 = this.a;
                                    if (kqeVar5 != null) {
                                        kqeVar5.W(false);
                                    }
                                    invalidate();
                                }
                            } else {
                                long i16 = (long) Utilities.i(((((motionEvent.getX() - this.K1) - this.J1) / this.G1) * Math.min(getBaseDuration(), getMaxScrollDuration())) + this.f, getBaseDuration(), 0.0f);
                                lqe lqeVar4 = this.h;
                                float f25 = lqeVar4.h - lqeVar4.g;
                                lqeVar4.g = (1.0f - f25) * (i16 / getBaseDuration());
                                lqe lqeVar5 = this.h;
                                float f26 = lqeVar5.g;
                                lqeVar5.h = f25 + f26;
                                kqe kqeVar6 = this.a;
                                if (kqeVar6 != null) {
                                    kqeVar6.z(true, f26);
                                    this.a.e0(this.h.h);
                                }
                                invalidate();
                            }
                        } else if (this.p1 == 10 && (runnable = this.b) != null) {
                            runnable.run();
                        }
                    }
                    z = true;
                    xy9Var = this.h1;
                    if (xy9Var != null) {
                    }
                    if (this.s1) {
                        kqeVar.H(false);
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
        lqe lqeVar = this.h;
        float f = (lqeVar.h + lqeVar.g) / 2.0f;
        long j = lqeVar.e;
        this.f = Utilities.k((long) ((f * j) - (min / 2.0f)), j - min, 0L);
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q(int i) {
        lqe lqeVar;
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
                lqeVar = (lqe) arrayList.get(this.o1);
                if (i != 0) {
                    long k = Utilities.k(this.e, getBaseDuration(), 0L);
                    this.D1 = k;
                    float f4 = k;
                    lqe lqeVar2 = this.w;
                    if (lqeVar2 != null) {
                        f = (lqeVar2.g * lqeVar2.e) + lqeVar2.f;
                    } else {
                        f = this.h == null ? this.U : 0L;
                    }
                    this.C1 = f4 + f;
                    return true;
                }
                if (i == 2 || i == 3) {
                    lqe lqeVar3 = this.h;
                    if (lqeVar3 == null) {
                        return false;
                    }
                    float f5 = (i == 2 ? lqeVar3.g : lqeVar3.h) * lqeVar3.e;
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
                                if ((i != 13 && i != 14) || lqeVar == null) {
                                    return false;
                                }
                                this.D1 = (long) ((i == 13 ? lqeVar.g : lqeVar.h) * lqeVar.e);
                                this.C1 = lqeVar.f + r2;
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
        lqeVar = null;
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
        lqe lqeVar = this.h;
        ArrayList arrayList = this.s;
        if (lqeVar == null && !this.R && arrayList.isEmpty()) {
            return false;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        gqe gqeVar = this.z1;
        float a = ((((f - this.K1) - this.J1) / this.G1) - (gqeVar.f * gqeVar.c.c)) / gqeVar.a();
        lqe lqeVar2 = this.w;
        long j = lqeVar2 != null ? (long) ((lqeVar2.g * lqeVar2.e) + lqeVar2.f) : 0L;
        float f2 = a * min;
        if (lqeVar2 == null) {
            j = this.h == null ? this.U : 0L;
        }
        long i = (long) Utilities.i((f2 - j) + this.f, getBaseDuration(), 0.0f);
        lqe lqeVar3 = this.h;
        if (lqeVar3 != null) {
            float f3 = i / lqeVar3.e;
            if (f3 < lqeVar3.g || f3 > lqeVar3.h) {
                return false;
            }
        }
        lqe lqeVar4 = this.w;
        if (lqeVar4 != null && (i < 0 || i >= ((long) ((lqeVar4.h - lqeVar4.g) * lqeVar4.e)))) {
            return false;
        }
        if (this.R && lqeVar3 == null && arrayList.isEmpty()) {
            float f4 = i / this.V;
            if (f4 < this.W || f4 > this.a0) {
                return false;
            }
        }
        this.e = i;
        invalidate();
        kqe kqeVar = this.a;
        if (kqeVar != null) {
            kqeVar.r(i, z);
        }
        xy9 xy9Var = this.h1;
        if (xy9Var != null) {
            nm.r(xy9Var);
            this.h1 = null;
        }
        if (!z) {
            return true;
        }
        xy9 xy9Var2 = new xy9(this, i, (byte) 11);
        this.h1 = xy9Var2;
        nm.i3(xy9Var2, 150L);
        return true;
    }

    public void setCollage(ArrayList<fib> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        pqe pqeVar;
        int i = 0;
        while (true) {
            arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            lqe lqeVar = (lqe) arrayList2.get(i);
            if (lqeVar != null && (pqeVar = lqeVar.c) != null) {
                pqeVar.a();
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
            jqe jqeVar = (jqe) arrayList3.get(i2);
            if (jqeVar != null) {
                jqeVar.a();
            }
            i2++;
        }
        arrayList3.clear();
        this.l0.f(true, 1.0f);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(null);
                fib fibVar = arrayList.get(i3);
                if (fibVar.K) {
                    lqe lqeVar2 = new lqe(this);
                    lqeVar2.a = i3;
                    lqeVar2.b = false;
                    lqeVar2.d = fibVar.L.getAbsolutePath();
                    lqeVar2.e = fibVar.h0;
                    lqeVar2.f = fibVar.X;
                    lqeVar2.i = fibVar.P;
                    lqeVar2.g = fibVar.V;
                    lqeVar2.h = fibVar.W;
                    lqeVar2.a(false);
                    lqeVar2.b();
                    arrayList2.add(lqeVar2);
                }
            }
        }
        w();
        this.n = 0;
    }

    public void setDelegate(kqe kqeVar) {
        this.a = kqeVar;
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
        lqe lqeVar = this.h;
        if (lqeVar != null) {
            if (j < this.e) {
                float f = j;
                float f2 = lqeVar.e;
                if (f <= (lqeVar.g * f2) + 240.0f) {
                }
            }
        }
        if (this.R && !this.I && lqeVar == null) {
            if (j < this.e) {
                float f3 = j;
                float f4 = this.V;
                if (f3 <= (this.W * f4) + 240.0f) {
                }
            }
        }
        if (this.I && lqeVar == null) {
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
        lqe lqeVar = this.h;
        if (lqeVar == null) {
            return;
        }
        lqeVar.g = f;
        invalidate();
    }

    public void setVideoRight(float f) {
        lqe lqeVar = this.h;
        if (lqeVar == null) {
            return;
        }
        lqeVar.h = f;
        invalidate();
    }

    public final void t(String str, long j, long j2, float f, float f2, float f3, boolean z) {
        boolean z2;
        long j3;
        boolean z3;
        lqe lqeVar;
        if (TextUtils.equals(this.J, str)) {
            return;
        }
        pqe pqeVar = this.Q;
        if (pqeVar != null) {
            pqeVar.a();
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
            if (getMeasuredWidth() <= 0 || this.Q != null || ((lqeVar = this.h) != null && lqeVar.e < 1)) {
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
                lqe lqeVar2 = this.h;
                j3 = j4;
                z2 = false;
                z3 = true;
                this.Q = new pqe(this, false, str2, i3, M, valueOf, lqeVar2 != null ? lqeVar2.e : getMaxScrollDuration(), -1L, -1L, new iqe(this, b));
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
        lqe lqeVar = this.h;
        if (TextUtils.equals(lqeVar == null ? null : lqeVar.d, str)) {
            return;
        }
        lqe lqeVar2 = this.h;
        if (lqeVar2 != null) {
            pqe pqeVar = lqeVar2.c;
            if (pqeVar != null) {
                pqeVar.a();
                this.h.c = null;
            }
            this.h = null;
        }
        if (str != null) {
            this.f = 0L;
            lqe lqeVar3 = new lqe(this);
            this.h = lqeVar3;
            lqeVar3.b = z;
            lqeVar3.d = str;
            lqeVar3.e = j;
            lqeVar3.i = f;
            lqeVar3.a(false);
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
                this.e0 = new jqe(this, this.S, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                this.b0 = false;
                this.k0.f(true, 1.0f);
            }
        }
    }

    public final void w() {
        k3a k3aVar = new k3a((byte) 25);
        ArrayList arrayList = this.s;
        Collections.sort(arrayList, k3aVar);
        lqe lqeVar = arrayList.isEmpty() ? null : (lqe) arrayList.get(0);
        this.w = lqeVar;
        if (lqeVar != null) {
            long j = lqeVar.f;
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
            gqe gqeVar = this.z1;
            gqeVar.g(f2, round);
            gqeVar.f(this.k1, this.K1 + this.J1, this.G1);
            gqeVar.d(this.D1, false);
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
        gqe gqeVar = this.z1;
        if ((!gqeVar.d && !this.s1) || !q(i2)) {
            this.B1.b();
            return;
        }
        float h = h(i2);
        float contentHeight = ((this.I1 - getContentHeight()) + this.L1) - nm.O(4.0f);
        long j3 = this.D1;
        long j4 = -1;
        if (gqeVar.d) {
            if (i2 == 2 || i2 == 3) {
                lqe lqeVar = this.h;
                if (lqeVar != null) {
                    f = lqeVar.h - lqeVar.g;
                    j = lqeVar.e;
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
                        lqe lqeVar2 = (lqe) arrayList.get(this.o1);
                        f = lqeVar2.h - lqeVar2.g;
                        j = lqeVar2.e;
                        j4 = (long) (f * j);
                    }
                }
                j4 = (long) (f2 * j2);
            }
        }
        this.B1.i(h, contentHeight, j3, j4);
    }
}
