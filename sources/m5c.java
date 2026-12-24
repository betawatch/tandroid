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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class m5c extends View {
    public final Paint A0;
    public long A1;
    public final Paint B0;
    public int B1;
    public final Paint C0;
    public final float[] C1;
    public final Paint D0;
    public int D1;
    private final Path E;
    public final Paint E0;
    public int E1;
    public boolean F;
    public final TextPaint F0;
    public int F1;
    public String G;
    public final RectF G0;
    public int G1;
    public boolean H;
    private final Path H0;
    public int H1;
    public long I;
    public final Paint I0;
    public int I1;
    public long J;
    public final l5c J0;
    public float K;
    public final Paint K0;
    public float L;
    public final Drawable L0;
    public float M;
    public final TextPaint M0;
    public k5c N;
    public StaticLayout N0;
    public boolean O;
    public float O0;
    public String P;
    public float P0;
    public boolean Q;
    public final TextPaint Q0;
    public long R;
    public StaticLayout R0;
    public long S;
    public float S0;
    public float T;
    public float T0;
    public float U;
    public final LinearGradient U0;
    public boolean V;
    public final Matrix V0;
    public float W;
    public final Paint W0;
    public final x5a X0;
    public boolean Y0;
    public final y7b Z0;
    public f5c a;
    public boolean a0;
    public long a1;
    public Runnable b;
    public e5c b0;
    public long b1;
    public int c;
    public int c0;
    public final gn c1;
    public Runnable d;
    public final gn d0;
    public long d1;
    public long e;
    public final gn e0;
    public fr9 e1;
    public long f;
    public final gn f0;
    public long f1;
    public final gn g0;
    public long g1;
    public g5c h;
    public final gn h0;
    public float h1;
    public final gn i0;
    public int i1;
    public final gn j0;
    public int j1;
    public boolean k0;
    public int k1;
    public final an0 l0;
    public int l1;
    public final en0 m0;
    public int m1;
    public int n;
    public final en0 n0;
    public int n1;
    public final en0 o0;
    public boolean o1;
    public final RectF p0;
    public boolean p1;
    private final Path q0;
    public float q1;
    public final ArrayList r;
    public final dxb r0;
    public boolean r1;
    public final ArrayList s;
    public final Drawable s0;
    public VelocityTracker s1;
    public final l5c t0;
    public boolean t1;
    public final RectF u0;
    public boolean u1;
    public final Paint v0;
    public float v1;
    public g5c w;
    private final Path w0;
    public final b5c w1;
    public final Paint x;
    private final Path x0;
    public final d5c x1;
    private final Path y;
    public final RectF y0;
    public final qac y1;
    private final Path z0;
    public float z1;

    public m5c(Context context, ViewGroup viewGroup, knb knbVar, k0c k0cVar, an0 an0Var) {
        super(context);
        this.n = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new Paint(3);
        this.y = new Path();
        this.E = new Path();
        this.c0 = 1;
        a73 a73Var = a73.h;
        this.d0 = new gn(this, 0L, 360L, a73Var);
        this.e0 = new gn(360L, this, a73Var);
        this.f0 = new gn(this, 0L, 360L, a73Var);
        this.g0 = new gn(360L, this, a73Var);
        this.h0 = new gn(this, 0L, 360L, a73Var);
        this.i0 = new gn(this, 0L, 360L, a73Var);
        this.j0 = new gn(this, 0L, 320L, a73Var);
        this.k0 = true;
        this.p0 = new RectF();
        this.q0 = new Path();
        this.t0 = new l5c();
        this.u0 = new RectF();
        this.v0 = new Paint(3);
        this.w0 = new Path();
        this.x0 = new Path();
        this.y0 = new RectF();
        this.z0 = new Path();
        Paint paint = new Paint(1);
        this.A0 = paint;
        Paint paint2 = new Paint(1);
        this.B0 = paint2;
        Paint paint3 = new Paint(1);
        this.C0 = paint3;
        Paint paint4 = new Paint(1);
        this.D0 = paint4;
        Paint paint5 = new Paint(1);
        this.E0 = paint5;
        TextPaint textPaint = new TextPaint(1);
        this.F0 = textPaint;
        this.G0 = new RectF();
        this.H0 = new Path();
        Paint paint6 = new Paint(1);
        this.I0 = paint6;
        this.J0 = new l5c();
        Paint paint7 = new Paint(1);
        this.K0 = paint7;
        TextPaint textPaint2 = new TextPaint(1);
        this.M0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.Q0 = textPaint3;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 16.0f, 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.U0 = linearGradient;
        this.V0 = new Matrix();
        Paint paint8 = new Paint(1);
        this.W0 = paint8;
        this.X0 = new x5a(getContext(), null);
        this.a1 = -1L;
        this.b1 = -1L;
        this.c1 = new gn(0.0f, this, 0L, 340L, a73Var);
        this.d1 = -1L;
        this.i1 = -1;
        this.j1 = -1;
        this.k1 = -1;
        this.l1 = -1;
        this.m1 = -1;
        this.n1 = -1;
        this.q1 = 1.0f;
        this.t1 = true;
        this.u1 = false;
        this.w1 = new b5c(this, new ztb(this, (byte) 4));
        this.x1 = new d5c(this, (byte) 0);
        this.y1 = new qac(this);
        this.C1 = new float[8];
        paint7.setColor(ConnectionsManager.DEFAULT_DATACENTER_ID);
        textPaint2.setTextSize(bm.M(12.0f));
        textPaint2.setTypeface(bm.o());
        textPaint2.setColor(-1);
        textPaint3.setTextSize(bm.M(12.0f));
        textPaint3.setColor(-1);
        paint6.setColor(1090519039);
        paint8.setShader(linearGradient);
        paint8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        paint.setShadowLayer(bm.M(1.0f), 0.0f, bm.M(1.0f), 436207616);
        textPaint.setTextSize(bm.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(bm.M(2.0f), 0.0f, bm.M(2.0f), TLObject.FLAG_30);
        textPaint.setTypeface(bm.o());
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint3.setColor(-16777216);
        paint5.setColor(-1);
        paint4.setColor(637534208);
        this.r0 = new dxb(wi6.M0(2131743934, null), 12.0f, bm.o());
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.timeline).mutate();
        this.s0 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.filled_widget_music).mutate();
        this.L0 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.l0 = an0Var;
        this.m0 = new en0(an0Var, this, 0, false);
        this.n0 = new en0(an0Var, this, 3, false);
        this.o0 = new en0(an0Var, this, 4, false);
        this.Z0 = new y7b(this, viewGroup, k0cVar, an0Var, knbVar, (byte) 9);
    }

    private float getAudioHeight() {
        return bm.Y1(this.g0.e(this.Q), bm.M(28.0f), bm.M(38.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getBaseDuration() {
        g5c g5cVar = this.h;
        if (g5cVar != null) {
            return Math.max(1L, g5cVar.e);
        }
        g5c g5cVar2 = this.w;
        return g5cVar2 != null ? Math.max(1L, g5cVar2.e) : this.F ? Math.max(1L, this.I) : Math.max(1L, this.S);
    }

    private float getCollageHeight() {
        ArrayList arrayList = this.s;
        if (arrayList.isEmpty()) {
            return 0.0f;
        }
        float f = 0.0f;
        for (int i = 0; i < arrayList.size(); i++) {
            if (f > 0.0f) {
                f += bm.M(4.0f);
            }
            f += bm.Y1(((g5c) arrayList.get(i)).k.c, bm.M(28.0f), bm.M(38.0f));
        }
        return f;
    }

    private float getRoundHeight() {
        if (this.F) {
            return bm.Y1(this.e0.e(this.H), bm.M(28.0f), bm.M(38.0f));
        }
        return 0.0f;
    }

    private float getVideoHeight() {
        if (this.h == null) {
            return 0.0f;
        }
        return bm.Y1(r2.k.c, bm.M(28.0f), bm.M(38.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:165:0x0513, code lost:
    
        if (r24.u1 != false) goto L183;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x07a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(float f, float f2, boolean z) {
        float w;
        float w2;
        float w3;
        boolean z2;
        float w4;
        boolean z3;
        f5c f5cVar;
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
        g5c g5cVar = this.h;
        if (g5cVar != null) {
            int i2 = this.i1;
            if (i2 == 1) {
                this.f = (long) Utilities.i(this.f - ((f2 / this.D1) * min), g5cVar.e - min, 0.0f);
                invalidate();
                if (!this.p1) {
                    this.q1 = 1.0f;
                }
                this.p1 = true;
                this.o1 = false;
                return;
            }
            if (i2 == 2 || i2 == 3 || i2 == 4) {
                float f3 = g5cVar.e;
                float f4 = (min / f3) * (f2 / this.D1);
                if (i2 == 2) {
                    g5cVar.g = Utilities.i(g5cVar.g + f4, g5cVar.h - (1000.0f / f3), 0.0f);
                    f5c f5cVar2 = this.a;
                    if (f5cVar2 != null) {
                        f5cVar2.v(false, this.h.g);
                    }
                    g5c g5cVar2 = this.h;
                    float f5 = g5cVar2.h - g5cVar2.g;
                    float l = l();
                    g5c g5cVar3 = this.h;
                    if (f5 > l / g5cVar3.e) {
                        g5cVar3.h = j47.w(l(), this.h.e, g5cVar3.g, 1.0f);
                        f5c f5cVar3 = this.a;
                        if (f5cVar3 != null) {
                            f5cVar3.b0(this.h.h);
                        }
                    }
                } else if (i2 == 3) {
                    g5cVar.h = Utilities.i(g5cVar.h + f4, 1.0f, (1000.0f / f3) + g5cVar.g);
                    f5c f5cVar4 = this.a;
                    if (f5cVar4 != null) {
                        f5cVar4.b0(this.h.h);
                    }
                    g5c g5cVar4 = this.h;
                    float f6 = g5cVar4.h - g5cVar4.g;
                    float l2 = l();
                    g5c g5cVar5 = this.h;
                    if (f6 > l2 / g5cVar5.e) {
                        g5cVar5.g = xr1.w(l(), this.h.e, g5cVar5.h, 0.0f);
                        f5c f5cVar5 = this.a;
                        if (f5cVar5 != null) {
                            f5cVar5.v(false, this.h.g);
                        }
                    }
                } else if (i2 == 4) {
                    float min2 = f4 > 0.0f ? Math.min(1.0f - g5cVar.h, f4) : Math.max(-g5cVar.g, f4);
                    g5c g5cVar6 = this.h;
                    float f7 = g5cVar6.g + min2;
                    g5cVar6.g = f7;
                    g5cVar6.h += min2;
                    f5c f5cVar6 = this.a;
                    if (f5cVar6 != null) {
                        f5cVar6.v(false, f7);
                        this.a.b0(this.h.h);
                    }
                }
                float f8 = this.e;
                g5c g5cVar7 = this.h;
                float f9 = g5cVar7.e;
                float f10 = f8 / f9;
                float f11 = g5cVar7.g;
                if (f10 < f11 || f10 > g5cVar7.h) {
                    long j5 = (long) (f11 * f9);
                    this.e = j5;
                    f5c f5cVar7 = this.a;
                    if (f5cVar7 != null) {
                        f5cVar7.p(j5, false);
                    }
                }
                invalidate();
                if (!this.p1) {
                    this.q1 = 1.0f;
                }
                this.p1 = true;
                this.o1 = false;
                return;
            }
        }
        int i3 = this.i1;
        b5c b5cVar = this.w1;
        if (i3 == 6 || i3 == 7 || i3 == 8) {
            float f12 = (min / this.S) * (f2 / this.D1);
            if (i3 == 6) {
                float m = this.U - (m() / this.S);
                float max = Math.max(0L, this.f - this.R);
                float f13 = this.S;
                float f14 = max / f13;
                g5c g5cVar8 = this.h;
                if (g5cVar8 != null) {
                    w2 = xu2.B((g5cVar8.g * g5cVar8.e) + this.f, this.R, f13, f14);
                } else {
                    g5c g5cVar9 = this.w;
                    if (g5cVar9 != null) {
                        w2 = xu2.B((g5cVar9.g * g5cVar9.e) + this.f, this.R, f13, f14);
                    } else if (this.F) {
                        w2 = xu2.B((this.K * this.I) + this.f, this.R, f13, f14);
                    } else {
                        w2 = xr1.w(l(), this.S, this.U, f14);
                        if (!this.r1 && !b5cVar.d && f12 < 0.0f && this.T <= this.U - (l() / this.S)) {
                            this.i1 = 8;
                        }
                    }
                }
                float f15 = this.T;
                float i4 = Utilities.i(f15 + f12, m, w2);
                this.T = i4;
                if (Math.abs(f15 - i4) > 0.01f) {
                    this.r1 = true;
                }
                f5c f5cVar8 = this.a;
                if (f5cVar8 != null) {
                    f5cVar8.i0(this.R + ((long) (this.T * this.S)));
                }
                f5c f5cVar9 = this.a;
                if (f5cVar9 != null) {
                    f5cVar9.Y(this.T);
                }
            } else if (i3 == 7) {
                float min3 = Math.min(1.0f, Math.max(0L, (this.f - this.R) + min) / this.S);
                float f16 = this.T;
                float m2 = m();
                float f17 = this.S;
                float f18 = (m2 / f17) + f16;
                g5c g5cVar10 = this.h;
                if (g5cVar10 != null) {
                    w = Math.min(min3, (((g5cVar10.h * g5cVar10.e) + this.f) - this.R) / f17);
                } else {
                    g5c g5cVar11 = this.w;
                    if (g5cVar11 != null) {
                        w = Math.min(min3, (((g5cVar11.h * g5cVar11.e) + this.f) - this.R) / f17);
                    } else if (this.F) {
                        w = Math.min(min3, (((this.L * this.I) + this.f) - this.R) / f17);
                    } else {
                        w = j47.w(l(), this.S, this.T, min3);
                        if (!this.r1 && !b5cVar.d && f12 > 0.0f) {
                            if (this.U >= (l() / this.S) + this.T) {
                                this.i1 = 8;
                            }
                        }
                    }
                }
                float f19 = this.U;
                float i5 = Utilities.i(f19 + f12, w, f18);
                this.U = i5;
                if (Math.abs(f19 - i5) > 0.01f) {
                    this.r1 = true;
                }
                f5c f5cVar10 = this.a;
                if (f5cVar10 != null) {
                    f5cVar10.V(this.U);
                }
            }
            if (this.i1 == 8) {
                float min4 = f12 > 0.0f ? Math.min(Math.max(0.0f, Math.min(1.0f, Math.max(0L, (this.f - this.R) + min) / this.S) - this.U), f12) : Math.max(Math.min(0.0f, (Math.max(0L, this.f - this.R) / this.S) - this.T), f12);
                float f20 = this.T + min4;
                this.T = f20;
                this.U += min4;
                f5c f5cVar11 = this.a;
                if (f5cVar11 != null) {
                    f5cVar11.Y(f20);
                    this.a.i0(this.R + ((long) (this.T * this.S)));
                    this.a.V(this.U);
                }
                f5c f5cVar12 = this.a;
                if (f5cVar12 != null) {
                    f5cVar12.E(true);
                }
            }
            if (this.h == null && !this.F) {
                this.e = (long) (this.T * this.S);
                f5c f5cVar13 = this.a;
                if (f5cVar13 != null) {
                    f5cVar13.E(true);
                    this.a.p(this.e, false);
                }
            }
            invalidate();
            if (!this.p1) {
                this.q1 = 1.0f;
            }
            this.p1 = true;
            this.o1 = false;
            return;
        }
        if (i3 == 10 || i3 == 11 || i3 == 12) {
            float f21 = (min / this.I) * (f2 / this.D1);
            if (i3 == 10) {
                float m3 = this.L - (m() / this.I);
                float max2 = Math.max(0L, this.f - this.J);
                float f22 = this.I;
                float f23 = max2 / f22;
                g5c g5cVar12 = this.h;
                if (g5cVar12 != null) {
                    w4 = xu2.B((g5cVar12.g * g5cVar12.e) + this.f, this.J, f22, f23);
                } else {
                    g5c g5cVar13 = this.w;
                    if (g5cVar13 != null) {
                        w4 = xu2.B((g5cVar13.g * g5cVar13.e) + this.f, this.J, f22, f23);
                    } else {
                        w4 = xr1.w(l(), this.I, this.L, f23);
                        if (!this.r1 && !b5cVar.d && f21 < 0.0f && this.K <= this.L - (l() / this.I)) {
                            this.i1 = 8;
                        }
                    }
                }
                float f24 = this.K;
                float i6 = Utilities.i(f24 + f21, m3, w4);
                this.K = i6;
                if (Math.abs(f24 - i6) > 0.01f) {
                    this.r1 = true;
                }
                f5c f5cVar14 = this.a;
                if (f5cVar14 != null) {
                    f5cVar14.O(this.J + ((long) (this.K * this.I)));
                }
                f5c f5cVar15 = this.a;
                if (f5cVar15 != null) {
                    f5cVar15.C(this.K);
                }
            } else if (i3 == 11) {
                float min5 = Math.min(1.0f, Math.max(0L, (this.f - this.J) + min) / this.I);
                float f25 = this.K;
                float m4 = m();
                float f26 = this.I;
                float f27 = (m4 / f26) + f25;
                g5c g5cVar14 = this.h;
                if (g5cVar14 != null) {
                    min5 = Math.min(min5, (((g5cVar14.h * g5cVar14.e) + this.f) - this.J) / f26);
                }
                g5c g5cVar15 = this.w;
                if (g5cVar15 != null) {
                    w3 = Math.min(min5, (((g5cVar15.h * g5cVar15.e) + this.f) - this.J) / this.I);
                } else {
                    w3 = j47.w(l(), this.I, this.K, min5);
                    if (!this.r1 && !b5cVar.d && f21 > 0.0f) {
                        if (this.L >= (l() / this.I) + this.K) {
                            this.i1 = 8;
                        }
                    }
                }
                float f28 = this.L;
                float i7 = Utilities.i(f28 + f21, w3, f27);
                this.L = i7;
                if (Math.abs(f28 - i7) > 0.01f) {
                    this.r1 = true;
                }
                f5c f5cVar16 = this.a;
                if (f5cVar16 != null) {
                    f5cVar16.g0(this.L);
                }
            }
            if (this.i1 == 12) {
                float min6 = f21 > 0.0f ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - this.J) + min) / this.I) - this.L, f21) : Math.max((Math.max(0L, this.f - this.J) / this.I) - this.K, f21);
                float f29 = this.K + min6;
                this.K = f29;
                this.L += min6;
                f5c f5cVar17 = this.a;
                if (f5cVar17 != null) {
                    f5cVar17.C(f29);
                    this.a.O(this.J + ((long) (this.K * this.I)));
                    this.a.g0(this.L);
                }
                f5c f5cVar18 = this.a;
                if (f5cVar18 != null) {
                    f5cVar18.E(true);
                }
            }
            if (this.h == null) {
                this.e = (long) (this.K * this.I);
                f5c f5cVar19 = this.a;
                if (f5cVar19 != null) {
                    f5cVar19.E(true);
                    z2 = false;
                    this.a.p(this.e, false);
                    invalidate();
                    if (!this.p1) {
                        this.q1 = 1.0f;
                    }
                    this.p1 = true;
                    this.o1 = z2;
                    return;
                }
            }
            z2 = false;
            invalidate();
            if (!this.p1) {
            }
            this.p1 = true;
            this.o1 = z2;
            return;
        }
        int i8 = this.l1;
        ArrayList arrayList = this.s;
        if (i8 >= 0 && i8 < arrayList.size() && ((i = this.i1) == 13 || i == 14 || i == 15)) {
            g5c g5cVar16 = (g5c) arrayList.get(this.l1);
            float f30 = (min / g5cVar16.e) * (f2 / this.D1);
            int i9 = this.i1;
            if (i9 == 13) {
                float m5 = g5cVar16.h - (m() / g5cVar16.e);
                float max3 = Math.max(0L, this.f - g5cVar16.f) / g5cVar16.e;
                if (g5cVar16 == this.w) {
                    max3 = xr1.w(l(), g5cVar16.e, g5cVar16.h, max3);
                    if (!this.r1 && !b5cVar.d && f30 < 0.0f && g5cVar16.g <= g5cVar16.h - (l() / g5cVar16.e)) {
                        this.i1 = 15;
                    }
                }
                float f31 = g5cVar16.g;
                float i10 = Utilities.i(f31 + f30, m5, max3);
                g5cVar16.g = i10;
                if (Math.abs(f31 - i10) > 0.01f) {
                    this.r1 = true;
                }
                f5c f5cVar20 = this.a;
                if (f5cVar20 != null) {
                    f5cVar20.h0(g5cVar16.a, g5cVar16.f);
                }
                f5c f5cVar21 = this.a;
                if (f5cVar21 != null) {
                    f5cVar21.T(g5cVar16.g, g5cVar16.a);
                }
            } else if (i9 == 14) {
                float min7 = Math.min(1.0f, Math.max(0L, (this.f - g5cVar16.f) + min) / g5cVar16.e);
                float m6 = (m() / g5cVar16.e) + g5cVar16.g;
                if (g5cVar16 == this.w) {
                    min7 = j47.w(l(), g5cVar16.e, g5cVar16.g, min7);
                    if (!this.r1 && !b5cVar.d && f30 > 0.0f) {
                        if (g5cVar16.h >= (l() / g5cVar16.e) + g5cVar16.g) {
                            this.i1 = 15;
                        }
                    }
                }
                float f32 = g5cVar16.h;
                float i11 = Utilities.i(f32 + f30, min7, m6);
                g5cVar16.h = i11;
                if (Math.abs(f32 - i11) > 0.01f) {
                    this.r1 = true;
                }
                f5c f5cVar22 = this.a;
                if (f5cVar22 != null) {
                    f5cVar22.a0(g5cVar16.h, g5cVar16.a);
                }
            }
            if (this.i1 == 15) {
                float min8 = f30 > 0.0f ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - g5cVar16.f) + min) / g5cVar16.e) - g5cVar16.h, f30) : Math.max((Math.max(0L, this.f - g5cVar16.f) / g5cVar16.e) - g5cVar16.g, f30);
                float f33 = g5cVar16.g + min8;
                g5cVar16.g = f33;
                g5cVar16.h += min8;
                f5c f5cVar23 = this.a;
                if (f5cVar23 != null) {
                    f5cVar23.T(f33, g5cVar16.a);
                    this.a.h0(g5cVar16.a, g5cVar16.f);
                    this.a.a0(g5cVar16.h, g5cVar16.a);
                }
                f5c f5cVar24 = this.a;
                if (f5cVar24 != null) {
                    z5 = true;
                    f5cVar24.E(true);
                    invalidate();
                    if (!this.p1) {
                        this.q1 = 1.0f;
                    }
                    this.p1 = z5;
                    this.o1 = false;
                    return;
                }
            }
            z5 = true;
            invalidate();
            if (!this.p1) {
            }
            this.p1 = z5;
            this.o1 = false;
            return;
        }
        int i12 = this.i1;
        if (i12 == 5) {
            n((f2 / this.D1) * min);
            if (!this.p1) {
                this.q1 = 1.0f;
            }
            this.p1 = true;
            this.o1 = false;
            return;
        }
        if (i12 != 9) {
            int i13 = this.l1;
            if (i13 >= 0 && i13 < arrayList.size() && this.i1 == 16) {
                o((g5c) arrayList.get(this.l1), (f2 / this.D1) * min);
                if (!this.p1) {
                    this.q1 = 1.0f;
                }
                this.p1 = true;
                this.o1 = false;
                return;
            }
            if (this.o1) {
                s(z, f);
                if (this.p1 || (f5cVar = this.a) == null) {
                    z3 = true;
                } else {
                    z3 = true;
                    f5cVar.E(true);
                }
                if (!this.p1) {
                    this.q1 = 1.0f;
                }
                this.p1 = z3;
                return;
            }
            return;
        }
        float f34 = (f2 / this.D1) * min;
        g5c g5cVar17 = this.h;
        if (g5cVar17 == null) {
            long j6 = this.J;
            long k3 = Utilities.k(j6 + ((long) f34), 0L, -(this.I - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.J = k3;
            float f35 = k3 - j6;
            this.K = Utilities.i(this.K - (f35 / this.I), 1.0f, 0.0f);
            this.L = Utilities.i(this.L - (f35 / this.I), 1.0f, 0.0f);
            f5c f5cVar25 = this.a;
            if (f5cVar25 != null) {
                f5cVar25.C(this.K);
                this.a.g0(this.L);
            }
        } else if (this.H) {
            float f36 = g5cVar17.h;
            float f37 = g5cVar17.e;
            float f38 = this.L;
            float f39 = this.I;
            long j7 = (long) ((f36 * f37) - (f38 * f39));
            float f40 = g5cVar17.g;
            float f41 = this.K;
            long j8 = (long) ((f40 * f37) - (f41 * f39));
            float min9 = Math.min(f38 - f41, ((f36 - f40) * f37) / f39);
            long j9 = this.J;
            long j10 = (long) f34;
            long j11 = j9 + j10;
            if (j11 > j7) {
                float i14 = Utilities.i((((this.h.h * r4.e) - j9) - j10) / this.I, 1.0f, min9);
                this.L = i14;
                float i15 = Utilities.i(i14 - min9, 1.0f, 0.0f);
                this.K = i15;
                g5c g5cVar18 = this.h;
                float f42 = g5cVar18.h;
                float f43 = g5cVar18.e;
                float f44 = this.L;
                float f45 = this.I;
                long j12 = (long) ((f42 * f43) - (f44 * f45));
                long j13 = (long) ((g5cVar18.g * f43) - (i15 * f45));
                if (j12 < j13) {
                    j4 = j13;
                    j3 = j12;
                } else {
                    j3 = j13;
                    j4 = j12;
                }
                this.J = Utilities.k(this.J + j10, j4, j3);
                f5c f5cVar26 = this.a;
                if (f5cVar26 != null) {
                    f5cVar26.C(this.K);
                    this.a.g0(this.L);
                }
            } else if (j11 < j8) {
                float i16 = Utilities.i((((this.h.g * r4.e) - j9) - j10) / this.I, 1.0f - min9, 0.0f);
                this.K = i16;
                float i17 = Utilities.i(i16 + min9, 1.0f, 0.0f);
                this.L = i17;
                g5c g5cVar19 = this.h;
                float f46 = g5cVar19.h;
                float f47 = g5cVar19.e;
                float f48 = this.I;
                long j14 = (long) ((f46 * f47) - (i17 * f48));
                long j15 = (long) ((g5cVar19.g * f47) - (this.K * f48));
                if (j14 < j15) {
                    j2 = j15;
                    j = j14;
                } else {
                    j = j15;
                    j2 = j14;
                }
                this.J = Utilities.k(this.J + j10, j2, j);
                f5c f5cVar27 = this.a;
                if (f5cVar27 != null) {
                    f5cVar27.C(this.K);
                    this.a.g0(this.L);
                }
            } else {
                this.J = j11;
            }
        } else {
            long j16 = this.J + ((long) f34);
            float baseDuration = getBaseDuration();
            float f49 = this.I;
            this.J = Utilities.k(j16, (long) (baseDuration - (this.L * f49)), (long) ((-this.K) * f49));
        }
        invalidate();
        f5c f5cVar28 = this.a;
        if (f5cVar28 != null) {
            f5cVar28.O(this.J + ((long) (this.K * this.I)));
        }
        if (!this.p1) {
            f5c f5cVar29 = this.a;
            if (f5cVar29 != null) {
                f5cVar29.E(true);
                g5c g5cVar20 = this.h;
                if (g5cVar20 != null) {
                    long j17 = this.J + ((long) (this.K * this.I));
                    float f50 = g5cVar20.h;
                    float f51 = g5cVar20.e;
                    k2 = Utilities.k(j17, (long) (f50 * f51), (long) (g5cVar20.g * f51));
                } else {
                    float f52 = this.K;
                    long j18 = this.I;
                    k2 = Utilities.k((long) (f52 * j18), j18, 0L);
                }
                if (this.h != null && Math.abs(this.e - k2) > 400) {
                    this.d1 = this.e;
                    this.c1.f(true, 1.0f);
                }
                f5c f5cVar30 = this.a;
                this.e = k2;
                z4 = false;
                f5cVar30.p(k2, false);
                if (!this.p1) {
                    this.q1 = 1.0f;
                }
                this.p1 = true;
                this.o1 = z4;
            }
        }
        g5c g5cVar21 = this.h;
        if (g5cVar21 != null) {
            long j19 = this.J + ((long) (this.K * this.I));
            float f53 = g5cVar21.h;
            float f54 = g5cVar21.e;
            k = Utilities.k(j19, (long) (f53 * f54), (long) (g5cVar21.g * f54));
            this.e = k;
        } else {
            float f55 = this.K;
            long j20 = this.I;
            k = Utilities.k((long) (f55 * j20), j20, 0L);
            this.e = k;
        }
        f5c f5cVar31 = this.a;
        if (f5cVar31 != null) {
            z4 = false;
            f5cVar31.p(k, false);
            if (!this.p1) {
            }
            this.p1 = true;
            this.o1 = z4;
        }
        z4 = false;
        if (!this.p1) {
        }
        this.p1 = true;
        this.o1 = z4;
    }

    public final void c() {
        long k;
        g5c g5cVar;
        g5c g5cVar2;
        float f;
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        if (!this.p1) {
            this.q1 = 1.0f;
            return;
        }
        float f2 = 1.0f / (1000.0f / bm.r);
        float f3 = this.q1;
        long M = (long) ((bm.M(32.0f) / this.D1) * min * f2 * f3);
        if (this.Y0) {
            this.q1 = (f2 * 0.25f) + f3;
        }
        int i = this.i1;
        int i2 = -1;
        if (i == 4 && (g5cVar2 = this.h) != null) {
            float f4 = g5cVar2.g;
            long j = this.f;
            long j2 = g5cVar2.e;
            float f5 = j2;
            if (f4 < j / f5) {
                f = 0.0f;
            } else {
                f = 0.0f;
                if (g5cVar2.h > (j + min) / f5) {
                    i2 = 1;
                } else {
                    this.q1 = 1.0f;
                    i2 = 0;
                }
            }
            long j3 = i2 * M;
            this.f = Utilities.k(j + j3, j2 - min, 0L);
            this.e += j3;
            g5c g5cVar3 = this.h;
            float f6 = (r1 - j) / g5cVar3.e;
            float min2 = f6 > f ? Math.min(1.0f - g5cVar3.h, f6) : Math.max(f - g5cVar3.g, f6);
            g5c g5cVar4 = this.h;
            g5cVar4.g = Utilities.i(g5cVar4.g + min2, 1.0f, f);
            g5c g5cVar5 = this.h;
            g5cVar5.h = Utilities.i(g5cVar5.h + min2, 1.0f, f);
            f5c f5cVar = this.a;
            if (f5cVar != null) {
                f5cVar.v(false, this.h.g);
                this.a.b0(this.h.h);
            }
            invalidate();
            return;
        }
        if (i != 8) {
            this.q1 = 1.0f;
            return;
        }
        float f7 = this.T;
        long j4 = this.R;
        long j5 = -j4;
        long j6 = this.S;
        float f8 = j6;
        if (f7 >= (j5 + 100) / f8) {
            if (this.U >= ((j5 + min) - 100) / f8) {
                i2 = 1;
            } else {
                this.q1 = 1.0f;
                i2 = 0;
            }
        }
        if (i2 == 0) {
            this.q1 = 1.0f;
            return;
        }
        if (this.Q && (g5cVar = this.h) != null) {
            float f9 = g5cVar.h;
            float f10 = g5cVar.e;
            k = Utilities.k(j4 - (i2 * M), (long) ((f9 * f10) - (f7 * f8)), (long) ((g5cVar.g * f10) - (this.U * f8)));
            this.R = k;
        } else if (this.H && this.F) {
            float f11 = this.L;
            float f12 = this.I;
            k = Utilities.k(j4 - (i2 * M), (long) ((f11 * f12) - (f7 * f8)), (long) ((this.K * f12) - (this.U * f8)));
            this.R = k;
        } else {
            k = Utilities.k(j4 - (i2 * M), 0L, -(j6 - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.R = k;
        }
        float f13 = (-(k - j4)) / this.S;
        float min3 = f13 > 0.0f ? Math.min(1.0f - this.U, f13) : Math.max(0.0f - this.T, f13);
        if (this.h == null) {
            float f14 = this.e;
            float f15 = this.S;
            this.e = (long) Utilities.i((min3 * f15) + f14, f15, 0.0f);
        }
        this.T = Utilities.i(this.T + min3, 1.0f, 0.0f);
        this.U = Utilities.i(this.U + min3, 1.0f, 0.0f);
        f5c f5cVar2 = this.a;
        if (f5cVar2 != null) {
            f5cVar2.Y(this.T);
            this.a.V(this.U);
            this.a.p(this.e, false);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void computeScroll() {
        x5a x5aVar = this.X0;
        if (!x5aVar.b()) {
            if (this.u1) {
                this.u1 = false;
                f5c f5cVar = this.a;
                if (f5cVar != null) {
                    f5cVar.E(false);
                    return;
                }
                return;
            }
            return;
        }
        int i = x5aVar.j;
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        if (this.t1) {
            this.f = (long) Math.max(0.0f, (((i - this.H1) - this.G1) / this.D1) * min);
        } else {
            if (!this.Q) {
                x5aVar.a();
                return;
            }
            int i2 = this.H1;
            int i3 = this.G1;
            float f = this.D1;
            float f2 = min;
            n(((((i - i2) - i3) / f) * f2) - ((((this.B1 - i2) - i3) / f) * f2));
        }
        invalidate();
        this.B1 = i;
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
        g5c g5cVar;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = Utilities.k(this.e, getBaseDuration(), 0L);
        g5c g5cVar2 = this.w;
        float f = min;
        float f2 = (this.D1 * (((k + (g5cVar2 != null ? (g5cVar2.g * g5cVar2.e) + g5cVar2.f : this.h == null ? this.R : 0L)) - this.f) / f)) + this.H1 + this.G1;
        if (!z && !this.Y0 && x >= f2 - bm.M(12.0f) && x <= f2 + bm.M(12.0f)) {
            return 0;
        }
        boolean z3 = this.h != null && y > (((float) (this.F1 - this.I1)) - getVideoHeight()) - ((float) bm.M(2.0f));
        ArrayList arrayList = this.s;
        boolean z4 = !arrayList.isEmpty() && y > ((((((float) (this.F1 - this.I1)) - getVideoHeight()) - ((float) bm.M(4.0f))) - getCollageHeight()) - ((float) bm.M(4.0f))) - ((float) bm.M(2.0f)) && y < (((float) (this.F1 - this.I1)) - getVideoHeight()) - ((float) bm.M(2.0f));
        if (this.F) {
            if (y > (((((((this.F1 - this.I1) - getVideoHeight()) - bm.M(4.0f)) - getCollageHeight()) - bm.M(arrayList.isEmpty() ? 0.0f : 4.0f)) - getRoundHeight()) - bm.M(4.0f)) - bm.M(2.0f)) {
                if (y < ((((this.F1 - this.I1) - getVideoHeight()) - bm.M(2.0f)) - getCollageHeight()) - bm.M(arrayList.isEmpty() ? 0.0f : 4.0f)) {
                    z2 = true;
                    if (z4) {
                        i = 1;
                        if (z3) {
                            float f3 = this.H1 + this.G1;
                            g5c g5cVar3 = this.h;
                            float f4 = g5cVar3.g;
                            float f5 = g5cVar3.e;
                            float f6 = this.f;
                            float f7 = this.D1;
                            float f8 = ((((f4 * f5) - f6) / f) * f7) + f3;
                            float f9 = ((((g5cVar3.h * f5) - f6) / f) * f7) + f3;
                            if (this.Y0) {
                                if (getBaseDuration() < getMaxScrollDuration()) {
                                    return 4;
                                }
                                if (x < f8 - bm.M(15.0f) || x > f9 + bm.M(15.0f)) {
                                    return i;
                                }
                                return 4;
                            }
                            if (x >= f8 - bm.M(15.0f) && x <= bm.M(5.0f) + f8) {
                                return 2;
                            }
                            if (x >= f9 - bm.M(5.0f) && x <= bm.M(15.0f) + f9) {
                                return 3;
                            }
                            if (x >= f8 && x <= f9) {
                                g5c g5cVar4 = this.h;
                                if (g5cVar4.g > 0.01f || g5cVar4.h < 0.99f) {
                                    return 4;
                                }
                            }
                        } else if (z2) {
                            float f10 = this.H1 + this.G1;
                            float f11 = this.J;
                            float f12 = this.K;
                            float f13 = this.I;
                            float f14 = this.f;
                            float f15 = this.D1;
                            float f16 = (((((f12 * f13) + f11) - f14) / f) * f15) + f10;
                            float f17 = (((((this.L * f13) + f11) - f14) / f) * f15) + f10;
                            if (this.H || this.h == null) {
                                if (x >= f16 - bm.M(15.0f) && x <= bm.M(5.0f) + f16) {
                                    return 10;
                                }
                                if (x >= f17 - bm.M(5.0f) && x <= bm.M(15.0f) + f17) {
                                    return 11;
                                }
                                if (x >= f16 && x <= f17) {
                                    return this.h == null ? 12 : 9;
                                }
                                float f18 = this.H1 + this.G1;
                                long j = this.J;
                                long j2 = this.f;
                                float f19 = this.D1;
                                float f20 = (((j - j2) / f) * f19) + f18;
                                f17 = o40.B((j + this.I) - j2, f, f19, f18);
                                f16 = f20;
                            }
                            if (x >= f16 && x <= f17) {
                                return 9;
                            }
                        } else if (this.O) {
                            float f21 = this.H1 + this.G1;
                            float f22 = this.R;
                            float f23 = this.T;
                            float f24 = this.S;
                            float f25 = this.f;
                            float f26 = this.D1;
                            float f27 = (((((f23 * f24) + f22) - f25) / f) * f26) + f21;
                            float f28 = (((((this.U * f24) + f22) - f25) / f) * f26) + f21;
                            if (this.Q || (this.h == null && !this.F)) {
                                if (x >= f27 - bm.M(15.0f) && x <= bm.M(5.0f) + f27) {
                                    return 6;
                                }
                                if (x >= f28 - bm.M(5.0f) && x <= bm.M(15.0f) + f28) {
                                    return 7;
                                }
                                if (x >= f27 && x <= f28) {
                                    return this.h == null ? 8 : 5;
                                }
                                float f29 = this.H1 + this.G1;
                                long j3 = this.R;
                                long j4 = this.f;
                                float f30 = this.D1;
                                float f31 = (((j3 - j4) / f) * f30) + f29;
                                f28 = o40.B((j3 + this.S) - j4, f, f30, f29);
                                f27 = f31;
                            }
                            if (x >= f27 && x <= f28) {
                                return 5;
                            }
                        }
                    } else {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            g5c g5cVar5 = (g5c) arrayList.get(i2);
                            RectF rectF = bm.P;
                            rectF.set(g5cVar5.j);
                            rectF.inset(-bm.M(2.0f), -bm.M(2.0f));
                            if (rectF.contains(x, y)) {
                                float f32 = this.H1 + this.G1;
                                float f33 = g5cVar5.f;
                                float f34 = this.D1;
                                float f35 = ((f33 / f) * f34) + f32;
                                float f36 = g5cVar5.g;
                                float f37 = g5cVar5.e;
                                float f38 = ((((f36 * f37) + f33) / f) * f34) + f32;
                                float f39 = ((((g5cVar5.h * f37) + f33) / f) * f34) + f32;
                                float B = o40.B(r5 + r11, f, f34, f32);
                                this.l1 = i2;
                                if (x >= f38 - bm.M(15.0f) && x <= bm.M(5.0f) + f38) {
                                    return 13;
                                }
                                if (x >= f39 - bm.M(5.0f) && x <= bm.M(15.0f) + f39) {
                                    return 14;
                                }
                                if (x < f38 || x > f39 || (g5cVar5.g <= 0.01f && g5cVar5.h >= 0.99f)) {
                                    return (x < f35 || x > B) ? -1 : 16;
                                }
                                return 15;
                            }
                        }
                        i = 1;
                    }
                    g5cVar = this.h;
                    if (g5cVar != null || g5cVar.e <= getMaxScrollDuration() || !z3) {
                        return -1;
                    }
                }
            }
        }
        z2 = false;
        if (z4) {
        }
        g5cVar = this.h;
        return g5cVar != null ? -1 : -1;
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
        m5c m5cVar;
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
        g5c g5cVar;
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
        an0 an0Var;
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
        g5c g5cVar2;
        long j;
        float f43;
        float f44;
        float f45;
        boolean z4;
        int i2;
        boolean z5;
        float f46;
        float f47;
        an0 an0Var2;
        m5c m5cVar2 = this;
        Paint c = m5cVar2.m0.c(1.0f);
        float e = m5cVar2.j0.e(m5cVar2.k0);
        b5c b5cVar = m5cVar2.w1;
        b5cVar.c.e(b5cVar.d);
        long min = Math.min(m5cVar2.getBaseDuration(), m5cVar2.getMaxScrollDuration());
        float a = m5cVar2.w1.a();
        float f48 = min / a;
        float f49 = m5cVar2.f;
        b5c b5cVar2 = m5cVar2.w1;
        float i3 = xr1.i(b5cVar2.f, b5cVar2.c.c, f48, f49);
        if (e < 1.0f) {
            f2 = 2.0f;
            f = 1.0f;
            m5cVar2.p0.set(m5cVar2.H1, (m5cVar2.F1 - m5cVar2.I1) - bm.M(28.0f), m5cVar2.E1 - m5cVar2.H1, m5cVar2.F1 - m5cVar2.I1);
            m5cVar2.q0.rewind();
            m5cVar2.q0.addRoundRect(m5cVar2.p0, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
            canvas.saveLayerAlpha(m5cVar2.p0, (int) ((1.0f - e) * 255.0f), 31);
            canvas.clipPath(m5cVar2.q0);
            if (m5cVar2.l0.c()) {
                m5cVar2.m0.a(canvas);
                canvas.drawColor(855638016);
            } else if (c == null) {
                canvas.drawColor(TLObject.FLAG_30);
            } else {
                canvas.drawRect(m5cVar2.p0, c);
                canvas.drawColor(855638016);
            }
            if (!m5cVar2.r.isEmpty() && (an0Var2 = m5cVar2.l0) != null && an0Var2.c()) {
                float d = m5cVar2.i0.d(l5c.c(m5cVar2.r));
                l5c l5cVar = m5cVar2.t0;
                RectF rectF = m5cVar2.p0;
                l5cVar.b((((m5cVar2.R - i3) / f48) * m5cVar2.D1) + m5cVar2.H1 + m5cVar2.G1, rectF.left, rectF.right, bm.M(28.0f), d, m5cVar2.p0.bottom, m5cVar2.r);
                canvas.saveLayerAlpha(m5cVar2.p0, xw7.m1, 31);
                canvas.clipPath(m5cVar2.t0);
                m5cVar2.o0.a(canvas);
                canvas.restore();
            } else if (!m5cVar2.r.isEmpty()) {
                Paint c2 = m5cVar2.o0.c(0.4f);
                if (c2 == null) {
                    c2 = m5cVar2.I0;
                    c2.setAlpha(64);
                }
                float d2 = m5cVar2.i0.d(l5c.c(m5cVar2.r));
                l5c l5cVar2 = m5cVar2.t0;
                RectF rectF2 = m5cVar2.p0;
                l5cVar2.b((((m5cVar2.R - i3) / f48) * m5cVar2.D1) + m5cVar2.H1 + m5cVar2.G1, rectF2.left, rectF2.right, bm.M(28.0f), d2, m5cVar2.p0.bottom, m5cVar2.r);
                canvas.drawPath(m5cVar2.t0, c2);
            }
            float M = ((m5cVar2.r0.c + bm.M(3.66f)) + m5cVar2.s0.getIntrinsicWidth()) / 2.0f;
            int centerX = (int) (m5cVar2.p0.centerX() - M);
            int centerY = (int) m5cVar2.p0.centerY();
            Drawable drawable = m5cVar2.s0;
            drawable.setBounds(centerX, xr1.z(2, centerY, drawable), m5cVar2.s0.getIntrinsicWidth() + centerX, xr1.m(2, centerY, m5cVar2.s0));
            m5cVar2.s0.setAlpha(xw7.U2);
            m5cVar2.s0.draw(canvas);
            m5cVar2.r0.c(bm.M(3.66f) + (m5cVar2.p0.centerX() - M) + m5cVar2.s0.getIntrinsicWidth(), centerY, 0.75f, -1, canvas);
            canvas.restore();
        } else {
            f = 1.0f;
            f2 = 2.0f;
        }
        if (e > 0.0f) {
            if (e < 1.0f) {
                z = true;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, m5cVar2.getWidth(), m5cVar2.getHeight(), (int) (e * 255.0f), 31);
                z2 = true;
            } else {
                z = true;
                canvas2 = canvas;
                z2 = false;
            }
            g5c g5cVar3 = m5cVar2.h;
            float f50 = g5cVar3 != null ? f : 0.0f;
            float e2 = g5cVar3 != null ? g5cVar3.k.e((m5cVar2.Q || m5cVar2.H) ? false : z) : 0.0f;
            float f51 = m5cVar2.F1 - m5cVar2.I1;
            float M2 = bm.M(4.0f);
            if (m5cVar2.h != null) {
                canvas2.save();
                float videoHeight = m5cVar2.getVideoHeight();
                g5c g5cVar4 = m5cVar2.h;
                float f52 = g5cVar4.g;
                long j2 = g5cVar4.e;
                float f53 = j2;
                f9 = o40.y(f52, f53, e2, 0.0f);
                f10 = o40.y(g5cVar4.h, f53, e2, 0.0f);
                float f54 = j2 <= 0 ? 0.0f : (m5cVar2.H1 + m5cVar2.G1) - ((i3 / f48) * m5cVar2.D1);
                float f55 = m5cVar2.G1;
                float f56 = f54 - f55;
                m5cVar2.u0.set(f56, f51 - videoHeight, (j2 <= 0 ? 0.0f : (((f53 - i3) / f48) * m5cVar2.D1) + m5cVar2.H1 + r9) + f55, f51);
                float f57 = f51 - ((M2 * f50) + videoHeight);
                RectF rectF3 = m5cVar2.u0;
                float f58 = (rectF3.top * e2) + 0.0f;
                f11 = (rectF3.bottom * e2) + 0.0f;
                m5cVar2.w0.rewind();
                f5 = 0.0f;
                f3 = e2;
                m5cVar2.w0.addRoundRect(m5cVar2.u0, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
                canvas2.clipPath(m5cVar2.w0);
                k5c k5cVar = m5cVar2.h.c;
                if (k5cVar != null) {
                    int i4 = k5cVar.f;
                    float f59 = i4;
                    f4 = f50;
                    int max = (int) Math.max(0.0d, Math.floor((f56 - m5cVar2.H1) / f59));
                    int min2 = (int) Math.min(m5cVar2.h.c.c, Math.ceil(((r15 - f56) - m5cVar2.H1) / f59) + 1.0d);
                    int i5 = (int) m5cVar2.u0.top;
                    boolean z6 = m5cVar2.h.c.d.size() >= min2;
                    boolean z7 = (i4 == 0 || !z6 || m5cVar2.h.b) ? false : true;
                    if (z7) {
                        int i6 = max;
                        while (true) {
                            if (i6 >= Math.min(m5cVar2.h.c.d.size(), min2)) {
                                break;
                            }
                            if (((j5c) m5cVar2.h.c.d.get(i6)).a == null) {
                                z7 = false;
                                break;
                            }
                            i6++;
                        }
                    }
                    if (!z7) {
                        if (m5cVar2.l0.c()) {
                            m5cVar2.m0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (c == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            paint = c;
                            canvas2.drawRect(m5cVar2.u0, paint);
                            canvas2.drawColor(855638016);
                            f6 = M2;
                            f46 = f57;
                            canvas2 = canvas;
                            m5cVar2.g(canvas2, m5cVar2.h.c, max, min2, ho4.z(f, a, m5cVar2.G1, f56), i5, videoHeight, m5cVar2.v0);
                            if (!z6) {
                                m5cVar2.h.c.b();
                            }
                        }
                    }
                    paint = c;
                    f6 = M2;
                    f46 = f57;
                    canvas2 = canvas;
                    m5cVar2.g(canvas2, m5cVar2.h.c, max, min2, ho4.z(f, a, m5cVar2.G1, f56), i5, videoHeight, m5cVar2.v0);
                    if (!z6) {
                    }
                } else {
                    f4 = f50;
                    f6 = M2;
                    paint = c;
                    f46 = f57;
                }
                m5cVar2.x0.rewind();
                if (m5cVar2.Y0) {
                    f47 = f58;
                } else {
                    RectF rectF4 = bm.P;
                    int i7 = m5cVar2.H1;
                    int i8 = m5cVar2.G1;
                    float f60 = i7 + i8;
                    g5c g5cVar5 = m5cVar2.h;
                    float f61 = g5cVar5.g;
                    f47 = f58;
                    float f62 = g5cVar5.e;
                    float f63 = m5cVar2.D1;
                    float f64 = (((((f61 * f62) - i3) / f48) * f63) + f60) - (f61 <= 0.0f ? i8 : 0);
                    float f65 = m5cVar2.F1 - m5cVar2.I1;
                    float f66 = f65 - videoHeight;
                    float f67 = g5cVar5.h;
                    float f68 = ((((f62 * f67) - i3) / f48) * f63) + f60;
                    if (f67 < 1.0f) {
                        i8 = 0;
                    }
                    rectF4.set(f64, f66, f68 + i8, f65);
                    m5cVar2.x0.addRoundRect(rectF4, m5cVar2.C1, Path.Direction.CW);
                    canvas2.clipPath(m5cVar2.x0, Region.Op.DIFFERENCE);
                    canvas2.drawColor(1342177280);
                }
                canvas2.restore();
                f7 = videoHeight;
                f8 = f47;
                f51 = f46;
            } else {
                f3 = e2;
                f4 = f50;
                f5 = 0.0f;
                paint = c;
                f6 = M2;
                f7 = 0.0f;
                f8 = 0.0f;
                f9 = 0.0f;
                f10 = 0.0f;
                f11 = 0.0f;
            }
            if (m5cVar2.s.isEmpty()) {
                f12 = f7;
                f13 = f9;
                f14 = f10;
                f15 = 0.0f;
            } else {
                m5cVar2.getCollageHeight();
                float f69 = f8;
                int i9 = 0;
                f13 = f9;
                float f70 = f51;
                float f71 = f10;
                while (i9 < m5cVar2.s.size()) {
                    g5c g5cVar6 = (g5c) m5cVar2.s.get(i9);
                    float e3 = g5cVar6.k.e((m5cVar2.Q || m5cVar2.H || m5cVar2.n != i9) ? false : true);
                    g5c g5cVar7 = m5cVar2.w;
                    int i10 = m5cVar2.H1;
                    float f72 = f69;
                    int i11 = m5cVar2.G1;
                    if (g5cVar6 != g5cVar7) {
                        i = i9;
                        f38 = f6;
                        f40 = (o40.A(bm.V1(g5cVar6.g, f5, e3), g5cVar6.e, g5cVar6.f - i3, f48) * m5cVar2.D1) + i10 + i11;
                        paint3 = paint;
                        f39 = (o40.A(bm.V1(g5cVar6.h, 1.0f, e3), g5cVar6.e, g5cVar6.f - i3, f48) * m5cVar2.D1) + m5cVar2.H1 + m5cVar2.G1;
                    } else {
                        i = i9;
                        f38 = f6;
                        paint3 = paint;
                        float f73 = i10 + i11;
                        float f74 = g5cVar6.f - i3;
                        float f75 = m5cVar2.D1;
                        f39 = f73 + (((f74 + g5cVar6.e) / f48) * f75);
                        f40 = ((f74 / f48) * f75) + f73;
                    }
                    canvas2.save();
                    float Y1 = bm.Y1(e3, bm.M(28.0f), bm.M(38.0f));
                    RectF rectF5 = g5cVar6.j;
                    float f76 = m5cVar2.G1;
                    rectF5.set(f40 - f76, f70 - Y1, f39 + f76, f70);
                    RectF rectF6 = g5cVar6.j;
                    float f77 = (rectF6.top * e3) + f72;
                    f11 = (rectF6.bottom * e3) + f11;
                    float f78 = g5cVar6.f;
                    float f79 = g5cVar6.g;
                    float f80 = g5cVar6.e;
                    float j3 = xr1.j(f79, f80, f78, e3, f13);
                    float j4 = xr1.j(g5cVar6.h, f80, f78, e3, f71);
                    m5cVar2.y.rewind();
                    m5cVar2.y.addRoundRect(g5cVar6.j, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
                    canvas2.clipPath(m5cVar2.y);
                    k5c k5cVar2 = g5cVar6.c;
                    if (k5cVar2 != null) {
                        long j5 = g5cVar6.e;
                        if (j5 <= 0) {
                            j = j5;
                            f43 = 0.0f;
                        } else {
                            j = j5;
                            f43 = (((g5cVar6.f - i3) / f48) * m5cVar2.D1) + m5cVar2.H1 + m5cVar2.G1;
                        }
                        float f81 = f43 - m5cVar2.G1;
                        if (j5 <= 0) {
                            f44 = Y1;
                            f45 = 0.0f;
                        } else {
                            f44 = Y1;
                            f45 = m5cVar2.H1 + r4 + ((((g5cVar6.f + j) - i3) / f48) * m5cVar2.D1);
                        }
                        float f82 = k5cVar2.f;
                        f41 = f7;
                        int max2 = (int) Math.max(0.0d, Math.floor((f81 - ((((g5cVar6.f - i3) / f48) * m5cVar2.D1) + (m5cVar2.H1 + m5cVar2.G1))) / f82));
                        f42 = f70;
                        int min3 = (int) Math.min(g5cVar6.c.c, Math.ceil(((f45 + r8) - f81) / f82) + 1.0d);
                        int i12 = (int) g5cVar6.j.top;
                        boolean z8 = g5cVar6.c.d.size() >= min3;
                        if (z8) {
                            for (int i13 = max2; i13 < Math.min(g5cVar6.c.d.size(), min3); i13++) {
                                if (((j5c) g5cVar6.c.d.get(i13)).a == null) {
                                    z4 = false;
                                    break;
                                }
                            }
                        }
                        z4 = z8;
                        if (z4) {
                            paint4 = paint3;
                        } else {
                            if (m5cVar2.l0.c()) {
                                m5cVar2.m0.a(canvas2);
                                canvas2.drawColor(855638016);
                            } else if (paint3 == null) {
                                canvas2.drawColor(TLObject.FLAG_30);
                            } else {
                                paint4 = paint3;
                                canvas2.drawRect(g5cVar6.j, paint4);
                                canvas2.drawColor(855638016);
                            }
                            i2 = max2;
                            paint4 = paint3;
                            canvas2 = canvas;
                            z5 = z8;
                            g5cVar2 = g5cVar6;
                            int i14 = i2;
                            Y1 = f44;
                            m5cVar2.g(canvas2, g5cVar6.c, i14, min3, ho4.z(1.0f, a, m5cVar2.G1, f81), i12, Y1, m5cVar2.x);
                            if (!z5) {
                                g5cVar2.c.b();
                            }
                        }
                        i2 = max2;
                        canvas2 = canvas;
                        z5 = z8;
                        g5cVar2 = g5cVar6;
                        int i142 = i2;
                        Y1 = f44;
                        m5cVar2.g(canvas2, g5cVar6.c, i142, min3, ho4.z(1.0f, a, m5cVar2.G1, f81), i12, Y1, m5cVar2.x);
                        if (!z5) {
                        }
                    } else {
                        f41 = f7;
                        f42 = f70;
                        paint4 = paint3;
                        g5cVar2 = g5cVar6;
                    }
                    m5cVar2.E.rewind();
                    if (!m5cVar2.Y0) {
                        RectF rectF7 = bm.P;
                        int i15 = m5cVar2.H1;
                        int i16 = m5cVar2.G1;
                        float f83 = i15 + i16;
                        float f84 = g5cVar2.g;
                        int i17 = i16;
                        float f85 = g5cVar2.e;
                        float f86 = (f84 * f85) - i3;
                        float f87 = g5cVar2.f;
                        float f88 = (f86 + f87) / f48;
                        float f89 = m5cVar2.D1;
                        float f90 = ((f88 * f89) + f83) - (f84 <= 0.0f ? i17 : 0);
                        RectF rectF8 = g5cVar2.j;
                        float f91 = rectF8.top;
                        float f92 = g5cVar2.h;
                        float f93 = (((((f85 * f92) - i3) + f87) / f48) * f89) + f83;
                        if (f92 < 1.0f) {
                            i17 = 0;
                        }
                        rectF7.set(f90, f91, f93 + i17, rectF8.bottom);
                        m5cVar2.E.addRoundRect(rectF7, m5cVar2.C1, Path.Direction.CW);
                        canvas2.clipPath(m5cVar2.E, Region.Op.DIFFERENCE);
                        canvas2.drawColor(1342177280);
                    }
                    canvas2.restore();
                    Paint paint5 = paint4;
                    f70 = f42 - ((f38 * 1.0f) + Y1);
                    f69 = f77;
                    i9 = i + 1;
                    f13 = j3;
                    paint = paint5;
                    f71 = j4;
                    f6 = f38;
                    f7 = f41;
                    f5 = 0.0f;
                }
                float f94 = f69;
                f12 = f7;
                float f95 = f70;
                f14 = f71;
                f8 = f94;
                f51 = f95;
                f15 = 1.0f;
            }
            float f96 = f6;
            float e4 = m5cVar2.d0.e(m5cVar2.F);
            float e5 = m5cVar2.e0.e(m5cVar2.F && m5cVar2.H);
            float roundHeight = m5cVar2.getRoundHeight() * e4;
            float f97 = ((m5cVar2.h == null && !m5cVar2.O && m5cVar2.s.isEmpty()) ? 1.0f : e5) * e4;
            if (e4 > 0.0f) {
                float f98 = m5cVar2.J;
                float f99 = m5cVar2.K;
                f16 = f15;
                float f100 = m5cVar2.I;
                float j6 = xr1.j(f99, f100, f98, f97, f13);
                float j7 = xr1.j(m5cVar2.L, f100, f98, f97, f14);
                g5c g5cVar8 = m5cVar2.h;
                float f101 = m5cVar2.H1 + m5cVar2.G1;
                float f102 = f98 - i3;
                if (g5cVar8 != null) {
                    float A2 = (o40.A(bm.V1(f99, 0.0f, e5), m5cVar2.I, f102, f48) * m5cVar2.D1) + f101;
                    f36 = (o40.A(bm.V1(m5cVar2.L, 1.0f, e5), m5cVar2.I, m5cVar2.J - i3, f48) * m5cVar2.D1) + m5cVar2.H1 + m5cVar2.G1;
                    f37 = A2;
                } else {
                    float f103 = m5cVar2.D1;
                    f36 = f101 + (((f102 + f100) / f48) * f103);
                    f37 = ((f102 / f48) * f103) + f101;
                }
                RectF rectF9 = m5cVar2.y0;
                float f104 = m5cVar2.G1;
                rectF9.set(f37 - f104, f51 - roundHeight, f36 + f104, f51);
                float f105 = f51 - ((f96 * e4) + roundHeight);
                RectF rectF10 = m5cVar2.y0;
                f8 += rectF10.top * f97;
                f11 = (rectF10.bottom * f97) + f11;
                m5cVar2.z0.rewind();
                m5cVar2.z0.addRoundRect(m5cVar2.y0, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(m5cVar2.z0);
                k5c k5cVar3 = m5cVar2.N;
                if (k5cVar3 != null) {
                    long j8 = m5cVar2.I;
                    float f106 = j8 <= 0 ? 0.0f : m5cVar2.H1 + m5cVar2.G1 + (((m5cVar2.J - i3) / f48) * m5cVar2.D1);
                    float f107 = m5cVar2.G1;
                    float f108 = f106 - f107;
                    float f109 = (j8 <= 0 ? 0.0f : ((((m5cVar2.J + j8) - i3) / f48) * m5cVar2.D1) + m5cVar2.H1 + r7) + f107;
                    int i18 = k5cVar3.f;
                    g5c g5cVar9 = m5cVar2.h;
                    int i19 = m5cVar2.H1;
                    float f110 = i18;
                    int max3 = (int) Math.max(0.0d, Math.floor((f108 - (g5cVar9 != null ? (((m5cVar2.J - i3) / f48) * m5cVar2.D1) + (i19 + m5cVar2.G1) : i19)) / f110));
                    int min4 = (int) Math.min(m5cVar2.N.c, Math.ceil((f109 - f108) / f110) + 1.0d);
                    int i20 = (int) m5cVar2.y0.top;
                    boolean z9 = m5cVar2.N.d.size() >= min4;
                    if (z9) {
                        for (int i21 = max3; i21 < Math.min(m5cVar2.N.d.size(), min4); i21++) {
                            if (((j5c) m5cVar2.N.d.get(i21)).a == null) {
                                z3 = false;
                                break;
                            }
                        }
                    }
                    z3 = z9;
                    if (!z3) {
                        if (m5cVar2.l0.c()) {
                            m5cVar2.m0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (paint == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            canvas2.drawRect(m5cVar2.y0, paint);
                            canvas2.drawColor(855638016);
                        }
                    }
                    m5cVar2.g(canvas2, m5cVar2.N, max3, min4, ho4.z(1.0f, a, m5cVar2.G1, f108), i20, roundHeight, m5cVar2.v0);
                    m5cVar = m5cVar2;
                    if (!z9) {
                        m5cVar.N.b();
                    }
                } else {
                    m5cVar = m5cVar2;
                }
                m5cVar.x0.rewind();
                RectF rectF11 = bm.P;
                int i22 = m5cVar.H1;
                int i23 = m5cVar.G1;
                float f111 = i22 + i23;
                float f112 = m5cVar.K;
                float f113 = m5cVar.I;
                float f114 = (f112 * f113) - i3;
                float f115 = m5cVar.J;
                float f116 = m5cVar.D1;
                float f117 = (1.0f - e5) * i23;
                float f118 = (((((f114 + f115) / f48) * f116) + f111) - (f112 <= 0.0f ? i23 : 0)) - f117;
                RectF rectF12 = m5cVar.y0;
                float f119 = rectF12.top;
                float f120 = m5cVar.L;
                rectF11.set(f118, f119, (((((f113 * f120) - i3) + f115) / f48) * f116) + f111 + (f120 >= 1.0f ? i23 : 0) + f117, rectF12.bottom);
                m5cVar.x0.addRoundRect(rectF11, m5cVar.C1, Path.Direction.CW);
                canvas2.clipPath(m5cVar.x0, Region.Op.DIFFERENCE);
                canvas2.drawColor(1342177280);
                canvas2.restore();
                f13 = j6;
                f14 = j7;
                f51 = f105;
            } else {
                m5cVar = m5cVar2;
                f16 = f15;
            }
            float e6 = m5cVar.f0.e(m5cVar.O);
            float e7 = m5cVar.g0.e(m5cVar.O && m5cVar.Q);
            float audioHeight = m5cVar.getAudioHeight() * e6;
            float f121 = ((m5cVar.h == null && !m5cVar.F && m5cVar.s.isEmpty()) ? 1.0f : e7) * e6;
            float f122 = f8;
            if (e6 > 0.0f) {
                float f123 = m5cVar.R;
                float f124 = m5cVar.T;
                float f125 = m5cVar.S;
                float j9 = xr1.j(f124, f125, f123, f121, f13);
                float j10 = xr1.j(m5cVar.U, f125, f123, f121, f14);
                Paint c3 = m5cVar.n0.c(e6);
                canvas2.save();
                if (m5cVar.h == null && !m5cVar.F && m5cVar.s.isEmpty()) {
                    float f126 = m5cVar.H1 + m5cVar.G1;
                    float f127 = m5cVar.R - i3;
                    float f128 = m5cVar.D1;
                    f26 = audioHeight;
                    f27 = f121;
                    A = (((f127 + m5cVar.S) / f48) * f128) + f126;
                    f30 = ((f127 / f48) * f128) + f126;
                    f28 = j10;
                    f29 = j9;
                } else {
                    f26 = audioHeight;
                    f27 = f121;
                    float A3 = (o40.A(bm.V1(m5cVar.T, 0.0f, e7), m5cVar.S, m5cVar.R - i3, f48) * m5cVar.D1) + m5cVar.H1 + m5cVar.G1;
                    f28 = j10;
                    f29 = j9;
                    A = (o40.A(bm.V1(m5cVar.U, 1.0f, e7), m5cVar.S, m5cVar.R - i3, f48) * m5cVar.D1) + m5cVar.H1 + m5cVar.G1;
                    f30 = A3;
                }
                RectF rectF13 = m5cVar.G0;
                float f129 = m5cVar.G1;
                rectF13.set(f30 - f129, f51 - f26, f129 + A, f51);
                RectF rectF14 = m5cVar.G0;
                float f130 = (rectF14.top * f27) + f122;
                f11 = (rectF14.bottom * f27) + f11;
                m5cVar.H0.rewind();
                m5cVar.H0.addRoundRect(m5cVar.G0, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
                canvas2.clipPath(m5cVar.H0);
                an0 an0Var3 = m5cVar.l0;
                if (an0Var3 != null && an0Var3.c()) {
                    m5cVar.m0.a(canvas2);
                    canvas2.drawColor(p0c.p1(e6, 855638016));
                } else if (c3 == null) {
                    canvas2.drawColor(p0c.p1(e6, TLObject.FLAG_30));
                } else {
                    canvas2.drawRect(m5cVar.G0, c3);
                    canvas2.drawColor(p0c.p1(e6, 855638016));
                }
                if (m5cVar.b0 == null || (an0Var = m5cVar.l0) == null || !an0Var.c()) {
                    f31 = f48;
                    paint2 = paint;
                    f32 = f2;
                    f33 = e4;
                    float f131 = f26;
                    f21 = e7;
                    f18 = e5;
                    f34 = 0.0f;
                    if (m5cVar.b0 != null && c3 != null) {
                        Paint c4 = m5cVar.o0.c(e6 * 0.4f);
                        if (c4 == null) {
                            c4 = m5cVar.I0;
                            c4.setAlpha((int) (64.0f * e6));
                        }
                        float f132 = m5cVar.h0.f(!m5cVar.V, m5cVar.b0.e);
                        e5c e5cVar = m5cVar.b0;
                        m5cVar.V = e5cVar.c > 0;
                        f35 = f130;
                        m5cVar.J0.a((((m5cVar.R - i3) / f31) * m5cVar.D1) + m5cVar.H1 + m5cVar.G1, f30, A, f21, a, f131, f132, m5cVar.G0.bottom, e5cVar);
                        canvas2.drawPath(m5cVar.J0, c4);
                        if (f21 >= 1.0f) {
                            int i24 = m5cVar.H1;
                            float f133 = m5cVar.G1 + i24;
                            float f134 = m5cVar.R - i3;
                            float f135 = m5cVar.T;
                            float f136 = m5cVar.S;
                            float A4 = o40.A(f135, f136, f134, f31);
                            float f137 = m5cVar.D1;
                            float f138 = (A4 * f137) + f133;
                            float f139 = ((((m5cVar.U * f136) + f134) / f31) * f137) + f133;
                            float min5 = (Math.min(m5cVar.E1 - m5cVar.H1, f139) + Math.max(i24, f138)) / f32;
                            float centerY2 = m5cVar.G0.centerY();
                            float max4 = Math.max(f34, (Math.min(m5cVar.E1 - m5cVar.H1, f139) - Math.max(m5cVar.H1, f138)) - bm.M(24.0f));
                            float O = bm.O(13.0f) + ((m5cVar.N0 == null && m5cVar.R0 == null) ? f34 : bm.O(9.66f) + bm.O(3.11f) + m5cVar.O0 + m5cVar.S0);
                            boolean z10 = O < max4;
                            float min6 = min5 - (Math.min(O, max4) / f32);
                            m5cVar.L0.setBounds((int) min6, (int) (centerY2 - (bm.M(13.0f) / f32)), (int) (bm.M(13.0f) + min6), (int) ((bm.M(13.0f) / f32) + centerY2));
                            float f140 = 1.0f - f21;
                            float f141 = f140 * 255.0f;
                            m5cVar.L0.setAlpha((int) f141);
                            m5cVar.L0.draw(canvas2);
                            float O2 = bm.O(16.11f) + min6;
                            f17 = f31;
                            f22 = f33;
                            f19 = f4;
                            f20 = f34;
                            canvas.saveLayerAlpha(0.0f, 0.0f, m5cVar.E1, m5cVar.F1, xw7.d4, 31);
                            float min7 = Math.min(f139, m5cVar.E1) - bm.M(12.0f);
                            canvas.clipRect(O2, f20, min7, m5cVar.F1);
                            if (m5cVar.N0 != null) {
                                canvas.save();
                                nu9.n(m5cVar.N0.getHeight(), 2.0f, centerY2, O2 - m5cVar.P0, canvas);
                                m5cVar.M0.setAlpha((int) (f141 * e6));
                                m5cVar.N0.draw(canvas);
                                canvas.restore();
                                O2 += m5cVar.O0;
                            }
                            if (m5cVar.N0 != null && m5cVar.R0 != null) {
                                float O3 = bm.O(3.66f) + O2;
                                int alpha = m5cVar.K0.getAlpha();
                                m5cVar.K0.setAlpha((int) (alpha * f140));
                                canvas.drawCircle(bm.M(1.0f) + O3, centerY2, bm.M(1.0f), m5cVar.K0);
                                m5cVar.K0.setAlpha(alpha);
                                O2 = bm.O(4.0f) + bm.O(2.0f) + O3;
                            }
                            if (m5cVar.R0 != null) {
                                canvas.save();
                                nu9.n(m5cVar.R0.getHeight(), 2.0f, centerY2, O2 - m5cVar.T0, canvas);
                                m5cVar.Q0.setAlpha((int) (f141 * e6));
                                m5cVar.R0.draw(canvas);
                                canvas.restore();
                            }
                            if (!z10) {
                                m5cVar.V0.reset();
                                m5cVar.V0.postScale(bm.O(8.0f) / 16.0f, 1.0f);
                                m5cVar.V0.postTranslate(min7 - bm.M(8.0f), f20);
                                m5cVar.U0.setLocalMatrix(m5cVar.V0);
                                RectF rectF15 = m5cVar.G0;
                                canvas.drawRect(min7 - bm.M(8.0f), rectF15.top, min7, rectF15.bottom, m5cVar.W0);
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
                        f122 = f35;
                        f14 = f28;
                    }
                } else {
                    float f142 = m5cVar.h0.f(!m5cVar.V, m5cVar.b0.e);
                    e5c e5cVar2 = m5cVar.b0;
                    m5cVar.V = e5cVar2.c > 0;
                    f31 = f48;
                    f33 = e4;
                    paint2 = paint;
                    f32 = f2;
                    float f143 = f26;
                    f21 = e7;
                    f18 = e5;
                    f34 = 0.0f;
                    m5cVar.J0.a((((m5cVar.R - i3) / f48) * m5cVar.D1) + m5cVar.H1 + m5cVar.G1, f30, A, f21, a, f143, f142, m5cVar.G0.bottom, e5cVar2);
                    canvas2.saveLayerAlpha(m5cVar.G0, xw7.m1, 31);
                    canvas2.clipPath(m5cVar.J0);
                    m5cVar.o0.a(canvas2);
                    canvas2.restore();
                }
                f35 = f130;
                if (f21 >= 1.0f) {
                }
                canvas.restore();
                f13 = f29;
                f122 = f35;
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
            float f144 = f11;
            float f145 = m5cVar.H1 + m5cVar.G1;
            float f146 = m5cVar.D1;
            float f147 = (((f13 - i3) / f17) * f146) + f145;
            float f148 = (((f14 - i3) / f17) * f146) + f145;
            float max5 = !m5cVar.s.isEmpty() ? f16 : (m5cVar.O && m5cVar.h == null) ? e6 : Math.max(f19, f22);
            if (e6 > 0.0d || f22 > 0.0d || f19 > 0.0d || f16 > 0.0d) {
                m5c m5cVar3 = m5cVar;
                Paint paint6 = paint2;
                m5cVar3.f(canvas, paint6, f122, f144, f147, f148, ((m5cVar.h == null && !m5cVar.F && m5cVar.s.isEmpty()) ? bm.V1(0.6f, 1.0f, f21) * e6 : 1.0f) * max5);
                g5c g5cVar10 = m5cVar3.h;
                if (g5cVar10 != null && ((m5cVar3.O || m5cVar3.F) && (f21 > f20 || f18 > f20))) {
                    float f149 = m5cVar3.F1 - m5cVar3.I1;
                    float f150 = m5cVar3.G1 + m5cVar3.H1;
                    float f151 = g5cVar10.g;
                    float f152 = g5cVar10.e;
                    float f153 = m5cVar3.D1;
                    float f154 = ((((g5cVar10.h * f152) - i3) / f17) * f153) + f150;
                    canvas3 = canvas;
                    m5cVar3.f(canvas3, paint6, f149 - f12, f149, ((((f151 * f152) - i3) / f17) * f153) + f150, f154, 0.8f);
                } else if (m5cVar3.w == null || m5cVar3.s.size() <= 1) {
                    canvas3 = canvas;
                } else {
                    g5c g5cVar11 = m5cVar3.w;
                    RectF rectF16 = g5cVar11.j;
                    float f155 = rectF16.top;
                    float f156 = rectF16.bottom;
                    float f157 = m5cVar3.G1 + m5cVar3.H1;
                    float f158 = g5cVar11.f;
                    float f159 = g5cVar11.g;
                    float f160 = g5cVar11.e;
                    float f161 = m5cVar3.D1;
                    float f162 = (((((f159 * f160) + f158) - i3) / f17) * f161) + f157;
                    float f163 = (((((g5cVar11.h * f160) + f158) - i3) / f17) * f161) + f157;
                    canvas3 = canvas;
                    m5cVar3.f(canvas3, paint6, f155, f156, f162, f163, 0.8f);
                }
                if (m5cVar3.c0 > 1 && (g5cVar = m5cVar3.h) != null) {
                    float f164 = g5cVar.e;
                    float f165 = g5cVar.h;
                    float f166 = g5cVar.g;
                    long j11 = (long) ((f165 - f166) * f164);
                    if (j11 > 68999) {
                        float f167 = m5cVar3.H1 + m5cVar3.G1;
                        float f168 = m5cVar3.D1;
                        float f169 = ((((f166 * f164) - i3) / f17) * f168) + f167;
                        float f170 = ((((f165 * f164) - i3) / f17) * f168) + f167;
                        canvas3.save();
                        float f171 = m5cVar3.F1 - m5cVar3.I1;
                        canvas3.clipRect(f169, f171 - f12, f170, f171);
                        m5cVar3.A0.setAlpha((int) (bm.V1(0.8f, 1.0f, f3) * 255.0f));
                        long j12 = 59000;
                        int min8 = (int) Math.min(m5cVar3.c0 - 1, j11 / 59000);
                        int i25 = 1;
                        while (i25 <= min8) {
                            if (Math.min(j12, j11 - (i25 * j12)) < 1000) {
                                break;
                            }
                            float f172 = m5cVar3.H1 + m5cVar3.G1;
                            g5c g5cVar12 = m5cVar3.h;
                            float f173 = ((((((long) (g5cVar12.e * g5cVar12.g)) + r2) - i3) / f17) * m5cVar3.D1) + f172;
                            Canvas canvas4 = canvas3;
                            canvas4.drawRect(f173, (m5cVar3.F1 - m5cVar3.I1) - f12, bm.M(1.0f) + f173, m5cVar3.F1 - m5cVar3.I1, m5cVar3.A0);
                            canvas3 = canvas4;
                            StringBuilder sb = new StringBuilder("#");
                            i25++;
                            sb.append(i25);
                            canvas3.drawText(sb.toString(), f173 + bm.M(2.0f), ((m5cVar3.F1 - m5cVar3.I1) - f12) + bm.M(14.0f), m5cVar3.F0);
                            j12 = 59000;
                        }
                        canvas3.restore();
                    }
                }
                float d3 = m5cVar3.c1.d(f20);
                float contentHeight = ((m5cVar3.F1 - m5cVar3.getContentHeight()) + m5cVar3.I1) - bm.O(2.3f);
                float O4 = (m5cVar3.F1 - m5cVar3.I1) + bm.O(4.3f);
                if (d3 > f20) {
                    long j13 = m5cVar3.d1;
                    if (j13 == -1) {
                        g5c g5cVar13 = m5cVar3.h;
                        if (g5cVar13 != null) {
                            j13 = (long) (g5cVar13.e * g5cVar13.h);
                        } else {
                            g5c g5cVar14 = m5cVar3.w;
                            if (g5cVar14 != null) {
                                j13 = (long) ((g5cVar14.h - g5cVar14.g) * g5cVar14.e);
                            } else {
                                if (m5cVar3.F) {
                                    f24 = m5cVar3.I;
                                    f25 = m5cVar3.L;
                                } else {
                                    f24 = m5cVar3.S;
                                    f25 = m5cVar3.U;
                                }
                                j13 = (long) (f24 * f25);
                            }
                        }
                    }
                    Canvas canvas5 = canvas3;
                    f23 = contentHeight;
                    m5cVar2 = m5cVar3;
                    m5cVar2.e(f23, O4, d3 * max5, j13, canvas5);
                } else {
                    f23 = contentHeight;
                    m5cVar2 = m5cVar3;
                }
                m5cVar2.e(f23, O4, (1.0f - d3) * max5, m5cVar2.e, canvas);
            } else {
                m5cVar2 = m5cVar;
            }
            if (z2) {
                canvas.restore();
            }
        }
        m5cVar2.c();
        int contentHeight2 = m5cVar2.getContentHeight();
        if (m5cVar2.c != contentHeight2) {
            m5cVar2.c = contentHeight2;
            Runnable runnable = m5cVar2.d;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void e(float f, float f2, float f3, long j, Canvas canvas) {
        float f4;
        if (this.Y0) {
            return;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = Utilities.k(j, getBaseDuration(), 0L);
        g5c g5cVar = this.w;
        if (g5cVar != null) {
            f4 = (g5cVar.g * g5cVar.e) + g5cVar.f;
        } else {
            f4 = this.h == null ? this.R : 0L;
        }
        float f5 = ((k + f4) - this.f) / min;
        float f6 = this.H1 + this.G1;
        float f7 = this.D1;
        b5c b5cVar = this.w1;
        float j2 = xr1.j(b5cVar.f, b5cVar.c.c, b5cVar.a() * f5, f7, f6);
        float f8 = (1.0f - f3) * (((f2 - f) / 2.0f) / 2.0f);
        float f9 = f + f8;
        float f10 = f2 - f8;
        Paint paint = this.D0;
        paint.setAlpha((int) (38.0f * f3));
        Paint paint2 = this.E0;
        paint2.setAlpha((int) (f3 * 255.0f));
        RectF rectF = bm.P;
        rectF.set(j2 - bm.O(1.5f), f9, bm.O(1.5f) + j2, f10);
        rectF.inset(-bm.O(0.66f), -bm.O(0.66f));
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
        rectF.set(j2 - bm.O(1.5f), f9, bm.O(1.5f) + j2, f10);
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint2);
    }

    public final void f(Canvas canvas, Paint paint, float f, float f2, float f3, float f4, float f5) {
        if (f5 <= 0.0f) {
            return;
        }
        RectF rectF = bm.P;
        rectF.set(f3 - bm.M(10.0f), f, bm.M(10.0f) + f4, f2);
        canvas.saveLayerAlpha(0.0f, 0.0f, this.E1, this.F1, xw7.d4, 31);
        int i = (int) (255.0f * f5);
        Paint paint2 = this.A0;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint2);
        rectF.inset(bm.M(this.Y0 ? 2.5f : 10.0f), bm.M(2.0f));
        boolean z = this.Y0;
        Paint paint3 = this.B0;
        if (z) {
            canvas.drawRoundRect(rectF, bm.M(3.0f), bm.M(3.0f), paint3);
        } else {
            canvas.drawRect(rectF, paint3);
        }
        float M = bm.M(2.0f);
        float M2 = bm.M(10.0f);
        Paint paint4 = this.C0;
        Paint paint5 = paint != null ? paint : paint4;
        paint4.setAlpha(xw7.d4);
        paint5.setAlpha(i);
        float f6 = f + f2;
        float f7 = (f6 - M2) / 2.0f;
        float f8 = (f6 + M2) / 2.0f;
        rectF.set(ho4.y(bm.M(this.Y0 ? 2.0f : 10.0f), M, 2.0f, f3), f7, xu2.A(bm.M(this.Y0 ? 2.0f : 10.0f), M, 2.0f, f3), f8);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, bm.M(1.0f), bm.M(1.0f), paint5);
            if (paint != null && !this.Y0) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, bm.M(1.0f), bm.M(1.0f), paint4);
            }
        }
        rectF.set(xr1.y(bm.M(this.Y0 ? 2.5f : 10.0f), M, 2.0f, f4), f7, ho4.w(bm.M(this.Y0 ? 2.5f : 10.0f), M, 2.0f, f4), f8);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, bm.M(1.0f), bm.M(1.0f), paint5);
            if (paint != null) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, bm.M(1.0f), bm.M(1.0f), paint4);
            }
        }
        canvas.restore();
    }

    public final void g(Canvas canvas, k5c k5cVar, int i, int i2, float f, int i3, float f2, Paint paint) {
        a5c a5cVar;
        int i4;
        a5c a5cVar2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i5;
        float f7;
        k5c k5cVar2 = k5cVar;
        int i6 = k5cVar2.f;
        if (i6 != 0) {
            float a = this.w1.a();
            float f8 = i6;
            float f9 = f8 * a;
            int min = Math.min(k5cVar2.d.size(), i2);
            if (a > 1.0f) {
                if (k5cVar2.k == null && !k5cVar2.l && k5cVar2.i != null && k5cVar2.f > 0 && k5cVar2.b > 0) {
                    k5cVar2.k = new a5c(k5cVar2.q, k5cVar2.i, 0L, k5cVar2.f, k5cVar2.g, k5cVar2.h);
                }
                a5cVar = k5cVar2.k;
            } else {
                a5cVar = null;
            }
            int i7 = (int) this.w1.e;
            if (a5cVar != null) {
                long j = k5cVar2.j;
                if (j == -1) {
                    j = 0;
                }
                float f10 = k5cVar2.b / i7;
                i4 = i7;
                if (a5cVar.l != j || a5cVar.m != f10) {
                    a5cVar.a();
                    a5cVar.l = j;
                    a5cVar.m = f10;
                }
            } else {
                i4 = i7;
                if (a <= 1.0f && (a5cVar2 = k5cVar2.k) != null) {
                    a5cVar2.g();
                    k5cVar2.k = null;
                }
            }
            int i8 = -1;
            float f11 = Float.MAX_VALUE;
            int i9 = 0;
            int i10 = i;
            float f12 = f;
            while (i10 < min) {
                j5c j5cVar = (j5c) k5cVar2.d.get(i10);
                if (j5cVar.a != null && f12 < this.E1) {
                    float f13 = f12 + f9;
                    if (f13 > 0.0f) {
                        f3 = f8;
                        paint.setAlpha((int) (j5cVar.b.f(false, 1.0f) * 255.0f));
                        float height = i3 - ((int) ((j5cVar.a.getHeight() - f2) / 2.0f));
                        if (a <= 1.0f) {
                            canvas.drawBitmap(j5cVar.a, f12, height, paint);
                            f5 = a;
                            f4 = f9;
                            i10++;
                            f12 += f4;
                            k5cVar2 = k5cVar;
                            f8 = f3;
                            a = f5;
                            f9 = f4;
                            min = min;
                        } else {
                            int alpha = paint.getAlpha();
                            float min2 = Math.min(f13, this.E1);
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
                                    canvas.clipRect(max, 0.0f, f13, this.F1);
                                } else {
                                    f6 = f14;
                                    i5 = min;
                                }
                                int min3 = Math.min(i4 - 1, (int) ((Math.round((max - f12) / f3) * i4) / f5)) + (i10 * i4);
                                i9++;
                                float d = a5cVar == null ? 0.0f : a5cVar.d(min3);
                                if (d < 1.0f) {
                                    paint.setAlpha(alpha);
                                    f7 = d;
                                    canvas.drawBitmap(j5cVar.a, max, height, paint);
                                } else {
                                    f7 = d;
                                }
                                if (f7 > 0.0f) {
                                    paint.setAlpha((int) (alpha * f7));
                                    z4c z4cVar = (z4c) a5cVar.g.get(min3);
                                    canvas.drawBitmap(z4cVar == null ? null : z4cVar.a, max, height, paint);
                                } else if (a5cVar != null && this.w1.d && a5cVar.h(min3)) {
                                    float abs = Math.abs(((f3 / 2.0f) + max) - this.h1);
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
                            k5cVar2 = k5cVar;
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
                k5cVar2 = k5cVar;
                f8 = f3;
                a = f5;
                f9 = f4;
                min = min;
            }
            if (a5cVar != null) {
                a5cVar.i = Math.max(a5cVar.i, (i9 / 2) + i9);
                if (i8 >= 0) {
                    a5cVar.f(i8);
                }
            }
        }
    }

    public int getContentHeight() {
        return (int) (this.I1 + (this.h != null ? getVideoHeight() + bm.M(4.0f) : 0.0f) + (this.s.isEmpty() ? 0.0f : getCollageHeight() + bm.M(4.0f)) + (this.F ? getRoundHeight() + bm.M(4.0f) : 0.0f) + (this.O ? bm.M(4.0f) + getAudioHeight() : 0.0f) + this.I1);
    }

    public int getMaxCount() {
        return this.c0;
    }

    public long getMaxScrollDuration() {
        if (this.s.isEmpty()) {
            return Math.max(120000L, (long) (l() * 1.5f));
        }
        return 70000L;
    }

    public int getTimelineHeight() {
        return bm.Y1(this.j0.c, bm.M(28.0f) + this.I1 + this.I1, getContentHeight());
    }

    public final float h(int i) {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float f = this.H1 + this.G1;
        float f2 = this.D1;
        float f3 = (this.z1 - this.f) / min;
        b5c b5cVar = this.w1;
        float j = xr1.j(b5cVar.f, b5cVar.c.c, b5cVar.a() * f3, f2, f);
        if (i != 2) {
            if (i != 3) {
                if (i != 6) {
                    if (i != 7) {
                        if (i != 10) {
                            if (i != 11) {
                                if (i != 13) {
                                    if (i != 14) {
                                        return j;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return bm.O(5.0f) + j;
        }
        return j - bm.O(5.0f);
    }

    public final boolean i(int i) {
        if (this.Y0 || !this.k0) {
            return false;
        }
        return i == 2 || i == 3 || i == 6 || i == 7 || i == 10 || i == 11 || i == 13 || i == 14;
    }

    public final void j() {
        b5c b5cVar = this.w1;
        if (b5cVar.d) {
            if (q(this.o1 ? 0 : this.i1)) {
                b5cVar.b((this.z1 - this.f) / Math.min(getBaseDuration(), getMaxScrollDuration()));
            }
        }
    }

    public final void k(ViewGroup viewGroup, k0c k0cVar, an0 an0Var, knb knbVar) {
        int i;
        int i2 = this.m1;
        final byte b = 1;
        try {
            if (i2 == 2 && this.O) {
                wya wyaVar = new wya(getContext(), 0);
                wyaVar.b = 0.0f;
                wyaVar.c = 1.5f;
                wyaVar.c(this.W);
                wyaVar.h = new cqc(this) { // from class: c5c
                    public final /* synthetic */ m5c b;

                    {
                        this.b = this;
                    }

                    @Override // cqc
                    public final void a(Object obj) {
                        byte b2 = b;
                        m5c m5cVar = this.b;
                        Float f = (Float) obj;
                        switch (b2) {
                            case 0:
                                m5cVar.h.i = f.floatValue();
                                f5c f5cVar = m5cVar.a;
                                if (f5cVar != null) {
                                    f5cVar.I(f.floatValue());
                                    break;
                                }
                                break;
                            case 1:
                                m5cVar.getClass();
                                m5cVar.W = f.floatValue();
                                f5c f5cVar2 = m5cVar.a;
                                if (f5cVar2 != null) {
                                    f5cVar2.k(f.floatValue());
                                    break;
                                }
                                break;
                            default:
                                m5cVar.getClass();
                                m5cVar.M = f.floatValue();
                                f5c f5cVar3 = m5cVar.a;
                                if (f5cVar3 != null) {
                                    f5cVar3.f(f.floatValue());
                                    break;
                                }
                                break;
                        }
                    }
                };
                long min = Math.min(getBaseDuration(), getMaxScrollDuration());
                int i3 = this.E1;
                int i4 = this.H1;
                int i5 = this.G1;
                float min2 = Math.min((i3 - i4) - i5, ((((bm.V1(this.U, 1.0f, this.g0.c) * this.S) + (this.R - this.f)) / min) * this.D1) + i4 + i5);
                g16 I = g16.I(viewGroup, k0cVar, this);
                I.q(wyaVar);
                I.o(true);
                I.b(R.drawable.msg_delete, wi6.M0(2131744201, null), new d5c(this, (byte) 2), false);
                I.Y(5);
                I.l0 = true;
                I.d0((-(this.E1 - min2)) + bm.M(18.0f), this.G0.top);
                I.c0();
                I.U(an0Var, -knbVar.getX(), -knbVar.getY());
                performHapticFeedback(0, 1);
            } else {
                byte b2 = 3;
                if (i2 == 1 && this.F) {
                    wya wyaVar2 = new wya(getContext(), 0);
                    wyaVar2.b = 0.0f;
                    wyaVar2.c = 1.5f;
                    wyaVar2.c(this.M);
                    final byte b3 = 2;
                    wyaVar2.h = new cqc(this) { // from class: c5c
                        public final /* synthetic */ m5c b;

                        {
                            this.b = this;
                        }

                        @Override // cqc
                        public final void a(Object obj) {
                            byte b22 = b3;
                            m5c m5cVar = this.b;
                            Float f = (Float) obj;
                            switch (b22) {
                                case 0:
                                    m5cVar.h.i = f.floatValue();
                                    f5c f5cVar = m5cVar.a;
                                    if (f5cVar != null) {
                                        f5cVar.I(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    m5cVar.getClass();
                                    m5cVar.W = f.floatValue();
                                    f5c f5cVar2 = m5cVar.a;
                                    if (f5cVar2 != null) {
                                        f5cVar2.k(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    m5cVar.getClass();
                                    m5cVar.M = f.floatValue();
                                    f5c f5cVar3 = m5cVar.a;
                                    if (f5cVar3 != null) {
                                        f5cVar3.f(f.floatValue());
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    long min3 = Math.min(getBaseDuration(), getMaxScrollDuration());
                    int i6 = this.E1;
                    int i7 = this.H1;
                    int i8 = this.G1;
                    float min4 = Math.min((i6 - i7) - i8, ((((bm.V1(this.L, 1.0f, this.e0.c) * this.I) + (this.J - this.f)) / min3) * this.D1) + i7 + i8);
                    g16 I2 = g16.I(viewGroup, k0cVar, this);
                    I2.q(wyaVar2);
                    I2.o(true);
                    I2.b(R.drawable.msg_delete, wi6.M0(2131743965, null), new d5c(this, b2), false);
                    I2.Y(5);
                    I2.l0 = true;
                    I2.d0((-(this.E1 - min4)) + bm.M(18.0f), this.y0.top);
                    I2.c0();
                    I2.U(an0Var, -knbVar.getX(), -knbVar.getY());
                    performHapticFeedback(0, 1);
                } else if (i2 == 0 && this.h != null) {
                    final byte b4 = 0;
                    wya wyaVar3 = new wya(getContext(), 0);
                    wyaVar3.b = 0.0f;
                    wyaVar3.c = 1.5f;
                    wyaVar3.c(this.h.i);
                    wyaVar3.h = new cqc(this) { // from class: c5c
                        public final /* synthetic */ m5c b;

                        {
                            this.b = this;
                        }

                        @Override // cqc
                        public final void a(Object obj) {
                            byte b22 = b4;
                            m5c m5cVar = this.b;
                            Float f = (Float) obj;
                            switch (b22) {
                                case 0:
                                    m5cVar.h.i = f.floatValue();
                                    f5c f5cVar = m5cVar.a;
                                    if (f5cVar != null) {
                                        f5cVar.I(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    m5cVar.getClass();
                                    m5cVar.W = f.floatValue();
                                    f5c f5cVar2 = m5cVar.a;
                                    if (f5cVar2 != null) {
                                        f5cVar2.k(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    m5cVar.getClass();
                                    m5cVar.M = f.floatValue();
                                    f5c f5cVar3 = m5cVar.a;
                                    if (f5cVar3 != null) {
                                        f5cVar3.f(f.floatValue());
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    g16 I3 = g16.I(viewGroup, k0cVar, this);
                    I3.q(wyaVar3);
                    I3.Y(5);
                    I3.l0 = true;
                    I3.d0(bm.M(18.0f), this.u0.top);
                    I3.c0();
                    I3.U(an0Var, -knbVar.getX(), -knbVar.getY());
                    performHapticFeedback(0, 1);
                } else {
                    if (i2 != 3 || (i = this.n1) < 0) {
                        return;
                    }
                    ArrayList arrayList = this.s;
                    if (i >= arrayList.size()) {
                        return;
                    }
                    g5c g5cVar = (g5c) arrayList.get(this.n1);
                    wya wyaVar4 = new wya(getContext(), 0);
                    wyaVar4.b = 0.0f;
                    wyaVar4.c = 1.5f;
                    wyaVar4.c(g5cVar.i);
                    wyaVar4.h = new co9(this, g5cVar, (byte) 27);
                    g16 I4 = g16.I(viewGroup, k0cVar, this);
                    I4.q(wyaVar4);
                    I4.Y(5);
                    I4.l0 = true;
                    I4.d0(bm.M(18.0f), g5cVar.j.top);
                    I4.c0();
                    I4.U(an0Var, -knbVar.getX(), -knbVar.getY());
                    performHapticFeedback(0, 1);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final long l() {
        return this.c0 * 59000;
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
        g5c g5cVar = this.h;
        if (g5cVar == null && !this.F) {
            long j5 = this.R;
            long k3 = Utilities.k(j5 + ((long) f), 0L, -(this.S - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.R = k3;
            float f5 = k3 - j5;
            this.T = Utilities.i(this.T - (f5 / this.S), 1.0f, 0.0f);
            this.U = Utilities.i(this.U - (f5 / this.S), 1.0f, 0.0f);
            f5c f5cVar = this.a;
            if (f5cVar != null) {
                f5cVar.Y(this.T);
                this.a.V(this.U);
            }
        } else if (this.Q) {
            if (g5cVar != null) {
                float f6 = g5cVar.g;
                long j6 = g5cVar.e;
                f2 = j6 * f6;
                float f7 = g5cVar.h;
                f3 = j6 * f7;
                f4 = (f7 - f6) * j6;
            } else {
                float f8 = this.K;
                long j7 = this.I;
                f2 = f8 * j7;
                float f9 = this.L;
                f3 = j7 * f9;
                f4 = j7 * (f9 - f8);
            }
            float f10 = this.U;
            float f11 = this.S;
            long j8 = (long) (f3 - (f10 * f11));
            float f12 = this.T;
            long j9 = (long) (f2 - (f12 * f11));
            float min = Math.min(f10 - f12, f4 / f11);
            long j10 = this.R;
            long j11 = (long) f;
            long j12 = j10 + j11;
            if (j12 > j8) {
                float i = Utilities.i(((f3 - j10) - j11) / this.S, 1.0f, min);
                this.U = i;
                float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                this.T = i2;
                float f13 = this.U;
                float f14 = this.S;
                long j13 = (long) (f3 - (f13 * f14));
                long j14 = (long) (f2 - (i2 * f14));
                if (j13 < j14) {
                    j4 = j14;
                    j3 = j13;
                } else {
                    j3 = j14;
                    j4 = j13;
                }
                this.R = Utilities.k(this.R + j11, j4, j3);
                f5c f5cVar2 = this.a;
                if (f5cVar2 != null) {
                    f5cVar2.Y(this.T);
                    this.a.V(this.U);
                }
            } else if (j12 < j9) {
                float i3 = Utilities.i(((f2 - j10) - j11) / this.S, 1.0f - min, 0.0f);
                this.T = i3;
                float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                this.U = i4;
                float f15 = this.S;
                long j15 = (long) (f3 - (i4 * f15));
                long j16 = (long) (f2 - (this.T * f15));
                if (j15 < j16) {
                    j2 = j16;
                    j = j15;
                } else {
                    j = j16;
                    j2 = j15;
                }
                this.R = Utilities.k(this.R + j11, j2, j);
                f5c f5cVar3 = this.a;
                if (f5cVar3 != null) {
                    f5cVar3.Y(this.T);
                    this.a.V(this.U);
                }
            } else {
                this.R = j12;
            }
        } else {
            long j17 = this.R + ((long) f);
            float baseDuration = getBaseDuration();
            float f16 = this.S;
            this.R = Utilities.k(j17, (long) (baseDuration - (this.U * f16)), (long) ((-this.T) * f16));
        }
        invalidate();
        f5c f5cVar4 = this.a;
        if (f5cVar4 != null) {
            f5cVar4.i0(this.R + ((long) (this.T * this.S)));
        }
        if (!this.p1) {
            f5c f5cVar5 = this.a;
            if (f5cVar5 != null) {
                f5cVar5.E(true);
                g5c g5cVar2 = this.h;
                if (g5cVar2 != null) {
                    long j18 = this.R + ((long) (this.T * this.S));
                    float f17 = g5cVar2.h;
                    float f18 = g5cVar2.e;
                    k2 = Utilities.k(j18, (long) (f17 * f18), (long) (g5cVar2.g * f18));
                } else if (this.F) {
                    long j19 = this.R + ((long) (this.T * this.S));
                    float f19 = this.L;
                    float f20 = this.I;
                    k2 = Utilities.k(j19, (long) (f19 * f20), (long) (this.K * f20));
                } else {
                    float f21 = this.T;
                    long j20 = this.S;
                    k2 = Utilities.k((long) (f21 * j20), j20, 0L);
                }
                if (this.h != null && Math.abs(this.e - k2) > 400) {
                    this.d1 = this.e;
                    this.c1.f(true, 1.0f);
                }
                f5c f5cVar6 = this.a;
                this.e = k2;
                f5cVar6.p(k2, false);
                return;
            }
            if (!this.u1) {
                return;
            }
        }
        g5c g5cVar3 = this.h;
        if (g5cVar3 != null) {
            long j21 = this.R + ((long) (this.T * this.S));
            float f22 = g5cVar3.h;
            float f23 = g5cVar3.e;
            k = Utilities.k(j21, (long) (f22 * f23), (long) (g5cVar3.g * f23));
            this.e = k;
        } else if (!this.F || g5cVar3 == null) {
            float f24 = this.T;
            long j22 = this.S;
            k = Utilities.k((long) (f24 * j22), j22, 0L);
            this.e = k;
        } else {
            long j23 = this.R + ((long) (this.T * this.S));
            float f25 = this.L;
            float f26 = g5cVar3.e;
            k = Utilities.k(j23, (long) (f25 * f26), (long) (this.K * f26));
            this.e = k;
        }
        f5c f5cVar7 = this.a;
        if (f5cVar7 != null) {
            f5cVar7.p(k, false);
        }
    }

    public final void o(g5c g5cVar, float f) {
        long k;
        long k2;
        long j;
        long j2;
        long j3;
        long j4;
        if (g5cVar != null) {
            g5c g5cVar2 = this.w;
            if (g5cVar2 != g5cVar && g5cVar2 != null) {
                if (this.n == this.s.indexOf(g5cVar)) {
                    g5c g5cVar3 = this.w;
                    float f2 = g5cVar3.e;
                    float f3 = g5cVar.h;
                    float f4 = g5cVar.e;
                    long j5 = (long) ((f2 * 1.0f) - (f3 * f4));
                    float f5 = g5cVar.g;
                    long j6 = (long) ((f2 * 0.0f) - (f5 * f4));
                    float min = Math.min(f3 - f5, ((g5cVar3.h - g5cVar3.g) * f2) / f4);
                    long j7 = g5cVar.f;
                    long j8 = (long) f;
                    long j9 = j7 + j8;
                    if (j9 > j5) {
                        float i = Utilities.i((((this.w.h * r2.e) - j7) - j8) / g5cVar.e, 1.0f, min);
                        g5cVar.h = i;
                        float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                        g5cVar.g = i2;
                        g5c g5cVar4 = this.w;
                        float f6 = g5cVar4.h;
                        float f7 = g5cVar4.e;
                        float f8 = g5cVar.h;
                        float f9 = g5cVar.e;
                        long j10 = (long) ((f6 * f7) - (f8 * f9));
                        long j11 = (long) ((g5cVar4.g * f7) - (i2 * f9));
                        if (j10 < j11) {
                            j4 = j11;
                            j3 = j10;
                        } else {
                            j3 = j11;
                            j4 = j10;
                        }
                        g5cVar.f = Utilities.k(g5cVar.f + j8, j4, j3);
                        f5c f5cVar = this.a;
                        if (f5cVar != null) {
                            f5cVar.T(g5cVar.g, g5cVar.a);
                            this.a.a0(g5cVar.h, g5cVar.a);
                        }
                    } else if (j9 < j6) {
                        float i3 = Utilities.i((((this.w.g * r2.e) - j7) - j8) / g5cVar.e, 1.0f - min, 0.0f);
                        g5cVar.g = i3;
                        float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                        g5cVar.h = i4;
                        g5c g5cVar5 = this.w;
                        float f10 = g5cVar5.h;
                        float f11 = g5cVar5.e;
                        float f12 = g5cVar.e;
                        long j12 = (long) ((f10 * f11) - (i4 * f12));
                        long j13 = (long) ((g5cVar5.g * f11) - (g5cVar.g * f12));
                        if (j12 < j13) {
                            j2 = j13;
                            j = j12;
                        } else {
                            j = j13;
                            j2 = j12;
                        }
                        g5cVar.f = Utilities.k(g5cVar.f + j8, j2, j);
                        f5c f5cVar2 = this.a;
                        if (f5cVar2 != null) {
                            f5cVar2.T(g5cVar.g, g5cVar.a);
                            this.a.a0(g5cVar.h, g5cVar.a);
                        }
                    } else {
                        g5cVar.f = j9;
                    }
                } else {
                    long j14 = g5cVar.f + ((long) f);
                    float baseDuration = getBaseDuration();
                    float f13 = g5cVar.e;
                    g5cVar.f = Utilities.k(j14, (long) (baseDuration - (g5cVar.h * f13)), (long) ((-g5cVar.g) * f13));
                }
            }
            invalidate();
            f5c f5cVar3 = this.a;
            if (f5cVar3 != null) {
                f5cVar3.h0(g5cVar.a, g5cVar.f);
            }
            if (!this.p1) {
                f5c f5cVar4 = this.a;
                if (f5cVar4 != null) {
                    f5cVar4.E(true);
                    g5c g5cVar6 = this.w;
                    if (g5cVar6 == g5cVar || g5cVar6 == null) {
                        float f14 = g5cVar.g;
                        long j15 = g5cVar.e;
                        k2 = Utilities.k((long) (f14 * j15), j15, 0L);
                    } else {
                        long j16 = g5cVar.f + ((long) (g5cVar.g * g5cVar.e));
                        float f15 = g5cVar6.h;
                        float f16 = g5cVar6.e;
                        k2 = Utilities.k(j16, (long) (f15 * f16), (long) (g5cVar6.g * f16));
                    }
                    g5c g5cVar7 = this.w;
                    if (g5cVar7 != g5cVar && g5cVar7 != null && Math.abs(this.e - k2) > 400) {
                        this.d1 = this.e;
                        this.c1.f(true, 1.0f);
                    }
                    f5c f5cVar5 = this.a;
                    this.e = k2;
                    f5cVar5.p(k2, false);
                    return;
                }
                if (!this.u1) {
                    return;
                }
            }
            g5c g5cVar8 = this.w;
            if (g5cVar8 == g5cVar || g5cVar8 == null) {
                float f17 = g5cVar.g;
                long j17 = g5cVar.e;
                k = Utilities.k((long) (f17 * j17), j17, 0L);
                this.e = k;
            } else {
                long j18 = g5cVar.f + ((long) (g5cVar.g * g5cVar.e));
                float f18 = g5cVar8.h;
                float f19 = g5cVar8.e;
                k = Utilities.k(j18, (long) (f18 * f19), (long) (g5cVar8.g * f19));
                this.e = k;
            }
            f5c f5cVar6 = this.a;
            if (f5cVar6 != null) {
                f5cVar6.p(k, false);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.M0.setTextSize(bm.M(12.0f));
        this.Q0.setTextSize(bm.M(12.0f));
        int M = bm.M(12.0f);
        this.H1 = M;
        int M2 = bm.M(5.0f);
        this.I1 = M2;
        setPadding(M, M2, bm.M(12.0f), bm.M(5.0f));
        int size = View.MeasureSpec.getSize(i);
        this.E1 = size;
        int M3 = bm.M(388.0f);
        this.F1 = M3;
        setMeasuredDimension(size, M3);
        int M4 = bm.M(10.0f);
        this.G1 = M4;
        this.D1 = (this.E1 - (M4 << 1)) - (this.H1 << 1);
        g5c g5cVar = this.h;
        if (g5cVar != null && g5cVar.d != null && g5cVar.c == null) {
            g5cVar.a(false);
        }
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                g5c g5cVar2 = (g5c) obj;
                if (g5cVar2.d != null && g5cVar2.c == null) {
                    g5cVar2.a(false);
                    g5cVar2.b();
                }
            }
        }
        if (this.P == null || this.b0 != null) {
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
        fr9 fr9Var;
        VelocityTracker velocityTracker;
        f5c f5cVar;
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
        g5c g5cVar = this.h;
        ArrayList arrayList = this.s;
        if (g5cVar != null || !arrayList.isEmpty() || this.O || this.F) {
            float timelineHeight = this.F1 - getTimelineHeight();
            if (motionEvent.getAction() != 0 || motionEvent.getY() >= timelineHeight) {
                long currentTimeMillis = System.currentTimeMillis();
                int action = motionEvent.getAction();
                x5a x5aVar = this.X0;
                qac qacVar = this.y1;
                d5c d5cVar = this.x1;
                y7b y7bVar = this.Z0;
                b5c b5cVar = this.w1;
                if (action == 0) {
                    fr9 fr9Var2 = this.e1;
                    if (fr9Var2 != null) {
                        bm.r(fr9Var2);
                        this.e1 = null;
                    }
                    x5aVar.a();
                    b5cVar.d = false;
                    if (b5cVar.j) {
                        b5cVar.j = false;
                        b5cVar.a.removeCallbacks(b5cVar.r);
                    }
                    b5cVar.c.f(true, 0.0f);
                    this.l1 = -1;
                    this.i1 = d(motionEvent, false);
                    this.m1 = -1;
                    this.n1 = -1;
                    int i = this.F1 - this.I1;
                    if (!this.k0) {
                        if (this.p0.contains(motionEvent.getX(), motionEvent.getY())) {
                            this.m1 = 10;
                            this.i1 = -1;
                        }
                    }
                    float f2 = 2.0f;
                    if (this.m1 == -1 && this.h != null) {
                        float f3 = i;
                        if (motionEvent.getY() < f3 && motionEvent.getY() > (f3 - getVideoHeight()) - bm.M(2.0f)) {
                            this.m1 = 0;
                        }
                        i = (int) (f3 - (getVideoHeight() + bm.M(4.0f)));
                    }
                    if (this.m1 == -1 && !arrayList.isEmpty()) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            float Y1 = bm.Y1(((g5c) arrayList.get(i2)).k.c, bm.M(28.0f), bm.M(38.0f));
                            float f4 = i;
                            if (motionEvent.getY() < f4) {
                                f = f2;
                                if (motionEvent.getY() > (f4 - Y1) - bm.M(f)) {
                                    this.m1 = 3;
                                    this.n1 = i2;
                                    break;
                                }
                            } else {
                                f = f2;
                            }
                            i = (int) (f4 - (Y1 + bm.M(4.0f)));
                            i2++;
                            f2 = f;
                        }
                    }
                    f = f2;
                    if (this.m1 == -1 && this.F) {
                        float f5 = i;
                        if (motionEvent.getY() < f5 && motionEvent.getY() > (f5 - getRoundHeight()) - bm.M(f)) {
                            this.m1 = 1;
                        }
                        i = (int) (f5 - (getRoundHeight() + bm.M(4.0f)));
                    }
                    if (this.m1 == -1 && this.O) {
                        float f6 = i;
                        if (motionEvent.getY() < f6 && motionEvent.getY() > (f6 - getAudioHeight()) - bm.M(f)) {
                            this.m1 = 2;
                        }
                        getAudioHeight();
                        Typeface typeface = bm.a;
                    }
                    this.g1 = System.currentTimeMillis();
                    int i3 = this.i1;
                    this.o1 = i3 == 0 || i3 == -1 || i3 == 1;
                    this.r1 = false;
                    if (i3 == 1 || i3 == 5 || i3 == 8) {
                        this.s1 = VelocityTracker.obtain();
                    } else {
                        VelocityTracker velocityTracker7 = this.s1;
                        if (velocityTracker7 != null) {
                            velocityTracker7.recycle();
                            this.s1 = null;
                        }
                    }
                    this.q1 = 1.0f;
                    this.p1 = false;
                    float x = motionEvent.getX();
                    this.h1 = x;
                    this.v1 = x;
                    bm.r(y7bVar);
                    bm.r(d5cVar);
                    qacVar.c();
                    this.j1 = -1;
                    if (this.i1 == 0) {
                        int i4 = this.l1;
                        this.j1 = d(motionEvent, true);
                        this.k1 = this.l1;
                        this.l1 = i4;
                    }
                    if (i(this.i1) || i(this.j1)) {
                        bm.h3(d5cVar, ViewConfiguration.getLongPressTimeout());
                    } else if (!this.Y0) {
                        bm.h3(y7bVar, ViewConfiguration.getLongPressTimeout());
                    }
                } else if (motionEvent.getAction() == 2) {
                    float x2 = motionEvent.getX() - this.h1;
                    if (!b5cVar.d && Math.abs(motionEvent.getX() - this.v1) > bm.e) {
                        bm.r(d5cVar);
                    }
                    if (this.k0 && (this.p1 || b5cVar.d || Math.abs(x2) > bm.e)) {
                        b(motionEvent.getX(), x2 / b5cVar.a(), currentTimeMillis - this.f1 < 350);
                        this.h1 = motionEvent.getX();
                        j();
                        boolean z2 = x2 != 0.0f;
                        if (b5cVar.d && q(this.i1)) {
                            b5cVar.d(this.A1, z2);
                        }
                        y();
                    }
                    if (b5cVar.d) {
                        b5cVar.f(motionEvent.getX(), this.H1 + this.G1, this.D1);
                    }
                    if (this.p1) {
                        bm.r(y7bVar);
                    }
                    int i5 = this.i1;
                    if ((i5 == 1 || i5 == 5 || i5 == 8) && (velocityTracker6 = this.s1) != null) {
                        velocityTracker6.addMovement(motionEvent);
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    bm.r(y7bVar);
                    bm.r(d5cVar);
                    if (motionEvent.getAction() == 1 && !b5cVar.d && this.p1 && i(this.i1) && !pk7.e1().getBoolean("timelinePrecisionTipShown", false) && q(this.i1)) {
                        b5c.c();
                        qacVar.j(h(this.i1), ((this.F1 - getContentHeight()) + this.I1) - bm.O(4.0f), wi6.M0(2131743613, null));
                    }
                    View view = b5cVar.a;
                    if (b5cVar.d) {
                        b5cVar.d = false;
                        if (b5cVar.j) {
                            b5cVar.j = false;
                            view.removeCallbacks(b5cVar.r);
                        }
                        view.invalidate();
                    }
                    qacVar.b();
                    x5aVar.a();
                    if (motionEvent.getAction() == 1) {
                        if ((System.currentTimeMillis() - this.g1 > ViewConfiguration.getTapTimeout() || this.p1) && this.k0) {
                            int i6 = this.i1;
                            if (i6 == 16 && (velocityTracker5 = this.s1) != null) {
                                velocityTracker5.computeCurrentVelocity(1000);
                                int xVelocity = (int) this.s1.getXVelocity();
                                this.t1 = true;
                                if (this.h != null && Math.abs(xVelocity) > bm.M(100.0f)) {
                                    long min = Math.min(this.h.e, getMaxScrollDuration());
                                    int i7 = this.H1;
                                    float f7 = i7;
                                    float f8 = this.f;
                                    float f9 = min;
                                    float f10 = this.D1;
                                    int i8 = (int) (((f8 / f9) * f10) + f7);
                                    int B = (int) o40.B(this.h.e - min, f9, f10, f7);
                                    this.u1 = true;
                                    this.B1 = i8;
                                    this.X0.c(i8, 0, -xVelocity, 0, i7, B, 0, 0);
                                    z = false;
                                }
                            } else if (i6 == 1 && (velocityTracker4 = this.s1) != null) {
                                velocityTracker4.computeCurrentVelocity(1000);
                                int xVelocity2 = (int) this.s1.getXVelocity();
                                this.t1 = true;
                                if (this.h != null && Math.abs(xVelocity2) > bm.M(100.0f)) {
                                    long min2 = Math.min(this.h.e, getMaxScrollDuration());
                                    int i9 = this.H1;
                                    float f11 = i9;
                                    float f12 = this.f;
                                    float f13 = min2;
                                    float f14 = this.D1;
                                    int i10 = (int) (((f12 / f13) * f14) + f11);
                                    int B2 = (int) o40.B(this.h.e - min2, f13, f14, f11);
                                    this.u1 = true;
                                    this.B1 = i10;
                                    this.X0.c(i10, 0, -xVelocity2, 0, i9, B2, 0, 0);
                                    z = false;
                                }
                            } else if ((i6 == 5 || (i6 == 8 && !this.p1)) && this.Q && (velocityTracker2 = this.s1) != null) {
                                velocityTracker2.computeCurrentVelocity(this.h == null ? 1500 : 1000);
                                int xVelocity3 = (int) this.s1.getXVelocity();
                                this.t1 = false;
                                if (Math.abs(xVelocity3) > bm.M(100.0f)) {
                                    float min3 = Math.min(getBaseDuration(), getMaxScrollDuration());
                                    int i11 = (int) (((this.R / min3) * this.D1) + this.H1 + this.G1);
                                    g5c g5cVar2 = this.h;
                                    if (g5cVar2 != null) {
                                        float f15 = g5cVar2.h;
                                        float f16 = g5cVar2.e;
                                        j2 = (long) ((f15 * f16) - 0.0f);
                                        j = (long) ((g5cVar2.g * f16) - this.S);
                                    } else if (this.F) {
                                        float f17 = this.L;
                                        float f18 = this.I;
                                        j = (long) ((this.K * f18) - this.S);
                                        j2 = (long) ((f17 * f18) - 0.0f);
                                    } else {
                                        j = -(this.S - Math.min(getBaseDuration(), getMaxScrollDuration()));
                                        j2 = 0;
                                    }
                                    this.u1 = true;
                                    this.B1 = i11;
                                    float f19 = this.H1 + this.G1;
                                    float f20 = this.D1;
                                    this.X0.c(i11, 0, xVelocity3, 0, (int) (((j / min3) * f20) + f19), (int) o40.B(j2, min3, f20, f19), 0, 0);
                                    z = false;
                                }
                            } else if ((i6 == 9 || (i6 == 12 && !this.p1)) && this.H && (velocityTracker3 = this.s1) != null) {
                                velocityTracker3.computeCurrentVelocity(this.h == null ? 1500 : 1000);
                                int xVelocity4 = (int) this.s1.getXVelocity();
                                this.t1 = false;
                                if (Math.abs(xVelocity4) > bm.M(100.0f)) {
                                    float min4 = Math.min(getBaseDuration(), getMaxScrollDuration());
                                    int i12 = (int) (((this.J / min4) * this.D1) + this.H1 + this.G1);
                                    g5c g5cVar3 = this.h;
                                    if (g5cVar3 != null) {
                                        float f21 = g5cVar3.h;
                                        float f22 = g5cVar3.e;
                                        j4 = (long) ((f21 * f22) - 0.0f);
                                        j3 = (long) ((g5cVar3.g * f22) - this.I);
                                    } else {
                                        j3 = -(this.I - Math.min(getBaseDuration(), getMaxScrollDuration()));
                                        j4 = 0;
                                    }
                                    this.u1 = true;
                                    this.B1 = i12;
                                    float f23 = this.H1 + this.G1;
                                    float f24 = this.D1;
                                    this.X0.c(i12, 0, xVelocity4, 0, (int) (((j3 / min4) * f24) + f23), (int) o40.B(j4, min4, f24, f23), 0, 0);
                                    z = false;
                                }
                            }
                            fr9Var = this.e1;
                            if (fr9Var != null) {
                                bm.r(fr9Var);
                                this.e1 = null;
                            }
                            if (this.p1 && z && (f5cVar = this.a) != null) {
                                f5cVar.E(false);
                            }
                            this.q1 = 1.0f;
                            this.p1 = false;
                            this.o1 = false;
                            this.g1 = -1L;
                            this.i1 = -1;
                            velocityTracker = this.s1;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                this.s1 = null;
                            }
                        } else if (this.k0) {
                            if (!this.Y0 || this.h == null) {
                                int i13 = this.m1;
                                if (i13 == 3) {
                                    int i14 = (this.Q || this.H) ? -1 : this.n;
                                    int i15 = this.n1;
                                    if (i14 != i15) {
                                        this.Q = false;
                                        this.H = false;
                                        this.n = i15;
                                        if (this.a != null && i15 >= 0 && i15 < arrayList.size()) {
                                            this.a.b(((g5c) arrayList.get(this.n1)).a);
                                        }
                                        invalidate();
                                    }
                                }
                                if (i13 == 2 && !this.Q) {
                                    this.Q = true;
                                    this.H = false;
                                    f5c f5cVar2 = this.a;
                                    if (f5cVar2 != null) {
                                        f5cVar2.P(false);
                                    }
                                    invalidate();
                                } else if (i13 == 1 && !this.H) {
                                    this.Q = false;
                                    this.H = true;
                                    f5c f5cVar3 = this.a;
                                    if (f5cVar3 != null) {
                                        f5cVar3.P(true);
                                    }
                                    invalidate();
                                } else if (i13 != 2 && this.Q) {
                                    this.Q = false;
                                    this.H = false;
                                    f5c f5cVar4 = this.a;
                                    if (f5cVar4 != null) {
                                        f5cVar4.P(false);
                                    }
                                    invalidate();
                                } else if (i13 == 1 || !this.H) {
                                    long j5 = this.e;
                                    if (s(false, motionEvent.getX()) && Math.abs(this.e - j5) > 400) {
                                        this.d1 = j5;
                                        this.c1.f(true, 1.0f);
                                        invalidate();
                                    }
                                } else {
                                    this.Q = false;
                                    this.H = false;
                                    f5c f5cVar5 = this.a;
                                    if (f5cVar5 != null) {
                                        f5cVar5.P(false);
                                    }
                                    invalidate();
                                }
                            } else {
                                long i16 = (long) Utilities.i(((((motionEvent.getX() - this.H1) - this.G1) / this.D1) * Math.min(getBaseDuration(), getMaxScrollDuration())) + this.f, getBaseDuration(), 0.0f);
                                g5c g5cVar4 = this.h;
                                float f25 = g5cVar4.h - g5cVar4.g;
                                g5cVar4.g = (1.0f - f25) * (i16 / getBaseDuration());
                                g5c g5cVar5 = this.h;
                                float f26 = g5cVar5.g;
                                g5cVar5.h = f25 + f26;
                                f5c f5cVar6 = this.a;
                                if (f5cVar6 != null) {
                                    f5cVar6.v(true, f26);
                                    this.a.b0(this.h.h);
                                }
                                invalidate();
                            }
                        } else if (this.m1 == 10 && (runnable = this.b) != null) {
                            runnable.run();
                        }
                    }
                    z = true;
                    fr9Var = this.e1;
                    if (fr9Var != null) {
                    }
                    if (this.p1) {
                        f5cVar.E(false);
                    }
                    this.q1 = 1.0f;
                    this.p1 = false;
                    this.o1 = false;
                    this.g1 = -1L;
                    this.i1 = -1;
                    velocityTracker = this.s1;
                    if (velocityTracker != null) {
                    }
                }
                this.f1 = System.currentTimeMillis();
                return true;
            }
        }
        return false;
    }

    public final void p() {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        g5c g5cVar = this.h;
        float f = (g5cVar.h + g5cVar.g) / 2.0f;
        long j = g5cVar.e;
        this.f = Utilities.k((long) ((f * j) - (min / 2.0f)), j - min, 0L);
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q(int i) {
        g5c g5cVar;
        float f;
        float f2;
        float f3;
        if (i == 0) {
            if (this.Y0 || !this.k0) {
                return false;
            }
        } else if (!i(i)) {
            return false;
        }
        int i2 = this.l1;
        if (i2 >= 0) {
            ArrayList arrayList = this.s;
            if (i2 < arrayList.size()) {
                g5cVar = (g5c) arrayList.get(this.l1);
                if (i != 0) {
                    long k = Utilities.k(this.e, getBaseDuration(), 0L);
                    this.A1 = k;
                    float f4 = k;
                    g5c g5cVar2 = this.w;
                    if (g5cVar2 != null) {
                        f = (g5cVar2.g * g5cVar2.e) + g5cVar2.f;
                    } else {
                        f = this.h == null ? this.R : 0L;
                    }
                    this.z1 = f4 + f;
                    return true;
                }
                if (i == 2 || i == 3) {
                    g5c g5cVar3 = this.h;
                    if (g5cVar3 == null) {
                        return false;
                    }
                    float f5 = (i == 2 ? g5cVar3.g : g5cVar3.h) * g5cVar3.e;
                    this.z1 = f5;
                    this.A1 = (long) f5;
                    return true;
                }
                if (i == 6) {
                    f2 = this.T;
                } else {
                    if (i != 7) {
                        if (i == 10) {
                            f3 = this.K;
                        } else {
                            if (i != 11) {
                                if ((i != 13 && i != 14) || g5cVar == null) {
                                    return false;
                                }
                                this.A1 = (long) ((i == 13 ? g5cVar.g : g5cVar.h) * g5cVar.e);
                                this.z1 = g5cVar.f + r2;
                                return true;
                            }
                            f3 = this.L;
                        }
                        this.A1 = (long) (f3 * this.I);
                        this.z1 = this.J + r2;
                        return true;
                    }
                    f2 = this.U;
                }
                this.A1 = (long) (f2 * this.S);
                this.z1 = this.R + r2;
                return true;
            }
        }
        g5cVar = null;
        if (i != 0) {
        }
    }

    public final void r(boolean z) {
        if (z && this.F) {
            this.H = true;
            this.Q = false;
        } else {
            this.H = false;
            this.Q = this.O && this.h == null;
        }
        invalidate();
    }

    public final boolean s(boolean z, float f) {
        g5c g5cVar = this.h;
        ArrayList arrayList = this.s;
        if (g5cVar == null && !this.O && arrayList.isEmpty()) {
            return false;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        b5c b5cVar = this.w1;
        float a = ((((f - this.H1) - this.G1) / this.D1) - (b5cVar.f * b5cVar.c.c)) / b5cVar.a();
        g5c g5cVar2 = this.w;
        long j = g5cVar2 != null ? (long) ((g5cVar2.g * g5cVar2.e) + g5cVar2.f) : 0L;
        float f2 = a * min;
        if (g5cVar2 == null) {
            j = this.h == null ? this.R : 0L;
        }
        long i = (long) Utilities.i((f2 - j) + this.f, getBaseDuration(), 0.0f);
        g5c g5cVar3 = this.h;
        if (g5cVar3 != null) {
            float f3 = i / g5cVar3.e;
            if (f3 < g5cVar3.g || f3 > g5cVar3.h) {
                return false;
            }
        }
        g5c g5cVar4 = this.w;
        if (g5cVar4 != null && (i < 0 || i >= ((long) ((g5cVar4.h - g5cVar4.g) * g5cVar4.e)))) {
            return false;
        }
        if (this.O && g5cVar3 == null && arrayList.isEmpty()) {
            float f4 = i / this.S;
            if (f4 < this.T || f4 > this.U) {
                return false;
            }
        }
        this.e = i;
        invalidate();
        f5c f5cVar = this.a;
        if (f5cVar != null) {
            f5cVar.p(i, z);
        }
        fr9 fr9Var = this.e1;
        if (fr9Var != null) {
            bm.r(fr9Var);
            this.e1 = null;
        }
        if (!z) {
            return true;
        }
        fr9 fr9Var2 = new fr9(this, i, (byte) 9);
        this.e1 = fr9Var2;
        bm.h3(fr9Var2, 150L);
        return true;
    }

    public void setCollage(ArrayList<hkb> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        k5c k5cVar;
        int i = 0;
        while (true) {
            arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            g5c g5cVar = (g5c) arrayList2.get(i);
            if (g5cVar != null && (k5cVar = g5cVar.c) != null) {
                k5cVar.a();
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
            e5c e5cVar = (e5c) arrayList3.get(i2);
            if (e5cVar != null) {
                e5cVar.a();
            }
            i2++;
        }
        arrayList3.clear();
        this.i0.f(true, 1.0f);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(null);
                hkb hkbVar = arrayList.get(i3);
                if (hkbVar.K) {
                    g5c g5cVar2 = new g5c(this);
                    g5cVar2.a = i3;
                    g5cVar2.b = false;
                    g5cVar2.d = hkbVar.L.getAbsolutePath();
                    g5cVar2.e = hkbVar.h0;
                    g5cVar2.f = hkbVar.X;
                    g5cVar2.i = hkbVar.P;
                    g5cVar2.g = hkbVar.V;
                    g5cVar2.h = hkbVar.W;
                    g5cVar2.a(false);
                    g5cVar2.b();
                    arrayList2.add(g5cVar2);
                }
            }
        }
        w();
        this.n = 0;
    }

    public void setDelegate(f5c f5cVar) {
        this.a = f5cVar;
    }

    public void setMaxCount(int i) {
        this.c0 = i;
    }

    public void setOnHeightChange(Runnable runnable) {
        this.d = runnable;
    }

    public void setOnTimelineClick(Runnable runnable) {
        this.b = runnable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
    
        if ((r4 + 240) >= (r7 * r9.U)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0067, code lost:
    
        if ((r4 + 240) >= (r6 * r9.U)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r4 + 240) >= (r7 * r0.h)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0069, code lost:
    
        r9.d1 = -1;
        r9.c1.f(true, 1.0f);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setProgress(long j) {
        g5c g5cVar = this.h;
        if (g5cVar != null) {
            if (j < this.e) {
                float f = j;
                float f2 = g5cVar.e;
                if (f <= (g5cVar.g * f2) + 240.0f) {
                }
            }
        }
        if (this.O && !this.F && g5cVar == null) {
            if (j < this.e) {
                float f3 = j;
                float f4 = this.S;
                if (f3 <= (this.T * f4) + 240.0f) {
                }
            }
        }
        if (this.F && g5cVar == null) {
            if (j < this.e) {
                float f5 = j;
                float f6 = this.I;
                if (f5 <= (this.T * f6) + 240.0f) {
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
        this.y1.h(viewGroup);
    }

    public void setVideoLeft(float f) {
        g5c g5cVar = this.h;
        if (g5cVar == null) {
            return;
        }
        g5cVar.g = f;
        invalidate();
    }

    public void setVideoRight(float f) {
        g5c g5cVar = this.h;
        if (g5cVar == null) {
            return;
        }
        g5cVar.h = f;
        invalidate();
    }

    public final void t(String str, long j, long j2, float f, float f2, float f3, boolean z) {
        boolean z2;
        long j3;
        boolean z3;
        g5c g5cVar;
        if (TextUtils.equals(this.G, str)) {
            return;
        }
        k5c k5cVar = this.N;
        if (k5cVar != null) {
            k5cVar.a();
            this.N = null;
        }
        long j4 = this.I;
        byte b = 1;
        if (str != null) {
            this.G = str;
            this.I = j;
            this.J = j2 - ((long) (j * f));
            this.K = f;
            this.L = f2;
            this.M = f3;
            if (getMeasuredWidth() <= 0 || this.N != null || ((g5cVar = this.h) != null && g5cVar.e < 1)) {
                z2 = false;
                j3 = j4;
                z3 = true;
            } else {
                String str2 = this.G;
                int i = this.E1;
                int i2 = this.H1;
                int i3 = (i - i2) - i2;
                int M = bm.M(38.0f);
                long j5 = this.I;
                Long valueOf = j5 > 2 ? Long.valueOf(j5) : null;
                g5c g5cVar2 = this.h;
                j3 = j4;
                z2 = false;
                z3 = true;
                this.N = new k5c(this, false, str2, i3, M, valueOf, g5cVar2 != null ? g5cVar2.e : getMaxScrollDuration(), -1L, -1L, new d5c(this, b));
            }
            if (this.h == null) {
                this.Q = z2;
                this.H = z3;
            }
        } else {
            z2 = false;
            j3 = j4;
            z3 = true;
            this.G = null;
            this.I = 1L;
            this.H = false;
        }
        this.F = this.G != null ? z3 : z2;
        if (j3 != j && this.h == null && this.b0 != null) {
            this.a0 = z3;
            v();
        }
        if (this.O && this.F && this.h == null) {
            this.T = 0.0f;
            this.U = Utilities.i(j / this.S, 1.0f, 0.0f);
        }
        if (!z) {
            this.e0.g(this.H, z3);
            this.g0.g(this.Q, z3);
            this.d0.g(this.F, z3);
        }
        invalidate();
    }

    public final void u(boolean z, String str, long j, float f) {
        g5c g5cVar = this.h;
        if (TextUtils.equals(g5cVar == null ? null : g5cVar.d, str)) {
            return;
        }
        g5c g5cVar2 = this.h;
        if (g5cVar2 != null) {
            k5c k5cVar = g5cVar2.c;
            if (k5cVar != null) {
                k5cVar.a();
                this.h.c = null;
            }
            this.h = null;
        }
        if (str != null) {
            this.f = 0L;
            g5c g5cVar3 = new g5c(this);
            this.h = g5cVar3;
            g5cVar3.b = z;
            g5cVar3.d = str;
            g5cVar3.e = j;
            g5cVar3.i = f;
            g5cVar3.a(false);
        } else {
            this.h = null;
            this.f = 0L;
        }
        if (!this.F) {
            this.H = false;
        }
        this.e = 0L;
        invalidate();
    }

    public final void v() {
        if (getMeasuredWidth() > 0) {
            if (this.b0 == null || this.a0) {
                this.b0 = new e5c(this, this.P, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                this.V = false;
                this.h0.f(true, 1.0f);
            }
        }
    }

    public final void w() {
        jla jlaVar = new jla((byte) 17);
        ArrayList arrayList = this.s;
        Collections.sort(arrayList, jlaVar);
        g5c g5cVar = arrayList.isEmpty() ? null : (g5c) arrayList.get(0);
        this.w = g5cVar;
        if (g5cVar != null) {
            long j = g5cVar.f;
        }
    }

    public final void x() {
        int i = this.i1;
        if (i == 0) {
            if (!i(this.j1)) {
                return;
            }
            i = this.j1;
            this.i1 = i;
            this.l1 = this.k1;
            this.o1 = false;
        }
        if (i(i) && q(this.i1)) {
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            this.y1.c();
            float f = min;
            float f2 = (this.z1 - this.f) / f;
            float round = Math.round(Utilities.i(f / 2500.0f, 12.0f, 2.0f));
            b5c b5cVar = this.w1;
            b5cVar.g(f2, round);
            b5cVar.f(this.h1, this.H1 + this.G1, this.D1);
            b5cVar.d(this.A1, false);
            y();
        }
    }

    public final void y() {
        float f;
        long j;
        float f2;
        long j2;
        int i;
        int i2 = this.o1 ? 0 : this.i1;
        b5c b5cVar = this.w1;
        if ((!b5cVar.d && !this.p1) || !q(i2)) {
            this.y1.b();
            return;
        }
        float h = h(i2);
        float contentHeight = ((this.F1 - getContentHeight()) + this.I1) - bm.O(4.0f);
        long j3 = this.A1;
        long j4 = -1;
        if (b5cVar.d) {
            if (i2 == 2 || i2 == 3) {
                g5c g5cVar = this.h;
                if (g5cVar != null) {
                    f = g5cVar.h - g5cVar.g;
                    j = g5cVar.e;
                    j4 = (long) (f * j);
                }
            } else {
                if (i2 == 6 || i2 == 7) {
                    f2 = this.U - this.T;
                    j2 = this.S;
                } else if (i2 == 10 || i2 == 11) {
                    f2 = this.L - this.K;
                    j2 = this.I;
                } else if ((i2 == 13 || i2 == 14) && (i = this.l1) >= 0) {
                    ArrayList arrayList = this.s;
                    if (i < arrayList.size()) {
                        g5c g5cVar2 = (g5c) arrayList.get(this.l1);
                        f = g5cVar2.h - g5cVar2.g;
                        j = g5cVar2.e;
                        j4 = (long) (f * j);
                    }
                }
                j4 = (long) (f2 * j2);
            }
        }
        this.y1.i(h, contentHeight, j3, j4);
    }
}
