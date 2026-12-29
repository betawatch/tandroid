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
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Editable;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.a;
import org.telegram.ui.Components.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qq3 extends View {
    public final Matrix A0;
    public boolean B0;
    public final float[] C0;
    public boolean D0;
    public float E0;
    public float F0;
    public float G0;
    public boolean H;
    public int H0;
    public final sn I;
    public long I0;
    public final sn J;
    public long J0;
    public final sn K;
    public long K0;
    public final sn L;
    public long L0;
    public final sn M;
    public Drawable M0;
    public final sn N;
    public final int[] N0;
    public int O;
    public boolean O0;
    public float P;
    public final sn P0;
    public float Q;
    public final sn Q0;
    public float R;
    public final sn R0;
    public final float[] S;
    public final Paint S0;
    public int T;
    public final RectF T0;
    public boolean U;
    public long U0;
    public float V;
    public final Matrix V0;
    public float W;
    public final SparseArray W0;
    public final Paint X0;
    public oq3 Y0;
    public in0 Z0;
    public final nq3 a;
    public final Paint a0;
    private final Path a1;
    public vx1 b;
    private final Path b0;
    public Paint b1;
    public a c;
    public ic9 c0;
    public float c1;
    public final Paint d;
    public int d0;
    public float d1;
    public final Paint e;
    public final Paint e0;
    public long e1;
    public final Paint f;
    public final Paint f0;
    public long f1;
    public final Paint g0;
    public pq3 g1;
    public final Paint h;
    public final Paint h0;
    public int h1;
    public final Paint i0;
    public int i1;
    public final sn j0;
    public int j1;
    public final sn k0;
    public int k1;
    public float l0;
    public int l1;
    public float m0;
    public boolean m1;
    public final Drawable n;
    public float n0;
    public final o1 n1;
    public boolean o0;
    public boolean o1;
    public final RectF p0;
    public float p1;
    public final RectF q0;
    public float q1;
    public final RectF r;
    public final int[] r0;
    public final RectF s;
    public boolean s0;
    public int t0;
    public int u0;
    public LinearGradient v0;
    public final RectF w;
    public RadialGradient w0;
    public final float[] x;
    public LinearGradient x0;
    public boolean y;
    public final Paint y0;
    public final Paint z0;

    public qq3(Context context, nq3 nq3Var) {
        super(context);
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = new Paint(1);
        this.f = new Paint(1);
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.r = new RectF();
        this.s = new RectF();
        this.w = new RectF();
        this.x = new float[2];
        i63 i63Var = i63.g;
        this.I = new sn(this, 0L, 220L, i63Var);
        i63 i63Var2 = i63.h;
        this.J = new sn(this, 0L, 320L, i63Var2);
        i63 i63Var3 = i63.j;
        this.K = new sn(this, 0L, 200L, i63Var3);
        this.L = new sn(this, 0L, 300L, i63Var2);
        this.M = new sn(this, 0L, 200L, i63Var3);
        this.N = new sn(this, 0L, 160L, i63Var2);
        this.O = 0;
        this.S = new float[3];
        this.T = -1;
        this.a0 = new Paint(1);
        this.b0 = new Path();
        this.e0 = new Paint(1);
        this.f0 = new Paint(1);
        this.g0 = new Paint(1);
        this.h0 = new Paint(1);
        this.i0 = new Paint(1);
        this.j0 = new sn(this, 0L, 320L, new i63(0.25d, 0.1d, 0.25d, 1.0d));
        this.k0 = new sn(this, 0L, 150L, i63Var);
        this.p0 = new RectF();
        this.q0 = new RectF();
        this.r0 = new int[2];
        this.y0 = new Paint(1);
        this.z0 = new Paint(1);
        this.A0 = new Matrix();
        this.C0 = new float[5];
        this.N0 = new int[2];
        this.P0 = new sn(this, 0L, 220L, i63Var);
        this.Q0 = new sn(this, 0L, 420L, i63Var3);
        this.R0 = new sn(this, 0L, 260L, i63Var);
        this.S0 = new Paint(1);
        this.T0 = new RectF();
        this.V0 = new Matrix();
        this.W0 = new SparseArray();
        this.X0 = new Paint(1);
        this.a1 = new Path();
        this.h1 = -15820126;
        this.i1 = -14910766;
        this.j1 = -14910766;
        this.k1 = -7696492;
        this.l1 = -1726275033;
        this.n1 = new o1(this, (byte) 26);
        this.a = nq3Var;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(nm.O(2.0f));
        paint2.setColor(-1);
        Drawable e = h50.e(context, R.drawable.send_plane_24);
        this.n = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final boolean a(View view, float[] fArr) {
        if (view != null && view.getWidth() != 0) {
            float width = view.getWidth() / 2.0f;
            float height = view.getHeight() / 2.0f;
            ViewParent parent = getParent();
            while (view != null) {
                if (view == parent) {
                    fArr[0] = width - getLeft();
                    fArr[1] = height - getTop();
                    return true;
                }
                width += view.getTranslationX() + view.getLeft();
                height += view.getTranslationY() + view.getTop();
                Object parent2 = view.getParent();
                view = parent2 instanceof View ? (View) parent2 : null;
            }
        }
        return false;
    }

    public final int b(int i) {
        if (this.s0) {
            return g(i);
        }
        float max = Math.max(0.0f, Math.min(1.0f, this.d1)) * sq3.c(11);
        int i2 = this.l1;
        return max <= 0.004f ? i2 : so2.f(max, i2, so2.f(0.5f, i, this.j1) | (-16777216));
    }

    public final void c(Canvas canvas, float f, float f2, float f3, float f4, int i, float f5) {
        if (f5 <= 0.01f) {
            return;
        }
        int i2 = (i & 16316664) | (-16777216);
        SparseArray sparseArray = this.W0;
        SweepGradient sweepGradient = (SweepGradient) sparseArray.get(i2);
        if (sweepGradient == null) {
            int i3 = 16777215 & i2;
            SweepGradient sweepGradient2 = new SweepGradient(0.0f, 0.0f, new int[]{i3, i2, i3, i3}, new float[]{0.0f, 0.19444445f, 0.3888889f, 1.0f});
            if (sparseArray.size() > 256) {
                sparseArray.clear();
            }
            sparseArray.put(i2, sweepGradient2);
            sweepGradient = sweepGradient2;
        }
        float f6 = f4 - 70.0f;
        Matrix matrix = this.V0;
        matrix.setRotate(f6);
        matrix.postTranslate(f, f2);
        sweepGradient.setLocalMatrix(matrix);
        Paint paint = this.X0;
        paint.setShader(sweepGradient);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setStrokeWidth(Math.max(1.0f, nm.O(1.1f)));
        paint.setColor(-1);
        paint.setAlpha((int) (Math.min(1.0f, f5) * 255.0f));
        RectF rectF = this.w;
        rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
        canvas.drawArc(rectF, f6, 140.0f, false, paint);
        paint.setShader(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z;
        float f4;
        int i;
        float f5;
        float f6;
        int[] iArr;
        float f7;
        boolean z2;
        float f8;
        float f9;
        int[] iArr2;
        float max;
        int i2;
        int i3;
        float f10;
        Canvas canvas2 = canvas;
        float e = this.o0 ? this.j0.e(true) : this.l0;
        float e2 = this.k0.e(!this.o0);
        boolean z3 = this.o0;
        RectF rectF = this.p0;
        if ((!z3 && e2 >= 1.0f) || e <= 0.005f || this.p1 == 0.0f) {
            rectF.setEmpty();
            return;
        }
        float M = ((this.q1 - nm.M(19.0f)) - nm.M(9.0f)) - nm.M(18.0f);
        pq3 pq3Var = this.g1;
        int[] iArr3 = this.r0;
        if (pq3Var != null) {
            nq3 nq3Var = (nq3) ((zd3) pq3Var).b;
            RectF rectF2 = this.q0;
            if (nq3Var.n(rectF2)) {
                getLocationInWindow(iArr3);
                M = ((rectF2.top - iArr3[1]) - nm.M(9.0f)) - nm.M(18.0f);
            }
        }
        float f11 = this.p1;
        if (this.D0) {
            f2 = this.E0;
            f = this.F0;
        } else {
            f = this.q1;
            f2 = f11;
        }
        float V1 = nm.V1(f2, f11, e);
        float V12 = nm.V1(f, M, e);
        boolean z4 = this.o0;
        if (z4) {
            this.m0 = V1;
            this.n0 = V12;
        } else {
            float f12 = this.m0;
            if (f12 != 0.0f) {
                V12 = this.n0;
                f3 = f12;
                float f13 = V12;
                float V13 = !z4 ? 1.0f : nm.V1(1.0f, 0.6f, e2);
                float V14 = nm.V1(!this.D0 ? Math.min(this.G0, nm.O(26.0f)) : nm.O(19.0f), nm.O(18.0f), Math.min(1.0f, e)) * (this.T != 1 ? 1.0f - (this.N.c * 0.08f) : 1.0f) * V13;
                float min = Math.min(1.0f, 1.5f * e) * (!this.o0 ? 1.0f : 1.0f - e2);
                rectF.set(f3 - nm.M(22.0f), f13 - nm.M(22.0f), nm.M(22.0f) + f3, nm.M(22.0f) + f13);
                z = this.s0;
                Paint paint = this.g0;
                if (z) {
                    float O = nm.O(8.0f);
                    float O2 = nm.O(2.0f);
                    float f14 = 41.0f * min;
                    f4 = 1.0f;
                    if (this.o0) {
                        f10 = 1.0f;
                    } else {
                        float f15 = 1.0f - e2;
                        f10 = f15 * f15;
                    }
                    paint.setShadowLayer(O, 0.0f, O2, so2.p(-16777216, (int) (f14 * f10)));
                } else {
                    f4 = 1.0f;
                    paint.setShadowLayer(nm.O(1.0f), 0.0f, nm.O(0.33333334f), so2.p(-16777216, (int) ((this.s0 ? ex7.m1 : 51) * min)));
                }
                paint.setColor(16777216);
                this.a1.rewind();
                Path path = this.a1;
                Path.Direction direction = Path.Direction.CW;
                path.addCircle(f3, f13, V14, direction);
                canvas2.save();
                i = Build.VERSION.SDK_INT;
                Path path2 = this.a1;
                if (i < 26) {
                    canvas2.clipOutPath(path2);
                } else {
                    canvas2.clipPath(path2, Region.Op.DIFFERENCE);
                }
                canvas2.drawCircle(f3, f13, V14, paint);
                canvas2.restore();
                if (this.Z0 == null) {
                    int M2 = nm.M(6.0f);
                    float f16 = M2 + 2;
                    float f17 = f3 - V14;
                    float f18 = f17 - f16;
                    float f19 = f13 - V14;
                    float f20 = f19 - f16;
                    float f21 = f3 + V14;
                    float f22 = f21 + f16;
                    f5 = e;
                    float f23 = f13 + V14;
                    float f24 = f16 + f23;
                    f6 = e2;
                    iArr = iArr3;
                    f7 = 0.6f;
                    canvas2 = canvas;
                    int saveLayerAlpha = canvas2.saveLayerAlpha(f18, f20, f22, f24, (int) (((this.o0 || this.s0) ? min : min * min) * 255.0f));
                    this.Z0.setBounds(((int) f17) - M2, ((int) f19) - M2, ((int) f21) + M2, ((int) f23) + M2);
                    this.Z0.setAlpha(ex7.d4);
                    this.Z0.draw(canvas2);
                    if (this.b1 == null) {
                        Paint paint2 = new Paint(1);
                        this.b1 = paint2;
                        paint2.setColor(-16777216);
                        this.b1.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    this.a1.rewind();
                    this.a1.addCircle(f3, f13, V14, direction);
                    this.a1.setFillType(Path.FillType.INVERSE_WINDING);
                    canvas2.save();
                    canvas2.clipRect(f18, f20, f22, f24);
                    canvas2.drawPath(this.a1, this.b1);
                    canvas2.restore();
                    this.a1.setFillType(Path.FillType.WINDING);
                    canvas2.restoreToCount(saveLayerAlpha);
                } else {
                    f5 = e;
                    f6 = e2;
                    iArr = iArr3;
                    f7 = 0.6f;
                }
                z2 = this.s0;
                Paint paint3 = this.e0;
                if (!z2) {
                    int color = paint3.getColor();
                    paint3.setColor(-989855745);
                    paint3.setAlpha((int) (196.0f * min));
                    canvas2.drawCircle(f3, f13, V14, paint3);
                    paint3.setColor(color);
                    Paint paint4 = this.f0;
                    int color2 = paint4.getColor();
                    float strokeWidth = paint4.getStrokeWidth();
                    paint4.setColor(385875968);
                    paint4.setAlpha((int) (23.0f * min));
                    paint4.setStrokeWidth(Math.max(f4, nm.O(0.5f)));
                    canvas2.drawCircle(f3, f13, V14, paint4);
                    paint4.setStrokeWidth(strokeWidth);
                    paint4.setColor(color2);
                }
                if (this.s0) {
                    f8 = f13;
                    f9 = f3;
                    iArr2 = iArr;
                } else {
                    int alpha = paint3.getAlpha();
                    paint3.setAlpha((int) (alpha * min));
                    canvas2.drawCircle(f3, f13, V14, paint3);
                    paint3.setAlpha(alpha);
                    float f25 = f3;
                    l65.a(canvas2, f3 - V14, f13 - V14, f3 + V14, f13 + V14, V14, this.s0, this.d1 * min, this.c1);
                    float max2 = Math.max(0.0f, Math.min(1.0f, this.d1));
                    if (max2 <= 0.01f || this.Y0 == null) {
                        iArr2 = iArr;
                        i2 = -1;
                        i3 = -1;
                    } else {
                        iArr2 = iArr;
                        getLocationInWindow(iArr2);
                        int a = ((gq3) this.Y0).a(iArr2[0] + f25, (iArr2[1] + f13) - V14);
                        int a2 = ((gq3) this.Y0).a(iArr2[0] + f25, iArr2[1] + f13 + V14);
                        i2 = a != 0 ? so2.f(mob.A(this.c1, 0.2f, 0.8f, max2), -1, g(a)) : -1;
                        i3 = a2 != 0 ? so2.f(mob.A(this.c1, 0.2f, 0.8f, max2), -1, g(a2)) : -1;
                    }
                    f8 = f13;
                    f9 = f25;
                    c(canvas, f9, f8, V14 - nm.O(f7), -90.0f, i2, min * (this.s0 ? 0.85f : 0.95f));
                    canvas2 = canvas;
                    c(canvas2, f9, f8, V14 - nm.O(f7), 90.0f, i3, min * (this.s0 ? 0.35f : 0.45f));
                }
                max = Math.max(0.0f, Math.min(1.0f, (f5 - 0.15f) / f7)) * min * (this.o0 ? 1.0f : oq1.v(f6, 0.4f, 1.0f, 0.0f));
                if (max <= 0.0f) {
                    oq3 oq3Var = this.Y0;
                    Paint paint5 = this.h0;
                    if (oq3Var != null) {
                        getLocationInWindow(iArr2);
                        int a3 = ((gq3) this.Y0).a(iArr2[0] + f9, iArr2[1] + f8);
                        if (a3 != 0) {
                            paint5.setColor(b(a3));
                        }
                    }
                    int alpha2 = paint5.getAlpha();
                    paint5.setAlpha((int) (alpha2 * max));
                    float O3 = nm.O(5.5f);
                    if (this.o0) {
                        V13 = nm.V1(0.5f, 1.0f, max);
                    }
                    float f26 = O3 * V13;
                    RectF rectF3 = this.w;
                    rectF3.set(f9 - f26, f8 - f26, f9 + f26, f8 + f26);
                    canvas2.drawRoundRect(rectF3, nm.O(2.4f), nm.O(2.4f), paint5);
                    paint5.setAlpha(alpha2);
                    return;
                }
                return;
            }
        }
        f3 = V1;
        float f132 = V12;
        if (!z4) {
        }
        float V142 = nm.V1(!this.D0 ? Math.min(this.G0, nm.O(26.0f)) : nm.O(19.0f), nm.O(18.0f), Math.min(1.0f, e)) * (this.T != 1 ? 1.0f - (this.N.c * 0.08f) : 1.0f) * V13;
        float min2 = Math.min(1.0f, 1.5f * e) * (!this.o0 ? 1.0f : 1.0f - e2);
        rectF.set(f3 - nm.M(22.0f), f132 - nm.M(22.0f), nm.M(22.0f) + f3, nm.M(22.0f) + f132);
        z = this.s0;
        Paint paint6 = this.g0;
        if (z) {
        }
        paint6.setColor(16777216);
        this.a1.rewind();
        Path path3 = this.a1;
        Path.Direction direction2 = Path.Direction.CW;
        path3.addCircle(f3, f132, V142, direction2);
        canvas2.save();
        i = Build.VERSION.SDK_INT;
        Path path22 = this.a1;
        if (i < 26) {
        }
        canvas2.drawCircle(f3, f132, V142, paint6);
        canvas2.restore();
        if (this.Z0 == null) {
        }
        z2 = this.s0;
        Paint paint32 = this.e0;
        if (!z2) {
        }
        if (this.s0) {
        }
        max = Math.max(0.0f, Math.min(1.0f, (f5 - 0.15f) / f7)) * min2 * (this.o0 ? 1.0f : oq1.v(f6, 0.4f, 1.0f, 0.0f));
        if (max <= 0.0f) {
        }
    }

    public final void e() {
        this.y = false;
        this.H = false;
        this.I.f(true, 0.0f);
        this.J.f(true, 0.0f);
        setVisibility(8);
    }

    public final int f(float f, float f2) {
        if (this.o0) {
            RectF rectF = this.p0;
            if (!rectF.isEmpty() && this.j0.c > 0.7f && rectF.contains(f, f2)) {
                return 1;
            }
        }
        if (this.I.c >= 0.6f && this.y) {
            RectF rectF2 = this.r;
            if (!rectF2.isEmpty() && this.H && rectF2.contains(f, f2)) {
                return 0;
            }
            if (this.s.contains(f, f2)) {
                return 2;
            }
        }
        return -1;
    }

    public final int g(int i) {
        if (this.s0) {
            return so2.f(0.4f, i, -1);
        }
        return so2.f(sq3.c(11), this.k1, so2.f(0.5f, i, this.j1));
    }

    public int getRightMode() {
        return this.O;
    }

    public final void h() {
        if (this.m1 || !isAttachedToWindow()) {
            return;
        }
        this.m1 = true;
        postOnAnimation(this.n1);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 0) {
            h();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.n1);
        this.m1 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x06e9  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x075a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0788 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0821  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x082a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0935  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x094c  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x09df  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0938  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x083e A[LOOP:1: B:176:0x083b->B:178:0x083e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0547  */
    /* JADX WARN: Type inference failed for: r2v46, types: [android.view.ViewGroup, java.lang.Object, org.telegram.ui.Components.a] */
    /* JADX WARN: Type inference failed for: r3v107 */
    /* JADX WARN: Type inference failed for: r3v108, types: [int] */
    /* JADX WARN: Type inference failed for: r3v137 */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v65, types: [int] */
    /* JADX WARN: Type inference failed for: r3v80 */
    /* JADX WARN: Type inference failed for: r71v0, types: [android.graphics.Canvas] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        float f3;
        float V1;
        float f4;
        float f5;
        float f6;
        ic9 ic9Var;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        long j;
        sn snVar;
        float f7;
        float f8;
        float f9;
        float interpolation;
        float f10;
        float f11;
        float cos;
        float f12;
        float f13;
        float f14;
        float f15;
        float min;
        float e;
        float z4;
        long j2;
        float f16;
        sn snVar2;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        int i3;
        float e2;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        float f27;
        float f28;
        View view;
        boolean z5;
        float f29;
        Drawable drawable;
        ?? r3;
        float e3;
        int i4;
        int i5;
        float f30;
        float f31;
        View view2;
        float min2;
        float f32;
        float e4 = this.I.e(this.y);
        if (e4 <= 0.0f && !this.y) {
            setVisibility(8);
            return;
        }
        float f33 = this.P;
        this.P = sh4.z(this.Q, f33, 0.2f, f33);
        long uptimeMillis = SystemClock.uptimeMillis();
        float e5 = this.N.e(this.T >= 0);
        long uptimeMillis2 = SystemClock.uptimeMillis();
        long j3 = this.L0;
        if (j3 == 0) {
            this.L0 = uptimeMillis2;
            j3 = uptimeMillis2;
        }
        long min3 = Math.min(20L, uptimeMillis2 - j3) + this.K0;
        this.K0 = min3;
        this.L0 = uptimeMillis2;
        if (this.I0 == 0) {
            this.I0 = min3 + 1;
        }
        long j4 = this.J0;
        if (j4 == 0) {
            j4 = min3 + 1;
            this.J0 = j4;
        }
        boolean z6 = this.H;
        sn snVar3 = this.J;
        if (!z6 || this.O0) {
            z = true;
        } else {
            float z7 = zt6.z(min3 - j4, 170.0f, 1.0f, 0.0f);
            z = true;
            snVar3.f(true, z7 < 0.5f ? mob.C(z7, 4.0f, z7, z7) : 1.0f - (((float) Math.pow((z7 * (-2.0f)) + 2.0f, 3.0d)) / 2.0f));
        }
        boolean z8 = this.O0;
        sn snVar4 = this.P0;
        float e6 = z8 ? (1.0f - snVar4.e(z)) * snVar3.c : snVar3.e(this.H);
        boolean z9 = this.U;
        float f34 = e6 * ((z9 && this.H) ? 1.0f : e4);
        RectF rectF = this.r;
        int[] iArr = this.r0;
        float[] fArr = this.x;
        if ((f34 > 0.0f || (z9 && this.H)) && a(this.b, fArr)) {
            float f35 = fArr[0];
            float f36 = fArr[1];
            f = 255.0f;
            f2 = 0.0f;
            rectF.set(f35 - nm.M(22.0f), f36 - nm.M(22.0f), nm.M(22.0f) + f35, nm.M(22.0f) + f36);
            boolean z10 = this.O0;
            float f37 = z10 ? snVar4.c : 0.0f;
            if (z10) {
                f35 = fArr[0];
                f36 = fArr[1];
                f4 = f37 * 30.0f;
                f3 = 1.0f;
                V1 = nm.V1(1.0f, 0.6f, f37);
            } else {
                f3 = 1.0f;
                if (this.U && this.H) {
                    f35 = nm.V1(this.V, f35, f34);
                    f36 = nm.V1(this.W, f36, f34);
                    float f38 = f34 / 0.55f;
                    float min4 = 1.0f - Math.min(1.0f, f38);
                    if (min4 > 0.0f) {
                        Paint paint = this.a0;
                        paint.setAlpha((int) (min4 * 255.0f));
                        canvas.drawCircle(f35, f36, nm.V1(1.0f, 0.35f, Math.min(1.0f, f38)) * nm.O(5.0f), paint);
                    }
                    f4 = (-90.0f) * (1.0f - f34);
                    V1 = nm.V1(0.35f, 1.0f, f34);
                } else {
                    V1 = nm.V1(0.5f, 1.0f, i63.k.getInterpolation(f34));
                    f4 = 0.0f;
                }
            }
            float f39 = V1 * (this.T == 0 ? f3 - (0.12f * e5) : 1.0f);
            Paint paint2 = this.d;
            int color = paint2.getColor();
            if (this.Y0 != null) {
                getLocationInWindow(iArr);
                f5 = e5;
                f6 = f34;
                int a = ((gq3) this.Y0).a(iArr[0] + f35, iArr[1] + f36);
                if (a != 0) {
                    paint2.setColor(b(a));
                }
            } else {
                f5 = e5;
                f6 = f34;
            }
            paint2.setAlpha((int) (paint2.getAlpha() * (this.O0 ? 1.0f - f37 : Math.min(1.0f, f6 * 1.6f))));
            float O = nm.O(6.2f) * f39;
            canvas.save();
            if (this.c0 == null) {
                try {
                    ic9 ic9Var2 = new ic9(R.raw.chat_audio_record_delete_outline, nm.M(28.0f), nm.M(28.0f), false, null);
                    this.c0 = ic9Var2;
                    ic9Var2.F(true);
                    this.c0.N(this);
                    this.c0.J(0, false, false);
                    this.d0 = 0;
                } catch (Throwable unused) {
                    ic9Var = null;
                }
            }
            ic9Var = this.c0;
            if (ic9Var != null) {
                canvas.rotate(f4 * 0.25f, f35, f36);
                canvas.scale(f39, f39, f35, f36);
                if (this.d0 != paint2.getColor()) {
                    this.d0 = paint2.getColor();
                    ic9Var.setColorFilter(new PorterDuffColorFilter(this.d0 | (-16777216), PorterDuff.Mode.SRC_IN));
                }
                int M = nm.M(14.0f);
                int i6 = (int) f35;
                int i7 = (int) f36;
                ic9Var.setBounds(i6 - M, i7 - M, i6 + M, i7 + M);
                ic9Var.setAlpha(paint2.getAlpha());
                ic9Var.draw(canvas);
            } else {
                canvas.rotate(f4, f35, f36);
                this.b0.rewind();
                float f40 = f35 - O;
                float f41 = f36 - O;
                this.b0.moveTo(f40, f41);
                float f42 = f35 + O;
                float f43 = f36 + O;
                this.b0.lineTo(f42, f43);
                this.b0.moveTo(f40, f43);
                this.b0.lineTo(f42, f41);
                canvas.drawPath(this.b0, paint2);
            }
            canvas.restore();
            paint2.setColor(color);
        } else {
            f5 = e5;
            f2 = 0.0f;
            f = 255.0f;
            rectF.setEmpty();
        }
        d(canvas);
        if (a(this.c, fArr)) {
            float width = (((this.c.getWidth() / 2.0f) + fArr[0]) - nm.O(3.0f)) - nm.O(19.0f);
            float height = (((this.c.getHeight() / 2.0f) + fArr[1]) - nm.O(3.0f)) - nm.O(19.0f);
            float O2 = nm.O(19.0f);
            pq3 pq3Var = this.g1;
            float[] fArr2 = this.C0;
            if (pq3Var != null) {
                ChatActivityEnterView chatActivityEnterView = ((nq3) ((zd3) pq3Var).b).f.a;
                chatActivityEnterView.K1 = SystemClock.uptimeMillis() + 1500;
                if (chatActivityEnterView.L0(fArr2)) {
                    z2 = true;
                    if (z2) {
                        z3 = false;
                        i = 0;
                        i2 = 0;
                    } else {
                        getLocationInWindow(iArr);
                        z3 = false;
                        float f44 = fArr2[0];
                        int i8 = iArr[0];
                        float f45 = fArr2[1];
                        int i9 = iArr[1];
                        float f46 = fArr2[2];
                        i = ((int) fArr2[3]) - i8;
                        i2 = ((int) fArr2[4]) - i9;
                        width = f44 - i8;
                        height = f45 - i9;
                        O2 = f46;
                    }
                    float e7 = this.K.e(this.O != 0 ? true : z3);
                    float e8 = this.L.e(this.O != 1 ? true : z3);
                    j = this.e1;
                    sn snVar5 = this.M;
                    int i10 = i;
                    snVar = this.R0;
                    int i11 = i2;
                    sn snVar6 = this.Q0;
                    if (j != 0) {
                        f7 = O2;
                        f8 = width;
                        interpolation = -1.0f;
                        f9 = f2;
                    } else {
                        f7 = O2;
                        float f47 = f2;
                        float z11 = zt6.z(uptimeMillis - j, this.f1, 1.0f, f47);
                        if (z11 >= 1.0f) {
                            f8 = width;
                            this.e1 = 0L;
                            this.O = 2;
                            this.o1 = true;
                            snVar6.f(true, 1.0f);
                            f9 = 0.0f;
                            snVar.f(true, 0.0f);
                            snVar5.f(true, 1.0f);
                            interpolation = 1.0f;
                        } else {
                            f8 = width;
                            f9 = f47;
                            interpolation = i63.j.getInterpolation(z11);
                        }
                    }
                    float e9 = interpolation < f9 ? interpolation : snVar5.e(this.O == 2 ? true : z3);
                    float interpolation2 = i63.k.getInterpolation(Math.min(1.0f, e4));
                    if (!this.D0 || this.O0) {
                        f10 = 1.0f;
                        f11 = 1.0f;
                    } else {
                        f10 = 1.0f;
                        f11 = nm.V1(0.7f, 1.0f, interpolation2);
                    }
                    float f48 = f11 * (this.T != 2 ? f10 - (0.08f * f5) : f10);
                    float f49 = f7 * f48;
                    boolean z12 = z2;
                    cos = !this.D0 ? (float) (0.5d - (Math.cos(zt6.z(this.K0 - this.I0, 340.0f, 1.0f, 0.0f) * 3.141592653589793d) * 0.5d)) : 1.0f;
                    this.p1 = f8;
                    this.q1 = height;
                    if (cos >= 1.0f) {
                        float V12 = nm.V1(this.E0, f8, cos);
                        height = nm.V1(this.F0, height, cos);
                        f49 = nm.V1(this.G0, f49, cos);
                        f12 = V12;
                    } else {
                        f12 = f8;
                    }
                    float f50 = f49;
                    f13 = height;
                    f14 = interpolation;
                    f15 = e9;
                    this.s.set(f12 - nm.M(24.0f), f13 - nm.M(24.0f), nm.M(24.0f) + f12, nm.M(24.0f) + f13);
                    min = (!this.D0 || this.O0) ? !this.y ? 1.0f : e4 : Math.min(1.0f, e4 * 1.6f);
                    e = !this.O0 ? snVar4.e(true) : 0.0f;
                    float f51 = this.R;
                    z4 = sh4.z(0.0f, f51, 0.25f, f51);
                    this.R = z4;
                    if (z4 <= 0.01f) {
                        f16 = e7;
                        float O3 = (nm.O(0.3f) * ((float) Math.sin(uptimeMillis / 240.0d))) + (nm.O(1.8f) * this.R) + nm.O(0.8f) + f50;
                        j2 = uptimeMillis;
                        int A = (int) mob.A(this.R, 0.3f, 0.22f, min * f);
                        Paint paint3 = this.f;
                        paint3.setAlpha(A);
                        canvas.drawCircle(f12, f13, O3, paint3);
                    } else {
                        j2 = uptimeMillis;
                        f16 = e7;
                    }
                    if (this.O0 || min >= 1.0f) {
                        snVar2 = snVar;
                        f17 = min;
                        f18 = 2.0f;
                        f19 = f12;
                        f20 = f13;
                        f21 = f17;
                        i3 = -1;
                    } else {
                        int i12 = (int) (min * f);
                        snVar2 = snVar;
                        f17 = min;
                        f19 = f12;
                        f20 = f13;
                        f18 = 2.0f;
                        i3 = canvas.saveLayerAlpha((f12 - f50) - nm.M(2.0f), (f13 - f50) - nm.M(2.0f), f12 + f50 + nm.M(2.0f), f13 + f50 + nm.M(2.0f), i12);
                        f21 = 1.0f;
                    }
                    Paint paint4 = this.e;
                    int alpha = paint4.getAlpha();
                    int color2 = paint4.getColor();
                    if (cos < 1.0f) {
                        paint4.setColor(so2.f(cos, this.H0, color2));
                    }
                    paint4.setAlpha((int) (alpha * f21));
                    canvas.drawCircle(f19, f20, f50, paint4);
                    paint4.setColor(color2);
                    paint4.setAlpha(alpha);
                    float f52 = f21 * cos;
                    if (interpolation < f9) {
                        e2 = 1.0f - f14;
                    } else if (this.O0) {
                        e2 = 1.0f - e;
                    } else {
                        e2 = 1.0f - snVar6.e((this.O == 2 && this.o1) ? true : z3);
                    }
                    f22 = f52 * e2;
                    if (f22 > 0.01f || this.t0 == 0) {
                        f23 = f21;
                        f24 = e;
                        f25 = f18;
                        f26 = 0.62f;
                    } else {
                        boolean z13 = this.s0;
                        Paint paint5 = this.i0;
                        if (z13) {
                            f26 = 0.62f;
                            LinearGradient linearGradient = this.v0;
                            f25 = f18;
                            Paint paint6 = this.y0;
                            f27 = 0.4f;
                            Paint paint7 = this.z0;
                            if (linearGradient == null || this.B0 != z13) {
                                this.B0 = z13;
                                f23 = f21;
                                LinearGradient linearGradient2 = new LinearGradient(-1.0f, 0.0f, 1.0f, 0.0f, new int[]{this.u0, z13 ? rq3.e(-13649665) : -15363400, this.t0}, (float[]) null, Shader.TileMode.MIRROR);
                                this.v0 = linearGradient2;
                                paint5.setShader(linearGradient2);
                                f32 = f22;
                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{788529151, 536870911, 234881023, 16777215}, new float[]{0.0f, 0.35f, 0.7f, 1.0f}, tileMode);
                                this.w0 = radialGradient;
                                paint6.setShader(radialGradient);
                                LinearGradient linearGradient3 = new LinearGradient(0.0f, -1.0f, 0.0f, 1.0f, new int[]{1090519039, 184549375, 352321535}, new float[]{0.0f, 0.6f, 1.0f}, tileMode);
                                this.x0 = linearGradient3;
                                paint7.setShader(linearGradient3);
                                paint7.setStyle(Paint.Style.STROKE);
                            } else {
                                f23 = f21;
                                f32 = f22;
                            }
                            float f53 = (j2 % 5000) / 5000.0f;
                            Matrix matrix = this.A0;
                            matrix.setTranslate(f53 * 4.0f, 0.0f);
                            float f54 = 2.6f * f50;
                            matrix.postScale(f54, f54);
                            matrix.postRotate(35.0f);
                            matrix.postTranslate(f19, f20);
                            this.v0.setLocalMatrix(matrix);
                            int i13 = (int) (f32 * f);
                            paint5.setAlpha(i13);
                            canvas.drawCircle(f19, f20, f50, paint5);
                            f24 = e;
                            float sin = 0.06f * f50 * ((float) Math.sin(f53 * 3.141592653589793d * 2.0d));
                            float f55 = f50 * 0.62f;
                            matrix.setScale(1.35f * f50, f55);
                            matrix.postTranslate(f19 + sin, f20 - f55);
                            this.w0.setLocalMatrix(matrix);
                            paint6.setAlpha(i13);
                            canvas.drawCircle(f19, f20, f50, paint6);
                            matrix.setScale(f50, f50);
                            matrix.postTranslate(f19, f20);
                            this.x0.setLocalMatrix(matrix);
                            paint7.setStrokeWidth(Math.max(1.0f, nm.O(0.8f)));
                            paint7.setAlpha(i13);
                            canvas.drawCircle(f19, f20, f50 - nm.O(0.4f), paint7);
                            if (cos < 1.0f && this.M0 != null) {
                                float f56 = cos / 0.5f;
                                min2 = 1.0f - Math.min(1.0f, f56);
                                if (min2 <= 0.0f) {
                                    int intrinsicWidth = this.M0.getIntrinsicWidth();
                                    int intrinsicHeight = this.M0.getIntrinsicHeight();
                                    float V13 = nm.V1(1.0f, 0.6f, Math.min(1.0f, f56));
                                    canvas.save();
                                    canvas.scale(V13, V13, f19, f20);
                                    int i14 = (int) (f19 - (intrinsicWidth / f25));
                                    int i15 = (int) (f20 - (intrinsicHeight / f25));
                                    this.M0.setBounds(i14, i15, intrinsicWidth + i14, intrinsicHeight + i15);
                                    this.M0.setAlpha((int) (min2 * f));
                                    this.M0.draw(canvas);
                                    canvas.restore();
                                } else {
                                    f28 = 1.0f;
                                    float C = cos < f28 ? 1.0f : eu2.C(cos, f27, 0.6f, 0.0f);
                                    if (this.O0) {
                                        view = null;
                                    } else {
                                        ?? r2 = this.c;
                                        if (nu8.B(r2)) {
                                            for (?? r32 = z3; r32 < r2.getChildCount(); r32++) {
                                                View childAt = r2.getChildAt(r32);
                                                if ((childAt instanceof n02) && childAt.getWidth() > 0) {
                                                    view2 = childAt;
                                                    break;
                                                }
                                            }
                                        }
                                        view2 = null;
                                        view = view2;
                                    }
                                    z5 = this.O0;
                                    if (z5 || view == null || f24 <= 0.0f) {
                                        f29 = f24;
                                        if (z5 && (drawable = this.M0) != null && f29 > 0.0f) {
                                            int intrinsicWidth2 = drawable.getIntrinsicWidth();
                                            int intrinsicHeight2 = this.M0.getIntrinsicHeight();
                                            float V14 = nm.V1(0.6f, 1.0f, f29);
                                            canvas.save();
                                            canvas.scale(V14, V14, f19, f20);
                                            int i16 = (int) (f19 - (intrinsicWidth2 / 2.0f));
                                            int i17 = (int) (f20 - (intrinsicHeight2 / 2.0f));
                                            this.M0.setBounds(i16, i17, intrinsicWidth2 + i16, intrinsicHeight2 + i17);
                                            this.M0.setAlpha((int) (f29 * f * f23));
                                            this.M0.draw(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        view.getLocationInWindow(this.N0);
                                        getLocationInWindow(iArr);
                                        f29 = f24;
                                        float V15 = nm.V1(0.6f, 1.0f, f29);
                                        int saveLayerAlpha = canvas.saveLayerAlpha(f19 - f50, f20 - f50, f19 + f50, f20 + f50, (int) (f29 * f * f23));
                                        canvas.scale(V15, V15, f19, f20);
                                        y69.m(view.getHeight(), f25, f20, f19 - (view.getWidth() / f25), canvas);
                                        view.draw(canvas);
                                        canvas.restoreToCount(saveLayerAlpha);
                                    }
                                    if (i3 >= 0) {
                                        canvas.restoreToCount(i3);
                                    }
                                    if (f16 <= 0.0f || e8 > 0.0f) {
                                        float max = e8 / Math.max(0.001f, f16 + e8);
                                        r3 = z3;
                                        while (r3 < 3) {
                                            double d = j2;
                                            double d2 = (double) r3;
                                            int i18 = r3;
                                            float sin2 = (((float) Math.sin((d / 260.0d) + d2)) * 0.05f) + oq1.g((float) Math.sin((1.9d * d2) + (d / ((r3 * 37) + 150.0d))), 0.18f, f26, this.P, 0.28f);
                                            float[] fArr3 = this.S;
                                            fArr3[i18] = sh4.z(Math.max(0.2f, Math.min(1.0f, sin2)), fArr3[i18], 0.3f, fArr3[i18]);
                                            float max2 = (((float) Math.max(0.0d, Math.sin((d / 200.0d) - (0.9d * d2)))) * 0.45f) + 0.55f;
                                            float O4 = nm.O(3.2f) * f48;
                                            float V16 = nm.V1((nm.O(10.0f) * fArr3[i18]) + nm.O(6.5f), nm.O(4.2f), max) * f48;
                                            float V17 = (nm.V1(nm.O(6.0f), nm.O(6.5f), max) * (i18 - 1) * f48) + f19;
                                            float f57 = O4 / 2.0f;
                                            float f58 = V16 / 2.0f;
                                            RectF rectF2 = this.w;
                                            rectF2.set(V17 - f57, f20 - f58, V17 + f57, f58 + f20);
                                            float f59 = f16;
                                            int V18 = (int) (nm.V1(1.0f, max2, max) * Math.max(f59, e8) * (1.0f - f29) * f17 * f * C);
                                            Paint paint8 = this.h;
                                            paint8.setAlpha(V18);
                                            canvas.drawRoundRect(rectF2, f57, f57, paint8);
                                            f16 = f59;
                                            r3 = i18 + 1;
                                            f26 = 0.62f;
                                        }
                                    }
                                    e3 = interpolation < f9 ? 1.0f - f14 : snVar2.e(this.O == 3 ? true : z3);
                                    if (e3 > 0.01f) {
                                        Paint.Style style = Paint.Style.STROKE;
                                        Paint paint9 = this.S0;
                                        paint9.setStyle(style);
                                        paint9.setStrokeCap(Paint.Cap.ROUND);
                                        paint9.setStrokeWidth(nm.O(2.0f));
                                        paint9.setColor(-1);
                                        paint9.setAlpha((int) (e3 * f * f17));
                                        float V19 = nm.V1(0.7f, 1.0f, e3) * nm.O(8.5f);
                                        this.T0.set(f19 - V19, f20 - V19, f19 + V19, V19 + f20);
                                        long j5 = j2 - this.U0;
                                        float f60 = ((j5 % 1400) / 1400.0f) * 2.0f;
                                        float min5 = Math.min(1.0f, f60);
                                        float B = mob.B(min5, 2.0f, 3.0f, min5 * min5);
                                        float max3 = Math.max(0.0f, f60 - 1.0f);
                                        float f61 = ((j5 / 1400) % 18) * 220.0f;
                                        float B2 = (mob.B(max3, 2.0f, 3.0f, max3 * max3) * 220.0f) + f61;
                                        canvas.drawArc(this.T0, (((((j5 % 6000) / 6000.0f) * 360.0f) * 5.0f) + B2) % 360.0f, (((B * 220.0f) + f61) + 30.0f) - B2, false, paint9);
                                    }
                                    if (f15 > 0.0f) {
                                        Drawable drawable2 = this.n;
                                        int intrinsicWidth3 = drawable2.getIntrinsicWidth();
                                        int intrinsicHeight3 = drawable2.getIntrinsicHeight();
                                        if (z12) {
                                            i5 = i10;
                                            i4 = i11;
                                        } else {
                                            i4 = (int) (f20 - (intrinsicHeight3 / 2.0f));
                                            i5 = (int) (f19 - (intrinsicWidth3 / 2.0f));
                                        }
                                        drawable2.setBounds(i5, i4, i5 + intrinsicWidth3, i4 + intrinsicHeight3);
                                        if (this.O0) {
                                            f30 = 1.0f;
                                            f31 = 1.0f - f29;
                                        } else {
                                            f30 = 1.0f;
                                            f31 = 1.0f;
                                        }
                                        float V110 = nm.V1(0.6f, f30, f15 * f31) * f48;
                                        canvas.save();
                                        if (V110 != f30) {
                                            canvas.scale(V110, V110, (intrinsicWidth3 / 2.0f) + i5, (intrinsicHeight3 / 2.0f) + i4);
                                        }
                                        drawable2.setAlpha((int) mob.C(f15, f, f31, f17));
                                        drawable2.draw(canvas);
                                        canvas.restore();
                                    }
                                }
                            }
                            f28 = 1.0f;
                            if (cos < f28) {
                            }
                            if (this.O0) {
                            }
                            z5 = this.O0;
                            if (z5) {
                            }
                            f29 = f24;
                            if (z5) {
                                int intrinsicWidth22 = drawable.getIntrinsicWidth();
                                int intrinsicHeight22 = this.M0.getIntrinsicHeight();
                                float V142 = nm.V1(0.6f, 1.0f, f29);
                                canvas.save();
                                canvas.scale(V142, V142, f19, f20);
                                int i162 = (int) (f19 - (intrinsicWidth22 / 2.0f));
                                int i172 = (int) (f20 - (intrinsicHeight22 / 2.0f));
                                this.M0.setBounds(i162, i172, intrinsicWidth22 + i162, intrinsicHeight22 + i172);
                                this.M0.setAlpha((int) (f29 * f * f23));
                                this.M0.draw(canvas);
                                canvas.restore();
                            }
                            if (i3 >= 0) {
                            }
                            if (f16 <= 0.0f) {
                            }
                            float max4 = e8 / Math.max(0.001f, f16 + e8);
                            r3 = z3;
                            while (r3 < 3) {
                            }
                            if (interpolation < f9) {
                            }
                            if (e3 > 0.01f) {
                            }
                            if (f15 > 0.0f) {
                            }
                        } else {
                            f26 = 0.62f;
                            paint5.setShader(null);
                            int i19 = this.h1;
                            if (i19 == 0) {
                                i19 = -12939546;
                            }
                            paint5.setColor(i19);
                            paint5.setAlpha((int) (f22 * f));
                            canvas.drawCircle(f19, f20, f50, paint5);
                            this.v0 = null;
                            f23 = f21;
                            f24 = e;
                            f25 = f18;
                        }
                    }
                    f27 = 0.4f;
                    if (cos < 1.0f) {
                        float f562 = cos / 0.5f;
                        min2 = 1.0f - Math.min(1.0f, f562);
                        if (min2 <= 0.0f) {
                        }
                    }
                    f28 = 1.0f;
                    if (cos < f28) {
                    }
                    if (this.O0) {
                    }
                    z5 = this.O0;
                    if (z5) {
                    }
                    f29 = f24;
                    if (z5) {
                    }
                    if (i3 >= 0) {
                    }
                    if (f16 <= 0.0f) {
                    }
                    float max42 = e8 / Math.max(0.001f, f16 + e8);
                    r3 = z3;
                    while (r3 < 3) {
                    }
                    if (interpolation < f9) {
                    }
                    if (e3 > 0.01f) {
                    }
                    if (f15 > 0.0f) {
                    }
                }
            }
            z2 = false;
            if (z2) {
            }
            float e72 = this.K.e(this.O != 0 ? true : z3);
            float e82 = this.L.e(this.O != 1 ? true : z3);
            j = this.e1;
            sn snVar52 = this.M;
            int i102 = i;
            snVar = this.R0;
            int i112 = i2;
            sn snVar62 = this.Q0;
            if (j != 0) {
            }
            if (interpolation < f9) {
            }
            float interpolation22 = i63.k.getInterpolation(Math.min(1.0f, e4));
            if (this.D0) {
            }
            f10 = 1.0f;
            f11 = 1.0f;
            float f482 = f11 * (this.T != 2 ? f10 - (0.08f * f5) : f10);
            float f492 = f7 * f482;
            boolean z122 = z2;
            if (!this.D0) {
            }
            this.p1 = f8;
            this.q1 = height;
            if (cos >= 1.0f) {
            }
            float f502 = f492;
            f13 = height;
            f14 = interpolation;
            f15 = e9;
            this.s.set(f12 - nm.M(24.0f), f13 - nm.M(24.0f), nm.M(24.0f) + f12, nm.M(24.0f) + f13);
            if (this.D0) {
            }
            if (!this.O0) {
            }
            float f512 = this.R;
            z4 = sh4.z(0.0f, f512, 0.25f, f512);
            this.R = z4;
            if (z4 <= 0.01f) {
            }
            if (this.O0) {
            }
            snVar2 = snVar;
            f17 = min;
            f18 = 2.0f;
            f19 = f12;
            f20 = f13;
            f21 = f17;
            i3 = -1;
            Paint paint42 = this.e;
            int alpha2 = paint42.getAlpha();
            int color22 = paint42.getColor();
            if (cos < 1.0f) {
            }
            paint42.setAlpha((int) (alpha2 * f21));
            canvas.drawCircle(f19, f20, f502, paint42);
            paint42.setColor(color22);
            paint42.setAlpha(alpha2);
            float f522 = f21 * cos;
            if (interpolation < f9) {
            }
            f22 = f522 * e2;
            if (f22 > 0.01f) {
            }
            f23 = f21;
            f24 = e;
            f25 = f18;
            f26 = 0.62f;
            f27 = 0.4f;
            if (cos < 1.0f) {
            }
            f28 = 1.0f;
            if (cos < f28) {
            }
            if (this.O0) {
            }
            z5 = this.O0;
            if (z5) {
            }
            f29 = f24;
            if (z5) {
            }
            if (i3 >= 0) {
            }
            if (f16 <= 0.0f) {
            }
            float max422 = e82 / Math.max(0.001f, f16 + e82);
            r3 = z3;
            while (r3 < 3) {
            }
            if (interpolation < f9) {
            }
            if (e3 > 0.01f) {
            }
            if (f15 > 0.0f) {
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.y) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.T = f(motionEvent.getX(), motionEvent.getY());
            invalidate();
            if (this.T < 0) {
                return false;
            }
        } else if (actionMasked == 1) {
            int f = f(motionEvent.getX(), motionEvent.getY());
            int i = this.T;
            this.T = -1;
            invalidate();
            if (i >= 0 && i == f) {
                try {
                    performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                nq3 nq3Var = this.a;
                if (i == 0) {
                    nq3Var.u();
                } else if (i == 1) {
                    nq3Var.v();
                } else {
                    e eVar = nq3Var.f;
                    byte b = nq3Var.r;
                    if (b == 1) {
                        Editable text = eVar.a.I0.getText();
                        if (nq3Var.s.getRightMode() == 2 || (text != null && ((nq3Var.y() > 0 || nq3Var.R > 0) && text.toString().trim().length() > 0))) {
                            nq3Var.E();
                        }
                    } else if (b == 3) {
                        eVar.a.K1();
                    }
                }
            }
        } else {
            if (actionMasked == 3) {
                this.T = -1;
                invalidate();
            }
            if (this.T < 0) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0 && getVisibility() == 0) {
            h();
        }
    }

    public void setBorderColorSource(oq3 oq3Var) {
        this.Y0 = oq3Var;
    }

    public void setBubbleProvider(pq3 pq3Var) {
        this.g1 = pq3Var;
    }

    public void setCancelShown(boolean z) {
        this.H = z;
        if (!z) {
            this.U = false;
        }
        invalidate();
    }

    public void setDayIconBase(int i) {
        this.k1 = (-16777216) | i;
        this.l1 = i;
    }

    public void setHandOff(boolean z) {
        this.o1 = z;
        invalidate();
    }

    public void setLevel(float f) {
        this.Q = f;
    }

    public void setRightMode(int i) {
        if (this.O == i) {
            return;
        }
        this.O = i;
        invalidate();
    }

    public void setSendIconColor(int i) {
        this.n.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
    }

    public void setShown(boolean z) {
        if (this.y == z && this.H == z) {
            return;
        }
        this.y = z;
        this.H = z;
        if (z) {
            setVisibility(0);
            h();
            this.J.f(true, 0.0f);
            this.O0 = false;
            this.o1 = false;
            this.P0.f(true, 0.0f);
            this.J0 = 0L;
            this.I.f(true, this.D0 ? 1.0f : 0.0f);
            this.O = 0;
            this.K.f(true, 1.0f);
            this.L.f(true, 0.0f);
            this.M.f(true, 0.0f);
        }
        invalidate();
    }

    public void setStopGlass(in0 in0Var) {
        this.Z0 = in0Var;
        if (in0Var != null) {
            in0Var.s(0.0f);
            in0Var.a0 = 0.0f;
        }
    }

    public void setStopIsland(boolean z) {
        if (this.o0 == z) {
            return;
        }
        this.o0 = z;
        sn snVar = this.j0;
        if (z) {
            snVar.f(true, 0.0f);
            this.k0.f(true, 0.0f);
        } else {
            float f = snVar.c;
            this.l0 = f;
            snVar.f(true, f);
        }
        invalidate();
    }
}
