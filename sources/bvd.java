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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class bvd extends View {
    private final Path A0;
    public final sud A1;
    public final RectF B0;
    public final f0e B1;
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
    public final avd M0;
    public float N;
    public final Paint N0;
    public float O;
    public final Drawable O0;
    public float P;
    public final TextPaint P0;
    public zud Q;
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
    public uud a;
    public float a0;
    public final aca a1;
    public Runnable b;
    public boolean b0;
    public boolean b1;
    public int c;
    public float c0;
    public final qeb c1;
    public Runnable d;
    public boolean d0;
    public long d1;
    public long e;
    public tud e0;
    public long e1;
    public long f;
    public int f0;
    public final go f1;
    public final go g0;
    public long g1;
    public vud h;
    public final go h0;
    public f6a h1;
    public final go i0;
    public long i1;
    public final go j0;
    public long j1;
    public final go k0;
    public float k1;
    public final go l0;
    public int l1;
    public final go m0;
    public int m1;
    public int n;
    public boolean n0;
    public int n1;
    public final po0 o0;
    public int o1;
    public final to0 p0;
    public int p1;
    public final to0 q0;
    public int q1;
    public final ArrayList r;
    public final to0 r0;
    public boolean r1;
    public final ArrayList s;
    public final RectF s0;
    public boolean s1;
    private final Path t0;
    public float t1;
    public final vmd u0;
    public boolean u1;
    public final Drawable v0;
    public VelocityTracker v1;
    public vud w;
    public final avd w0;
    public boolean w1;
    public final Paint x;
    public final RectF x0;
    public boolean x1;
    private final Path y;
    public final Paint y0;
    public float y1;
    private final Path z0;
    public final qud z1;

    public bvd(Context context, ViewGroup viewGroup, aub aubVar, bqd bqdVar, po0 po0Var) {
        super(context);
        this.n = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new Paint(3);
        this.y = new Path();
        this.H = new Path();
        this.f0 = 1;
        c93 c93Var = c93.h;
        this.g0 = new go(this, 0L, 360L, c93Var);
        this.h0 = new go(360L, this, c93Var);
        this.i0 = new go(this, 0L, 360L, c93Var);
        this.j0 = new go(360L, this, c93Var);
        this.k0 = new go(this, 0L, 360L, c93Var);
        this.l0 = new go(this, 0L, 360L, c93Var);
        this.m0 = new go(this, 0L, 320L, c93Var);
        this.n0 = true;
        this.s0 = new RectF();
        this.t0 = new Path();
        this.w0 = new avd();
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
        this.M0 = new avd();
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
        this.a1 = new aca(getContext(), null);
        this.d1 = -1L;
        this.e1 = -1L;
        this.f1 = new go(0.0f, this, 0L, 340L, c93Var);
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
        this.z1 = new qud(this, new tjd((Object) this, (byte) 5));
        this.A1 = new sud(this, (byte) 0);
        this.B1 = new f0e(this);
        this.F1 = new float[8];
        paint7.setColor(ConnectionsManager.DEFAULT_DATACENTER_ID);
        textPaint2.setTextSize(an.M(12.0f));
        textPaint2.setTypeface(an.o());
        textPaint2.setColor(-1);
        textPaint3.setTextSize(an.M(12.0f));
        textPaint3.setColor(-1);
        paint6.setColor(1090519039);
        paint8.setShader(linearGradient);
        paint8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        paint.setShadowLayer(an.M(1.0f), 0.0f, an.M(1.0f), 436207616);
        textPaint.setTextSize(an.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(an.M(2.0f), 0.0f, an.M(2.0f), TLObject.FLAG_30);
        textPaint.setTypeface(an.o());
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint3.setColor(-16777216);
        paint5.setColor(-1);
        paint4.setColor(637534208);
        this.u0 = new vmd(oo6.M0(2131743906, null), 12.0f, an.o());
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.timeline).mutate();
        this.v0 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.filled_widget_music).mutate();
        this.O0 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0 = po0Var;
        this.p0 = new to0(po0Var, this, 0, false);
        this.q0 = new to0(po0Var, this, 3, false);
        this.r0 = new to0(po0Var, this, 4, false);
        this.c1 = new qeb(this, viewGroup, bqdVar, po0Var, aubVar, (byte) 9);
    }

    private float getAudioHeight() {
        return an.Y1(this.j0.e(this.T), an.M(28.0f), an.M(38.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getBaseDuration() {
        vud vudVar = this.h;
        if (vudVar != null) {
            return Math.max(1L, vudVar.e);
        }
        vud vudVar2 = this.w;
        return vudVar2 != null ? Math.max(1L, vudVar2.e) : this.I ? Math.max(1L, this.L) : Math.max(1L, this.V);
    }

    private float getCollageHeight() {
        ArrayList arrayList = this.s;
        if (arrayList.isEmpty()) {
            return 0.0f;
        }
        float f = 0.0f;
        for (int i = 0; i < arrayList.size(); i++) {
            if (f > 0.0f) {
                f += an.M(4.0f);
            }
            f += an.Y1(((vud) arrayList.get(i)).k.c, an.M(28.0f), an.M(38.0f));
        }
        return f;
    }

    private float getRoundHeight() {
        if (this.I) {
            return an.Y1(this.h0.e(this.K), an.M(28.0f), an.M(38.0f));
        }
        return 0.0f;
    }

    private float getVideoHeight() {
        if (this.h == null) {
            return 0.0f;
        }
        return an.Y1(r2.k.c, an.M(28.0f), an.M(38.0f));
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
        float A;
        float v;
        float A2;
        boolean z2;
        float v2;
        boolean z3;
        uud uudVar;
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
        vud vudVar = this.h;
        if (vudVar != null) {
            int i2 = this.l1;
            if (i2 == 1) {
                this.f = (long) Utilities.i(this.f - ((f2 / this.G1) * min), vudVar.e - min, 0.0f);
                invalidate();
                if (!this.s1) {
                    this.t1 = 1.0f;
                }
                this.s1 = true;
                this.r1 = false;
                return;
            }
            if (i2 == 2 || i2 == 3 || i2 == 4) {
                float f3 = vudVar.e;
                float f4 = (min / f3) * (f2 / this.G1);
                if (i2 == 2) {
                    vudVar.g = Utilities.i(vudVar.g + f4, vudVar.h - (1000.0f / f3), 0.0f);
                    uud uudVar2 = this.a;
                    if (uudVar2 != null) {
                        uudVar2.X(false, this.h.g);
                    }
                    vud vudVar2 = this.h;
                    float f5 = vudVar2.h - vudVar2.g;
                    float l = l();
                    vud vudVar3 = this.h;
                    if (f5 > l / vudVar3.e) {
                        vudVar3.h = cz6.A(l(), this.h.e, vudVar3.g, 1.0f);
                        uud uudVar3 = this.a;
                        if (uudVar3 != null) {
                            uudVar3.R1(this.h.h);
                        }
                    }
                } else if (i2 == 3) {
                    vudVar.h = Utilities.i(vudVar.h + f4, 1.0f, (1000.0f / f3) + vudVar.g);
                    uud uudVar4 = this.a;
                    if (uudVar4 != null) {
                        uudVar4.R1(this.h.h);
                    }
                    vud vudVar4 = this.h;
                    float f6 = vudVar4.h - vudVar4.g;
                    float l2 = l();
                    vud vudVar5 = this.h;
                    if (f6 > l2 / vudVar5.e) {
                        vudVar5.g = wr1.v(l(), this.h.e, vudVar5.h, 0.0f);
                        uud uudVar5 = this.a;
                        if (uudVar5 != null) {
                            uudVar5.X(false, this.h.g);
                        }
                    }
                } else if (i2 == 4) {
                    float min2 = f4 > 0.0f ? Math.min(1.0f - vudVar.h, f4) : Math.max(-vudVar.g, f4);
                    vud vudVar6 = this.h;
                    float f7 = vudVar6.g + min2;
                    vudVar6.g = f7;
                    vudVar6.h += min2;
                    uud uudVar6 = this.a;
                    if (uudVar6 != null) {
                        uudVar6.X(false, f7);
                        this.a.R1(this.h.h);
                    }
                }
                float f8 = this.e;
                vud vudVar7 = this.h;
                float f9 = vudVar7.e;
                float f10 = f8 / f9;
                float f11 = vudVar7.g;
                if (f10 < f11 || f10 > vudVar7.h) {
                    long j5 = (long) (f11 * f9);
                    this.e = j5;
                    uud uudVar7 = this.a;
                    if (uudVar7 != null) {
                        uudVar7.C(j5, false);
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
        qud qudVar = this.z1;
        if (i3 == 6 || i3 == 7 || i3 == 8) {
            float f12 = (min / this.V) * (f2 / this.G1);
            if (i3 == 6) {
                float m = this.a0 - (m() / this.V);
                float max = Math.max(0L, this.f - this.U);
                float f13 = this.V;
                float f14 = max / f13;
                vud vudVar8 = this.h;
                if (vudVar8 != null) {
                    v = rw2.C((vudVar8.g * vudVar8.e) + this.f, this.U, f13, f14);
                } else {
                    vud vudVar9 = this.w;
                    if (vudVar9 != null) {
                        v = rw2.C((vudVar9.g * vudVar9.e) + this.f, this.U, f13, f14);
                    } else if (this.I) {
                        v = rw2.C((this.N * this.L) + this.f, this.U, f13, f14);
                    } else {
                        v = wr1.v(l(), this.V, this.a0, f14);
                        if (!this.u1 && !qudVar.d && f12 < 0.0f && this.W <= this.a0 - (l() / this.V)) {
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
                uud uudVar8 = this.a;
                if (uudVar8 != null) {
                    uudVar8.g2(this.U + ((long) (this.W * this.V)));
                }
                uud uudVar9 = this.a;
                if (uudVar9 != null) {
                    uudVar9.C1(this.W);
                }
            } else if (i3 == 7) {
                float min3 = Math.min(1.0f, Math.max(0L, (this.f - this.U) + min) / this.V);
                float f16 = this.W;
                float m2 = m();
                float f17 = this.V;
                float f18 = (m2 / f17) + f16;
                vud vudVar10 = this.h;
                if (vudVar10 != null) {
                    A = Math.min(min3, (((vudVar10.h * vudVar10.e) + this.f) - this.U) / f17);
                } else {
                    vud vudVar11 = this.w;
                    if (vudVar11 != null) {
                        A = Math.min(min3, (((vudVar11.h * vudVar11.e) + this.f) - this.U) / f17);
                    } else if (this.I) {
                        A = Math.min(min3, (((this.O * this.L) + this.f) - this.U) / f17);
                    } else {
                        A = cz6.A(l(), this.V, this.W, min3);
                        if (!this.u1 && !qudVar.d && f12 > 0.0f) {
                            if (this.a0 >= (l() / this.V) + this.W) {
                                this.l1 = 8;
                            }
                        }
                    }
                }
                float f19 = this.a0;
                float i5 = Utilities.i(f19 + f12, A, f18);
                this.a0 = i5;
                if (Math.abs(f19 - i5) > 0.01f) {
                    this.u1 = true;
                }
                uud uudVar10 = this.a;
                if (uudVar10 != null) {
                    uudVar10.s1(this.a0);
                }
            }
            if (this.l1 == 8) {
                float min4 = f12 > 0.0f ? Math.min(Math.max(0.0f, Math.min(1.0f, Math.max(0L, (this.f - this.U) + min) / this.V) - this.a0), f12) : Math.max(Math.min(0.0f, (Math.max(0L, this.f - this.U) / this.V) - this.W), f12);
                float f20 = this.W + min4;
                this.W = f20;
                this.a0 += min4;
                uud uudVar11 = this.a;
                if (uudVar11 != null) {
                    uudVar11.C1(f20);
                    this.a.g2(this.U + ((long) (this.W * this.V)));
                    this.a.s1(this.a0);
                }
                uud uudVar12 = this.a;
                if (uudVar12 != null) {
                    uudVar12.r0(true);
                }
            }
            if (this.h == null && !this.I) {
                this.e = (long) (this.W * this.V);
                uud uudVar13 = this.a;
                if (uudVar13 != null) {
                    uudVar13.r0(true);
                    this.a.C(this.e, false);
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
                vud vudVar12 = this.h;
                if (vudVar12 != null) {
                    v2 = rw2.C((vudVar12.g * vudVar12.e) + this.f, this.M, f22, f23);
                } else {
                    vud vudVar13 = this.w;
                    if (vudVar13 != null) {
                        v2 = rw2.C((vudVar13.g * vudVar13.e) + this.f, this.M, f22, f23);
                    } else {
                        v2 = wr1.v(l(), this.L, this.O, f23);
                        if (!this.u1 && !qudVar.d && f21 < 0.0f && this.N <= this.O - (l() / this.L)) {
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
                uud uudVar14 = this.a;
                if (uudVar14 != null) {
                    uudVar14.W0(this.M + ((long) (this.N * this.L)));
                }
                uud uudVar15 = this.a;
                if (uudVar15 != null) {
                    uudVar15.b0(this.N);
                }
            } else if (i3 == 11) {
                float min5 = Math.min(1.0f, Math.max(0L, (this.f - this.M) + min) / this.L);
                float f25 = this.N;
                float m4 = m();
                float f26 = this.L;
                float f27 = (m4 / f26) + f25;
                vud vudVar14 = this.h;
                if (vudVar14 != null) {
                    min5 = Math.min(min5, (((vudVar14.h * vudVar14.e) + this.f) - this.M) / f26);
                }
                vud vudVar15 = this.w;
                if (vudVar15 != null) {
                    A2 = Math.min(min5, (((vudVar15.h * vudVar15.e) + this.f) - this.M) / this.L);
                } else {
                    A2 = cz6.A(l(), this.L, this.N, min5);
                    if (!this.u1 && !qudVar.d && f21 > 0.0f) {
                        if (this.O >= (l() / this.L) + this.N) {
                            this.l1 = 8;
                        }
                    }
                }
                float f28 = this.O;
                float i7 = Utilities.i(f28 + f21, A2, f27);
                this.O = i7;
                if (Math.abs(f28 - i7) > 0.01f) {
                    this.u1 = true;
                }
                uud uudVar16 = this.a;
                if (uudVar16 != null) {
                    uudVar16.Z1(this.O);
                }
            }
            if (this.l1 == 12) {
                float min6 = f21 > 0.0f ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - this.M) + min) / this.L) - this.O, f21) : Math.max((Math.max(0L, this.f - this.M) / this.L) - this.N, f21);
                float f29 = this.N + min6;
                this.N = f29;
                this.O += min6;
                uud uudVar17 = this.a;
                if (uudVar17 != null) {
                    uudVar17.b0(f29);
                    this.a.W0(this.M + ((long) (this.N * this.L)));
                    this.a.Z1(this.O);
                }
                uud uudVar18 = this.a;
                if (uudVar18 != null) {
                    uudVar18.r0(true);
                }
            }
            if (this.h == null) {
                this.e = (long) (this.N * this.L);
                uud uudVar19 = this.a;
                if (uudVar19 != null) {
                    uudVar19.r0(true);
                    z2 = false;
                    this.a.C(this.e, false);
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
            vud vudVar16 = (vud) arrayList.get(this.o1);
            float f30 = (min / vudVar16.e) * (f2 / this.G1);
            int i9 = this.l1;
            if (i9 == 13) {
                float m5 = vudVar16.h - (m() / vudVar16.e);
                float max3 = Math.max(0L, this.f - vudVar16.f) / vudVar16.e;
                if (vudVar16 == this.w) {
                    max3 = wr1.v(l(), vudVar16.e, vudVar16.h, max3);
                    if (!this.u1 && !qudVar.d && f30 < 0.0f && vudVar16.g <= vudVar16.h - (l() / vudVar16.e)) {
                        this.l1 = 15;
                    }
                }
                float f31 = vudVar16.g;
                float i10 = Utilities.i(f31 + f30, m5, max3);
                vudVar16.g = i10;
                if (Math.abs(f31 - i10) > 0.01f) {
                    this.u1 = true;
                }
                uud uudVar20 = this.a;
                if (uudVar20 != null) {
                    uudVar20.b2(vudVar16.a, vudVar16.f);
                }
                uud uudVar21 = this.a;
                if (uudVar21 != null) {
                    uudVar21.p1(vudVar16.g, vudVar16.a);
                }
            } else if (i9 == 14) {
                float min7 = Math.min(1.0f, Math.max(0L, (this.f - vudVar16.f) + min) / vudVar16.e);
                float m6 = (m() / vudVar16.e) + vudVar16.g;
                if (vudVar16 == this.w) {
                    min7 = cz6.A(l(), vudVar16.e, vudVar16.g, min7);
                    if (!this.u1 && !qudVar.d && f30 > 0.0f) {
                        if (vudVar16.h >= (l() / vudVar16.e) + vudVar16.g) {
                            this.l1 = 15;
                        }
                    }
                }
                float f32 = vudVar16.h;
                float i11 = Utilities.i(f32 + f30, min7, m6);
                vudVar16.h = i11;
                if (Math.abs(f32 - i11) > 0.01f) {
                    this.u1 = true;
                }
                uud uudVar22 = this.a;
                if (uudVar22 != null) {
                    uudVar22.F1(vudVar16.h, vudVar16.a);
                }
            }
            if (this.l1 == 15) {
                float min8 = f30 > 0.0f ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - vudVar16.f) + min) / vudVar16.e) - vudVar16.h, f30) : Math.max((Math.max(0L, this.f - vudVar16.f) / vudVar16.e) - vudVar16.g, f30);
                float f33 = vudVar16.g + min8;
                vudVar16.g = f33;
                vudVar16.h += min8;
                uud uudVar23 = this.a;
                if (uudVar23 != null) {
                    uudVar23.p1(f33, vudVar16.a);
                    this.a.b2(vudVar16.a, vudVar16.f);
                    this.a.F1(vudVar16.h, vudVar16.a);
                }
                uud uudVar24 = this.a;
                if (uudVar24 != null) {
                    z5 = true;
                    uudVar24.r0(true);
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
                o((vud) arrayList.get(this.o1), (f2 / this.G1) * min);
                if (!this.s1) {
                    this.t1 = 1.0f;
                }
                this.s1 = true;
                this.r1 = false;
                return;
            }
            if (this.r1) {
                s(z, f);
                if (this.s1 || (uudVar = this.a) == null) {
                    z3 = true;
                } else {
                    z3 = true;
                    uudVar.r0(true);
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
        vud vudVar17 = this.h;
        if (vudVar17 == null) {
            long j6 = this.M;
            long k3 = Utilities.k(j6 + ((long) f34), 0L, -(this.L - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.M = k3;
            float f35 = k3 - j6;
            this.N = Utilities.i(this.N - (f35 / this.L), 1.0f, 0.0f);
            this.O = Utilities.i(this.O - (f35 / this.L), 1.0f, 0.0f);
            uud uudVar25 = this.a;
            if (uudVar25 != null) {
                uudVar25.b0(this.N);
                this.a.Z1(this.O);
            }
        } else if (this.K) {
            float f36 = vudVar17.h;
            float f37 = vudVar17.e;
            float f38 = this.O;
            float f39 = this.L;
            long j7 = (long) ((f36 * f37) - (f38 * f39));
            float f40 = vudVar17.g;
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
                vud vudVar18 = this.h;
                float f42 = vudVar18.h;
                float f43 = vudVar18.e;
                float f44 = this.O;
                float f45 = this.L;
                long j12 = (long) ((f42 * f43) - (f44 * f45));
                long j13 = (long) ((vudVar18.g * f43) - (i15 * f45));
                if (j12 < j13) {
                    j4 = j13;
                    j3 = j12;
                } else {
                    j3 = j13;
                    j4 = j12;
                }
                this.M = Utilities.k(this.M + j10, j4, j3);
                uud uudVar26 = this.a;
                if (uudVar26 != null) {
                    uudVar26.b0(this.N);
                    this.a.Z1(this.O);
                }
            } else if (j11 < j8) {
                float i16 = Utilities.i((((this.h.g * r4.e) - j9) - j10) / this.L, 1.0f - min9, 0.0f);
                this.N = i16;
                float i17 = Utilities.i(i16 + min9, 1.0f, 0.0f);
                this.O = i17;
                vud vudVar19 = this.h;
                float f46 = vudVar19.h;
                float f47 = vudVar19.e;
                float f48 = this.L;
                long j14 = (long) ((f46 * f47) - (i17 * f48));
                long j15 = (long) ((vudVar19.g * f47) - (this.N * f48));
                if (j14 < j15) {
                    j2 = j15;
                    j = j14;
                } else {
                    j = j15;
                    j2 = j14;
                }
                this.M = Utilities.k(this.M + j10, j2, j);
                uud uudVar27 = this.a;
                if (uudVar27 != null) {
                    uudVar27.b0(this.N);
                    this.a.Z1(this.O);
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
        uud uudVar28 = this.a;
        if (uudVar28 != null) {
            uudVar28.W0(this.M + ((long) (this.N * this.L)));
        }
        if (!this.s1) {
            uud uudVar29 = this.a;
            if (uudVar29 != null) {
                uudVar29.r0(true);
                vud vudVar20 = this.h;
                if (vudVar20 != null) {
                    long j17 = this.M + ((long) (this.N * this.L));
                    float f50 = vudVar20.h;
                    float f51 = vudVar20.e;
                    k2 = Utilities.k(j17, (long) (f50 * f51), (long) (vudVar20.g * f51));
                } else {
                    float f52 = this.N;
                    long j18 = this.L;
                    k2 = Utilities.k((long) (f52 * j18), j18, 0L);
                }
                if (this.h != null && Math.abs(this.e - k2) > 400) {
                    this.g1 = this.e;
                    this.f1.f(true, 1.0f);
                }
                uud uudVar30 = this.a;
                this.e = k2;
                z4 = false;
                uudVar30.C(k2, false);
                if (!this.s1) {
                    this.t1 = 1.0f;
                }
                this.s1 = true;
                this.r1 = z4;
            }
        }
        vud vudVar21 = this.h;
        if (vudVar21 != null) {
            long j19 = this.M + ((long) (this.N * this.L));
            float f53 = vudVar21.h;
            float f54 = vudVar21.e;
            k = Utilities.k(j19, (long) (f53 * f54), (long) (vudVar21.g * f54));
            this.e = k;
        } else {
            float f55 = this.N;
            long j20 = this.L;
            k = Utilities.k((long) (f55 * j20), j20, 0L);
            this.e = k;
        }
        uud uudVar31 = this.a;
        if (uudVar31 != null) {
            z4 = false;
            uudVar31.C(k, false);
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
        vud vudVar;
        vud vudVar2;
        float f;
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        if (!this.s1) {
            this.t1 = 1.0f;
            return;
        }
        float f2 = 1.0f / (1000.0f / an.r);
        float f3 = this.t1;
        long M = (long) ((an.M(32.0f) / this.G1) * min * f2 * f3);
        if (this.b1) {
            this.t1 = (f2 * 0.25f) + f3;
        }
        int i = this.l1;
        int i2 = -1;
        if (i == 4 && (vudVar2 = this.h) != null) {
            float f4 = vudVar2.g;
            long j = this.f;
            long j2 = vudVar2.e;
            float f5 = j2;
            if (f4 < j / f5) {
                f = 0.0f;
            } else {
                f = 0.0f;
                if (vudVar2.h > (j + min) / f5) {
                    i2 = 1;
                } else {
                    this.t1 = 1.0f;
                    i2 = 0;
                }
            }
            long j3 = i2 * M;
            this.f = Utilities.k(j + j3, j2 - min, 0L);
            this.e += j3;
            vud vudVar3 = this.h;
            float f6 = (r1 - j) / vudVar3.e;
            float min2 = f6 > f ? Math.min(1.0f - vudVar3.h, f6) : Math.max(f - vudVar3.g, f6);
            vud vudVar4 = this.h;
            vudVar4.g = Utilities.i(vudVar4.g + min2, 1.0f, f);
            vud vudVar5 = this.h;
            vudVar5.h = Utilities.i(vudVar5.h + min2, 1.0f, f);
            uud uudVar = this.a;
            if (uudVar != null) {
                uudVar.X(false, this.h.g);
                this.a.R1(this.h.h);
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
        if (this.T && (vudVar = this.h) != null) {
            float f9 = vudVar.h;
            float f10 = vudVar.e;
            k = Utilities.k(j4 - (i2 * M), (long) ((f9 * f10) - (f7 * f8)), (long) ((vudVar.g * f10) - (this.a0 * f8)));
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
        uud uudVar2 = this.a;
        if (uudVar2 != null) {
            uudVar2.C1(this.W);
            this.a.s1(this.a0);
            this.a.C(this.e, false);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void computeScroll() {
        aca acaVar = this.a1;
        if (!acaVar.b()) {
            if (this.x1) {
                this.x1 = false;
                uud uudVar = this.a;
                if (uudVar != null) {
                    uudVar.r0(false);
                    return;
                }
                return;
            }
            return;
        }
        int i = acaVar.j;
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        if (this.w1) {
            this.f = (long) Math.max(0.0f, (((i - this.K1) - this.J1) / this.G1) * min);
        } else {
            if (!this.T) {
                acaVar.a();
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
        vud vudVar;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = Utilities.k(this.e, getBaseDuration(), 0L);
        vud vudVar2 = this.w;
        float f = min;
        float f2 = (this.G1 * (((k + (vudVar2 != null ? (vudVar2.g * vudVar2.e) + vudVar2.f : this.h == null ? this.U : 0L)) - this.f) / f)) + this.K1 + this.J1;
        if (!z && !this.b1 && x >= f2 - an.M(12.0f) && x <= f2 + an.M(12.0f)) {
            return 0;
        }
        boolean z3 = this.h != null && y > (((float) (this.I1 - this.L1)) - getVideoHeight()) - ((float) an.M(2.0f));
        ArrayList arrayList = this.s;
        boolean z4 = !arrayList.isEmpty() && y > ((((((float) (this.I1 - this.L1)) - getVideoHeight()) - ((float) an.M(4.0f))) - getCollageHeight()) - ((float) an.M(4.0f))) - ((float) an.M(2.0f)) && y < (((float) (this.I1 - this.L1)) - getVideoHeight()) - ((float) an.M(2.0f));
        if (this.I) {
            if (y > (((((((this.I1 - this.L1) - getVideoHeight()) - an.M(4.0f)) - getCollageHeight()) - an.M(arrayList.isEmpty() ? 0.0f : 4.0f)) - getRoundHeight()) - an.M(4.0f)) - an.M(2.0f)) {
                if (y < ((((this.I1 - this.L1) - getVideoHeight()) - an.M(2.0f)) - getCollageHeight()) - an.M(arrayList.isEmpty() ? 0.0f : 4.0f)) {
                    z2 = true;
                    if (z4) {
                        i = 1;
                        if (z3) {
                            float f3 = this.K1 + this.J1;
                            vud vudVar3 = this.h;
                            float f4 = vudVar3.g;
                            float f5 = vudVar3.e;
                            float f6 = this.f;
                            float f7 = this.G1;
                            float f8 = ((((f4 * f5) - f6) / f) * f7) + f3;
                            float f9 = ((((vudVar3.h * f5) - f6) / f) * f7) + f3;
                            if (this.b1) {
                                if (getBaseDuration() < getMaxScrollDuration()) {
                                    return 4;
                                }
                                if (x < f8 - an.M(15.0f) || x > f9 + an.M(15.0f)) {
                                    return i;
                                }
                                return 4;
                            }
                            if (x >= f8 - an.M(15.0f) && x <= an.M(5.0f) + f8) {
                                return 2;
                            }
                            if (x >= f9 - an.M(5.0f) && x <= an.M(15.0f) + f9) {
                                return 3;
                            }
                            if (x >= f8 && x <= f9) {
                                vud vudVar4 = this.h;
                                if (vudVar4.g > 0.01f || vudVar4.h < 0.99f) {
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
                                if (x >= f16 - an.M(15.0f) && x <= an.M(5.0f) + f16) {
                                    return 10;
                                }
                                if (x >= f17 - an.M(5.0f) && x <= an.M(15.0f) + f17) {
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
                                f17 = w50.B((j + this.L) - j2, f, f19, f18);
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
                                if (x >= f27 - an.M(15.0f) && x <= an.M(5.0f) + f27) {
                                    return 6;
                                }
                                if (x >= f28 - an.M(5.0f) && x <= an.M(15.0f) + f28) {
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
                                f28 = w50.B((j3 + this.V) - j4, f, f30, f29);
                                f27 = f31;
                            }
                            if (x >= f27 && x <= f28) {
                                return 5;
                            }
                        }
                    } else {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            vud vudVar5 = (vud) arrayList.get(i2);
                            RectF rectF = an.P;
                            rectF.set(vudVar5.j);
                            rectF.inset(-an.M(2.0f), -an.M(2.0f));
                            if (rectF.contains(x, y)) {
                                float f32 = this.K1 + this.J1;
                                float f33 = vudVar5.f;
                                float f34 = this.G1;
                                float f35 = ((f33 / f) * f34) + f32;
                                float f36 = vudVar5.g;
                                float f37 = vudVar5.e;
                                float f38 = ((((f36 * f37) + f33) / f) * f34) + f32;
                                float f39 = ((((vudVar5.h * f37) + f33) / f) * f34) + f32;
                                float B = w50.B(r5 + r11, f, f34, f32);
                                this.o1 = i2;
                                if (x >= f38 - an.M(15.0f) && x <= an.M(5.0f) + f38) {
                                    return 13;
                                }
                                if (x >= f39 - an.M(5.0f) && x <= an.M(15.0f) + f39) {
                                    return 14;
                                }
                                if (x < f38 || x > f39 || (vudVar5.g <= 0.01f && vudVar5.h >= 0.99f)) {
                                    return (x < f35 || x > B) ? -1 : 16;
                                }
                                return 15;
                            }
                        }
                        i = 1;
                    }
                    vudVar = this.h;
                    if (vudVar != null || vudVar.e <= getMaxScrollDuration() || !z3) {
                        return -1;
                    }
                }
            }
        }
        z2 = false;
        if (z4) {
        }
        vudVar = this.h;
        return vudVar != null ? -1 : -1;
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
        bvd bvdVar;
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
        vud vudVar;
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
        po0 po0Var;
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
        vud vudVar2;
        long j;
        float f43;
        float f44;
        float f45;
        boolean z4;
        int i2;
        boolean z5;
        float f46;
        float f47;
        po0 po0Var2;
        bvd bvdVar2 = this;
        Paint c = bvdVar2.p0.c(1.0f);
        float e = bvdVar2.m0.e(bvdVar2.n0);
        qud qudVar = bvdVar2.z1;
        qudVar.c.e(qudVar.d);
        long min = Math.min(bvdVar2.getBaseDuration(), bvdVar2.getMaxScrollDuration());
        float a = bvdVar2.z1.a();
        float f48 = min / a;
        float f49 = bvdVar2.f;
        qud qudVar2 = bvdVar2.z1;
        float f50 = wr1.f(qudVar2.f, qudVar2.c.c, f48, f49);
        if (e < 1.0f) {
            f2 = 2.0f;
            f = 1.0f;
            bvdVar2.s0.set(bvdVar2.K1, (bvdVar2.I1 - bvdVar2.L1) - an.M(28.0f), bvdVar2.H1 - bvdVar2.K1, bvdVar2.I1 - bvdVar2.L1);
            bvdVar2.t0.rewind();
            bvdVar2.t0.addRoundRect(bvdVar2.s0, an.M(8.0f), an.M(8.0f), Path.Direction.CW);
            canvas.saveLayerAlpha(bvdVar2.s0, (int) ((1.0f - e) * 255.0f), 31);
            canvas.clipPath(bvdVar2.t0);
            if (bvdVar2.o0.c()) {
                bvdVar2.p0.a(canvas);
                canvas.drawColor(855638016);
            } else if (c == null) {
                canvas.drawColor(TLObject.FLAG_30);
            } else {
                canvas.drawRect(bvdVar2.s0, c);
                canvas.drawColor(855638016);
            }
            if (!bvdVar2.r.isEmpty() && (po0Var2 = bvdVar2.o0) != null && po0Var2.c()) {
                float d = bvdVar2.l0.d(avd.c(bvdVar2.r));
                avd avdVar = bvdVar2.w0;
                RectF rectF = bvdVar2.s0;
                avdVar.b((((bvdVar2.U - f50) / f48) * bvdVar2.G1) + bvdVar2.K1 + bvdVar2.J1, rectF.left, rectF.right, an.M(28.0f), d, bvdVar2.s0.bottom, bvdVar2.r);
                canvas.saveLayerAlpha(bvdVar2.s0, q28.m1, 31);
                canvas.clipPath(bvdVar2.w0);
                bvdVar2.r0.a(canvas);
                canvas.restore();
            } else if (!bvdVar2.r.isEmpty()) {
                Paint c2 = bvdVar2.r0.c(0.4f);
                if (c2 == null) {
                    c2 = bvdVar2.L0;
                    c2.setAlpha(64);
                }
                float d2 = bvdVar2.l0.d(avd.c(bvdVar2.r));
                avd avdVar2 = bvdVar2.w0;
                RectF rectF2 = bvdVar2.s0;
                avdVar2.b((((bvdVar2.U - f50) / f48) * bvdVar2.G1) + bvdVar2.K1 + bvdVar2.J1, rectF2.left, rectF2.right, an.M(28.0f), d2, bvdVar2.s0.bottom, bvdVar2.r);
                canvas.drawPath(bvdVar2.w0, c2);
            }
            float M = ((bvdVar2.u0.c + an.M(3.66f)) + bvdVar2.v0.getIntrinsicWidth()) / 2.0f;
            int centerX = (int) (bvdVar2.s0.centerX() - M);
            int centerY = (int) bvdVar2.s0.centerY();
            Drawable drawable = bvdVar2.v0;
            drawable.setBounds(centerX, wr1.y(2, centerY, drawable), bvdVar2.v0.getIntrinsicWidth() + centerX, wr1.j(2, centerY, bvdVar2.v0));
            bvdVar2.v0.setAlpha(q28.U2);
            bvdVar2.v0.draw(canvas);
            bvdVar2.u0.c(an.M(3.66f) + (bvdVar2.s0.centerX() - M) + bvdVar2.v0.getIntrinsicWidth(), centerY, 0.75f, -1, canvas);
            canvas.restore();
        } else {
            f = 1.0f;
            f2 = 2.0f;
        }
        if (e > 0.0f) {
            if (e < 1.0f) {
                z = true;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, bvdVar2.getWidth(), bvdVar2.getHeight(), (int) (e * 255.0f), 31);
                z2 = true;
            } else {
                z = true;
                canvas2 = canvas;
                z2 = false;
            }
            vud vudVar3 = bvdVar2.h;
            float f51 = vudVar3 != null ? f : 0.0f;
            float e2 = vudVar3 != null ? vudVar3.k.e((bvdVar2.T || bvdVar2.K) ? false : z) : 0.0f;
            float f52 = bvdVar2.I1 - bvdVar2.L1;
            float M2 = an.M(4.0f);
            if (bvdVar2.h != null) {
                canvas2.save();
                float videoHeight = bvdVar2.getVideoHeight();
                vud vudVar4 = bvdVar2.h;
                float f53 = vudVar4.g;
                long j2 = vudVar4.e;
                float f54 = j2;
                f9 = w50.y(f53, f54, e2, 0.0f);
                f10 = w50.y(vudVar4.h, f54, e2, 0.0f);
                float f55 = j2 <= 0 ? 0.0f : (bvdVar2.K1 + bvdVar2.J1) - ((f50 / f48) * bvdVar2.G1);
                float f56 = bvdVar2.J1;
                float f57 = f55 - f56;
                bvdVar2.x0.set(f57, f52 - videoHeight, (j2 <= 0 ? 0.0f : (((f54 - f50) / f48) * bvdVar2.G1) + bvdVar2.K1 + r9) + f56, f52);
                float f58 = f52 - ((M2 * f51) + videoHeight);
                RectF rectF3 = bvdVar2.x0;
                float f59 = (rectF3.top * e2) + 0.0f;
                f11 = (rectF3.bottom * e2) + 0.0f;
                bvdVar2.z0.rewind();
                f5 = 0.0f;
                f3 = e2;
                bvdVar2.z0.addRoundRect(bvdVar2.x0, an.M(8.0f), an.M(8.0f), Path.Direction.CW);
                canvas2.clipPath(bvdVar2.z0);
                zud zudVar = bvdVar2.h.c;
                if (zudVar != null) {
                    int i3 = zudVar.f;
                    float f60 = i3;
                    f4 = f51;
                    int max = (int) Math.max(0.0d, Math.floor((f57 - bvdVar2.K1) / f60));
                    int min2 = (int) Math.min(bvdVar2.h.c.c, Math.ceil(((r15 - f57) - bvdVar2.K1) / f60) + 1.0d);
                    int i4 = (int) bvdVar2.x0.top;
                    boolean z6 = bvdVar2.h.c.d.size() >= min2;
                    boolean z7 = (i3 == 0 || !z6 || bvdVar2.h.b) ? false : true;
                    if (z7) {
                        int i5 = max;
                        while (true) {
                            if (i5 >= Math.min(bvdVar2.h.c.d.size(), min2)) {
                                break;
                            }
                            if (((yud) bvdVar2.h.c.d.get(i5)).a == null) {
                                z7 = false;
                                break;
                            }
                            i5++;
                        }
                    }
                    if (!z7) {
                        if (bvdVar2.o0.c()) {
                            bvdVar2.p0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (c == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            paint = c;
                            canvas2.drawRect(bvdVar2.x0, paint);
                            canvas2.drawColor(855638016);
                            f6 = M2;
                            f46 = f58;
                            canvas2 = canvas;
                            bvdVar2.g(canvas2, bvdVar2.h.c, max, min2, jl4.z(f, a, bvdVar2.J1, f57), i4, videoHeight, bvdVar2.y0);
                            if (!z6) {
                                bvdVar2.h.c.b();
                            }
                        }
                    }
                    paint = c;
                    f6 = M2;
                    f46 = f58;
                    canvas2 = canvas;
                    bvdVar2.g(canvas2, bvdVar2.h.c, max, min2, jl4.z(f, a, bvdVar2.J1, f57), i4, videoHeight, bvdVar2.y0);
                    if (!z6) {
                    }
                } else {
                    f4 = f51;
                    f6 = M2;
                    paint = c;
                    f46 = f58;
                }
                bvdVar2.A0.rewind();
                if (bvdVar2.b1) {
                    f47 = f59;
                } else {
                    RectF rectF4 = an.P;
                    int i6 = bvdVar2.K1;
                    int i7 = bvdVar2.J1;
                    float f61 = i6 + i7;
                    vud vudVar5 = bvdVar2.h;
                    float f62 = vudVar5.g;
                    f47 = f59;
                    float f63 = vudVar5.e;
                    float f64 = bvdVar2.G1;
                    float f65 = (((((f62 * f63) - f50) / f48) * f64) + f61) - (f62 <= 0.0f ? i7 : 0);
                    float f66 = bvdVar2.I1 - bvdVar2.L1;
                    float f67 = f66 - videoHeight;
                    float f68 = vudVar5.h;
                    float f69 = ((((f63 * f68) - f50) / f48) * f64) + f61;
                    if (f68 < 1.0f) {
                        i7 = 0;
                    }
                    rectF4.set(f65, f67, f69 + i7, f66);
                    bvdVar2.A0.addRoundRect(rectF4, bvdVar2.F1, Path.Direction.CW);
                    canvas2.clipPath(bvdVar2.A0, Region.Op.DIFFERENCE);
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
            if (bvdVar2.s.isEmpty()) {
                f12 = f7;
                f13 = f9;
                f14 = f10;
                f15 = 0.0f;
            } else {
                bvdVar2.getCollageHeight();
                float f70 = f8;
                int i8 = 0;
                f13 = f9;
                float f71 = f52;
                float f72 = f10;
                while (i8 < bvdVar2.s.size()) {
                    vud vudVar6 = (vud) bvdVar2.s.get(i8);
                    float e3 = vudVar6.k.e((bvdVar2.T || bvdVar2.K || bvdVar2.n != i8) ? false : true);
                    vud vudVar7 = bvdVar2.w;
                    int i9 = bvdVar2.K1;
                    float f73 = f70;
                    int i10 = bvdVar2.J1;
                    if (vudVar6 != vudVar7) {
                        i = i8;
                        f38 = f6;
                        f40 = (w50.A(an.V1(vudVar6.g, f5, e3), vudVar6.e, vudVar6.f - f50, f48) * bvdVar2.G1) + i9 + i10;
                        paint3 = paint;
                        f39 = (w50.A(an.V1(vudVar6.h, 1.0f, e3), vudVar6.e, vudVar6.f - f50, f48) * bvdVar2.G1) + bvdVar2.K1 + bvdVar2.J1;
                    } else {
                        i = i8;
                        f38 = f6;
                        paint3 = paint;
                        float f74 = i9 + i10;
                        float f75 = vudVar6.f - f50;
                        float f76 = bvdVar2.G1;
                        f39 = f74 + (((f75 + vudVar6.e) / f48) * f76);
                        f40 = ((f75 / f48) * f76) + f74;
                    }
                    canvas2.save();
                    float Y1 = an.Y1(e3, an.M(28.0f), an.M(38.0f));
                    RectF rectF5 = vudVar6.j;
                    float f77 = bvdVar2.J1;
                    rectF5.set(f40 - f77, f71 - Y1, f39 + f77, f71);
                    RectF rectF6 = vudVar6.j;
                    float f78 = (rectF6.top * e3) + f73;
                    f11 = (rectF6.bottom * e3) + f11;
                    float f79 = vudVar6.f;
                    float f80 = vudVar6.g;
                    float f81 = vudVar6.e;
                    float g = wr1.g(f80, f81, f79, e3, f13);
                    float g2 = wr1.g(vudVar6.h, f81, f79, e3, f72);
                    bvdVar2.y.rewind();
                    bvdVar2.y.addRoundRect(vudVar6.j, an.M(8.0f), an.M(8.0f), Path.Direction.CW);
                    canvas2.clipPath(bvdVar2.y);
                    zud zudVar2 = vudVar6.c;
                    if (zudVar2 != null) {
                        long j3 = vudVar6.e;
                        if (j3 <= 0) {
                            j = j3;
                            f43 = 0.0f;
                        } else {
                            j = j3;
                            f43 = (((vudVar6.f - f50) / f48) * bvdVar2.G1) + bvdVar2.K1 + bvdVar2.J1;
                        }
                        float f82 = f43 - bvdVar2.J1;
                        if (j3 <= 0) {
                            f44 = Y1;
                            f45 = 0.0f;
                        } else {
                            f44 = Y1;
                            f45 = bvdVar2.K1 + r4 + ((((vudVar6.f + j) - f50) / f48) * bvdVar2.G1);
                        }
                        float f83 = zudVar2.f;
                        f41 = f7;
                        int max2 = (int) Math.max(0.0d, Math.floor((f82 - ((((vudVar6.f - f50) / f48) * bvdVar2.G1) + (bvdVar2.K1 + bvdVar2.J1))) / f83));
                        f42 = f71;
                        int min3 = (int) Math.min(vudVar6.c.c, Math.ceil(((f45 + r8) - f82) / f83) + 1.0d);
                        int i11 = (int) vudVar6.j.top;
                        boolean z8 = vudVar6.c.d.size() >= min3;
                        if (z8) {
                            for (int i12 = max2; i12 < Math.min(vudVar6.c.d.size(), min3); i12++) {
                                if (((yud) vudVar6.c.d.get(i12)).a == null) {
                                    z4 = false;
                                    break;
                                }
                            }
                        }
                        z4 = z8;
                        if (z4) {
                            paint4 = paint3;
                        } else {
                            if (bvdVar2.o0.c()) {
                                bvdVar2.p0.a(canvas2);
                                canvas2.drawColor(855638016);
                            } else if (paint3 == null) {
                                canvas2.drawColor(TLObject.FLAG_30);
                            } else {
                                paint4 = paint3;
                                canvas2.drawRect(vudVar6.j, paint4);
                                canvas2.drawColor(855638016);
                            }
                            i2 = max2;
                            paint4 = paint3;
                            canvas2 = canvas;
                            z5 = z8;
                            vudVar2 = vudVar6;
                            int i13 = i2;
                            Y1 = f44;
                            bvdVar2.g(canvas2, vudVar6.c, i13, min3, jl4.z(1.0f, a, bvdVar2.J1, f82), i11, Y1, bvdVar2.x);
                            if (!z5) {
                                vudVar2.c.b();
                            }
                        }
                        i2 = max2;
                        canvas2 = canvas;
                        z5 = z8;
                        vudVar2 = vudVar6;
                        int i132 = i2;
                        Y1 = f44;
                        bvdVar2.g(canvas2, vudVar6.c, i132, min3, jl4.z(1.0f, a, bvdVar2.J1, f82), i11, Y1, bvdVar2.x);
                        if (!z5) {
                        }
                    } else {
                        f41 = f7;
                        f42 = f71;
                        paint4 = paint3;
                        vudVar2 = vudVar6;
                    }
                    bvdVar2.H.rewind();
                    if (!bvdVar2.b1) {
                        RectF rectF7 = an.P;
                        int i14 = bvdVar2.K1;
                        int i15 = bvdVar2.J1;
                        float f84 = i14 + i15;
                        float f85 = vudVar2.g;
                        int i16 = i15;
                        float f86 = vudVar2.e;
                        float f87 = (f85 * f86) - f50;
                        float f88 = vudVar2.f;
                        float f89 = (f87 + f88) / f48;
                        float f90 = bvdVar2.G1;
                        float f91 = ((f89 * f90) + f84) - (f85 <= 0.0f ? i16 : 0);
                        RectF rectF8 = vudVar2.j;
                        float f92 = rectF8.top;
                        float f93 = vudVar2.h;
                        float f94 = (((((f86 * f93) - f50) + f88) / f48) * f90) + f84;
                        if (f93 < 1.0f) {
                            i16 = 0;
                        }
                        rectF7.set(f91, f92, f94 + i16, rectF8.bottom);
                        bvdVar2.H.addRoundRect(rectF7, bvdVar2.F1, Path.Direction.CW);
                        canvas2.clipPath(bvdVar2.H, Region.Op.DIFFERENCE);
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
            float e4 = bvdVar2.g0.e(bvdVar2.I);
            float e5 = bvdVar2.h0.e(bvdVar2.I && bvdVar2.K);
            float roundHeight = bvdVar2.getRoundHeight() * e4;
            float f98 = ((bvdVar2.h == null && !bvdVar2.R && bvdVar2.s.isEmpty()) ? 1.0f : e5) * e4;
            if (e4 > 0.0f) {
                float f99 = bvdVar2.M;
                float f100 = bvdVar2.N;
                f16 = f15;
                float f101 = bvdVar2.L;
                float g3 = wr1.g(f100, f101, f99, f98, f13);
                float g4 = wr1.g(bvdVar2.O, f101, f99, f98, f14);
                vud vudVar8 = bvdVar2.h;
                float f102 = bvdVar2.K1 + bvdVar2.J1;
                float f103 = f99 - f50;
                if (vudVar8 != null) {
                    float A2 = (w50.A(an.V1(f100, 0.0f, e5), bvdVar2.L, f103, f48) * bvdVar2.G1) + f102;
                    f36 = (w50.A(an.V1(bvdVar2.O, 1.0f, e5), bvdVar2.L, bvdVar2.M - f50, f48) * bvdVar2.G1) + bvdVar2.K1 + bvdVar2.J1;
                    f37 = A2;
                } else {
                    float f104 = bvdVar2.G1;
                    f36 = f102 + (((f103 + f101) / f48) * f104);
                    f37 = ((f103 / f48) * f104) + f102;
                }
                RectF rectF9 = bvdVar2.B0;
                float f105 = bvdVar2.J1;
                rectF9.set(f37 - f105, f52 - roundHeight, f36 + f105, f52);
                float f106 = f52 - ((f97 * e4) + roundHeight);
                RectF rectF10 = bvdVar2.B0;
                f8 += rectF10.top * f98;
                f11 = (rectF10.bottom * f98) + f11;
                bvdVar2.C0.rewind();
                bvdVar2.C0.addRoundRect(bvdVar2.B0, an.M(8.0f), an.M(8.0f), Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(bvdVar2.C0);
                zud zudVar3 = bvdVar2.Q;
                if (zudVar3 != null) {
                    long j4 = bvdVar2.L;
                    float f107 = j4 <= 0 ? 0.0f : bvdVar2.K1 + bvdVar2.J1 + (((bvdVar2.M - f50) / f48) * bvdVar2.G1);
                    float f108 = bvdVar2.J1;
                    float f109 = f107 - f108;
                    float f110 = (j4 <= 0 ? 0.0f : ((((bvdVar2.M + j4) - f50) / f48) * bvdVar2.G1) + bvdVar2.K1 + r7) + f108;
                    int i17 = zudVar3.f;
                    vud vudVar9 = bvdVar2.h;
                    int i18 = bvdVar2.K1;
                    float f111 = i17;
                    int max3 = (int) Math.max(0.0d, Math.floor((f109 - (vudVar9 != null ? (((bvdVar2.M - f50) / f48) * bvdVar2.G1) + (i18 + bvdVar2.J1) : i18)) / f111));
                    int min4 = (int) Math.min(bvdVar2.Q.c, Math.ceil((f110 - f109) / f111) + 1.0d);
                    int i19 = (int) bvdVar2.B0.top;
                    boolean z9 = bvdVar2.Q.d.size() >= min4;
                    if (z9) {
                        for (int i20 = max3; i20 < Math.min(bvdVar2.Q.d.size(), min4); i20++) {
                            if (((yud) bvdVar2.Q.d.get(i20)).a == null) {
                                z3 = false;
                                break;
                            }
                        }
                    }
                    z3 = z9;
                    if (!z3) {
                        if (bvdVar2.o0.c()) {
                            bvdVar2.p0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (paint == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            canvas2.drawRect(bvdVar2.B0, paint);
                            canvas2.drawColor(855638016);
                        }
                    }
                    bvdVar2.g(canvas2, bvdVar2.Q, max3, min4, jl4.z(1.0f, a, bvdVar2.J1, f109), i19, roundHeight, bvdVar2.y0);
                    bvdVar = bvdVar2;
                    if (!z9) {
                        bvdVar.Q.b();
                    }
                } else {
                    bvdVar = bvdVar2;
                }
                bvdVar.A0.rewind();
                RectF rectF11 = an.P;
                int i21 = bvdVar.K1;
                int i22 = bvdVar.J1;
                float f112 = i21 + i22;
                float f113 = bvdVar.N;
                float f114 = bvdVar.L;
                float f115 = (f113 * f114) - f50;
                float f116 = bvdVar.M;
                float f117 = bvdVar.G1;
                float f118 = (1.0f - e5) * i22;
                float f119 = (((((f115 + f116) / f48) * f117) + f112) - (f113 <= 0.0f ? i22 : 0)) - f118;
                RectF rectF12 = bvdVar.B0;
                float f120 = rectF12.top;
                float f121 = bvdVar.O;
                rectF11.set(f119, f120, (((((f114 * f121) - f50) + f116) / f48) * f117) + f112 + (f121 >= 1.0f ? i22 : 0) + f118, rectF12.bottom);
                bvdVar.A0.addRoundRect(rectF11, bvdVar.F1, Path.Direction.CW);
                canvas2.clipPath(bvdVar.A0, Region.Op.DIFFERENCE);
                canvas2.drawColor(1342177280);
                canvas2.restore();
                f13 = g3;
                f14 = g4;
                f52 = f106;
            } else {
                bvdVar = bvdVar2;
                f16 = f15;
            }
            float e6 = bvdVar.i0.e(bvdVar.R);
            float e7 = bvdVar.j0.e(bvdVar.R && bvdVar.T);
            float audioHeight = bvdVar.getAudioHeight() * e6;
            float f122 = ((bvdVar.h == null && !bvdVar.I && bvdVar.s.isEmpty()) ? 1.0f : e7) * e6;
            float f123 = f8;
            if (e6 > 0.0f) {
                float f124 = bvdVar.U;
                float f125 = bvdVar.W;
                float f126 = bvdVar.V;
                float g5 = wr1.g(f125, f126, f124, f122, f13);
                float g6 = wr1.g(bvdVar.a0, f126, f124, f122, f14);
                Paint c3 = bvdVar.q0.c(e6);
                canvas2.save();
                if (bvdVar.h == null && !bvdVar.I && bvdVar.s.isEmpty()) {
                    float f127 = bvdVar.K1 + bvdVar.J1;
                    float f128 = bvdVar.U - f50;
                    float f129 = bvdVar.G1;
                    f26 = audioHeight;
                    f27 = f122;
                    A = (((f128 + bvdVar.V) / f48) * f129) + f127;
                    f30 = ((f128 / f48) * f129) + f127;
                    f28 = g6;
                    f29 = g5;
                } else {
                    f26 = audioHeight;
                    f27 = f122;
                    float A3 = (w50.A(an.V1(bvdVar.W, 0.0f, e7), bvdVar.V, bvdVar.U - f50, f48) * bvdVar.G1) + bvdVar.K1 + bvdVar.J1;
                    f28 = g6;
                    f29 = g5;
                    A = (w50.A(an.V1(bvdVar.a0, 1.0f, e7), bvdVar.V, bvdVar.U - f50, f48) * bvdVar.G1) + bvdVar.K1 + bvdVar.J1;
                    f30 = A3;
                }
                RectF rectF13 = bvdVar.J0;
                float f130 = bvdVar.J1;
                rectF13.set(f30 - f130, f52 - f26, f130 + A, f52);
                RectF rectF14 = bvdVar.J0;
                float f131 = (rectF14.top * f27) + f123;
                f11 = (rectF14.bottom * f27) + f11;
                bvdVar.K0.rewind();
                bvdVar.K0.addRoundRect(bvdVar.J0, an.M(8.0f), an.M(8.0f), Path.Direction.CW);
                canvas2.clipPath(bvdVar.K0);
                po0 po0Var3 = bvdVar.o0;
                if (po0Var3 != null && po0Var3.c()) {
                    bvdVar.p0.a(canvas2);
                    canvas2.drawColor(fqd.q1(e6, 855638016));
                } else if (c3 == null) {
                    canvas2.drawColor(fqd.q1(e6, TLObject.FLAG_30));
                } else {
                    canvas2.drawRect(bvdVar.J0, c3);
                    canvas2.drawColor(fqd.q1(e6, 855638016));
                }
                if (bvdVar.e0 == null || (po0Var = bvdVar.o0) == null || !po0Var.c()) {
                    f31 = f48;
                    paint2 = paint;
                    f32 = f2;
                    f33 = e4;
                    float f132 = f26;
                    f21 = e7;
                    f18 = e5;
                    f34 = 0.0f;
                    if (bvdVar.e0 != null && c3 != null) {
                        Paint c4 = bvdVar.r0.c(e6 * 0.4f);
                        if (c4 == null) {
                            c4 = bvdVar.L0;
                            c4.setAlpha((int) (64.0f * e6));
                        }
                        float f133 = bvdVar.k0.f(!bvdVar.b0, bvdVar.e0.e);
                        tud tudVar = bvdVar.e0;
                        bvdVar.b0 = tudVar.c > 0;
                        f35 = f131;
                        bvdVar.M0.a((((bvdVar.U - f50) / f31) * bvdVar.G1) + bvdVar.K1 + bvdVar.J1, f30, A, f21, a, f132, f133, bvdVar.J0.bottom, tudVar);
                        canvas2.drawPath(bvdVar.M0, c4);
                        if (f21 >= 1.0f) {
                            int i23 = bvdVar.K1;
                            float f134 = bvdVar.J1 + i23;
                            float f135 = bvdVar.U - f50;
                            float f136 = bvdVar.W;
                            float f137 = bvdVar.V;
                            float A4 = w50.A(f136, f137, f135, f31);
                            float f138 = bvdVar.G1;
                            float f139 = (A4 * f138) + f134;
                            float f140 = ((((bvdVar.a0 * f137) + f135) / f31) * f138) + f134;
                            float min5 = (Math.min(bvdVar.H1 - bvdVar.K1, f140) + Math.max(i23, f139)) / f32;
                            float centerY2 = bvdVar.J0.centerY();
                            float max4 = Math.max(f34, (Math.min(bvdVar.H1 - bvdVar.K1, f140) - Math.max(bvdVar.K1, f139)) - an.M(24.0f));
                            float O = an.O(13.0f) + ((bvdVar.Q0 == null && bvdVar.U0 == null) ? f34 : an.O(9.66f) + an.O(3.11f) + bvdVar.R0 + bvdVar.V0);
                            boolean z10 = O < max4;
                            float min6 = min5 - (Math.min(O, max4) / f32);
                            bvdVar.O0.setBounds((int) min6, (int) (centerY2 - (an.M(13.0f) / f32)), (int) (an.M(13.0f) + min6), (int) ((an.M(13.0f) / f32) + centerY2));
                            float f141 = 1.0f - f21;
                            float f142 = f141 * 255.0f;
                            bvdVar.O0.setAlpha((int) f142);
                            bvdVar.O0.draw(canvas2);
                            float O2 = an.O(16.11f) + min6;
                            f17 = f31;
                            f22 = f33;
                            f19 = f4;
                            f20 = f34;
                            canvas.saveLayerAlpha(0.0f, 0.0f, bvdVar.H1, bvdVar.I1, q28.d4, 31);
                            float min7 = Math.min(f140, bvdVar.H1) - an.M(12.0f);
                            canvas.clipRect(O2, f20, min7, bvdVar.I1);
                            if (bvdVar.Q0 != null) {
                                canvas.save();
                                dd9.m(bvdVar.Q0.getHeight(), 2.0f, centerY2, O2 - bvdVar.S0, canvas);
                                bvdVar.P0.setAlpha((int) (f142 * e6));
                                bvdVar.Q0.draw(canvas);
                                canvas.restore();
                                O2 += bvdVar.R0;
                            }
                            if (bvdVar.Q0 != null && bvdVar.U0 != null) {
                                float O3 = an.O(3.66f) + O2;
                                int alpha = bvdVar.N0.getAlpha();
                                bvdVar.N0.setAlpha((int) (alpha * f141));
                                canvas.drawCircle(an.M(1.0f) + O3, centerY2, an.M(1.0f), bvdVar.N0);
                                bvdVar.N0.setAlpha(alpha);
                                O2 = an.O(4.0f) + an.O(2.0f) + O3;
                            }
                            if (bvdVar.U0 != null) {
                                canvas.save();
                                dd9.m(bvdVar.U0.getHeight(), 2.0f, centerY2, O2 - bvdVar.W0, canvas);
                                bvdVar.T0.setAlpha((int) (f142 * e6));
                                bvdVar.U0.draw(canvas);
                                canvas.restore();
                            }
                            if (!z10) {
                                bvdVar.Y0.reset();
                                bvdVar.Y0.postScale(an.O(8.0f) / 16.0f, 1.0f);
                                bvdVar.Y0.postTranslate(min7 - an.M(8.0f), f20);
                                bvdVar.X0.setLocalMatrix(bvdVar.Y0);
                                RectF rectF15 = bvdVar.J0;
                                canvas.drawRect(min7 - an.M(8.0f), rectF15.top, min7, rectF15.bottom, bvdVar.Z0);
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
                    float f143 = bvdVar.k0.f(!bvdVar.b0, bvdVar.e0.e);
                    tud tudVar2 = bvdVar.e0;
                    bvdVar.b0 = tudVar2.c > 0;
                    f31 = f48;
                    f33 = e4;
                    paint2 = paint;
                    f32 = f2;
                    float f144 = f26;
                    f21 = e7;
                    f18 = e5;
                    f34 = 0.0f;
                    bvdVar.M0.a((((bvdVar.U - f50) / f48) * bvdVar.G1) + bvdVar.K1 + bvdVar.J1, f30, A, f21, a, f144, f143, bvdVar.J0.bottom, tudVar2);
                    canvas2.saveLayerAlpha(bvdVar.J0, q28.m1, 31);
                    canvas2.clipPath(bvdVar.M0);
                    bvdVar.r0.a(canvas2);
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
            float f146 = bvdVar.K1 + bvdVar.J1;
            float f147 = bvdVar.G1;
            float f148 = (((f13 - f50) / f17) * f147) + f146;
            float f149 = (((f14 - f50) / f17) * f147) + f146;
            float max5 = !bvdVar.s.isEmpty() ? f16 : (bvdVar.R && bvdVar.h == null) ? e6 : Math.max(f19, f22);
            if (e6 > 0.0d || f22 > 0.0d || f19 > 0.0d || f16 > 0.0d) {
                bvd bvdVar3 = bvdVar;
                Paint paint6 = paint2;
                bvdVar3.f(canvas, paint6, f123, f145, f148, f149, ((bvdVar.h == null && !bvdVar.I && bvdVar.s.isEmpty()) ? an.V1(0.6f, 1.0f, f21) * e6 : 1.0f) * max5);
                vud vudVar10 = bvdVar3.h;
                if (vudVar10 != null && ((bvdVar3.R || bvdVar3.I) && (f21 > f20 || f18 > f20))) {
                    float f150 = bvdVar3.I1 - bvdVar3.L1;
                    float f151 = bvdVar3.J1 + bvdVar3.K1;
                    float f152 = vudVar10.g;
                    float f153 = vudVar10.e;
                    float f154 = bvdVar3.G1;
                    float f155 = ((((vudVar10.h * f153) - f50) / f17) * f154) + f151;
                    canvas3 = canvas;
                    bvdVar3.f(canvas3, paint6, f150 - f12, f150, ((((f152 * f153) - f50) / f17) * f154) + f151, f155, 0.8f);
                } else if (bvdVar3.w == null || bvdVar3.s.size() <= 1) {
                    canvas3 = canvas;
                } else {
                    vud vudVar11 = bvdVar3.w;
                    RectF rectF16 = vudVar11.j;
                    float f156 = rectF16.top;
                    float f157 = rectF16.bottom;
                    float f158 = bvdVar3.J1 + bvdVar3.K1;
                    float f159 = vudVar11.f;
                    float f160 = vudVar11.g;
                    float f161 = vudVar11.e;
                    float f162 = bvdVar3.G1;
                    float f163 = (((((f160 * f161) + f159) - f50) / f17) * f162) + f158;
                    float f164 = (((((vudVar11.h * f161) + f159) - f50) / f17) * f162) + f158;
                    canvas3 = canvas;
                    bvdVar3.f(canvas3, paint6, f156, f157, f163, f164, 0.8f);
                }
                if (bvdVar3.f0 > 1 && (vudVar = bvdVar3.h) != null) {
                    float f165 = vudVar.e;
                    float f166 = vudVar.h;
                    float f167 = vudVar.g;
                    long j5 = (long) ((f166 - f167) * f165);
                    if (j5 > 68999) {
                        float f168 = bvdVar3.K1 + bvdVar3.J1;
                        float f169 = bvdVar3.G1;
                        float f170 = ((((f167 * f165) - f50) / f17) * f169) + f168;
                        float f171 = ((((f166 * f165) - f50) / f17) * f169) + f168;
                        canvas3.save();
                        float f172 = bvdVar3.I1 - bvdVar3.L1;
                        canvas3.clipRect(f170, f172 - f12, f171, f172);
                        bvdVar3.D0.setAlpha((int) (an.V1(0.8f, 1.0f, f3) * 255.0f));
                        long j6 = 59000;
                        int min8 = (int) Math.min(bvdVar3.f0 - 1, j5 / 59000);
                        int i24 = 1;
                        while (i24 <= min8) {
                            if (Math.min(j6, j5 - (i24 * j6)) < 1000) {
                                break;
                            }
                            float f173 = bvdVar3.K1 + bvdVar3.J1;
                            vud vudVar12 = bvdVar3.h;
                            float f174 = ((((((long) (vudVar12.e * vudVar12.g)) + r2) - f50) / f17) * bvdVar3.G1) + f173;
                            Canvas canvas4 = canvas3;
                            canvas4.drawRect(f174, (bvdVar3.I1 - bvdVar3.L1) - f12, an.M(1.0f) + f174, bvdVar3.I1 - bvdVar3.L1, bvdVar3.D0);
                            canvas3 = canvas4;
                            StringBuilder sb = new StringBuilder("#");
                            i24++;
                            sb.append(i24);
                            canvas3.drawText(sb.toString(), f174 + an.M(2.0f), ((bvdVar3.I1 - bvdVar3.L1) - f12) + an.M(14.0f), bvdVar3.I0);
                            j6 = 59000;
                        }
                        canvas3.restore();
                    }
                }
                float d3 = bvdVar3.f1.d(f20);
                float contentHeight = ((bvdVar3.I1 - bvdVar3.getContentHeight()) + bvdVar3.L1) - an.O(2.3f);
                float O4 = (bvdVar3.I1 - bvdVar3.L1) + an.O(4.3f);
                if (d3 > f20) {
                    long j7 = bvdVar3.g1;
                    if (j7 == -1) {
                        vud vudVar13 = bvdVar3.h;
                        if (vudVar13 != null) {
                            j7 = (long) (vudVar13.e * vudVar13.h);
                        } else {
                            vud vudVar14 = bvdVar3.w;
                            if (vudVar14 != null) {
                                j7 = (long) ((vudVar14.h - vudVar14.g) * vudVar14.e);
                            } else {
                                if (bvdVar3.I) {
                                    f24 = bvdVar3.L;
                                    f25 = bvdVar3.O;
                                } else {
                                    f24 = bvdVar3.V;
                                    f25 = bvdVar3.a0;
                                }
                                j7 = (long) (f24 * f25);
                            }
                        }
                    }
                    Canvas canvas5 = canvas3;
                    f23 = contentHeight;
                    bvdVar2 = bvdVar3;
                    bvdVar2.e(f23, O4, d3 * max5, j7, canvas5);
                } else {
                    f23 = contentHeight;
                    bvdVar2 = bvdVar3;
                }
                bvdVar2.e(f23, O4, (1.0f - d3) * max5, bvdVar2.e, canvas);
            } else {
                bvdVar2 = bvdVar;
            }
            if (z2) {
                canvas.restore();
            }
        }
        bvdVar2.c();
        int contentHeight2 = bvdVar2.getContentHeight();
        if (bvdVar2.c != contentHeight2) {
            bvdVar2.c = contentHeight2;
            Runnable runnable = bvdVar2.d;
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
        vud vudVar = this.w;
        if (vudVar != null) {
            f4 = (vudVar.g * vudVar.e) + vudVar.f;
        } else {
            f4 = this.h == null ? this.U : 0L;
        }
        float f5 = ((k + f4) - this.f) / min;
        float f6 = this.K1 + this.J1;
        float f7 = this.G1;
        qud qudVar = this.z1;
        float g = wr1.g(qudVar.f, qudVar.c.c, qudVar.a() * f5, f7, f6);
        float f8 = (1.0f - f3) * (((f2 - f) / 2.0f) / 2.0f);
        float f9 = f + f8;
        float f10 = f2 - f8;
        Paint paint = this.G0;
        paint.setAlpha((int) (38.0f * f3));
        Paint paint2 = this.H0;
        paint2.setAlpha((int) (f3 * 255.0f));
        RectF rectF = an.P;
        rectF.set(g - an.O(1.5f), f9, an.O(1.5f) + g, f10);
        rectF.inset(-an.O(0.66f), -an.O(0.66f));
        canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), paint);
        rectF.set(g - an.O(1.5f), f9, an.O(1.5f) + g, f10);
        canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), paint2);
    }

    public final void f(Canvas canvas, Paint paint, float f, float f2, float f3, float f4, float f5) {
        if (f5 <= 0.0f) {
            return;
        }
        RectF rectF = an.P;
        rectF.set(f3 - an.M(10.0f), f, an.M(10.0f) + f4, f2);
        canvas.saveLayerAlpha(0.0f, 0.0f, this.H1, this.I1, q28.d4, 31);
        int i = (int) (255.0f * f5);
        Paint paint2 = this.D0;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), paint2);
        rectF.inset(an.M(this.b1 ? 2.5f : 10.0f), an.M(2.0f));
        boolean z = this.b1;
        Paint paint3 = this.E0;
        if (z) {
            canvas.drawRoundRect(rectF, an.M(3.0f), an.M(3.0f), paint3);
        } else {
            canvas.drawRect(rectF, paint3);
        }
        float M = an.M(2.0f);
        float M2 = an.M(10.0f);
        Paint paint4 = this.F0;
        Paint paint5 = paint != null ? paint : paint4;
        paint4.setAlpha(q28.d4);
        paint5.setAlpha(i);
        float f6 = f + f2;
        float f7 = (f6 - M2) / 2.0f;
        float f8 = (f6 + M2) / 2.0f;
        rectF.set(jl4.y(an.M(this.b1 ? 2.0f : 10.0f), M, 2.0f, f3), f7, rw2.B(an.M(this.b1 ? 2.0f : 10.0f), M, 2.0f, f3), f8);
        if (!this.b1) {
            canvas.drawRoundRect(rectF, an.M(1.0f), an.M(1.0f), paint5);
            if (paint != null && !this.b1) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, an.M(1.0f), an.M(1.0f), paint4);
            }
        }
        rectF.set(wr1.x(an.M(this.b1 ? 2.5f : 10.0f), M, 2.0f, f4), f7, jl4.x(an.M(this.b1 ? 2.5f : 10.0f), M, 2.0f, f4), f8);
        if (!this.b1) {
            canvas.drawRoundRect(rectF, an.M(1.0f), an.M(1.0f), paint5);
            if (paint != null) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, an.M(1.0f), an.M(1.0f), paint4);
            }
        }
        canvas.restore();
    }

    public final void g(Canvas canvas, zud zudVar, int i, int i2, float f, int i3, float f2, Paint paint) {
        pud pudVar;
        int i4;
        pud pudVar2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i5;
        float f7;
        zud zudVar2 = zudVar;
        int i6 = zudVar2.f;
        if (i6 != 0) {
            float a = this.z1.a();
            float f8 = i6;
            float f9 = f8 * a;
            int min = Math.min(zudVar2.d.size(), i2);
            if (a > 1.0f) {
                if (zudVar2.k == null && !zudVar2.l && zudVar2.i != null && zudVar2.f > 0 && zudVar2.b > 0) {
                    zudVar2.k = new pud(zudVar2.q, zudVar2.i, 0L, zudVar2.f, zudVar2.g, zudVar2.h);
                }
                pudVar = zudVar2.k;
            } else {
                pudVar = null;
            }
            int i7 = (int) this.z1.e;
            if (pudVar != null) {
                long j = zudVar2.j;
                if (j == -1) {
                    j = 0;
                }
                float f10 = zudVar2.b / i7;
                i4 = i7;
                if (pudVar.l != j || pudVar.m != f10) {
                    pudVar.a();
                    pudVar.l = j;
                    pudVar.m = f10;
                }
            } else {
                i4 = i7;
                if (a <= 1.0f && (pudVar2 = zudVar2.k) != null) {
                    pudVar2.g();
                    zudVar2.k = null;
                }
            }
            int i8 = -1;
            float f11 = Float.MAX_VALUE;
            int i9 = 0;
            int i10 = i;
            float f12 = f;
            while (i10 < min) {
                yud yudVar = (yud) zudVar2.d.get(i10);
                if (yudVar.a != null && f12 < this.H1) {
                    float f13 = f12 + f9;
                    if (f13 > 0.0f) {
                        f3 = f8;
                        paint.setAlpha((int) (yudVar.b.f(false, 1.0f) * 255.0f));
                        float height = i3 - ((int) ((yudVar.a.getHeight() - f2) / 2.0f));
                        if (a <= 1.0f) {
                            canvas.drawBitmap(yudVar.a, f12, height, paint);
                            f5 = a;
                            f4 = f9;
                            i10++;
                            f12 += f4;
                            zudVar2 = zudVar;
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
                                float d = pudVar == null ? 0.0f : pudVar.d(min3);
                                if (d < 1.0f) {
                                    paint.setAlpha(alpha);
                                    f7 = d;
                                    canvas.drawBitmap(yudVar.a, max, height, paint);
                                } else {
                                    f7 = d;
                                }
                                if (f7 > 0.0f) {
                                    paint.setAlpha((int) (alpha * f7));
                                    oud oudVar = (oud) pudVar.g.get(min3);
                                    canvas.drawBitmap(oudVar == null ? null : oudVar.a, max, height, paint);
                                } else if (pudVar != null && this.z1.d && pudVar.h(min3)) {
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
                            zudVar2 = zudVar;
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
                zudVar2 = zudVar;
                f8 = f3;
                a = f5;
                f9 = f4;
                min = min;
            }
            if (pudVar != null) {
                pudVar.i = Math.max(pudVar.i, (i9 / 2) + i9);
                if (i8 >= 0) {
                    pudVar.f(i8);
                }
            }
        }
    }

    public int getContentHeight() {
        return (int) (this.L1 + (this.h != null ? getVideoHeight() + an.M(4.0f) : 0.0f) + (this.s.isEmpty() ? 0.0f : getCollageHeight() + an.M(4.0f)) + (this.I ? getRoundHeight() + an.M(4.0f) : 0.0f) + (this.R ? an.M(4.0f) + getAudioHeight() : 0.0f) + this.L1);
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
        return an.Y1(this.m0.c, an.M(28.0f) + this.L1 + this.L1, getContentHeight());
    }

    public final float h(int i) {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float f = this.K1 + this.J1;
        float f2 = this.G1;
        float f3 = (this.C1 - this.f) / min;
        qud qudVar = this.z1;
        float g = wr1.g(qudVar.f, qudVar.c.c, qudVar.a() * f3, f2, f);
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
            return an.O(5.0f) + g;
        }
        return g - an.O(5.0f);
    }

    public final boolean i(int i) {
        if (this.b1 || !this.n0) {
            return false;
        }
        return i == 2 || i == 3 || i == 6 || i == 7 || i == 10 || i == 11 || i == 13 || i == 14;
    }

    public final void j() {
        qud qudVar = this.z1;
        if (qudVar.d) {
            if (q(this.r1 ? 0 : this.l1)) {
                qudVar.b((this.C1 - this.f) / Math.min(getBaseDuration(), getMaxScrollDuration()));
            }
        }
    }

    public final void k(ViewGroup viewGroup, bqd bqdVar, po0 po0Var, aub aubVar) {
        int i;
        int i2 = this.p1;
        final byte b = 1;
        try {
            if (i2 == 2 && this.R) {
                k5b k5bVar = new k5b(getContext(), 0);
                k5bVar.b = 0.0f;
                k5bVar.c = 1.5f;
                k5bVar.c(this.c0);
                k5bVar.h = new ege(this) { // from class: rud
                    public final /* synthetic */ bvd b;

                    {
                        this.b = this;
                    }

                    @Override // ege
                    public final void a(Object obj) {
                        byte b2 = b;
                        bvd bvdVar = this.b;
                        Float f = (Float) obj;
                        switch (b2) {
                            case 0:
                                bvdVar.h.i = f.floatValue();
                                uud uudVar = bvdVar.a;
                                if (uudVar != null) {
                                    uudVar.G0(f.floatValue());
                                    break;
                                }
                                break;
                            case 1:
                                bvdVar.getClass();
                                bvdVar.c0 = f.floatValue();
                                uud uudVar2 = bvdVar.a;
                                if (uudVar2 != null) {
                                    uudVar2.z(f.floatValue());
                                    break;
                                }
                                break;
                            default:
                                bvdVar.getClass();
                                bvdVar.P = f.floatValue();
                                uud uudVar3 = bvdVar.a;
                                if (uudVar3 != null) {
                                    uudVar3.t(f.floatValue());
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
                float min2 = Math.min((i3 - i4) - i5, ((((an.V1(this.a0, 1.0f, this.j0.c) * this.V) + (this.U - this.f)) / min) * this.G1) + i4 + i5);
                w66 I = w66.I(viewGroup, bqdVar, this);
                I.q(k5bVar);
                I.o(true);
                I.b(R.drawable.msg_delete, oo6.M0(2131744173, null), new sud(this, (byte) 2), false);
                I.Y(5);
                I.l0 = true;
                I.d0((-(this.H1 - min2)) + an.M(18.0f), this.J0.top);
                I.c0();
                I.U(po0Var, -aubVar.getX(), -aubVar.getY());
                performHapticFeedback(0, 1);
            } else {
                byte b2 = 3;
                if (i2 == 1 && this.I) {
                    k5b k5bVar2 = new k5b(getContext(), 0);
                    k5bVar2.b = 0.0f;
                    k5bVar2.c = 1.5f;
                    k5bVar2.c(this.P);
                    final byte b3 = 2;
                    k5bVar2.h = new ege(this) { // from class: rud
                        public final /* synthetic */ bvd b;

                        {
                            this.b = this;
                        }

                        @Override // ege
                        public final void a(Object obj) {
                            byte b22 = b3;
                            bvd bvdVar = this.b;
                            Float f = (Float) obj;
                            switch (b22) {
                                case 0:
                                    bvdVar.h.i = f.floatValue();
                                    uud uudVar = bvdVar.a;
                                    if (uudVar != null) {
                                        uudVar.G0(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    bvdVar.getClass();
                                    bvdVar.c0 = f.floatValue();
                                    uud uudVar2 = bvdVar.a;
                                    if (uudVar2 != null) {
                                        uudVar2.z(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    bvdVar.getClass();
                                    bvdVar.P = f.floatValue();
                                    uud uudVar3 = bvdVar.a;
                                    if (uudVar3 != null) {
                                        uudVar3.t(f.floatValue());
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
                    float min4 = Math.min((i6 - i7) - i8, ((((an.V1(this.O, 1.0f, this.h0.c) * this.L) + (this.M - this.f)) / min3) * this.G1) + i7 + i8);
                    w66 I2 = w66.I(viewGroup, bqdVar, this);
                    I2.q(k5bVar2);
                    I2.o(true);
                    I2.b(R.drawable.msg_delete, oo6.M0(2131743937, null), new sud(this, b2), false);
                    I2.Y(5);
                    I2.l0 = true;
                    I2.d0((-(this.H1 - min4)) + an.M(18.0f), this.B0.top);
                    I2.c0();
                    I2.U(po0Var, -aubVar.getX(), -aubVar.getY());
                    performHapticFeedback(0, 1);
                } else if (i2 == 0 && this.h != null) {
                    final byte b4 = 0;
                    k5b k5bVar3 = new k5b(getContext(), 0);
                    k5bVar3.b = 0.0f;
                    k5bVar3.c = 1.5f;
                    k5bVar3.c(this.h.i);
                    k5bVar3.h = new ege(this) { // from class: rud
                        public final /* synthetic */ bvd b;

                        {
                            this.b = this;
                        }

                        @Override // ege
                        public final void a(Object obj) {
                            byte b22 = b4;
                            bvd bvdVar = this.b;
                            Float f = (Float) obj;
                            switch (b22) {
                                case 0:
                                    bvdVar.h.i = f.floatValue();
                                    uud uudVar = bvdVar.a;
                                    if (uudVar != null) {
                                        uudVar.G0(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    bvdVar.getClass();
                                    bvdVar.c0 = f.floatValue();
                                    uud uudVar2 = bvdVar.a;
                                    if (uudVar2 != null) {
                                        uudVar2.z(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    bvdVar.getClass();
                                    bvdVar.P = f.floatValue();
                                    uud uudVar3 = bvdVar.a;
                                    if (uudVar3 != null) {
                                        uudVar3.t(f.floatValue());
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    w66 I3 = w66.I(viewGroup, bqdVar, this);
                    I3.q(k5bVar3);
                    I3.Y(5);
                    I3.l0 = true;
                    I3.d0(an.M(18.0f), this.x0.top);
                    I3.c0();
                    I3.U(po0Var, -aubVar.getX(), -aubVar.getY());
                    performHapticFeedback(0, 1);
                } else {
                    if (i2 != 3 || (i = this.q1) < 0) {
                        return;
                    }
                    ArrayList arrayList = this.s;
                    if (i >= arrayList.size()) {
                        return;
                    }
                    vud vudVar = (vud) arrayList.get(this.q1);
                    k5b k5bVar4 = new k5b(getContext(), 0);
                    k5bVar4.b = 0.0f;
                    k5bVar4.c = 1.5f;
                    k5bVar4.c(vudVar.i);
                    k5bVar4.h = new qt9(this, vudVar, (byte) 27);
                    w66 I4 = w66.I(viewGroup, bqdVar, this);
                    I4.q(k5bVar4);
                    I4.Y(5);
                    I4.l0 = true;
                    I4.d0(an.M(18.0f), vudVar.j.top);
                    I4.c0();
                    I4.U(po0Var, -aubVar.getX(), -aubVar.getY());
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
        vud vudVar = this.h;
        if (vudVar == null && !this.I) {
            long j5 = this.U;
            long k3 = Utilities.k(j5 + ((long) f), 0L, -(this.V - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.U = k3;
            float f5 = k3 - j5;
            this.W = Utilities.i(this.W - (f5 / this.V), 1.0f, 0.0f);
            this.a0 = Utilities.i(this.a0 - (f5 / this.V), 1.0f, 0.0f);
            uud uudVar = this.a;
            if (uudVar != null) {
                uudVar.C1(this.W);
                this.a.s1(this.a0);
            }
        } else if (this.T) {
            if (vudVar != null) {
                float f6 = vudVar.g;
                long j6 = vudVar.e;
                f2 = j6 * f6;
                float f7 = vudVar.h;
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
                uud uudVar2 = this.a;
                if (uudVar2 != null) {
                    uudVar2.C1(this.W);
                    this.a.s1(this.a0);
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
                uud uudVar3 = this.a;
                if (uudVar3 != null) {
                    uudVar3.C1(this.W);
                    this.a.s1(this.a0);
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
        uud uudVar4 = this.a;
        if (uudVar4 != null) {
            uudVar4.g2(this.U + ((long) (this.W * this.V)));
        }
        if (!this.s1) {
            uud uudVar5 = this.a;
            if (uudVar5 != null) {
                uudVar5.r0(true);
                vud vudVar2 = this.h;
                if (vudVar2 != null) {
                    long j18 = this.U + ((long) (this.W * this.V));
                    float f17 = vudVar2.h;
                    float f18 = vudVar2.e;
                    k2 = Utilities.k(j18, (long) (f17 * f18), (long) (vudVar2.g * f18));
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
                uud uudVar6 = this.a;
                this.e = k2;
                uudVar6.C(k2, false);
                return;
            }
            if (!this.x1) {
                return;
            }
        }
        vud vudVar3 = this.h;
        if (vudVar3 != null) {
            long j21 = this.U + ((long) (this.W * this.V));
            float f22 = vudVar3.h;
            float f23 = vudVar3.e;
            k = Utilities.k(j21, (long) (f22 * f23), (long) (vudVar3.g * f23));
            this.e = k;
        } else if (!this.I || vudVar3 == null) {
            float f24 = this.W;
            long j22 = this.V;
            k = Utilities.k((long) (f24 * j22), j22, 0L);
            this.e = k;
        } else {
            long j23 = this.U + ((long) (this.W * this.V));
            float f25 = this.O;
            float f26 = vudVar3.e;
            k = Utilities.k(j23, (long) (f25 * f26), (long) (this.N * f26));
            this.e = k;
        }
        uud uudVar7 = this.a;
        if (uudVar7 != null) {
            uudVar7.C(k, false);
        }
    }

    public final void o(vud vudVar, float f) {
        long k;
        long k2;
        long j;
        long j2;
        long j3;
        long j4;
        if (vudVar != null) {
            vud vudVar2 = this.w;
            if (vudVar2 != vudVar && vudVar2 != null) {
                if (this.n == this.s.indexOf(vudVar)) {
                    vud vudVar3 = this.w;
                    float f2 = vudVar3.e;
                    float f3 = vudVar.h;
                    float f4 = vudVar.e;
                    long j5 = (long) ((f2 * 1.0f) - (f3 * f4));
                    float f5 = vudVar.g;
                    long j6 = (long) ((f2 * 0.0f) - (f5 * f4));
                    float min = Math.min(f3 - f5, ((vudVar3.h - vudVar3.g) * f2) / f4);
                    long j7 = vudVar.f;
                    long j8 = (long) f;
                    long j9 = j7 + j8;
                    if (j9 > j5) {
                        float i = Utilities.i((((this.w.h * r2.e) - j7) - j8) / vudVar.e, 1.0f, min);
                        vudVar.h = i;
                        float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                        vudVar.g = i2;
                        vud vudVar4 = this.w;
                        float f6 = vudVar4.h;
                        float f7 = vudVar4.e;
                        float f8 = vudVar.h;
                        float f9 = vudVar.e;
                        long j10 = (long) ((f6 * f7) - (f8 * f9));
                        long j11 = (long) ((vudVar4.g * f7) - (i2 * f9));
                        if (j10 < j11) {
                            j4 = j11;
                            j3 = j10;
                        } else {
                            j3 = j11;
                            j4 = j10;
                        }
                        vudVar.f = Utilities.k(vudVar.f + j8, j4, j3);
                        uud uudVar = this.a;
                        if (uudVar != null) {
                            uudVar.p1(vudVar.g, vudVar.a);
                            this.a.F1(vudVar.h, vudVar.a);
                        }
                    } else if (j9 < j6) {
                        float i3 = Utilities.i((((this.w.g * r2.e) - j7) - j8) / vudVar.e, 1.0f - min, 0.0f);
                        vudVar.g = i3;
                        float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                        vudVar.h = i4;
                        vud vudVar5 = this.w;
                        float f10 = vudVar5.h;
                        float f11 = vudVar5.e;
                        float f12 = vudVar.e;
                        long j12 = (long) ((f10 * f11) - (i4 * f12));
                        long j13 = (long) ((vudVar5.g * f11) - (vudVar.g * f12));
                        if (j12 < j13) {
                            j2 = j13;
                            j = j12;
                        } else {
                            j = j13;
                            j2 = j12;
                        }
                        vudVar.f = Utilities.k(vudVar.f + j8, j2, j);
                        uud uudVar2 = this.a;
                        if (uudVar2 != null) {
                            uudVar2.p1(vudVar.g, vudVar.a);
                            this.a.F1(vudVar.h, vudVar.a);
                        }
                    } else {
                        vudVar.f = j9;
                    }
                } else {
                    long j14 = vudVar.f + ((long) f);
                    float baseDuration = getBaseDuration();
                    float f13 = vudVar.e;
                    vudVar.f = Utilities.k(j14, (long) (baseDuration - (vudVar.h * f13)), (long) ((-vudVar.g) * f13));
                }
            }
            invalidate();
            uud uudVar3 = this.a;
            if (uudVar3 != null) {
                uudVar3.b2(vudVar.a, vudVar.f);
            }
            if (!this.s1) {
                uud uudVar4 = this.a;
                if (uudVar4 != null) {
                    uudVar4.r0(true);
                    vud vudVar6 = this.w;
                    if (vudVar6 == vudVar || vudVar6 == null) {
                        float f14 = vudVar.g;
                        long j15 = vudVar.e;
                        k2 = Utilities.k((long) (f14 * j15), j15, 0L);
                    } else {
                        long j16 = vudVar.f + ((long) (vudVar.g * vudVar.e));
                        float f15 = vudVar6.h;
                        float f16 = vudVar6.e;
                        k2 = Utilities.k(j16, (long) (f15 * f16), (long) (vudVar6.g * f16));
                    }
                    vud vudVar7 = this.w;
                    if (vudVar7 != vudVar && vudVar7 != null && Math.abs(this.e - k2) > 400) {
                        this.g1 = this.e;
                        this.f1.f(true, 1.0f);
                    }
                    uud uudVar5 = this.a;
                    this.e = k2;
                    uudVar5.C(k2, false);
                    return;
                }
                if (!this.x1) {
                    return;
                }
            }
            vud vudVar8 = this.w;
            if (vudVar8 == vudVar || vudVar8 == null) {
                float f17 = vudVar.g;
                long j17 = vudVar.e;
                k = Utilities.k((long) (f17 * j17), j17, 0L);
                this.e = k;
            } else {
                long j18 = vudVar.f + ((long) (vudVar.g * vudVar.e));
                float f18 = vudVar8.h;
                float f19 = vudVar8.e;
                k = Utilities.k(j18, (long) (f18 * f19), (long) (vudVar8.g * f19));
                this.e = k;
            }
            uud uudVar6 = this.a;
            if (uudVar6 != null) {
                uudVar6.C(k, false);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.P0.setTextSize(an.M(12.0f));
        this.T0.setTextSize(an.M(12.0f));
        int M = an.M(12.0f);
        this.K1 = M;
        int M2 = an.M(5.0f);
        this.L1 = M2;
        setPadding(M, M2, an.M(12.0f), an.M(5.0f));
        int size = View.MeasureSpec.getSize(i);
        this.H1 = size;
        int M3 = an.M(388.0f);
        this.I1 = M3;
        setMeasuredDimension(size, M3);
        int M4 = an.M(10.0f);
        this.J1 = M4;
        this.G1 = (this.H1 - (M4 << 1)) - (this.K1 << 1);
        vud vudVar = this.h;
        if (vudVar != null && vudVar.d != null && vudVar.c == null) {
            vudVar.a(false);
        }
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                vud vudVar2 = (vud) obj;
                if (vudVar2.d != null && vudVar2.c == null) {
                    vudVar2.a(false);
                    vudVar2.b();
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
        f6a f6aVar;
        VelocityTracker velocityTracker;
        uud uudVar;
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
        vud vudVar = this.h;
        ArrayList arrayList = this.s;
        if (vudVar != null || !arrayList.isEmpty() || this.R || this.I) {
            float timelineHeight = this.I1 - getTimelineHeight();
            if (motionEvent.getAction() != 0 || motionEvent.getY() >= timelineHeight) {
                long currentTimeMillis = System.currentTimeMillis();
                int action = motionEvent.getAction();
                aca acaVar = this.a1;
                f0e f0eVar = this.B1;
                sud sudVar = this.A1;
                qeb qebVar = this.c1;
                qud qudVar = this.z1;
                if (action == 0) {
                    f6a f6aVar2 = this.h1;
                    if (f6aVar2 != null) {
                        an.r(f6aVar2);
                        this.h1 = null;
                    }
                    acaVar.a();
                    qudVar.d = false;
                    if (qudVar.j) {
                        qudVar.j = false;
                        qudVar.a.removeCallbacks(qudVar.r);
                    }
                    qudVar.c.f(true, 0.0f);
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
                        if (motionEvent.getY() < f3 && motionEvent.getY() > (f3 - getVideoHeight()) - an.M(2.0f)) {
                            this.p1 = 0;
                        }
                        i = (int) (f3 - (getVideoHeight() + an.M(4.0f)));
                    }
                    if (this.p1 == -1 && !arrayList.isEmpty()) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            float Y1 = an.Y1(((vud) arrayList.get(i2)).k.c, an.M(28.0f), an.M(38.0f));
                            float f4 = i;
                            if (motionEvent.getY() < f4) {
                                f = f2;
                                if (motionEvent.getY() > (f4 - Y1) - an.M(f)) {
                                    this.p1 = 3;
                                    this.q1 = i2;
                                    break;
                                }
                            } else {
                                f = f2;
                            }
                            i = (int) (f4 - (Y1 + an.M(4.0f)));
                            i2++;
                            f2 = f;
                        }
                    }
                    f = f2;
                    if (this.p1 == -1 && this.I) {
                        float f5 = i;
                        if (motionEvent.getY() < f5 && motionEvent.getY() > (f5 - getRoundHeight()) - an.M(f)) {
                            this.p1 = 1;
                        }
                        i = (int) (f5 - (getRoundHeight() + an.M(4.0f)));
                    }
                    if (this.p1 == -1 && this.R) {
                        float f6 = i;
                        if (motionEvent.getY() < f6 && motionEvent.getY() > (f6 - getAudioHeight()) - an.M(f)) {
                            this.p1 = 2;
                        }
                        getAudioHeight();
                        Typeface typeface = an.a;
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
                    an.r(qebVar);
                    an.r(sudVar);
                    f0eVar.c();
                    this.m1 = -1;
                    if (this.l1 == 0) {
                        int i4 = this.o1;
                        this.m1 = d(motionEvent, true);
                        this.n1 = this.o1;
                        this.o1 = i4;
                    }
                    if (i(this.l1) || i(this.m1)) {
                        an.i3(sudVar, ViewConfiguration.getLongPressTimeout());
                    } else if (!this.b1) {
                        an.i3(qebVar, ViewConfiguration.getLongPressTimeout());
                    }
                } else if (motionEvent.getAction() == 2) {
                    float x2 = motionEvent.getX() - this.k1;
                    if (!qudVar.d && Math.abs(motionEvent.getX() - this.y1) > an.e) {
                        an.r(sudVar);
                    }
                    if (this.n0 && (this.s1 || qudVar.d || Math.abs(x2) > an.e)) {
                        b(motionEvent.getX(), x2 / qudVar.a(), currentTimeMillis - this.i1 < 350);
                        this.k1 = motionEvent.getX();
                        j();
                        boolean z2 = x2 != 0.0f;
                        if (qudVar.d && q(this.l1)) {
                            qudVar.d(this.D1, z2);
                        }
                        y();
                    }
                    if (qudVar.d) {
                        qudVar.f(motionEvent.getX(), this.K1 + this.J1, this.G1);
                    }
                    if (this.s1) {
                        an.r(qebVar);
                    }
                    int i5 = this.l1;
                    if ((i5 == 1 || i5 == 5 || i5 == 8) && (velocityTracker6 = this.v1) != null) {
                        velocityTracker6.addMovement(motionEvent);
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    an.r(qebVar);
                    an.r(sudVar);
                    if (motionEvent.getAction() == 1 && !qudVar.d && this.s1 && i(this.l1) && !wp7.g1().getBoolean("timelinePrecisionTipShown", false) && q(this.l1)) {
                        qud.c();
                        f0eVar.j(h(this.l1), ((this.I1 - getContentHeight()) + this.L1) - an.O(4.0f), oo6.M0(2131743585, null));
                    }
                    View view = qudVar.a;
                    if (qudVar.d) {
                        qudVar.d = false;
                        if (qudVar.j) {
                            qudVar.j = false;
                            view.removeCallbacks(qudVar.r);
                        }
                        view.invalidate();
                    }
                    f0eVar.b();
                    acaVar.a();
                    if (motionEvent.getAction() == 1) {
                        if ((System.currentTimeMillis() - this.j1 > ViewConfiguration.getTapTimeout() || this.s1) && this.n0) {
                            int i6 = this.l1;
                            if (i6 == 16 && (velocityTracker5 = this.v1) != null) {
                                velocityTracker5.computeCurrentVelocity(1000);
                                int xVelocity = (int) this.v1.getXVelocity();
                                this.w1 = true;
                                if (this.h != null && Math.abs(xVelocity) > an.M(100.0f)) {
                                    long min = Math.min(this.h.e, getMaxScrollDuration());
                                    int i7 = this.K1;
                                    float f7 = i7;
                                    float f8 = this.f;
                                    float f9 = min;
                                    float f10 = this.G1;
                                    int i8 = (int) (((f8 / f9) * f10) + f7);
                                    int B = (int) w50.B(this.h.e - min, f9, f10, f7);
                                    this.x1 = true;
                                    this.E1 = i8;
                                    this.a1.c(i8, 0, -xVelocity, 0, i7, B, 0, 0);
                                    z = false;
                                }
                            } else if (i6 == 1 && (velocityTracker4 = this.v1) != null) {
                                velocityTracker4.computeCurrentVelocity(1000);
                                int xVelocity2 = (int) this.v1.getXVelocity();
                                this.w1 = true;
                                if (this.h != null && Math.abs(xVelocity2) > an.M(100.0f)) {
                                    long min2 = Math.min(this.h.e, getMaxScrollDuration());
                                    int i9 = this.K1;
                                    float f11 = i9;
                                    float f12 = this.f;
                                    float f13 = min2;
                                    float f14 = this.G1;
                                    int i10 = (int) (((f12 / f13) * f14) + f11);
                                    int B2 = (int) w50.B(this.h.e - min2, f13, f14, f11);
                                    this.x1 = true;
                                    this.E1 = i10;
                                    this.a1.c(i10, 0, -xVelocity2, 0, i9, B2, 0, 0);
                                    z = false;
                                }
                            } else if ((i6 == 5 || (i6 == 8 && !this.s1)) && this.T && (velocityTracker2 = this.v1) != null) {
                                velocityTracker2.computeCurrentVelocity(this.h == null ? 1500 : 1000);
                                int xVelocity3 = (int) this.v1.getXVelocity();
                                this.w1 = false;
                                if (Math.abs(xVelocity3) > an.M(100.0f)) {
                                    float min3 = Math.min(getBaseDuration(), getMaxScrollDuration());
                                    int i11 = (int) (((this.U / min3) * this.G1) + this.K1 + this.J1);
                                    vud vudVar2 = this.h;
                                    if (vudVar2 != null) {
                                        float f15 = vudVar2.h;
                                        float f16 = vudVar2.e;
                                        j2 = (long) ((f15 * f16) - 0.0f);
                                        j = (long) ((vudVar2.g * f16) - this.V);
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
                                    this.a1.c(i11, 0, xVelocity3, 0, (int) (((j / min3) * f20) + f19), (int) w50.B(j2, min3, f20, f19), 0, 0);
                                    z = false;
                                }
                            } else if ((i6 == 9 || (i6 == 12 && !this.s1)) && this.K && (velocityTracker3 = this.v1) != null) {
                                velocityTracker3.computeCurrentVelocity(this.h == null ? 1500 : 1000);
                                int xVelocity4 = (int) this.v1.getXVelocity();
                                this.w1 = false;
                                if (Math.abs(xVelocity4) > an.M(100.0f)) {
                                    float min4 = Math.min(getBaseDuration(), getMaxScrollDuration());
                                    int i12 = (int) (((this.M / min4) * this.G1) + this.K1 + this.J1);
                                    vud vudVar3 = this.h;
                                    if (vudVar3 != null) {
                                        float f21 = vudVar3.h;
                                        float f22 = vudVar3.e;
                                        j4 = (long) ((f21 * f22) - 0.0f);
                                        j3 = (long) ((vudVar3.g * f22) - this.L);
                                    } else {
                                        j3 = -(this.L - Math.min(getBaseDuration(), getMaxScrollDuration()));
                                        j4 = 0;
                                    }
                                    this.x1 = true;
                                    this.E1 = i12;
                                    float f23 = this.K1 + this.J1;
                                    float f24 = this.G1;
                                    this.a1.c(i12, 0, xVelocity4, 0, (int) (((j3 / min4) * f24) + f23), (int) w50.B(j4, min4, f24, f23), 0, 0);
                                    z = false;
                                }
                            }
                            f6aVar = this.h1;
                            if (f6aVar != null) {
                                an.r(f6aVar);
                                this.h1 = null;
                            }
                            if (this.s1 && z && (uudVar = this.a) != null) {
                                uudVar.r0(false);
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
                                            this.a.m(((vud) arrayList.get(this.q1)).a);
                                        }
                                        invalidate();
                                    }
                                }
                                if (i13 == 2 && !this.T) {
                                    this.T = true;
                                    this.K = false;
                                    uud uudVar2 = this.a;
                                    if (uudVar2 != null) {
                                        uudVar2.d1(false);
                                    }
                                    invalidate();
                                } else if (i13 == 1 && !this.K) {
                                    this.T = false;
                                    this.K = true;
                                    uud uudVar3 = this.a;
                                    if (uudVar3 != null) {
                                        uudVar3.d1(true);
                                    }
                                    invalidate();
                                } else if (i13 != 2 && this.T) {
                                    this.T = false;
                                    this.K = false;
                                    uud uudVar4 = this.a;
                                    if (uudVar4 != null) {
                                        uudVar4.d1(false);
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
                                    uud uudVar5 = this.a;
                                    if (uudVar5 != null) {
                                        uudVar5.d1(false);
                                    }
                                    invalidate();
                                }
                            } else {
                                long i16 = (long) Utilities.i(((((motionEvent.getX() - this.K1) - this.J1) / this.G1) * Math.min(getBaseDuration(), getMaxScrollDuration())) + this.f, getBaseDuration(), 0.0f);
                                vud vudVar4 = this.h;
                                float f25 = vudVar4.h - vudVar4.g;
                                vudVar4.g = (1.0f - f25) * (i16 / getBaseDuration());
                                vud vudVar5 = this.h;
                                float f26 = vudVar5.g;
                                vudVar5.h = f25 + f26;
                                uud uudVar6 = this.a;
                                if (uudVar6 != null) {
                                    uudVar6.X(true, f26);
                                    this.a.R1(this.h.h);
                                }
                                invalidate();
                            }
                        } else if (this.p1 == 10 && (runnable = this.b) != null) {
                            runnable.run();
                        }
                    }
                    z = true;
                    f6aVar = this.h1;
                    if (f6aVar != null) {
                    }
                    if (this.s1) {
                        uudVar.r0(false);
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
        vud vudVar = this.h;
        float f = (vudVar.h + vudVar.g) / 2.0f;
        long j = vudVar.e;
        this.f = Utilities.k((long) ((f * j) - (min / 2.0f)), j - min, 0L);
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q(int i) {
        vud vudVar;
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
                vudVar = (vud) arrayList.get(this.o1);
                if (i != 0) {
                    long k = Utilities.k(this.e, getBaseDuration(), 0L);
                    this.D1 = k;
                    float f4 = k;
                    vud vudVar2 = this.w;
                    if (vudVar2 != null) {
                        f = (vudVar2.g * vudVar2.e) + vudVar2.f;
                    } else {
                        f = this.h == null ? this.U : 0L;
                    }
                    this.C1 = f4 + f;
                    return true;
                }
                if (i == 2 || i == 3) {
                    vud vudVar3 = this.h;
                    if (vudVar3 == null) {
                        return false;
                    }
                    float f5 = (i == 2 ? vudVar3.g : vudVar3.h) * vudVar3.e;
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
                                if ((i != 13 && i != 14) || vudVar == null) {
                                    return false;
                                }
                                this.D1 = (long) ((i == 13 ? vudVar.g : vudVar.h) * vudVar.e);
                                this.C1 = vudVar.f + r2;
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
        vudVar = null;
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
        vud vudVar = this.h;
        ArrayList arrayList = this.s;
        if (vudVar == null && !this.R && arrayList.isEmpty()) {
            return false;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        qud qudVar = this.z1;
        float a = ((((f - this.K1) - this.J1) / this.G1) - (qudVar.f * qudVar.c.c)) / qudVar.a();
        vud vudVar2 = this.w;
        long j = vudVar2 != null ? (long) ((vudVar2.g * vudVar2.e) + vudVar2.f) : 0L;
        float f2 = a * min;
        if (vudVar2 == null) {
            j = this.h == null ? this.U : 0L;
        }
        long i = (long) Utilities.i((f2 - j) + this.f, getBaseDuration(), 0.0f);
        vud vudVar3 = this.h;
        if (vudVar3 != null) {
            float f3 = i / vudVar3.e;
            if (f3 < vudVar3.g || f3 > vudVar3.h) {
                return false;
            }
        }
        vud vudVar4 = this.w;
        if (vudVar4 != null && (i < 0 || i >= ((long) ((vudVar4.h - vudVar4.g) * vudVar4.e)))) {
            return false;
        }
        if (this.R && vudVar3 == null && arrayList.isEmpty()) {
            float f4 = i / this.V;
            if (f4 < this.W || f4 > this.a0) {
                return false;
            }
        }
        this.e = i;
        invalidate();
        uud uudVar = this.a;
        if (uudVar != null) {
            uudVar.C(i, z);
        }
        f6a f6aVar = this.h1;
        if (f6aVar != null) {
            an.r(f6aVar);
            this.h1 = null;
        }
        if (!z) {
            return true;
        }
        f6a f6aVar2 = new f6a(this, i, (byte) 10);
        this.h1 = f6aVar2;
        an.i3(f6aVar2, 150L);
        return true;
    }

    public void setCollage(ArrayList<vqb> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        zud zudVar;
        int i = 0;
        while (true) {
            arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            vud vudVar = (vud) arrayList2.get(i);
            if (vudVar != null && (zudVar = vudVar.c) != null) {
                zudVar.a();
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
            tud tudVar = (tud) arrayList3.get(i2);
            if (tudVar != null) {
                tudVar.a();
            }
            i2++;
        }
        arrayList3.clear();
        this.l0.f(true, 1.0f);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(null);
                vqb vqbVar = arrayList.get(i3);
                if (vqbVar.K) {
                    vud vudVar2 = new vud(this);
                    vudVar2.a = i3;
                    vudVar2.b = false;
                    vudVar2.d = vqbVar.L.getAbsolutePath();
                    vudVar2.e = vqbVar.h0;
                    vudVar2.f = vqbVar.X;
                    vudVar2.i = vqbVar.P;
                    vudVar2.g = vqbVar.V;
                    vudVar2.h = vqbVar.W;
                    vudVar2.a(false);
                    vudVar2.b();
                    arrayList2.add(vudVar2);
                }
            }
        }
        w();
        this.n = 0;
    }

    public void setDelegate(uud uudVar) {
        this.a = uudVar;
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
        vud vudVar = this.h;
        if (vudVar != null) {
            if (j < this.e) {
                float f = j;
                float f2 = vudVar.e;
                if (f <= (vudVar.g * f2) + 240.0f) {
                }
            }
        }
        if (this.R && !this.I && vudVar == null) {
            if (j < this.e) {
                float f3 = j;
                float f4 = this.V;
                if (f3 <= (this.W * f4) + 240.0f) {
                }
            }
        }
        if (this.I && vudVar == null) {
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
        vud vudVar = this.h;
        if (vudVar == null) {
            return;
        }
        vudVar.g = f;
        invalidate();
    }

    public void setVideoRight(float f) {
        vud vudVar = this.h;
        if (vudVar == null) {
            return;
        }
        vudVar.h = f;
        invalidate();
    }

    public final void t(String str, long j, long j2, float f, float f2, float f3, boolean z) {
        boolean z2;
        long j3;
        boolean z3;
        vud vudVar;
        if (TextUtils.equals(this.J, str)) {
            return;
        }
        zud zudVar = this.Q;
        if (zudVar != null) {
            zudVar.a();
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
            if (getMeasuredWidth() <= 0 || this.Q != null || ((vudVar = this.h) != null && vudVar.e < 1)) {
                z2 = false;
                j3 = j4;
                z3 = true;
            } else {
                String str2 = this.J;
                int i = this.H1;
                int i2 = this.K1;
                int i3 = (i - i2) - i2;
                int M = an.M(38.0f);
                long j5 = this.L;
                Long valueOf = j5 > 2 ? Long.valueOf(j5) : null;
                vud vudVar2 = this.h;
                j3 = j4;
                z2 = false;
                z3 = true;
                this.Q = new zud(this, false, str2, i3, M, valueOf, vudVar2 != null ? vudVar2.e : getMaxScrollDuration(), -1L, -1L, new sud(this, b));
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
        vud vudVar = this.h;
        if (TextUtils.equals(vudVar == null ? null : vudVar.d, str)) {
            return;
        }
        vud vudVar2 = this.h;
        if (vudVar2 != null) {
            zud zudVar = vudVar2.c;
            if (zudVar != null) {
                zudVar.a();
                this.h.c = null;
            }
            this.h = null;
        }
        if (str != null) {
            this.f = 0L;
            vud vudVar3 = new vud(this);
            this.h = vudVar3;
            vudVar3.b = z;
            vudVar3.d = str;
            vudVar3.e = j;
            vudVar3.i = f;
            vudVar3.a(false);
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
                this.e0 = new tud(this, this.S, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                this.b0 = false;
                this.k0.f(true, 1.0f);
            }
        }
    }

    public final void w() {
        sea seaVar = new sea((byte) 19);
        ArrayList arrayList = this.s;
        Collections.sort(arrayList, seaVar);
        vud vudVar = arrayList.isEmpty() ? null : (vud) arrayList.get(0);
        this.w = vudVar;
        if (vudVar != null) {
            long j = vudVar.f;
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
            qud qudVar = this.z1;
            qudVar.g(f2, round);
            qudVar.f(this.k1, this.K1 + this.J1, this.G1);
            qudVar.d(this.D1, false);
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
        qud qudVar = this.z1;
        if ((!qudVar.d && !this.s1) || !q(i2)) {
            this.B1.b();
            return;
        }
        float h = h(i2);
        float contentHeight = ((this.I1 - getContentHeight()) + this.L1) - an.O(4.0f);
        long j3 = this.D1;
        long j4 = -1;
        if (qudVar.d) {
            if (i2 == 2 || i2 == 3) {
                vud vudVar = this.h;
                if (vudVar != null) {
                    f = vudVar.h - vudVar.g;
                    j = vudVar.e;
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
                        vud vudVar2 = (vud) arrayList.get(this.o1);
                        f = vudVar2.h - vudVar2.g;
                        j = vudVar2.e;
                        j4 = (long) (f * j);
                    }
                }
                j4 = (long) (f2 * j2);
            }
        }
        this.B1.i(h, contentHeight, j3, j4);
    }
}
