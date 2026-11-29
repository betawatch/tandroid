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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class mvb extends View {
    public final Paint A0;
    public int A1;
    public final Paint B0;
    public final Paint C0;
    public final Paint D0;
    private final Path E;
    public final Paint E0;
    public boolean F;
    public final TextPaint F0;
    public String G;
    public final RectF G0;
    public boolean H;
    private final Path H0;
    public long I;
    public final Paint I0;
    public long J;
    public final lvb J0;
    public float K;
    public final Paint K0;
    public float L;
    public final Drawable L0;
    public float M;
    public final TextPaint M0;
    public kvb N;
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
    public final vx9 X0;
    public boolean Y0;
    public final pza Z0;
    public gvb a;
    public boolean a0;
    public long a1;
    public Runnable b;
    public fvb b0;
    public long b1;
    public int c;
    public int c0;
    public final mn c1;
    public Runnable d;
    public final mn d0;
    public long d1;
    public long e;
    public final mn e0;
    public kta e1;
    public long f;
    public final mn f0;
    public long f1;
    public final mn g0;
    public long g1;
    public hvb h;
    public final mn h0;
    public float h1;
    public final mn i0;
    public int i1;
    public final mn j0;
    public int j1;
    public boolean k0;
    public int k1;
    public final tm0 l0;
    public int l1;
    public final xm0 m0;
    public boolean m1;
    public int n;
    public final xm0 n0;
    public boolean n1;
    public final xm0 o0;
    public float o1;
    public final RectF p0;
    public boolean p1;
    private final Path q0;
    public VelocityTracker q1;
    public final ArrayList r;
    public final qnb r0;
    public boolean r1;
    public final ArrayList s;
    public final Drawable s0;
    public boolean s1;
    public final lvb t0;
    public int t1;
    public final RectF u0;
    public final float[] u1;
    public final Paint v0;
    public int v1;
    public hvb w;
    private final Path w0;
    public int w1;
    public final Paint x;
    private final Path x0;
    public int x1;
    private final Path y;
    public final RectF y0;
    public int y1;
    private final Path z0;
    public int z1;

    public mvb(Context context, ViewGroup viewGroup, feb febVar, wqb wqbVar, tm0 tm0Var) {
        super(context);
        this.n = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new Paint(3);
        this.y = new Path();
        this.E = new Path();
        this.c0 = 1;
        r53 r53Var = r53.h;
        this.d0 = new mn(this, 0L, 360L, r53Var);
        this.e0 = new mn(360L, this, r53Var);
        this.f0 = new mn(this, 0L, 360L, r53Var);
        this.g0 = new mn(360L, this, r53Var);
        this.h0 = new mn(this, 0L, 360L, r53Var);
        this.i0 = new mn(this, 0L, 360L, r53Var);
        this.j0 = new mn(this, 0L, 320L, r53Var);
        this.k0 = true;
        this.p0 = new RectF();
        this.q0 = new Path();
        this.t0 = new lvb();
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
        this.J0 = new lvb();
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
        this.X0 = new vx9(getContext(), null);
        this.a1 = -1L;
        this.b1 = -1L;
        this.c1 = new mn(0.0f, this, 0L, 340L, r53Var);
        this.d1 = -1L;
        this.i1 = -1;
        this.j1 = -1;
        this.k1 = -1;
        this.l1 = -1;
        this.o1 = 1.0f;
        this.r1 = true;
        this.s1 = false;
        this.u1 = new float[8];
        paint7.setColor(ConnectionsManager.DEFAULT_DATACENTER_ID);
        textPaint2.setTextSize(hm.L(12.0f));
        textPaint2.setTypeface(hm.o());
        textPaint2.setColor(-1);
        textPaint3.setTextSize(hm.L(12.0f));
        textPaint3.setColor(-1);
        paint6.setColor(1090519039);
        paint8.setShader(linearGradient);
        paint8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        paint.setShadowLayer(hm.L(1.0f), 0.0f, hm.L(1.0f), 436207616);
        textPaint.setTextSize(hm.L(12.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(hm.L(2.0f), 0.0f, hm.L(2.0f), TLObject.FLAG_30);
        textPaint.setTypeface(hm.o());
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint3.setColor(-16777216);
        paint5.setColor(-1);
        paint4.setColor(637534208);
        this.r0 = new qnb(nd6.M0(2131744078, null), 12.0f, hm.o());
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.timeline).mutate();
        this.s0 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.filled_widget_music).mutate();
        this.L0 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.l0 = tm0Var;
        this.m0 = new xm0(tm0Var, this, 0, false);
        this.n0 = new xm0(tm0Var, this, 3, false);
        this.o0 = new xm0(tm0Var, this, 4, false);
        this.Z0 = new pza(this, viewGroup, wqbVar, tm0Var, febVar, (byte) 6);
    }

    private float getAudioHeight() {
        return hm.U1(this.g0.d(this.Q), hm.L(28.0f), hm.L(38.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getBaseDuration() {
        hvb hvbVar = this.h;
        if (hvbVar != null) {
            return Math.max(1L, hvbVar.e);
        }
        hvb hvbVar2 = this.w;
        return hvbVar2 != null ? Math.max(1L, hvbVar2.e) : this.F ? Math.max(1L, this.I) : Math.max(1L, this.S);
    }

    private float getCollageHeight() {
        ArrayList arrayList = this.s;
        if (arrayList.isEmpty()) {
            return 0.0f;
        }
        float f = 0.0f;
        for (int i = 0; i < arrayList.size(); i++) {
            if (f > 0.0f) {
                f += hm.L(4.0f);
            }
            f += hm.U1(((hvb) arrayList.get(i)).k.c, hm.L(28.0f), hm.L(38.0f));
        }
        return f;
    }

    private float getRoundHeight() {
        if (this.F) {
            return hm.U1(this.e0.d(this.H), hm.L(28.0f), hm.L(38.0f));
        }
        return 0.0f;
    }

    private float getVideoHeight() {
        if (this.h == null) {
            return 0.0f;
        }
        return hm.U1(r2.k.c, hm.L(28.0f), hm.L(38.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x013c A[LOOP:0: B:38:0x013c->B:42:0x01e9, LOOP_START, PHI: r5
      0x013c: PHI (r5v34 int) = (r5v7 int), (r5v35 int) binds: [B:37:0x013a, B:42:0x01e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03c2 A[PHI: r21
      0x03c2: PHI (r21v2 int) = (r21v1 int), (r21v1 int), (r21v3 int) binds: [B:89:0x0236, B:91:0x0240, B:77:0x03c0] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(MotionEvent motionEvent) {
        boolean z;
        int i;
        hvb hvbVar;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = Utilities.k(this.e, getBaseDuration(), 0L);
        hvb hvbVar2 = this.w;
        float f = min;
        float f2 = (this.v1 * (((k + (hvbVar2 != null ? (hvbVar2.g * hvbVar2.e) + hvbVar2.f : this.h == null ? this.R : 0L)) - this.f) / f)) + this.z1 + this.y1;
        if (!this.Y0 && x >= f2 - hm.L(12.0f) && x <= f2 + hm.L(12.0f)) {
            return 0;
        }
        boolean z2 = this.h != null && y > (((float) (this.x1 - this.A1)) - getVideoHeight()) - ((float) hm.L(2.0f));
        ArrayList arrayList = this.s;
        boolean z3 = !arrayList.isEmpty() && y > ((((((float) (this.x1 - this.A1)) - getVideoHeight()) - ((float) hm.L(4.0f))) - getCollageHeight()) - ((float) hm.L(4.0f))) - ((float) hm.L(2.0f)) && y < (((float) (this.x1 - this.A1)) - getVideoHeight()) - ((float) hm.L(2.0f));
        if (this.F) {
            if (y > (((((((this.x1 - this.A1) - getVideoHeight()) - hm.L(4.0f)) - getCollageHeight()) - hm.L(arrayList.isEmpty() ? 0.0f : 4.0f)) - getRoundHeight()) - hm.L(4.0f)) - hm.L(2.0f)) {
                if (y < ((((this.x1 - this.A1) - getVideoHeight()) - hm.L(2.0f)) - getCollageHeight()) - hm.L(arrayList.isEmpty() ? 0.0f : 4.0f)) {
                    z = true;
                    if (z3) {
                        i = 1;
                        if (z2) {
                            float f3 = this.z1 + this.y1;
                            hvb hvbVar3 = this.h;
                            float f4 = hvbVar3.g;
                            float f5 = hvbVar3.e;
                            float f6 = this.f;
                            float f7 = this.v1;
                            float f8 = ((((f4 * f5) - f6) / f) * f7) + f3;
                            float f9 = ((((hvbVar3.h * f5) - f6) / f) * f7) + f3;
                            if (this.Y0) {
                                if (getBaseDuration() < getMaxScrollDuration()) {
                                    return 4;
                                }
                                if (x < f8 - hm.L(15.0f) || x > f9 + hm.L(15.0f)) {
                                    return i;
                                }
                                return 4;
                            }
                            if (x >= f8 - hm.L(15.0f) && x <= hm.L(5.0f) + f8) {
                                return 2;
                            }
                            if (x >= f9 - hm.L(5.0f) && x <= hm.L(15.0f) + f9) {
                                return 3;
                            }
                            if (x >= f8 && x <= f9) {
                                hvb hvbVar4 = this.h;
                                if (hvbVar4.g > 0.01f || hvbVar4.h < 0.99f) {
                                    return 4;
                                }
                            }
                        } else if (z) {
                            float f10 = this.z1 + this.y1;
                            float f11 = this.J;
                            float f12 = this.K;
                            float f13 = this.I;
                            float f14 = this.f;
                            float f15 = this.v1;
                            float f16 = (((((f12 * f13) + f11) - f14) / f) * f15) + f10;
                            float f17 = (((((this.L * f13) + f11) - f14) / f) * f15) + f10;
                            if (this.H || this.h == null) {
                                if (x >= f16 - hm.L(15.0f) && x <= hm.L(5.0f) + f16) {
                                    return 10;
                                }
                                if (x >= f17 - hm.L(5.0f) && x <= hm.L(15.0f) + f17) {
                                    return 11;
                                }
                                if (x >= f16 && x <= f17) {
                                    return this.h == null ? 12 : 9;
                                }
                                float f18 = this.z1 + this.y1;
                                long j = this.J;
                                long j2 = this.f;
                                float f19 = this.v1;
                                float f20 = (((j - j2) / f) * f19) + f18;
                                f17 = b10.B((j + this.I) - j2, f, f19, f18);
                                f16 = f20;
                            }
                            if (x >= f16 && x <= f17) {
                                return 9;
                            }
                        } else if (this.O) {
                            float f21 = this.z1 + this.y1;
                            float f22 = this.R;
                            float f23 = this.T;
                            float f24 = this.S;
                            float f25 = this.f;
                            float f26 = this.v1;
                            float f27 = (((((f23 * f24) + f22) - f25) / f) * f26) + f21;
                            float f28 = (((((this.U * f24) + f22) - f25) / f) * f26) + f21;
                            if (this.Q || (this.h == null && !this.F)) {
                                if (x >= f27 - hm.L(15.0f) && x <= hm.L(5.0f) + f27) {
                                    return 6;
                                }
                                if (x >= f28 - hm.L(5.0f) && x <= hm.L(15.0f) + f28) {
                                    return 7;
                                }
                                if (x >= f27 && x <= f28) {
                                    return this.h == null ? 8 : 5;
                                }
                                float f29 = this.z1 + this.y1;
                                long j3 = this.R;
                                long j4 = this.f;
                                float f30 = this.v1;
                                float f31 = (((j3 - j4) / f) * f30) + f29;
                                f28 = b10.B((j3 + this.S) - j4, f, f30, f29);
                                f27 = f31;
                            }
                            if (x >= f27 && x <= f28) {
                                return 5;
                            }
                        }
                    } else {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            hvb hvbVar5 = (hvb) arrayList.get(i2);
                            RectF rectF = hm.P;
                            rectF.set(hvbVar5.j);
                            rectF.inset(-hm.L(2.0f), -hm.L(2.0f));
                            if (rectF.contains(x, y)) {
                                float f32 = this.z1 + this.y1;
                                float f33 = hvbVar5.f;
                                float f34 = this.v1;
                                float f35 = ((f33 / f) * f34) + f32;
                                float f36 = hvbVar5.g;
                                float f37 = hvbVar5.e;
                                float f38 = ((((f36 * f37) + f33) / f) * f34) + f32;
                                float f39 = ((((hvbVar5.h * f37) + f33) / f) * f34) + f32;
                                float B = b10.B(r6 + r11, f, f34, f32);
                                this.j1 = i2;
                                if (x >= f38 - hm.L(15.0f) && x <= hm.L(5.0f) + f38) {
                                    return 13;
                                }
                                if (x >= f39 - hm.L(5.0f) && x <= hm.L(15.0f) + f39) {
                                    return 14;
                                }
                                if (x < f38 || x > f39 || (hvbVar5.g <= 0.01f && hvbVar5.h >= 0.99f)) {
                                    return (x < f35 || x > B) ? -1 : 16;
                                }
                                return 15;
                            }
                        }
                        i = 1;
                    }
                    hvbVar = this.h;
                    if (hvbVar != null || hvbVar.e <= getMaxScrollDuration() || !z2) {
                        return -1;
                    }
                }
            }
        }
        z = false;
        if (z3) {
        }
        hvbVar = this.h;
        return hvbVar != null ? -1 : -1;
    }

    public final void c(float f, float f2, float f3, long j, Canvas canvas) {
        float f4;
        if (this.Y0) {
            return;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = Utilities.k(j, getBaseDuration(), 0L);
        hvb hvbVar = this.w;
        if (hvbVar != null) {
            f4 = (hvbVar.g * hvbVar.e) + hvbVar.f;
        } else {
            f4 = this.h == null ? this.R : 0L;
        }
        float f5 = (this.v1 * (((k + f4) - this.f) / min)) + this.z1 + this.y1;
        float f6 = (1.0f - f3) * (((f2 - f) / 2.0f) / 2.0f);
        float f7 = f + f6;
        float f8 = f2 - f6;
        Paint paint = this.D0;
        paint.setAlpha((int) (38.0f * f3));
        Paint paint2 = this.E0;
        paint2.setAlpha((int) (f3 * 255.0f));
        RectF rectF = hm.P;
        rectF.set(f5 - hm.N(1.5f), f7, hm.N(1.5f) + f5, f8);
        rectF.inset(-hm.N(0.66f), -hm.N(0.66f));
        canvas.drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), paint);
        rectF.set(f5 - hm.N(1.5f), f7, hm.N(1.5f) + f5, f8);
        canvas.drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), paint2);
    }

    @Override // android.view.View
    public final void computeScroll() {
        vx9 vx9Var = this.X0;
        if (!vx9Var.b()) {
            if (this.s1) {
                this.s1 = false;
                gvb gvbVar = this.a;
                if (gvbVar != null) {
                    gvbVar.v0(false);
                    return;
                }
                return;
            }
            return;
        }
        int i = vx9Var.j;
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        if (this.r1) {
            this.f = (long) Math.max(0.0f, (((i - this.z1) - this.y1) / this.v1) * min);
        } else {
            if (!this.Q) {
                vx9Var.a();
                return;
            }
            int i2 = this.z1;
            int i3 = this.y1;
            float f = this.v1;
            float f2 = min;
            h(((((i - i2) - i3) / f) * f2) - ((((this.t1 - i2) - i3) / f) * f2));
        }
        invalidate();
        this.t1 = i;
    }

    public final void d(Canvas canvas, Paint paint, float f, float f2, float f3, float f4, float f5) {
        if (f5 <= 0.0f) {
            return;
        }
        RectF rectF = hm.P;
        rectF.set(f3 - hm.L(10.0f), f, hm.L(10.0f) + f4, f2);
        canvas.saveLayerAlpha(0.0f, 0.0f, this.w1, this.x1, op7.d4, 31);
        int i = (int) (255.0f * f5);
        Paint paint2 = this.A0;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), paint2);
        rectF.inset(hm.L(this.Y0 ? 2.5f : 10.0f), hm.L(2.0f));
        boolean z = this.Y0;
        Paint paint3 = this.B0;
        if (z) {
            canvas.drawRoundRect(rectF, hm.L(3.0f), hm.L(3.0f), paint3);
        } else {
            canvas.drawRect(rectF, paint3);
        }
        float L = hm.L(2.0f);
        float L2 = hm.L(10.0f);
        Paint paint4 = this.C0;
        Paint paint5 = paint != null ? paint : paint4;
        paint4.setAlpha(op7.d4);
        paint5.setAlpha(i);
        float f6 = f + f2;
        float f7 = (f6 - L2) / 2.0f;
        float f8 = (f6 + L2) / 2.0f;
        rectF.set(te4.x(hm.L(this.Y0 ? 2.0f : 10.0f), L, 2.0f, f3), f7, f3 - ((hm.L(this.Y0 ? 2.0f : 10.0f) + L) / 2.0f), f8);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, hm.L(1.0f), hm.L(1.0f), paint5);
            if (paint != null && !this.Y0) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, hm.L(1.0f), hm.L(1.0f), paint4);
            }
        }
        rectF.set(bq1.z(hm.L(this.Y0 ? 2.5f : 10.0f), L, 2.0f, f4), f7, te4.e(hm.L(this.Y0 ? 2.5f : 10.0f), L, 2.0f, f4), f8);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, hm.L(1.0f), hm.L(1.0f), paint5);
            if (paint != null) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, hm.L(1.0f), hm.L(1.0f), paint4);
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0c4b  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0f75  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x1073  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x10b6  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0e1e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        int i;
        int i2;
        long k;
        hvb hvbVar;
        hvb hvbVar2;
        int i3;
        float f3;
        float max;
        float f4;
        Canvas canvas2;
        boolean z2;
        float f5;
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
        float f16;
        float f17;
        float f18;
        Paint paint;
        float f19;
        float f20;
        float f21;
        float f22;
        float f23;
        double d;
        float f24;
        float f25;
        float f26;
        float f27;
        float f28;
        Canvas canvas3;
        int i4;
        mvb mvbVar;
        float e;
        float f29;
        float f30;
        float f31;
        hvb hvbVar3;
        long j;
        float f32;
        float R1;
        float z3;
        long j2;
        float f33;
        boolean z4;
        float f34;
        tm0 tm0Var;
        float B;
        float f35;
        float f36;
        float f37;
        int i5;
        int i6;
        float f38;
        boolean z5;
        int i7;
        boolean z6;
        int i8;
        Paint paint2;
        float f39;
        float B2;
        float f40;
        float f41;
        float f42;
        Paint paint3;
        long j3;
        float f43;
        float f44;
        float f45;
        int i9;
        boolean z7;
        boolean z8;
        int i10;
        int i11;
        int i12;
        float f46;
        float f47;
        float f48;
        float f49;
        int i13;
        int i14;
        float f50;
        float f51;
        tm0 tm0Var2;
        mvb mvbVar2 = this;
        Paint c = mvbVar2.m0.c(1.0f);
        float d2 = mvbVar2.j0.d(mvbVar2.k0);
        long min = Math.min(mvbVar2.getBaseDuration(), mvbVar2.getMaxScrollDuration());
        if (d2 < 1.0f) {
            f2 = 1.0f;
            mvbVar2.p0.set(mvbVar2.z1, (mvbVar2.x1 - mvbVar2.A1) - hm.L(28.0f), mvbVar2.w1 - mvbVar2.z1, mvbVar2.x1 - mvbVar2.A1);
            mvbVar2.q0.rewind();
            mvbVar2.q0.addRoundRect(mvbVar2.p0, hm.L(8.0f), hm.L(8.0f), Path.Direction.CW);
            canvas.saveLayerAlpha(mvbVar2.p0, (int) ((1.0f - d2) * 255.0f), 31);
            canvas.clipPath(mvbVar2.q0);
            if (mvbVar2.l0.c()) {
                mvbVar2.m0.a(canvas);
                canvas.drawColor(855638016);
            } else if (c == null) {
                canvas.drawColor(TLObject.FLAG_30);
            } else {
                canvas.drawRect(mvbVar2.p0, c);
                canvas.drawColor(855638016);
            }
            if (!mvbVar2.r.isEmpty() && (tm0Var2 = mvbVar2.l0) != null && tm0Var2.c()) {
                float e2 = mvbVar2.i0.e(false, lvb.c(mvbVar2.r));
                lvb lvbVar = mvbVar2.t0;
                RectF rectF = mvbVar2.p0;
                lvbVar.a((((mvbVar2.R - mvbVar2.f) / min) * mvbVar2.v1) + mvbVar2.z1 + mvbVar2.y1, rectF.left, rectF.right, hm.L(28.0f), e2, mvbVar2.p0.bottom, mvbVar2.r);
                canvas.saveLayerAlpha(mvbVar2.p0, op7.m1, 31);
                canvas.clipPath(mvbVar2.t0);
                mvbVar2.o0.a(canvas);
                canvas.restore();
            } else if (!mvbVar2.r.isEmpty()) {
                Paint c2 = mvbVar2.o0.c(0.4f);
                if (c2 == null) {
                    c2 = mvbVar2.I0;
                    c2.setAlpha(64);
                }
                float e3 = mvbVar2.i0.e(false, lvb.c(mvbVar2.r));
                f = d2;
                lvb lvbVar2 = mvbVar2.t0;
                RectF rectF2 = mvbVar2.p0;
                lvbVar2.a((((mvbVar2.R - mvbVar2.f) / min) * mvbVar2.v1) + mvbVar2.z1 + mvbVar2.y1, rectF2.left, rectF2.right, hm.L(28.0f), e3, mvbVar2.p0.bottom, mvbVar2.r);
                canvas.drawPath(mvbVar2.t0, c2);
                float L = ((mvbVar2.r0.c + hm.L(3.66f)) + mvbVar2.s0.getIntrinsicWidth()) / 2.0f;
                int centerX = (int) (mvbVar2.p0.centerX() - L);
                int centerY = (int) mvbVar2.p0.centerY();
                Drawable drawable = mvbVar2.s0;
                drawable.setBounds(centerX, bq1.y(2, centerY, drawable), mvbVar2.s0.getIntrinsicWidth() + centerX, bq1.i(2, centerY, mvbVar2.s0));
                mvbVar2.s0.setAlpha(op7.U2);
                mvbVar2.s0.draw(canvas);
                z = false;
                mvbVar2.r0.c(hm.L(3.66f) + (mvbVar2.p0.centerX() - L) + mvbVar2.s0.getIntrinsicWidth(), centerY, 0.75f, -1, canvas);
                canvas.restore();
            }
            f = d2;
            float L2 = ((mvbVar2.r0.c + hm.L(3.66f)) + mvbVar2.s0.getIntrinsicWidth()) / 2.0f;
            int centerX2 = (int) (mvbVar2.p0.centerX() - L2);
            int centerY2 = (int) mvbVar2.p0.centerY();
            Drawable drawable2 = mvbVar2.s0;
            drawable2.setBounds(centerX2, bq1.y(2, centerY2, drawable2), mvbVar2.s0.getIntrinsicWidth() + centerX2, bq1.i(2, centerY2, mvbVar2.s0));
            mvbVar2.s0.setAlpha(op7.U2);
            mvbVar2.s0.draw(canvas);
            z = false;
            mvbVar2.r0.c(hm.L(3.66f) + (mvbVar2.p0.centerX() - L2) + mvbVar2.s0.getIntrinsicWidth(), centerY2, 0.75f, -1, canvas);
            canvas.restore();
        } else {
            f = d2;
            f2 = 1.0f;
            z = false;
        }
        if (f > 0.0f) {
            if (d2 < 1.0f) {
                f4 = 0.0f;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, mvbVar2.getWidth(), mvbVar2.getHeight(), (int) (f * 255.0f), 31);
                z2 = true;
            } else {
                f4 = 0.0f;
                canvas2 = canvas;
                z2 = z;
            }
            hvb hvbVar4 = mvbVar2.h;
            float f52 = hvbVar4 != null ? f2 : f4;
            float d3 = hvbVar4 != null ? hvbVar4.k.d((mvbVar2.Q || mvbVar2.H) ? z : true) : f4;
            float f53 = mvbVar2.x1 - mvbVar2.A1;
            float L3 = hm.L(4.0f);
            if (mvbVar2.h != null) {
                canvas2.save();
                float videoHeight = mvbVar2.getVideoHeight();
                hvb hvbVar5 = mvbVar2.h;
                float f54 = hvbVar5.g;
                long j4 = hvbVar5.e;
                float f55 = j4;
                f10 = b10.x(f54, f55, d3, f4);
                float x = b10.x(hvbVar5.h, f55, d3, f4);
                if (j4 <= 0) {
                    f5 = d3;
                    f6 = f52;
                    f46 = f4;
                    f8 = f46;
                } else {
                    f8 = f4;
                    f5 = d3;
                    f6 = f52;
                    f46 = (mvbVar2.z1 + mvbVar2.y1) - ((mvbVar2.f / min) * mvbVar2.v1);
                }
                float f56 = mvbVar2.y1;
                float f57 = f46 - f56;
                if (j4 <= 0) {
                    f7 = L3;
                    f11 = x;
                    f47 = f8;
                } else {
                    f7 = L3;
                    f11 = x;
                    f47 = mvbVar2.z1 + r3 + (((j4 - mvbVar2.f) / min) * mvbVar2.v1);
                }
                mvbVar2.u0.set(f57, f53 - videoHeight, f47 + f56, f53);
                float f58 = f53 - ((f7 * f6) + videoHeight);
                RectF rectF3 = mvbVar2.u0;
                float f59 = (rectF3.top * f5) + f8;
                float f60 = (rectF3.bottom * f5) + f8;
                mvbVar2.w0.rewind();
                mvbVar2.w0.addRoundRect(mvbVar2.u0, hm.L(8.0f), hm.L(8.0f), Path.Direction.CW);
                canvas2.clipPath(mvbVar2.w0);
                kvb kvbVar = mvbVar2.h.c;
                if (kvbVar != null) {
                    int i15 = kvbVar.f;
                    float f61 = i15;
                    int max2 = (int) Math.max(0.0d, Math.floor((f57 - mvbVar2.z1) / f61));
                    int min2 = (int) Math.min(mvbVar2.h.c.c, Math.ceil(((r3 - f57) - mvbVar2.z1) / f61) + 1.0d);
                    int i16 = (int) mvbVar2.u0.top;
                    boolean z9 = mvbVar2.h.c.d.size() >= min2;
                    boolean z10 = (i15 == 0 || !z9 || mvbVar2.h.b) ? false : true;
                    f48 = f58;
                    if (z10) {
                        int i17 = max2;
                        while (true) {
                            if (i17 >= Math.min(mvbVar2.h.c.d.size(), min2)) {
                                break;
                            }
                            if (((jvb) mvbVar2.h.c.d.get(i17)).a == null) {
                                z10 = false;
                                break;
                            }
                            i17++;
                        }
                    }
                    if (!z10) {
                        if (mvbVar2.l0.c()) {
                            mvbVar2.m0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (c == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            canvas2.drawRect(mvbVar2.u0, c);
                            canvas2.drawColor(855638016);
                        }
                    }
                    if (i15 != 0) {
                        float f62 = f57;
                        int i18 = max2;
                        while (i18 < Math.min(mvbVar2.h.c.d.size(), min2)) {
                            jvb jvbVar = (jvb) mvbVar2.h.c.d.get(i18);
                            int i19 = min2;
                            if (jvbVar.a != null) {
                                i14 = i18;
                                f50 = f60;
                                f51 = f59;
                                mvbVar2.v0.setAlpha((int) (jvbVar.b.e(false, f2) * 255.0f));
                                canvas2.drawBitmap(jvbVar.a, f62, i16 - ((int) ((r2.getHeight() - videoHeight) / 2.0f)), mvbVar2.v0);
                            } else {
                                i14 = i18;
                                f50 = f60;
                                f51 = f59;
                            }
                            f62 += f61;
                            i18 = i14 + 1;
                            min2 = i19;
                            f60 = f50;
                            f59 = f51;
                            f2 = 1.0f;
                        }
                    }
                    f13 = f60;
                    f14 = f59;
                    f9 = 2.0f;
                    if (!z9) {
                        mvbVar2.h.c.b();
                    }
                } else {
                    f48 = f58;
                    f13 = f60;
                    f14 = f59;
                    f9 = 2.0f;
                }
                mvbVar2.x0.rewind();
                if (!mvbVar2.Y0) {
                    RectF rectF4 = hm.P;
                    int i20 = mvbVar2.z1;
                    int i21 = mvbVar2.y1;
                    float f63 = i20 + i21;
                    hvb hvbVar6 = mvbVar2.h;
                    float f64 = hvbVar6.g;
                    float f65 = hvbVar6.e;
                    int i22 = i21;
                    float f66 = mvbVar2.f;
                    float f67 = (f64 * f65) - f66;
                    float f68 = min;
                    float f69 = mvbVar2.v1;
                    float f70 = ((f67 / f68) * f69) + f63;
                    if (f64 <= f8) {
                        f49 = f69;
                        i13 = i22;
                    } else {
                        f49 = f69;
                        i13 = 0;
                    }
                    float f71 = f70 - i13;
                    float f72 = mvbVar2.x1 - mvbVar2.A1;
                    float f73 = f72 - videoHeight;
                    float f74 = hvbVar6.h;
                    float f75 = ((((f65 * f74) - f66) / f68) * f49) + f63;
                    if (f74 < 1.0f) {
                        i22 = 0;
                    }
                    rectF4.set(f71, f73, f75 + i22, f72);
                    mvbVar2.x0.addRoundRect(rectF4, mvbVar2.u1, Path.Direction.CW);
                    canvas2.clipPath(mvbVar2.x0, Region.Op.DIFFERENCE);
                    canvas2.drawColor(1342177280);
                }
                canvas2.restore();
                f12 = videoHeight;
                f53 = f48;
            } else {
                f5 = d3;
                f6 = f52;
                f7 = L3;
                f8 = f4;
                f9 = 2.0f;
                f10 = f8;
                f11 = f10;
                f12 = f11;
                f13 = f12;
                f14 = f13;
            }
            if (mvbVar2.s.isEmpty()) {
                f15 = f7;
                f16 = 0.0f;
            } else {
                mvbVar2.getCollageHeight();
                int i23 = 0;
                while (i23 < mvbVar2.s.size()) {
                    hvb hvbVar7 = (hvb) mvbVar2.s.get(i23);
                    float d4 = hvbVar7.k.d((mvbVar2.Q || mvbVar2.H || mvbVar2.n != i23) ? false : true);
                    hvb hvbVar8 = mvbVar2.w;
                    int i24 = mvbVar2.z1;
                    int i25 = mvbVar2.y1;
                    if (hvbVar7 != hvbVar8) {
                        i8 = i23;
                        float f76 = min;
                        float R12 = ((((hm.R1(hvbVar7.g, f8, d4) * hvbVar7.e) + (hvbVar7.f - mvbVar2.f)) / f76) * mvbVar2.v1) + i24 + i25;
                        paint2 = c;
                        B2 = (b10.z(hm.R1(hvbVar7.h, 1.0f, d4), hvbVar7.e, hvbVar7.f - mvbVar2.f, f76) * mvbVar2.v1) + mvbVar2.z1 + mvbVar2.y1;
                        f39 = f7;
                        f40 = R12;
                    } else {
                        i8 = i23;
                        float f77 = f7;
                        paint2 = c;
                        float f78 = i24 + i25;
                        long j5 = hvbVar7.f - mvbVar2.f;
                        float f79 = min;
                        f39 = f77;
                        float f80 = mvbVar2.v1;
                        float f81 = ((j5 / f79) * f80) + f78;
                        B2 = b10.B(j5 + hvbVar7.e, f79, f80, f78);
                        f40 = f81;
                    }
                    canvas2.save();
                    float U1 = hm.U1(d4, hm.L(28.0f), hm.L(38.0f));
                    RectF rectF5 = hvbVar7.j;
                    float f82 = mvbVar2.y1;
                    rectF5.set(f40 - f82, f53 - U1, B2 + f82, f53);
                    RectF rectF6 = hvbVar7.j;
                    f14 = (rectF6.top * d4) + f14;
                    f13 = (rectF6.bottom * d4) + f13;
                    float f83 = hvbVar7.f;
                    float f84 = hvbVar7.g;
                    float f85 = hvbVar7.e;
                    float g = bq1.g(f84, f85, f83, d4, f10);
                    f11 = bq1.g(hvbVar7.h, f85, f83, d4, f11);
                    mvbVar2.y.rewind();
                    mvbVar2.y.addRoundRect(hvbVar7.j, hm.L(8.0f), hm.L(8.0f), Path.Direction.CW);
                    canvas2.clipPath(mvbVar2.y);
                    kvb kvbVar2 = hvbVar7.c;
                    if (kvbVar2 != null) {
                        long j6 = hvbVar7.e;
                        if (j6 <= 0) {
                            f41 = f53;
                            j3 = j6;
                            f43 = 0.0f;
                        } else {
                            f41 = f53;
                            j3 = j6;
                            f43 = (((hvbVar7.f - mvbVar2.f) / min) * mvbVar2.v1) + mvbVar2.z1 + mvbVar2.y1;
                        }
                        float f86 = f43 - mvbVar2.y1;
                        if (j6 <= 0) {
                            f44 = f86;
                            f45 = 0.0f;
                        } else {
                            f44 = f86;
                            f45 = ((((hvbVar7.f + j3) - mvbVar2.f) / min) * mvbVar2.v1) + mvbVar2.z1 + r5;
                        }
                        int i26 = kvbVar2.f;
                        float f87 = i26;
                        int max3 = (int) Math.max(0.0d, Math.floor((f44 - ((((hvbVar7.f - mvbVar2.f) / min) * mvbVar2.v1) + (mvbVar2.z1 + mvbVar2.y1))) / f87));
                        f42 = g;
                        int min3 = (int) Math.min(hvbVar7.c.c, Math.ceil(((f45 + r6) - f44) / f87) + 1.0d);
                        int i27 = (int) hvbVar7.j.top;
                        boolean z11 = hvbVar7.c.d.size() >= min3;
                        if (z11) {
                            int i28 = max3;
                            i9 = i28;
                            while (i28 < Math.min(hvbVar7.c.d.size(), min3)) {
                                if (((jvb) hvbVar7.c.d.get(i28)).a == null) {
                                    z7 = false;
                                    break;
                                }
                                i28++;
                            }
                        } else {
                            i9 = max3;
                        }
                        z7 = z11;
                        if (!z7) {
                            if (mvbVar2.l0.c()) {
                                mvbVar2.m0.a(canvas2);
                                canvas2.drawColor(855638016);
                            } else if (paint2 == null) {
                                canvas2.drawColor(TLObject.FLAG_30);
                            } else {
                                z8 = z11;
                                paint3 = paint2;
                                canvas2.drawRect(hvbVar7.j, paint3);
                                canvas2.drawColor(855638016);
                                if (i26 != 0) {
                                    int i29 = i9;
                                    while (i29 < Math.min(hvbVar7.c.d.size(), min3)) {
                                        jvb jvbVar2 = (jvb) hvbVar7.c.d.get(i29);
                                        if (jvbVar2.a != null) {
                                            i10 = i29;
                                            i11 = min3;
                                            i12 = i27;
                                            mvbVar2.x.setAlpha((int) (jvbVar2.b.e(false, 1.0f) * 255.0f));
                                            canvas2.drawBitmap(jvbVar2.a, f44, i12 - ((int) ((r3.getHeight() - U1) / f9)), mvbVar2.x);
                                        } else {
                                            i10 = i29;
                                            i11 = min3;
                                            i12 = i27;
                                        }
                                        f44 += f87;
                                        i29 = i10 + 1;
                                        min3 = i11;
                                        i27 = i12;
                                    }
                                }
                                if (!z8) {
                                    hvbVar7.c.b();
                                }
                            }
                        }
                        z8 = z11;
                        paint3 = paint2;
                        if (i26 != 0) {
                        }
                        if (!z8) {
                        }
                    } else {
                        f41 = f53;
                        f42 = g;
                        paint3 = paint2;
                    }
                    mvbVar2.E.rewind();
                    if (!mvbVar2.Y0) {
                        RectF rectF7 = hm.P;
                        int i30 = mvbVar2.z1;
                        int i31 = mvbVar2.y1;
                        float f88 = i30 + i31;
                        float f89 = hvbVar7.g;
                        int i32 = i31;
                        float f90 = hvbVar7.e;
                        float f91 = f89 * f90;
                        float f92 = mvbVar2.f;
                        float f93 = f91 - f92;
                        float f94 = hvbVar7.f;
                        float f95 = f93 + f94;
                        float f96 = min;
                        float f97 = f95 / f96;
                        float f98 = mvbVar2.v1;
                        float f99 = ((f97 * f98) + f88) - (f89 <= 0.0f ? i32 : 0);
                        RectF rectF8 = hvbVar7.j;
                        float f100 = rectF8.top;
                        float f101 = hvbVar7.h;
                        float f102 = (((((f90 * f101) - f92) + f94) / f96) * f98) + f88;
                        if (f101 < 1.0f) {
                            i32 = 0;
                        }
                        rectF7.set(f99, f100, f102 + i32, rectF8.bottom);
                        mvbVar2.E.addRoundRect(rectF7, mvbVar2.u1, Path.Direction.CW);
                        canvas2.clipPath(mvbVar2.E, Region.Op.DIFFERENCE);
                        canvas2.drawColor(1342177280);
                    }
                    canvas2.restore();
                    f53 = f41 - ((f39 * 1.0f) + U1);
                    i23 = i8 + 1;
                    c = paint3;
                    f7 = f39;
                    f10 = f42;
                    f8 = 0.0f;
                }
                f15 = f7;
                f16 = 1.0f;
            }
            Paint paint4 = c;
            float d5 = mvbVar2.d0.d(mvbVar2.F);
            float d6 = mvbVar2.e0.d(mvbVar2.F && mvbVar2.H);
            float roundHeight = mvbVar2.getRoundHeight() * d5;
            float f103 = ((mvbVar2.h == null && !mvbVar2.O && mvbVar2.s.isEmpty()) ? 1.0f : d6) * d5;
            if (d5 > 0.0f) {
                long j7 = mvbVar2.J;
                float f104 = j7;
                float f105 = mvbVar2.K;
                f18 = f16;
                float f106 = mvbVar2.I;
                float g2 = bq1.g(f105, f106, f104, f103, f10);
                f11 = bq1.g(mvbVar2.L, f106, f104, f103, f11);
                hvb hvbVar9 = mvbVar2.h;
                int i33 = mvbVar2.z1;
                int i34 = mvbVar2.y1;
                if (hvbVar9 != null) {
                    float f107 = min;
                    float R13 = ((((hm.R1(f105, 0.0f, d6) * mvbVar2.I) + (j7 - mvbVar2.f)) / f107) * mvbVar2.v1) + i33 + i34;
                    f17 = d6;
                    B = (b10.z(hm.R1(mvbVar2.L, 1.0f, d6), mvbVar2.I, mvbVar2.J - mvbVar2.f, f107) * mvbVar2.v1) + mvbVar2.z1 + mvbVar2.y1;
                    f35 = R13;
                } else {
                    f17 = d6;
                    float f108 = i33 + i34;
                    long j8 = j7 - mvbVar2.f;
                    float f109 = min;
                    float f110 = mvbVar2.v1;
                    float f111 = ((j8 / f109) * f110) + f108;
                    B = b10.B(j8 + r12, f109, f110, f108);
                    f35 = f111;
                }
                RectF rectF9 = mvbVar2.y0;
                float f112 = mvbVar2.y1;
                rectF9.set(f35 - f112, f53 - roundHeight, B + f112, f53);
                float f113 = f53 - ((f15 * d5) + roundHeight);
                RectF rectF10 = mvbVar2.y0;
                f14 = (rectF10.top * f103) + f14;
                f13 = (rectF10.bottom * f103) + f13;
                mvbVar2.z0.rewind();
                mvbVar2.z0.addRoundRect(mvbVar2.y0, hm.L(8.0f), hm.L(8.0f), Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(mvbVar2.z0);
                kvb kvbVar3 = mvbVar2.N;
                if (kvbVar3 != null) {
                    int i35 = (mvbVar2.I > 0L ? 1 : (mvbVar2.I == 0L ? 0 : -1));
                    if (i35 <= 0) {
                        i6 = i35;
                        f36 = f113;
                        f38 = 0.0f;
                    } else {
                        i6 = i35;
                        f36 = f113;
                        f38 = (((mvbVar2.J - mvbVar2.f) / min) * mvbVar2.v1) + mvbVar2.z1 + mvbVar2.y1;
                    }
                    float f114 = mvbVar2.y1;
                    float f115 = f38 - f114;
                    float f116 = (i6 <= 0 ? 0.0f : mvbVar2.z1 + r4 + ((((mvbVar2.J + r7) - mvbVar2.f) / min) * mvbVar2.v1)) + f114;
                    int i36 = kvbVar3.f;
                    float f117 = f115 - (mvbVar2.h != null ? (((mvbVar2.J - mvbVar2.f) / min) * mvbVar2.v1) + (r7 + mvbVar2.y1) : mvbVar2.z1);
                    float f118 = i36;
                    int max4 = (int) Math.max(0.0d, Math.floor(f117 / f118));
                    int min4 = (int) Math.min(mvbVar2.N.c, Math.ceil((f116 - f115) / f118) + 1.0d);
                    int i37 = (int) mvbVar2.y0.top;
                    boolean z12 = mvbVar2.N.d.size() >= min4;
                    if (z12) {
                        for (int i38 = max4; i38 < Math.min(mvbVar2.N.d.size(), min4); i38++) {
                            if (((jvb) mvbVar2.N.d.get(i38)).a == null) {
                                z5 = false;
                                break;
                            }
                        }
                    }
                    z5 = z12;
                    if (!z5) {
                        if (mvbVar2.l0.c()) {
                            mvbVar2.m0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (paint4 == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            canvas2.drawRect(mvbVar2.y0, paint4);
                            canvas2.drawColor(855638016);
                        }
                    }
                    if (i36 != 0) {
                        float f119 = f115;
                        while (max4 < Math.min(mvbVar2.N.d.size(), min4)) {
                            jvb jvbVar3 = (jvb) mvbVar2.N.d.get(max4);
                            if (jvbVar3.a != null) {
                                i7 = min4;
                                z6 = z12;
                                mvbVar2.v0.setAlpha((int) (jvbVar3.b.e(false, 1.0f) * 255.0f));
                                canvas2.drawBitmap(jvbVar3.a, f119, i37 - ((int) ((r2.getHeight() - roundHeight) / f9)), mvbVar2.v0);
                            } else {
                                i7 = min4;
                                z6 = z12;
                            }
                            f119 += f118;
                            max4++;
                            min4 = i7;
                            z12 = z6;
                        }
                    }
                    if (!z12) {
                        mvbVar2.N.b();
                    }
                } else {
                    f36 = f113;
                }
                mvbVar2.x0.rewind();
                RectF rectF11 = hm.P;
                int i39 = mvbVar2.z1;
                int i40 = mvbVar2.y1;
                float f120 = i39 + i40;
                float f121 = mvbVar2.K;
                float f122 = mvbVar2.I;
                float f123 = mvbVar2.f;
                float f124 = mvbVar2.J;
                float f125 = ((f121 * f122) - f123) + f124;
                float f126 = min;
                float f127 = mvbVar2.v1;
                float f128 = ((f125 / f126) * f127) + f120;
                if (f121 <= 0.0f) {
                    f37 = f127;
                    i5 = i40;
                } else {
                    f37 = f127;
                    i5 = 0;
                }
                float f129 = (1.0f - f17) * i40;
                float f130 = (f128 - i5) - f129;
                RectF rectF12 = mvbVar2.y0;
                float f131 = rectF12.top;
                float f132 = mvbVar2.L;
                rectF11.set(f130, f131, (((((f122 * f132) - f123) + f124) / f126) * f37) + f120 + (f132 >= 1.0f ? i40 : 0) + f129, rectF12.bottom);
                mvbVar2.x0.addRoundRect(rectF11, mvbVar2.u1, Path.Direction.CW);
                canvas2.clipPath(mvbVar2.x0, Region.Op.DIFFERENCE);
                canvas2.drawColor(1342177280);
                canvas2.restore();
                f53 = f36;
                f10 = g2;
            } else {
                f17 = d6;
                f18 = f16;
            }
            float d7 = mvbVar2.f0.d(mvbVar2.O);
            float d8 = mvbVar2.g0.d(mvbVar2.O && mvbVar2.Q);
            float audioHeight = mvbVar2.getAudioHeight() * d7;
            float f133 = ((mvbVar2.h == null && !mvbVar2.F && mvbVar2.s.isEmpty()) ? 1.0f : d8) * d7;
            if (d7 > 0.0f) {
                float f134 = mvbVar2.R;
                float f135 = mvbVar2.T;
                float f136 = mvbVar2.S;
                float g3 = bq1.g(f135, f136, f134, f133, f10);
                float g4 = bq1.g(mvbVar2.U, f136, f134, f133, f11);
                Paint c3 = mvbVar2.n0.c(d7);
                canvas2.save();
                if (mvbVar2.h == null && !mvbVar2.F && mvbVar2.s.isEmpty()) {
                    float f137 = mvbVar2.z1 + mvbVar2.y1;
                    paint = paint4;
                    long j9 = mvbVar2.R - mvbVar2.f;
                    float f138 = min;
                    float f139 = mvbVar2.v1;
                    z3 = b10.B(j9 + mvbVar2.S, f138, f139, f137);
                    R1 = ((j9 / f138) * f139) + f137;
                    f32 = d8;
                } else {
                    paint = paint4;
                    float f140 = min;
                    f32 = d8;
                    R1 = mvbVar2.z1 + mvbVar2.y1 + ((((hm.R1(mvbVar2.T, 0.0f, d8) * mvbVar2.S) + (mvbVar2.R - mvbVar2.f)) / f140) * mvbVar2.v1);
                    z3 = (b10.z(hm.R1(mvbVar2.U, 1.0f, d8), mvbVar2.S, mvbVar2.R - mvbVar2.f, f140) * mvbVar2.v1) + mvbVar2.z1 + mvbVar2.y1;
                }
                RectF rectF13 = mvbVar2.G0;
                float f141 = mvbVar2.y1;
                rectF13.set(R1 - f141, f53 - audioHeight, f141 + z3, f53);
                RectF rectF14 = mvbVar2.G0;
                f14 = (rectF14.top * f133) + f14;
                f13 = (rectF14.bottom * f133) + f13;
                mvbVar2.H0.rewind();
                mvbVar2.H0.addRoundRect(mvbVar2.G0, hm.L(8.0f), hm.L(8.0f), Path.Direction.CW);
                canvas2.clipPath(mvbVar2.H0);
                tm0 tm0Var3 = mvbVar2.l0;
                if (tm0Var3 != null && tm0Var3.c()) {
                    mvbVar2.m0.a(canvas2);
                    canvas2.drawColor(brb.p1(d7, 855638016));
                } else if (c3 == null) {
                    canvas2.drawColor(brb.p1(d7, TLObject.FLAG_30));
                } else {
                    canvas2.drawRect(mvbVar2.G0, c3);
                    canvas2.drawColor(brb.p1(d7, 855638016));
                }
                if (mvbVar2.b0 == null || (tm0Var = mvbVar2.l0) == null || !tm0Var.c()) {
                    j2 = min;
                    f33 = f32;
                    z4 = true;
                    if (mvbVar2.b0 != null && c3 != null) {
                        Paint c4 = mvbVar2.o0.c(d7 * 0.4f);
                        if (c4 == null) {
                            c4 = mvbVar2.I0;
                            c4.setAlpha((int) (64.0f * d7));
                        }
                        float e4 = mvbVar2.h0.e(!mvbVar2.V, mvbVar2.b0.e);
                        fvb fvbVar = mvbVar2.b0;
                        mvbVar2.V = fvbVar.c > 0;
                        mvbVar2.J0.b((((mvbVar2.R - mvbVar2.f) / j2) * mvbVar2.v1) + mvbVar2.z1 + mvbVar2.y1, R1, z3, f33, j2, audioHeight, e4, mvbVar2.G0.bottom, fvbVar);
                        min = j2;
                        canvas2.drawPath(mvbVar2.J0, c4);
                        if (f33 >= 1.0f) {
                            int i41 = mvbVar2.z1;
                            float f142 = mvbVar2.y1 + i41;
                            float f143 = mvbVar2.R - mvbVar2.f;
                            float f144 = mvbVar2.T;
                            float f145 = mvbVar2.S;
                            float f146 = min;
                            float f147 = mvbVar2.v1;
                            float f148 = ((((f144 * f145) + f143) / f146) * f147) + f142;
                            float f149 = ((((mvbVar2.U * f145) + f143) / f146) * f147) + f142;
                            float min5 = (Math.min(mvbVar2.w1 - mvbVar2.z1, f149) + Math.max(i41, f148)) / f9;
                            float centerY3 = mvbVar2.G0.centerY();
                            float max5 = Math.max(0.0f, (Math.min(mvbVar2.w1 - mvbVar2.z1, f149) - Math.max(mvbVar2.z1, f148)) - hm.L(24.0f));
                            float N = hm.N(13.0f) + ((mvbVar2.N0 == null && mvbVar2.R0 == null) ? 0.0f : mvbVar2.S0 + hm.N(9.66f) + hm.N(3.11f) + mvbVar2.O0);
                            boolean z13 = N < max5 ? z4 : false;
                            float min6 = min5 - (Math.min(N, max5) / f9);
                            mvbVar2.L0.setBounds((int) min6, (int) (centerY3 - (hm.L(13.0f) / f9)), (int) (hm.L(13.0f) + min6), (int) ((hm.L(13.0f) / f9) + centerY3));
                            float f150 = 1.0f - f33;
                            float f151 = f150 * 255.0f;
                            mvbVar2.L0.setAlpha((int) f151);
                            mvbVar2.L0.draw(canvas2);
                            float N2 = hm.N(16.11f) + min6;
                            f19 = d7;
                            boolean z14 = z13;
                            f22 = f5;
                            f23 = 0.0f;
                            d = 0.0d;
                            f20 = f33;
                            f21 = f6;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, mvbVar2.w1, mvbVar2.x1, op7.d4, 31);
                            float min7 = Math.min(f149, mvbVar2.w1) - hm.L(12.0f);
                            canvas2.clipRect(N2, 0.0f, min7, mvbVar2.x1);
                            if (mvbVar2.N0 != null) {
                                canvas2.save();
                                mk9.n(mvbVar2.N0.getHeight(), 2.0f, centerY3, N2 - mvbVar2.P0, canvas2);
                                mvbVar2.M0.setAlpha((int) (f151 * f19));
                                mvbVar2.N0.draw(canvas2);
                                canvas2.restore();
                                f34 = mvbVar2.O0 + N2;
                            } else {
                                f34 = N2;
                            }
                            if (mvbVar2.N0 != null && mvbVar2.R0 != null) {
                                float N3 = hm.N(3.66f) + f34;
                                int alpha = mvbVar2.K0.getAlpha();
                                mvbVar2.K0.setAlpha((int) (alpha * f150));
                                canvas2.drawCircle(hm.L(1.0f) + N3, centerY3, hm.L(1.0f), mvbVar2.K0);
                                mvbVar2.K0.setAlpha(alpha);
                                f34 = hm.N(2.0f) + N3 + hm.N(4.0f);
                            }
                            if (mvbVar2.R0 != null) {
                                canvas2.save();
                                mk9.n(mvbVar2.R0.getHeight(), 2.0f, centerY3, f34 - mvbVar2.T0, canvas2);
                                mvbVar2.Q0.setAlpha((int) (f151 * f19));
                                mvbVar2.R0.draw(canvas2);
                                canvas2.restore();
                            }
                            if (!z14) {
                                mvbVar2.V0.reset();
                                mvbVar2.V0.postScale(hm.N(8.0f) / 16.0f, 1.0f);
                                mvbVar2.V0.postTranslate(min7 - hm.L(8.0f), 0.0f);
                                mvbVar2.U0.setLocalMatrix(mvbVar2.V0);
                                RectF rectF15 = mvbVar2.G0;
                                canvas2.drawRect(min7 - hm.L(8.0f), rectF15.top, min7, rectF15.bottom, mvbVar2.W0);
                            }
                            canvas.restore();
                        } else {
                            f19 = d7;
                            f20 = f33;
                            f21 = f6;
                            f22 = f5;
                            f23 = 0.0f;
                            d = 0.0d;
                        }
                        canvas.restore();
                        f10 = g3;
                        f11 = g4;
                    }
                } else {
                    z4 = true;
                    float e5 = mvbVar2.h0.e(!mvbVar2.V, mvbVar2.b0.e);
                    fvb fvbVar2 = mvbVar2.b0;
                    mvbVar2.V = fvbVar2.c > 0;
                    f33 = f32;
                    mvbVar2.J0.b((((mvbVar2.R - mvbVar2.f) / min) * mvbVar2.v1) + mvbVar2.z1 + mvbVar2.y1, R1, z3, f33, min, audioHeight, e5, mvbVar2.G0.bottom, fvbVar2);
                    j2 = min;
                    canvas2.saveLayerAlpha(mvbVar2.G0, op7.m1, 31);
                    canvas2.clipPath(mvbVar2.J0);
                    mvbVar2.o0.a(canvas2);
                    canvas2.restore();
                }
                min = j2;
                if (f33 >= 1.0f) {
                }
                canvas.restore();
                f10 = g3;
                f11 = g4;
            } else {
                paint = paint4;
                f19 = d7;
                f20 = d8;
                f21 = f6;
                f22 = f5;
                f23 = 0.0f;
                d = 0.0d;
            }
            float f152 = f13;
            float f153 = f14;
            float f154 = mvbVar2.z1 + mvbVar2.y1;
            float f155 = mvbVar2.f;
            float f156 = min;
            float f157 = mvbVar2.v1;
            float f158 = (((f10 - f155) / f156) * f157) + f154;
            float f159 = (((f11 - f155) / f156) * f157) + f154;
            if (!mvbVar2.s.isEmpty()) {
                f25 = f23;
                f26 = d5;
                f24 = f19;
                f19 = f18;
            } else if (mvbVar2.O && mvbVar2.h == null) {
                f25 = f23;
                f26 = d5;
                f24 = f19;
            } else {
                float f160 = f19;
                f19 = Math.max(f21, d5);
                f24 = f160;
                f25 = f23;
                f26 = d5;
            }
            if (f24 > d || f26 > d || f21 > d || f18 > d) {
                if (mvbVar2.h == null && !mvbVar2.F && mvbVar2.s.isEmpty()) {
                    f27 = f20;
                    f28 = f24 * hm.R1(0.6f, 1.0f, f27);
                } else {
                    f27 = f20;
                    f28 = 1.0f;
                }
                Paint paint5 = paint;
                mvbVar2.d(canvas, paint5, f153, f152, f158, f159, f28 * f19);
                hvb hvbVar10 = mvbVar2.h;
                if (hvbVar10 != null && ((mvbVar2.O || mvbVar2.F) && (f27 > f25 || f17 > f25))) {
                    float f161 = mvbVar2.x1 - mvbVar2.A1;
                    float f162 = mvbVar2.y1 + mvbVar2.z1;
                    float f163 = hvbVar10.g;
                    float f164 = hvbVar10.e;
                    float f165 = mvbVar2.f;
                    float f166 = mvbVar2.v1;
                    float f167 = ((((hvbVar10.h * f164) - f165) / f156) * f166) + f162;
                    canvas3 = canvas;
                    mvbVar2.d(canvas3, paint5, f161 - f12, f161, ((((f163 * f164) - f165) / f156) * f166) + f162, f167, 0.8f);
                } else if (mvbVar2.w != null) {
                    i4 = 1;
                    if (mvbVar2.s.size() > 1) {
                        hvb hvbVar11 = mvbVar2.w;
                        RectF rectF16 = hvbVar11.j;
                        float f168 = rectF16.top;
                        float f169 = rectF16.bottom;
                        float f170 = mvbVar2.y1 + mvbVar2.z1;
                        float f171 = hvbVar11.f;
                        float f172 = hvbVar11.g;
                        float f173 = hvbVar11.e;
                        float f174 = mvbVar2.f;
                        float f175 = mvbVar2.v1;
                        float f176 = (((((f172 * f173) + f171) - f174) / f156) * f175) + f170;
                        float f177 = (((((hvbVar11.h * f173) + f171) - f174) / f156) * f175) + f170;
                        canvas3 = canvas;
                        mvbVar2.d(canvas3, paint5, f168, f169, f176, f177, 0.8f);
                    } else {
                        canvas3 = canvas;
                    }
                    mvbVar = mvbVar2;
                    if (mvbVar.c0 > i4 && (hvbVar3 = mvbVar.h) != null) {
                        float f178 = hvbVar3.e;
                        float f179 = hvbVar3.h;
                        float f180 = hvbVar3.g;
                        j = (long) ((f179 - f180) * f178);
                        if (j > 68999) {
                            float f181 = mvbVar.z1 + mvbVar.y1;
                            i = i4;
                            float f182 = mvbVar.f;
                            float f183 = mvbVar.v1;
                            float f184 = ((((f180 * f178) - f182) / f156) * f183) + f181;
                            float f185 = ((((f179 * f178) - f182) / f156) * f183) + f181;
                            canvas3.save();
                            float f186 = mvbVar.x1 - mvbVar.A1;
                            canvas3.clipRect(f184, f186 - f12, f185, f186);
                            mvbVar.A0.setAlpha((int) (hm.R1(0.8f, 1.0f, f22) * 255.0f));
                            long j10 = 59000;
                            int min8 = (int) Math.min(mvbVar.c0 - 1, j / 59000);
                            int i42 = i;
                            while (i42 <= min8) {
                                if (Math.min(j10, j - (i42 * j10)) < 1000) {
                                    break;
                                }
                                float f187 = mvbVar.z1 + mvbVar.y1;
                                hvb hvbVar12 = mvbVar.h;
                                float f188 = ((((((long) (hvbVar12.e * hvbVar12.g)) + r2) - mvbVar.f) / f156) * mvbVar.v1) + f187;
                                Canvas canvas4 = canvas3;
                                canvas4.drawRect(f188, (mvbVar.x1 - mvbVar.A1) - f12, hm.L(1.0f) + f188, mvbVar.x1 - mvbVar.A1, mvbVar.A0);
                                canvas3 = canvas4;
                                StringBuilder sb = new StringBuilder("#");
                                i42++;
                                sb.append(i42);
                                canvas3.drawText(sb.toString(), f188 + hm.L(2.0f), ((mvbVar.x1 - mvbVar.A1) - f12) + hm.L(14.0f), mvbVar.F0);
                                j10 = 59000;
                            }
                            canvas3.restore();
                            e = mvbVar.c1.e(false, f25);
                            float contentHeight = ((mvbVar.x1 - mvbVar.getContentHeight()) + mvbVar.A1) - hm.N(2.3f);
                            float N4 = (mvbVar.x1 - mvbVar.A1) + hm.N(4.3f);
                            if (e > 0.0f) {
                                long j11 = mvbVar.d1;
                                if (j11 == -1) {
                                    hvb hvbVar13 = mvbVar.h;
                                    if (hvbVar13 != null) {
                                        j11 = (long) (hvbVar13.e * hvbVar13.h);
                                    } else {
                                        hvb hvbVar14 = mvbVar.w;
                                        if (hvbVar14 != null) {
                                            j11 = (long) ((hvbVar14.h - hvbVar14.g) * hvbVar14.e);
                                        } else {
                                            if (mvbVar.F) {
                                                f30 = mvbVar.I;
                                                f31 = mvbVar.L;
                                            } else {
                                                f30 = mvbVar.S;
                                                f31 = mvbVar.U;
                                            }
                                            j11 = (long) (f30 * f31);
                                        }
                                    }
                                }
                                Canvas canvas5 = canvas3;
                                f29 = contentHeight;
                                mvbVar2 = mvbVar;
                                mvbVar2.c(f29, N4, e * f19, j11, canvas5);
                            } else {
                                f29 = contentHeight;
                                mvbVar2 = mvbVar;
                            }
                            mvbVar2.c(f29, N4, (1.0f - e) * f19, mvbVar2.e, canvas);
                        }
                    }
                    i = i4;
                    e = mvbVar.c1.e(false, f25);
                    float contentHeight2 = ((mvbVar.x1 - mvbVar.getContentHeight()) + mvbVar.A1) - hm.N(2.3f);
                    float N42 = (mvbVar.x1 - mvbVar.A1) + hm.N(4.3f);
                    if (e > 0.0f) {
                    }
                    mvbVar2.c(f29, N42, (1.0f - e) * f19, mvbVar2.e, canvas);
                } else {
                    canvas3 = canvas;
                }
                mvbVar = mvbVar2;
                i4 = 1;
                if (mvbVar.c0 > i4) {
                    float f1782 = hvbVar3.e;
                    float f1792 = hvbVar3.h;
                    float f1802 = hvbVar3.g;
                    j = (long) ((f1792 - f1802) * f1782);
                    if (j > 68999) {
                    }
                }
                i = i4;
                e = mvbVar.c1.e(false, f25);
                float contentHeight22 = ((mvbVar.x1 - mvbVar.getContentHeight()) + mvbVar.A1) - hm.N(2.3f);
                float N422 = (mvbVar.x1 - mvbVar.A1) + hm.N(4.3f);
                if (e > 0.0f) {
                }
                mvbVar2.c(f29, N422, (1.0f - e) * f19, mvbVar2.e, canvas);
            } else {
                i = 1;
            }
            if (z2) {
                canvas.restore();
            }
        } else {
            i = 1;
        }
        if (mvbVar2.n1) {
            float f189 = 1.0f / (1000.0f / hm.r);
            float f190 = mvbVar2.o1;
            long L4 = (long) ((hm.L(32.0f) / mvbVar2.v1) * min * f189 * f190);
            if (mvbVar2.Y0) {
                mvbVar2.o1 = (f189 * 0.25f) + f190;
            }
            int i43 = mvbVar2.i1;
            if (i43 == 4 && (hvbVar2 = mvbVar2.h) != null) {
                float f191 = hvbVar2.g;
                long j12 = mvbVar2.f;
                long j13 = hvbVar2.e;
                float f192 = j13;
                if (f191 < j12 / f192) {
                    i3 = -1;
                } else if (hvbVar2.h > (j12 + min) / f192) {
                    i3 = i;
                } else {
                    mvbVar2.o1 = 1.0f;
                    i3 = 0;
                }
                long j14 = i3 * L4;
                mvbVar2.f = Utilities.k(j12 + j14, j13 - min, 0L);
                mvbVar2.e += j14;
                hvb hvbVar15 = mvbVar2.h;
                float f193 = (r3 - j12) / hvbVar15.e;
                if (f193 > 0.0f) {
                    f3 = 1.0f;
                    max = Math.min(1.0f - hvbVar15.h, f193);
                } else {
                    f3 = 1.0f;
                    max = Math.max(0.0f - hvbVar15.g, f193);
                }
                hvb hvbVar16 = mvbVar2.h;
                hvbVar16.g = Utilities.i(hvbVar16.g + max, f3, 0.0f);
                hvb hvbVar17 = mvbVar2.h;
                hvbVar17.h = Utilities.i(hvbVar17.h + max, f3, 0.0f);
                gvb gvbVar = mvbVar2.a;
                if (gvbVar != null) {
                    gvbVar.X(false, mvbVar2.h.g);
                    mvbVar2.a.P1(mvbVar2.h.h);
                }
                mvbVar2.invalidate();
            } else if (i43 == 8) {
                float f194 = mvbVar2.T;
                long j15 = mvbVar2.R;
                float f195 = (-j15) + 100;
                long j16 = mvbVar2.S;
                float f196 = j16;
                if (f194 < f195 / f196) {
                    i2 = -1;
                } else if (mvbVar2.U >= ((r8 + min) - 100) / f196) {
                    i2 = i;
                } else {
                    mvbVar2.o1 = 1.0f;
                    i2 = 0;
                }
                if (i2 != 0) {
                    if (mvbVar2.Q && (hvbVar = mvbVar2.h) != null) {
                        long j17 = j15 - (i2 * L4);
                        float f197 = hvbVar.h;
                        float f198 = hvbVar.e;
                        k = Utilities.k(j17, (long) ((f197 * f198) - (f194 * f196)), (long) ((hvbVar.g * f198) - (mvbVar2.U * f196)));
                        mvbVar2.R = k;
                    } else if (mvbVar2.H && mvbVar2.F) {
                        long j18 = j15 - (i2 * L4);
                        float f199 = mvbVar2.L;
                        float f200 = mvbVar2.I;
                        k = Utilities.k(j18, (long) ((f199 * f200) - (f194 * f196)), (long) ((mvbVar2.K * f200) - (mvbVar2.U * f196)));
                        mvbVar2.R = k;
                    } else {
                        k = Utilities.k(j15 - (i2 * L4), 0L, -(j16 - Math.min(mvbVar2.getBaseDuration(), mvbVar2.getMaxScrollDuration())));
                        mvbVar2.R = k;
                    }
                    float f201 = (-(k - j15)) / mvbVar2.S;
                    float min9 = f201 > 0.0f ? Math.min(1.0f - mvbVar2.U, f201) : Math.max(0.0f - mvbVar2.T, f201);
                    if (mvbVar2.h == null) {
                        float f202 = mvbVar2.e;
                        float f203 = mvbVar2.S;
                        mvbVar2.e = (long) Utilities.i((min9 * f203) + f202, f203, 0.0f);
                    }
                    mvbVar2.T = Utilities.i(mvbVar2.T + min9, 1.0f, 0.0f);
                    mvbVar2.U = Utilities.i(mvbVar2.U + min9, 1.0f, 0.0f);
                    gvb gvbVar2 = mvbVar2.a;
                    if (gvbVar2 != null) {
                        gvbVar2.E1(mvbVar2.T);
                        mvbVar2.a.s1(mvbVar2.U);
                        mvbVar2.a.C(mvbVar2.e, false);
                    }
                    mvbVar2.invalidate();
                } else {
                    mvbVar2.o1 = 1.0f;
                }
            } else {
                mvbVar2.o1 = 1.0f;
            }
        } else {
            mvbVar2.o1 = 1.0f;
        }
        int contentHeight3 = mvbVar2.getContentHeight();
        if (mvbVar2.c != contentHeight3) {
            mvbVar2.c = contentHeight3;
            Runnable runnable = mvbVar2.d;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void e(ViewGroup viewGroup, wqb wqbVar, tm0 tm0Var, feb febVar) {
        int i;
        int i2 = this.k1;
        final byte b = 0;
        final byte b2 = 2;
        try {
            if (i2 == 2 && this.O) {
                aqa aqaVar = new aqa(getContext(), 0);
                aqaVar.b = 0.0f;
                aqaVar.c = 1.5f;
                aqaVar.c(this.W);
                aqaVar.h = new rfc(this) { // from class: evb
                    public final /* synthetic */ mvb b;

                    {
                        this.b = this;
                    }

                    @Override // rfc
                    public final void a(Object obj) {
                        byte b3 = b;
                        mvb mvbVar = this.b;
                        Float f = (Float) obj;
                        switch (b3) {
                            case 0:
                                mvbVar.getClass();
                                mvbVar.W = f.floatValue();
                                gvb gvbVar = mvbVar.a;
                                if (gvbVar != null) {
                                    gvbVar.y(f.floatValue());
                                    break;
                                }
                                break;
                            case 1:
                                mvbVar.getClass();
                                mvbVar.M = f.floatValue();
                                gvb gvbVar2 = mvbVar.a;
                                if (gvbVar2 != null) {
                                    gvbVar2.s(f.floatValue());
                                    break;
                                }
                                break;
                            default:
                                mvbVar.h.i = f.floatValue();
                                gvb gvbVar3 = mvbVar.a;
                                if (gvbVar3 != null) {
                                    gvbVar3.H0(f.floatValue());
                                    break;
                                }
                                break;
                        }
                    }
                };
                long min = Math.min(getBaseDuration(), getMaxScrollDuration());
                int i3 = this.w1;
                int i4 = this.z1;
                int i5 = this.y1;
                float min2 = Math.min((i3 - i4) - i5, ((((hm.R1(this.U, 1.0f, this.g0.c) * this.S) + (this.R - this.f)) / min) * this.v1) + i4 + i5);
                bw5 G = bw5.G(viewGroup, wqbVar, this);
                G.p(aqaVar);
                G.n(true);
                G.b(R.drawable.msg_delete, nd6.M0(2131744345, null), new dvb(this, (byte) 1), false);
                G.W(5);
                G.a0 = true;
                G.b0((-(this.w1 - min2)) + hm.L(18.0f), this.G0.top);
                G.a0();
                G.S(tm0Var, -febVar.getX(), -febVar.getY());
                performHapticFeedback(0, 1);
            } else {
                final byte b3 = 1;
                if (i2 == 1 && this.F) {
                    aqa aqaVar2 = new aqa(getContext(), 0);
                    aqaVar2.b = 0.0f;
                    aqaVar2.c = 1.5f;
                    aqaVar2.c(this.M);
                    aqaVar2.h = new rfc(this) { // from class: evb
                        public final /* synthetic */ mvb b;

                        {
                            this.b = this;
                        }

                        @Override // rfc
                        public final void a(Object obj) {
                            byte b32 = b3;
                            mvb mvbVar = this.b;
                            Float f = (Float) obj;
                            switch (b32) {
                                case 0:
                                    mvbVar.getClass();
                                    mvbVar.W = f.floatValue();
                                    gvb gvbVar = mvbVar.a;
                                    if (gvbVar != null) {
                                        gvbVar.y(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    mvbVar.getClass();
                                    mvbVar.M = f.floatValue();
                                    gvb gvbVar2 = mvbVar.a;
                                    if (gvbVar2 != null) {
                                        gvbVar2.s(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    mvbVar.h.i = f.floatValue();
                                    gvb gvbVar3 = mvbVar.a;
                                    if (gvbVar3 != null) {
                                        gvbVar3.H0(f.floatValue());
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    long min3 = Math.min(getBaseDuration(), getMaxScrollDuration());
                    int i6 = this.w1;
                    int i7 = this.z1;
                    int i8 = this.y1;
                    float min4 = Math.min((i6 - i7) - i8, ((((hm.R1(this.L, 1.0f, this.e0.c) * this.I) + (this.J - this.f)) / min3) * this.v1) + i7 + i8);
                    bw5 G2 = bw5.G(viewGroup, wqbVar, this);
                    G2.p(aqaVar2);
                    G2.n(true);
                    G2.b(R.drawable.msg_delete, nd6.M0(2131744109, null), new dvb(this, b2), false);
                    G2.W(5);
                    G2.a0 = true;
                    G2.b0((-(this.w1 - min4)) + hm.L(18.0f), this.y0.top);
                    G2.a0();
                    G2.S(tm0Var, -febVar.getX(), -febVar.getY());
                    performHapticFeedback(0, 1);
                } else if (i2 == 0 && this.h != null) {
                    aqa aqaVar3 = new aqa(getContext(), 0);
                    aqaVar3.b = 0.0f;
                    aqaVar3.c = 1.5f;
                    aqaVar3.c(this.h.i);
                    aqaVar3.h = new rfc(this) { // from class: evb
                        public final /* synthetic */ mvb b;

                        {
                            this.b = this;
                        }

                        @Override // rfc
                        public final void a(Object obj) {
                            byte b32 = b2;
                            mvb mvbVar = this.b;
                            Float f = (Float) obj;
                            switch (b32) {
                                case 0:
                                    mvbVar.getClass();
                                    mvbVar.W = f.floatValue();
                                    gvb gvbVar = mvbVar.a;
                                    if (gvbVar != null) {
                                        gvbVar.y(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    mvbVar.getClass();
                                    mvbVar.M = f.floatValue();
                                    gvb gvbVar2 = mvbVar.a;
                                    if (gvbVar2 != null) {
                                        gvbVar2.s(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    mvbVar.h.i = f.floatValue();
                                    gvb gvbVar3 = mvbVar.a;
                                    if (gvbVar3 != null) {
                                        gvbVar3.H0(f.floatValue());
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    bw5 G3 = bw5.G(viewGroup, wqbVar, this);
                    G3.p(aqaVar3);
                    G3.W(5);
                    G3.a0 = true;
                    G3.b0(hm.L(18.0f), this.u0.top);
                    G3.a0();
                    G3.S(tm0Var, -febVar.getX(), -febVar.getY());
                    performHapticFeedback(0, 1);
                } else {
                    if (i2 != 3 || (i = this.l1) < 0) {
                        return;
                    }
                    ArrayList arrayList = this.s;
                    if (i >= arrayList.size()) {
                        return;
                    }
                    hvb hvbVar = (hvb) arrayList.get(this.l1);
                    aqa aqaVar4 = new aqa(getContext(), 0);
                    aqaVar4.b = 0.0f;
                    aqaVar4.c = 1.5f;
                    aqaVar4.c(hvbVar.i);
                    aqaVar4.h = new xt9(this, hvbVar, (byte) 19);
                    bw5 G4 = bw5.G(viewGroup, wqbVar, this);
                    G4.p(aqaVar4);
                    G4.W(5);
                    G4.a0 = true;
                    G4.b0(hm.L(18.0f), hvbVar.j.top);
                    G4.a0();
                    G4.S(tm0Var, -febVar.getX(), -febVar.getY());
                    performHapticFeedback(0, 1);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final long f() {
        return this.c0 * 59000;
    }

    public final long g() {
        return (long) Math.max(1000.0f, Math.min(getBaseDuration(), 59000L) * 0.15f);
    }

    public int getContentHeight() {
        return (int) (this.A1 + (this.h != null ? getVideoHeight() + hm.L(4.0f) : 0.0f) + (this.s.isEmpty() ? 0.0f : getCollageHeight() + hm.L(4.0f)) + (this.F ? getRoundHeight() + hm.L(4.0f) : 0.0f) + (this.O ? hm.L(4.0f) + getAudioHeight() : 0.0f) + this.A1);
    }

    public int getMaxCount() {
        return this.c0;
    }

    public long getMaxScrollDuration() {
        if (this.s.isEmpty()) {
            return Math.max(120000L, (long) (f() * 1.5f));
        }
        return 70000L;
    }

    public int getTimelineHeight() {
        return hm.U1(this.j0.c, hm.L(28.0f) + this.A1 + this.A1, getContentHeight());
    }

    public final void h(float f) {
        float f2;
        float f3;
        float f4;
        long j;
        long j2;
        long j3;
        long j4;
        long k;
        long k2;
        hvb hvbVar = this.h;
        if (hvbVar == null && !this.F) {
            long j5 = this.R;
            long k3 = Utilities.k(j5 + ((long) f), 0L, -(this.S - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.R = k3;
            float f5 = k3 - j5;
            this.T = Utilities.i(this.T - (f5 / this.S), 1.0f, 0.0f);
            this.U = Utilities.i(this.U - (f5 / this.S), 1.0f, 0.0f);
            gvb gvbVar = this.a;
            if (gvbVar != null) {
                gvbVar.E1(this.T);
                this.a.s1(this.U);
            }
        } else if (this.Q) {
            if (hvbVar != null) {
                float f6 = hvbVar.g;
                long j6 = hvbVar.e;
                f2 = j6 * f6;
                float f7 = hvbVar.h;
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
                gvb gvbVar2 = this.a;
                if (gvbVar2 != null) {
                    gvbVar2.E1(this.T);
                    this.a.s1(this.U);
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
                gvb gvbVar3 = this.a;
                if (gvbVar3 != null) {
                    gvbVar3.E1(this.T);
                    this.a.s1(this.U);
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
        gvb gvbVar4 = this.a;
        if (gvbVar4 != null) {
            gvbVar4.g2(this.R + ((long) (this.T * this.S)));
        }
        if (!this.n1) {
            gvb gvbVar5 = this.a;
            if (gvbVar5 != null) {
                gvbVar5.v0(true);
                hvb hvbVar2 = this.h;
                if (hvbVar2 != null) {
                    long j18 = this.R + ((long) (this.T * this.S));
                    float f17 = hvbVar2.h;
                    float f18 = hvbVar2.e;
                    k2 = Utilities.k(j18, (long) (f17 * f18), (long) (hvbVar2.g * f18));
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
                    this.c1.e(true, 1.0f);
                }
                gvb gvbVar6 = this.a;
                this.e = k2;
                gvbVar6.C(k2, false);
                return;
            }
            if (!this.s1) {
                return;
            }
        }
        hvb hvbVar3 = this.h;
        if (hvbVar3 != null) {
            long j21 = this.R + ((long) (this.T * this.S));
            float f22 = hvbVar3.h;
            float f23 = hvbVar3.e;
            k = Utilities.k(j21, (long) (f22 * f23), (long) (hvbVar3.g * f23));
            this.e = k;
        } else if (!this.F || hvbVar3 == null) {
            float f24 = this.T;
            long j22 = this.S;
            k = Utilities.k((long) (f24 * j22), j22, 0L);
            this.e = k;
        } else {
            long j23 = this.R + ((long) (this.T * this.S));
            float f25 = this.L;
            float f26 = hvbVar3.e;
            k = Utilities.k(j23, (long) (f25 * f26), (long) (this.K * f26));
            this.e = k;
        }
        gvb gvbVar7 = this.a;
        if (gvbVar7 != null) {
            gvbVar7.C(k, false);
        }
    }

    public final void i(hvb hvbVar, float f) {
        long k;
        long k2;
        long j;
        long j2;
        long j3;
        long j4;
        if (hvbVar != null) {
            hvb hvbVar2 = this.w;
            if (hvbVar2 != hvbVar && hvbVar2 != null) {
                if (this.n == this.s.indexOf(hvbVar)) {
                    hvb hvbVar3 = this.w;
                    float f2 = hvbVar3.e;
                    float f3 = hvbVar.h;
                    float f4 = hvbVar.e;
                    long j5 = (long) ((f2 * 1.0f) - (f3 * f4));
                    float f5 = hvbVar.g;
                    long j6 = (long) ((f2 * 0.0f) - (f5 * f4));
                    float min = Math.min(f3 - f5, ((hvbVar3.h - hvbVar3.g) * f2) / f4);
                    long j7 = hvbVar.f;
                    long j8 = (long) f;
                    long j9 = j7 + j8;
                    if (j9 > j5) {
                        float i = Utilities.i((((this.w.h * r2.e) - j7) - j8) / hvbVar.e, 1.0f, min);
                        hvbVar.h = i;
                        float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                        hvbVar.g = i2;
                        hvb hvbVar4 = this.w;
                        float f6 = hvbVar4.h;
                        float f7 = hvbVar4.e;
                        float f8 = hvbVar.h;
                        float f9 = hvbVar.e;
                        long j10 = (long) ((f6 * f7) - (f8 * f9));
                        long j11 = (long) ((hvbVar4.g * f7) - (i2 * f9));
                        if (j10 < j11) {
                            j4 = j11;
                            j3 = j10;
                        } else {
                            j3 = j11;
                            j4 = j10;
                        }
                        hvbVar.f = Utilities.k(hvbVar.f + j8, j4, j3);
                        gvb gvbVar = this.a;
                        if (gvbVar != null) {
                            gvbVar.p1(hvbVar.g, hvbVar.a);
                            this.a.O1(hvbVar.h, hvbVar.a);
                        }
                    } else if (j9 < j6) {
                        float i3 = Utilities.i((((this.w.g * r2.e) - j7) - j8) / hvbVar.e, 1.0f - min, 0.0f);
                        hvbVar.g = i3;
                        float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                        hvbVar.h = i4;
                        hvb hvbVar5 = this.w;
                        float f10 = hvbVar5.h;
                        float f11 = hvbVar5.e;
                        float f12 = hvbVar.e;
                        long j12 = (long) ((f10 * f11) - (i4 * f12));
                        long j13 = (long) ((hvbVar5.g * f11) - (hvbVar.g * f12));
                        if (j12 < j13) {
                            j2 = j13;
                            j = j12;
                        } else {
                            j = j13;
                            j2 = j12;
                        }
                        hvbVar.f = Utilities.k(hvbVar.f + j8, j2, j);
                        gvb gvbVar2 = this.a;
                        if (gvbVar2 != null) {
                            gvbVar2.p1(hvbVar.g, hvbVar.a);
                            this.a.O1(hvbVar.h, hvbVar.a);
                        }
                    } else {
                        hvbVar.f = j9;
                    }
                } else {
                    long j14 = hvbVar.f + ((long) f);
                    float baseDuration = getBaseDuration();
                    float f13 = hvbVar.e;
                    hvbVar.f = Utilities.k(j14, (long) (baseDuration - (hvbVar.h * f13)), (long) ((-hvbVar.g) * f13));
                }
            }
            invalidate();
            gvb gvbVar3 = this.a;
            if (gvbVar3 != null) {
                gvbVar3.b2(hvbVar.a, hvbVar.f);
            }
            if (!this.n1) {
                gvb gvbVar4 = this.a;
                if (gvbVar4 != null) {
                    gvbVar4.v0(true);
                    hvb hvbVar6 = this.w;
                    if (hvbVar6 == hvbVar || hvbVar6 == null) {
                        float f14 = hvbVar.g;
                        long j15 = hvbVar.e;
                        k2 = Utilities.k((long) (f14 * j15), j15, 0L);
                    } else {
                        long j16 = hvbVar.f + ((long) (hvbVar.g * hvbVar.e));
                        float f15 = hvbVar6.h;
                        float f16 = hvbVar6.e;
                        k2 = Utilities.k(j16, (long) (f15 * f16), (long) (hvbVar6.g * f16));
                    }
                    hvb hvbVar7 = this.w;
                    if (hvbVar7 != hvbVar && hvbVar7 != null && Math.abs(this.e - k2) > 400) {
                        this.d1 = this.e;
                        this.c1.e(true, 1.0f);
                    }
                    gvb gvbVar5 = this.a;
                    this.e = k2;
                    gvbVar5.C(k2, false);
                    return;
                }
                if (!this.s1) {
                    return;
                }
            }
            hvb hvbVar8 = this.w;
            if (hvbVar8 == hvbVar || hvbVar8 == null) {
                float f17 = hvbVar.g;
                long j17 = hvbVar.e;
                k = Utilities.k((long) (f17 * j17), j17, 0L);
                this.e = k;
            } else {
                long j18 = hvbVar.f + ((long) (hvbVar.g * hvbVar.e));
                float f18 = hvbVar8.h;
                float f19 = hvbVar8.e;
                k = Utilities.k(j18, (long) (f18 * f19), (long) (hvbVar8.g * f19));
                this.e = k;
            }
            gvb gvbVar6 = this.a;
            if (gvbVar6 != null) {
                gvbVar6.C(k, false);
            }
        }
    }

    public final void j(float f) {
        long j;
        long j2;
        long j3;
        long j4;
        long k;
        long k2;
        hvb hvbVar = this.h;
        if (hvbVar == null) {
            long j5 = this.J;
            long k3 = Utilities.k(j5 + ((long) f), 0L, -(this.I - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.J = k3;
            float f2 = k3 - j5;
            this.K = Utilities.i(this.K - (f2 / this.I), 1.0f, 0.0f);
            this.L = Utilities.i(this.L - (f2 / this.I), 1.0f, 0.0f);
            gvb gvbVar = this.a;
            if (gvbVar != null) {
                gvbVar.m0(this.K);
                this.a.Z1(this.L);
            }
        } else if (this.H) {
            float f3 = hvbVar.h;
            float f4 = hvbVar.e;
            float f5 = this.L;
            float f6 = this.I;
            long j6 = (long) ((f3 * f4) - (f5 * f6));
            float f7 = hvbVar.g;
            float f8 = this.K;
            long j7 = (long) ((f7 * f4) - (f8 * f6));
            float min = Math.min(f5 - f8, ((f3 - f7) * f4) / f6);
            long j8 = this.J;
            long j9 = (long) f;
            long j10 = j8 + j9;
            if (j10 > j6) {
                float i = Utilities.i((((this.h.h * r1.e) - j8) - j9) / this.I, 1.0f, min);
                this.L = i;
                float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                this.K = i2;
                hvb hvbVar2 = this.h;
                float f9 = hvbVar2.h;
                float f10 = hvbVar2.e;
                float f11 = this.L;
                float f12 = this.I;
                long j11 = (long) ((f9 * f10) - (f11 * f12));
                long j12 = (long) ((hvbVar2.g * f10) - (i2 * f12));
                if (j11 < j12) {
                    j4 = j12;
                    j3 = j11;
                } else {
                    j3 = j12;
                    j4 = j11;
                }
                this.J = Utilities.k(this.J + j9, j4, j3);
                gvb gvbVar2 = this.a;
                if (gvbVar2 != null) {
                    gvbVar2.m0(this.K);
                    this.a.Z1(this.L);
                }
            } else if (j10 < j7) {
                float i3 = Utilities.i((((this.h.g * r1.e) - j8) - j9) / this.I, 1.0f - min, 0.0f);
                this.K = i3;
                float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                this.L = i4;
                hvb hvbVar3 = this.h;
                float f13 = hvbVar3.h;
                float f14 = hvbVar3.e;
                float f15 = this.I;
                long j13 = (long) ((f13 * f14) - (i4 * f15));
                long j14 = (long) ((hvbVar3.g * f14) - (this.K * f15));
                if (j13 < j14) {
                    j2 = j14;
                    j = j13;
                } else {
                    j = j14;
                    j2 = j13;
                }
                this.J = Utilities.k(this.J + j9, j2, j);
                gvb gvbVar3 = this.a;
                if (gvbVar3 != null) {
                    gvbVar3.m0(this.K);
                    this.a.Z1(this.L);
                }
            } else {
                this.J = j10;
            }
        } else {
            long j15 = this.J + ((long) f);
            float baseDuration = getBaseDuration();
            float f16 = this.I;
            this.J = Utilities.k(j15, (long) (baseDuration - (this.L * f16)), (long) ((-this.K) * f16));
        }
        invalidate();
        gvb gvbVar4 = this.a;
        if (gvbVar4 != null) {
            gvbVar4.c1(this.J + ((long) (this.K * this.I)));
        }
        if (!this.n1) {
            gvb gvbVar5 = this.a;
            if (gvbVar5 != null) {
                gvbVar5.v0(true);
                hvb hvbVar4 = this.h;
                if (hvbVar4 != null) {
                    long j16 = this.J + ((long) (this.K * this.I));
                    float f17 = hvbVar4.h;
                    float f18 = hvbVar4.e;
                    k2 = Utilities.k(j16, (long) (f17 * f18), (long) (hvbVar4.g * f18));
                } else {
                    float f19 = this.K;
                    long j17 = this.I;
                    k2 = Utilities.k((long) (f19 * j17), j17, 0L);
                }
                if (this.h != null && Math.abs(this.e - k2) > 400) {
                    this.d1 = this.e;
                    this.c1.e(true, 1.0f);
                }
                gvb gvbVar6 = this.a;
                this.e = k2;
                gvbVar6.C(k2, false);
                return;
            }
            if (!this.s1) {
                return;
            }
        }
        hvb hvbVar5 = this.h;
        if (hvbVar5 != null) {
            long j18 = this.J + ((long) (this.K * this.I));
            float f20 = hvbVar5.h;
            float f21 = hvbVar5.e;
            k = Utilities.k(j18, (long) (f20 * f21), (long) (hvbVar5.g * f21));
            this.e = k;
        } else {
            float f22 = this.K;
            long j19 = this.I;
            k = Utilities.k((long) (f22 * j19), j19, 0L);
            this.e = k;
        }
        gvb gvbVar7 = this.a;
        if (gvbVar7 != null) {
            gvbVar7.C(k, false);
        }
    }

    public final void k() {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        hvb hvbVar = this.h;
        float f = (hvbVar.h + hvbVar.g) / 2.0f;
        long j = hvbVar.e;
        this.f = Utilities.k((long) ((f * j) - (min / 2.0f)), j - min, 0L);
        invalidate();
    }

    public final void l(boolean z) {
        if (z && this.F) {
            this.H = true;
            this.Q = false;
        } else {
            this.H = false;
            this.Q = this.O && this.h == null;
        }
        invalidate();
    }

    public final boolean m(boolean z, float f) {
        hvb hvbVar = this.h;
        ArrayList arrayList = this.s;
        if (hvbVar == null && !this.O && arrayList.isEmpty()) {
            return false;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float f2 = ((f - this.z1) - this.y1) / this.v1;
        hvb hvbVar2 = this.w;
        long j = hvbVar2 != null ? (long) ((hvbVar2.g * hvbVar2.e) + hvbVar2.f) : 0L;
        float f3 = f2 * min;
        if (hvbVar2 == null) {
            j = this.h == null ? this.R : 0L;
        }
        long i = (long) Utilities.i((f3 - j) + this.f, getBaseDuration(), 0.0f);
        hvb hvbVar3 = this.h;
        if (hvbVar3 != null) {
            float f4 = i / hvbVar3.e;
            if (f4 < hvbVar3.g || f4 > hvbVar3.h) {
                return false;
            }
        }
        hvb hvbVar4 = this.w;
        if (hvbVar4 != null && (i < 0 || i >= ((long) ((hvbVar4.h - hvbVar4.g) * hvbVar4.e)))) {
            return false;
        }
        if (this.O && hvbVar3 == null && arrayList.isEmpty()) {
            float f5 = i / this.S;
            if (f5 < this.T || f5 > this.U) {
                return false;
            }
        }
        this.e = i;
        invalidate();
        gvb gvbVar = this.a;
        if (gvbVar != null) {
            gvbVar.C(i, z);
        }
        kta ktaVar = this.e1;
        if (ktaVar != null) {
            hm.r(ktaVar);
            this.e1 = null;
        }
        if (!z) {
            return true;
        }
        kta ktaVar2 = new kta(this, i, (byte) 7);
        this.e1 = ktaVar2;
        hm.d3(ktaVar2, 150L);
        return true;
    }

    public final void n(String str, long j, long j2, float f, float f2, float f3, boolean z) {
        boolean z2;
        long j3;
        boolean z3;
        hvb hvbVar;
        if (TextUtils.equals(this.G, str)) {
            return;
        }
        kvb kvbVar = this.N;
        if (kvbVar != null) {
            kvbVar.a();
            this.N = null;
        }
        long j4 = this.I;
        byte b = 0;
        if (str != null) {
            this.G = str;
            this.I = j;
            this.J = j2 - ((long) (j * f));
            this.K = f;
            this.L = f2;
            this.M = f3;
            if (getMeasuredWidth() <= 0 || this.N != null || ((hvbVar = this.h) != null && hvbVar.e < 1)) {
                z2 = false;
                j3 = j4;
                z3 = true;
            } else {
                String str2 = this.G;
                int i = this.w1;
                int i2 = this.z1;
                int i3 = (i - i2) - i2;
                int L = hm.L(38.0f);
                long j5 = this.I;
                Long valueOf = j5 > 2 ? Long.valueOf(j5) : null;
                hvb hvbVar2 = this.h;
                j3 = j4;
                z2 = false;
                z3 = true;
                this.N = new kvb(this, false, str2, i3, L, valueOf, hvbVar2 != null ? hvbVar2.e : getMaxScrollDuration(), -1L, -1L, new dvb(this, b));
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
            p();
        }
        if (this.O && this.F && this.h == null) {
            this.T = 0.0f;
            this.U = Utilities.i(j / this.S, 1.0f, 0.0f);
        }
        if (!z) {
            this.e0.f(this.H, z3);
            this.g0.f(this.Q, z3);
            this.d0.f(this.F, z3);
        }
        invalidate();
    }

    public final void o(boolean z, String str, long j, float f) {
        hvb hvbVar = this.h;
        if (TextUtils.equals(hvbVar == null ? null : hvbVar.d, str)) {
            return;
        }
        hvb hvbVar2 = this.h;
        if (hvbVar2 != null) {
            kvb kvbVar = hvbVar2.c;
            if (kvbVar != null) {
                kvbVar.a();
                this.h.c = null;
            }
            this.h = null;
        }
        if (str != null) {
            this.f = 0L;
            hvb hvbVar3 = new hvb(this);
            this.h = hvbVar3;
            hvbVar3.b = z;
            hvbVar3.d = str;
            hvbVar3.e = j;
            hvbVar3.i = f;
            hvbVar3.a(false);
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

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.M0.setTextSize(hm.L(12.0f));
        this.Q0.setTextSize(hm.L(12.0f));
        int L = hm.L(12.0f);
        this.z1 = L;
        int L2 = hm.L(5.0f);
        this.A1 = L2;
        setPadding(L, L2, hm.L(12.0f), hm.L(5.0f));
        int size = View.MeasureSpec.getSize(i);
        this.w1 = size;
        int L3 = hm.L(388.0f);
        this.x1 = L3;
        setMeasuredDimension(size, L3);
        int L4 = hm.L(10.0f);
        this.y1 = L4;
        this.v1 = (this.w1 - (L4 << 1)) - (this.z1 << 1);
        hvb hvbVar = this.h;
        if (hvbVar != null && hvbVar.d != null && hvbVar.c == null) {
            hvbVar.a(false);
        }
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                hvb hvbVar2 = (hvb) obj;
                if (hvbVar2.d != null && hvbVar2.c == null) {
                    hvbVar2.a(false);
                    hvbVar2.b();
                }
            }
        }
        if (this.P == null || this.b0 != null) {
            return;
        }
        p();
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0775  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0d6c  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x0d96  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        kta ktaVar;
        boolean z2;
        VelocityTracker velocityTracker;
        gvb gvbVar;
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
        float z3;
        float x;
        float z4;
        boolean z5;
        float x2;
        boolean z6;
        gvb gvbVar2;
        int i;
        float f;
        float f2;
        boolean z7;
        float f3;
        float i2;
        gvb gvbVar3;
        gvb gvbVar4;
        float f4;
        float f5;
        hvb hvbVar = this.h;
        ArrayList arrayList = this.s;
        if (hvbVar != null || !arrayList.isEmpty() || this.O || this.F) {
            float timelineHeight = this.x1 - getTimelineHeight();
            if (motionEvent.getAction() != 0 || motionEvent.getY() >= timelineHeight) {
                long currentTimeMillis = System.currentTimeMillis();
                int action = motionEvent.getAction();
                vx9 vx9Var = this.X0;
                pza pzaVar = this.Z0;
                if (action == 0) {
                    kta ktaVar2 = this.e1;
                    if (ktaVar2 != null) {
                        hm.r(ktaVar2);
                        this.e1 = null;
                    }
                    vx9Var.a();
                    this.j1 = -1;
                    this.i1 = b(motionEvent);
                    this.k1 = -1;
                    this.l1 = -1;
                    int i3 = this.x1 - this.A1;
                    if (!this.k0) {
                        if (this.p0.contains(motionEvent.getX(), motionEvent.getY())) {
                            this.k1 = 10;
                            this.i1 = -1;
                        }
                    }
                    float f6 = 2.0f;
                    if (this.k1 != -1 || this.h == null) {
                        f4 = 4.0f;
                    } else {
                        float f7 = i3;
                        if (motionEvent.getY() < f7) {
                            f4 = 4.0f;
                            if (motionEvent.getY() > (f7 - getVideoHeight()) - hm.L(2.0f)) {
                                this.k1 = 0;
                            }
                        } else {
                            f4 = 4.0f;
                        }
                        i3 = (int) (f7 - (getVideoHeight() + hm.L(f4)));
                    }
                    if (this.k1 == -1 && !arrayList.isEmpty()) {
                        int i4 = 0;
                        while (i4 < arrayList.size()) {
                            f5 = f6;
                            float U1 = hm.U1(((hvb) arrayList.get(i4)).k.c, hm.L(28.0f), hm.L(38.0f));
                            float f8 = i3;
                            if (motionEvent.getY() < f8 && motionEvent.getY() > (f8 - U1) - hm.L(f5)) {
                                this.k1 = 3;
                                this.l1 = i4;
                                break;
                            }
                            i3 = (int) (f8 - (U1 + hm.L(f4)));
                            i4++;
                            f6 = f5;
                        }
                    }
                    f5 = f6;
                    if (this.k1 == -1 && this.F) {
                        float f9 = i3;
                        if (motionEvent.getY() < f9 && motionEvent.getY() > (f9 - getRoundHeight()) - hm.L(f5)) {
                            this.k1 = 1;
                        }
                        i3 = (int) (f9 - (getRoundHeight() + hm.L(f4)));
                    }
                    if (this.k1 == -1 && this.O) {
                        float f10 = i3;
                        if (motionEvent.getY() < f10 && motionEvent.getY() > (f10 - getAudioHeight()) - hm.L(f5)) {
                            this.k1 = 2;
                        }
                        getAudioHeight();
                        Typeface typeface = hm.a;
                    }
                    this.g1 = System.currentTimeMillis();
                    int i5 = this.i1;
                    this.m1 = i5 == 0 || i5 == -1 || i5 == 1;
                    this.p1 = false;
                    if (i5 == 1 || i5 == 5 || i5 == 8) {
                        this.q1 = VelocityTracker.obtain();
                    } else {
                        VelocityTracker velocityTracker7 = this.q1;
                        if (velocityTracker7 != null) {
                            velocityTracker7.recycle();
                            this.q1 = null;
                        }
                    }
                    this.o1 = 1.0f;
                    this.n1 = false;
                    this.h1 = motionEvent.getX();
                    if (!this.Y0) {
                        hm.r(pzaVar);
                        hm.d3(pzaVar, ViewConfiguration.getLongPressTimeout());
                    }
                } else if (motionEvent.getAction() == 2) {
                    float x3 = motionEvent.getX() - this.h1;
                    if (this.k0 && (this.n1 || Math.abs(x3) > hm.e)) {
                        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
                        hvb hvbVar2 = this.h;
                        if (hvbVar2 != null) {
                            int i6 = this.i1;
                            if (i6 == 1) {
                                this.f = (long) Utilities.i(this.f - ((x3 / this.v1) * min), hvbVar2.e - min, 0.0f);
                                invalidate();
                                if (!this.n1) {
                                    this.o1 = 1.0f;
                                }
                                this.n1 = true;
                                this.m1 = false;
                            } else if (i6 == 2 || i6 == 3 || i6 == 4) {
                                float f11 = hvbVar2.e;
                                float f12 = (min / f11) * (x3 / this.v1);
                                if (i6 == 2) {
                                    hvbVar2.g = Utilities.i(hvbVar2.g + f12, hvbVar2.h - (1000.0f / f11), 0.0f);
                                    gvb gvbVar5 = this.a;
                                    if (gvbVar5 != null) {
                                        gvbVar5.X(false, this.h.g);
                                    }
                                    hvb hvbVar3 = this.h;
                                    float f13 = hvbVar3.h - hvbVar3.g;
                                    float f14 = f();
                                    hvb hvbVar4 = this.h;
                                    if (f13 > f14 / hvbVar4.e) {
                                        hvbVar4.h = ow6.z(f(), this.h.e, hvbVar4.g, 1.0f);
                                        gvb gvbVar6 = this.a;
                                        if (gvbVar6 != null) {
                                            gvbVar6.P1(this.h.h);
                                        }
                                    }
                                } else if (i6 == 3) {
                                    hvbVar2.h = Utilities.i(hvbVar2.h + f12, 1.0f, (1000.0f / f11) + hvbVar2.g);
                                    gvb gvbVar7 = this.a;
                                    if (gvbVar7 != null) {
                                        gvbVar7.P1(this.h.h);
                                    }
                                    hvb hvbVar5 = this.h;
                                    float f15 = hvbVar5.h - hvbVar5.g;
                                    float f16 = f();
                                    hvb hvbVar6 = this.h;
                                    if (f15 > f16 / hvbVar6.e) {
                                        hvbVar6.g = bq1.x(f(), this.h.e, hvbVar6.h, 0.0f);
                                        gvb gvbVar8 = this.a;
                                        if (gvbVar8 != null) {
                                            gvbVar8.X(false, this.h.g);
                                        }
                                    }
                                } else if (i6 == 4) {
                                    float min2 = f12 > 0.0f ? Math.min(1.0f - hvbVar2.h, f12) : Math.max(-hvbVar2.g, f12);
                                    hvb hvbVar7 = this.h;
                                    float f17 = hvbVar7.g + min2;
                                    hvbVar7.g = f17;
                                    hvbVar7.h += min2;
                                    gvb gvbVar9 = this.a;
                                    if (gvbVar9 != null) {
                                        gvbVar9.X(false, f17);
                                        this.a.P1(this.h.h);
                                    }
                                }
                                float f18 = this.e;
                                hvb hvbVar8 = this.h;
                                float f19 = hvbVar8.e;
                                float f20 = f18 / f19;
                                float f21 = hvbVar8.g;
                                if (f20 < f21 || f20 > hvbVar8.h) {
                                    long j5 = (long) (f21 * f19);
                                    this.e = j5;
                                    gvb gvbVar10 = this.a;
                                    if (gvbVar10 != null) {
                                        gvbVar10.C(j5, false);
                                    }
                                }
                                invalidate();
                                if (!this.n1) {
                                    this.o1 = 1.0f;
                                }
                                this.n1 = true;
                                this.m1 = false;
                            }
                            this.h1 = motionEvent.getX();
                        }
                        int i7 = this.i1;
                        if (i7 == 6 || i7 == 7 || i7 == 8) {
                            float f22 = (min / this.S) * (x3 / this.v1);
                            if (i7 == 6) {
                                float g = this.U - (g() / this.S);
                                float max = Math.max(0L, this.f - this.R);
                                float f23 = this.S;
                                float f24 = max / f23;
                                hvb hvbVar9 = this.h;
                                if (hvbVar9 != null) {
                                    x = bq1.f((hvbVar9.g * hvbVar9.e) + this.f, this.R, f23, f24);
                                } else {
                                    hvb hvbVar10 = this.w;
                                    if (hvbVar10 != null) {
                                        x = bq1.f((hvbVar10.g * hvbVar10.e) + this.f, this.R, f23, f24);
                                    } else if (this.F) {
                                        x = bq1.f((this.K * this.I) + this.f, this.R, f23, f24);
                                    } else {
                                        x = bq1.x(f(), this.S, this.U, f24);
                                        if (!this.p1 && f22 < 0.0f && this.T <= this.U - (f() / this.S)) {
                                            this.i1 = 8;
                                        }
                                    }
                                }
                                float f25 = this.T;
                                float i8 = Utilities.i(f25 + f22, g, x);
                                this.T = i8;
                                if (Math.abs(f25 - i8) > 0.01f) {
                                    this.p1 = true;
                                }
                                gvb gvbVar11 = this.a;
                                if (gvbVar11 != null) {
                                    gvbVar11.g2(this.R + ((long) (this.T * this.S)));
                                }
                                gvb gvbVar12 = this.a;
                                if (gvbVar12 != null) {
                                    gvbVar12.E1(this.T);
                                }
                            } else if (i7 == 7) {
                                float min3 = Math.min(1.0f, Math.max(0L, (this.f - this.R) + min) / this.S);
                                float f26 = this.T;
                                float g2 = g();
                                float f27 = this.S;
                                float f28 = (g2 / f27) + f26;
                                hvb hvbVar11 = this.h;
                                if (hvbVar11 != null) {
                                    z3 = Math.min(min3, (((hvbVar11.h * hvbVar11.e) + this.f) - this.R) / f27);
                                } else {
                                    hvb hvbVar12 = this.w;
                                    if (hvbVar12 != null) {
                                        z3 = Math.min(min3, (((hvbVar12.h * hvbVar12.e) + this.f) - this.R) / f27);
                                    } else if (this.F) {
                                        z3 = Math.min(min3, (((this.L * this.I) + this.f) - this.R) / f27);
                                    } else {
                                        z3 = ow6.z(f(), this.S, this.T, min3);
                                        if (!this.p1 && f22 > 0.0f) {
                                            if (this.U >= (f() / this.S) + this.T) {
                                                this.i1 = 8;
                                            }
                                        }
                                    }
                                }
                                float f29 = this.U;
                                float i9 = Utilities.i(f29 + f22, z3, f28);
                                this.U = i9;
                                if (Math.abs(f29 - i9) > 0.01f) {
                                    this.p1 = true;
                                }
                                gvb gvbVar13 = this.a;
                                if (gvbVar13 != null) {
                                    gvbVar13.s1(this.U);
                                }
                            }
                            if (this.i1 == 8) {
                                float min4 = f22 > 0.0f ? Math.min(Math.max(0.0f, Math.min(1.0f, Math.max(0L, (this.f - this.R) + min) / this.S) - this.U), f22) : Math.max(Math.min(0.0f, (Math.max(0L, this.f - this.R) / this.S) - this.T), f22);
                                float f30 = this.T + min4;
                                this.T = f30;
                                this.U += min4;
                                gvb gvbVar14 = this.a;
                                if (gvbVar14 != null) {
                                    gvbVar14.E1(f30);
                                    this.a.g2(this.R + ((long) (this.T * this.S)));
                                    this.a.s1(this.U);
                                }
                                gvb gvbVar15 = this.a;
                                if (gvbVar15 != null) {
                                    gvbVar15.v0(true);
                                }
                            }
                            if (this.h == null && !this.F) {
                                this.e = (long) (this.T * this.S);
                                gvb gvbVar16 = this.a;
                                if (gvbVar16 != null) {
                                    gvbVar16.v0(true);
                                    this.a.C(this.e, false);
                                }
                            }
                            invalidate();
                            if (!this.n1) {
                                this.o1 = 1.0f;
                            }
                            this.n1 = true;
                            this.m1 = false;
                        } else if (i7 == 10 || i7 == 11 || i7 == 12) {
                            float f31 = (min / this.I) * (x3 / this.v1);
                            if (i7 == 10) {
                                float g3 = this.L - (g() / this.I);
                                float max2 = Math.max(0L, this.f - this.J);
                                float f32 = this.I;
                                float f33 = max2 / f32;
                                hvb hvbVar13 = this.h;
                                if (hvbVar13 != null) {
                                    x2 = bq1.f((hvbVar13.g * hvbVar13.e) + this.f, this.J, f32, f33);
                                } else {
                                    hvb hvbVar14 = this.w;
                                    if (hvbVar14 != null) {
                                        x2 = bq1.f((hvbVar14.g * hvbVar14.e) + this.f, this.J, f32, f33);
                                    } else {
                                        x2 = bq1.x(f(), this.I, this.L, f33);
                                        if (!this.p1 && f31 < 0.0f && this.K <= this.L - (f() / this.I)) {
                                            this.i1 = 8;
                                        }
                                    }
                                }
                                float f34 = this.K;
                                float i10 = Utilities.i(f34 + f31, g3, x2);
                                this.K = i10;
                                if (Math.abs(f34 - i10) > 0.01f) {
                                    this.p1 = true;
                                }
                                gvb gvbVar17 = this.a;
                                if (gvbVar17 != null) {
                                    gvbVar17.c1(this.J + ((long) (this.K * this.I)));
                                }
                                gvb gvbVar18 = this.a;
                                if (gvbVar18 != null) {
                                    gvbVar18.m0(this.K);
                                }
                            } else if (i7 == 11) {
                                float min5 = Math.min(1.0f, Math.max(0L, (this.f - this.J) + min) / this.I);
                                float f35 = this.K;
                                float g4 = g();
                                float f36 = this.I;
                                float f37 = (g4 / f36) + f35;
                                hvb hvbVar15 = this.h;
                                if (hvbVar15 != null) {
                                    min5 = Math.min(min5, (((hvbVar15.h * hvbVar15.e) + this.f) - this.J) / f36);
                                }
                                hvb hvbVar16 = this.w;
                                if (hvbVar16 != null) {
                                    z4 = Math.min(min5, (((hvbVar16.h * hvbVar16.e) + this.f) - this.J) / this.I);
                                } else {
                                    z4 = ow6.z(f(), this.I, this.K, min5);
                                    if (!this.p1 && f31 > 0.0f) {
                                        if (this.L >= (f() / this.I) + this.K) {
                                            this.i1 = 8;
                                        }
                                    }
                                }
                                float f38 = this.L;
                                float i11 = Utilities.i(f38 + f31, z4, f37);
                                this.L = i11;
                                if (Math.abs(f38 - i11) > 0.01f) {
                                    this.p1 = true;
                                }
                                gvb gvbVar19 = this.a;
                                if (gvbVar19 != null) {
                                    gvbVar19.Z1(this.L);
                                }
                            }
                            if (this.i1 == 12) {
                                float min6 = f31 > 0.0f ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - this.J) + min) / this.I) - this.L, f31) : Math.max((Math.max(0L, this.f - this.J) / this.I) - this.K, f31);
                                float f39 = this.K + min6;
                                this.K = f39;
                                this.L += min6;
                                gvb gvbVar20 = this.a;
                                if (gvbVar20 != null) {
                                    gvbVar20.m0(f39);
                                    this.a.c1(this.J + ((long) (this.K * this.I)));
                                    this.a.Z1(this.L);
                                }
                                gvb gvbVar21 = this.a;
                                if (gvbVar21 != null) {
                                    gvbVar21.v0(true);
                                }
                            }
                            if (this.h == null) {
                                this.e = (long) (this.K * this.I);
                                gvb gvbVar22 = this.a;
                                if (gvbVar22 != null) {
                                    gvbVar22.v0(true);
                                    z5 = false;
                                    this.a.C(this.e, false);
                                    invalidate();
                                    if (!this.n1) {
                                        this.o1 = 1.0f;
                                    }
                                    this.n1 = true;
                                    this.m1 = z5;
                                }
                            }
                            z5 = false;
                            invalidate();
                            if (!this.n1) {
                            }
                            this.n1 = true;
                            this.m1 = z5;
                        } else {
                            int i12 = this.j1;
                            if (i12 < 0 || i12 >= arrayList.size() || !((i = this.i1) == 13 || i == 14 || i == 15)) {
                                int i13 = this.i1;
                                if (i13 == 5) {
                                    h((x3 / this.v1) * min);
                                    if (!this.n1) {
                                        this.o1 = 1.0f;
                                    }
                                    this.n1 = true;
                                    this.m1 = false;
                                } else if (i13 == 9) {
                                    j((x3 / this.v1) * min);
                                    if (!this.n1) {
                                        this.o1 = 1.0f;
                                    }
                                    this.n1 = true;
                                    this.m1 = false;
                                } else {
                                    int i14 = this.j1;
                                    if (i14 >= 0 && i14 < arrayList.size() && this.i1 == 16) {
                                        i((hvb) arrayList.get(this.j1), (x3 / this.v1) * min);
                                        if (!this.n1) {
                                            this.o1 = 1.0f;
                                        }
                                        this.n1 = true;
                                        this.m1 = false;
                                    } else if (this.m1) {
                                        m(currentTimeMillis - this.f1 < 350, motionEvent.getX());
                                        if (this.n1 || (gvbVar2 = this.a) == null) {
                                            z6 = true;
                                        } else {
                                            z6 = true;
                                            gvbVar2.v0(true);
                                        }
                                        if (!this.n1) {
                                            this.o1 = 1.0f;
                                        }
                                        this.n1 = z6;
                                    }
                                }
                            } else {
                                hvb hvbVar17 = (hvb) arrayList.get(this.j1);
                                float f40 = (min / hvbVar17.e) * (x3 / this.v1);
                                int i15 = this.i1;
                                if (i15 == 13) {
                                    float g5 = hvbVar17.h - (g() / hvbVar17.e);
                                    float max3 = Math.max(0L, this.f - hvbVar17.f) / hvbVar17.e;
                                    if (hvbVar17 == this.w) {
                                        f = f40;
                                        max3 = bq1.x(f(), hvbVar17.e, hvbVar17.h, max3);
                                        if (!this.p1 && f < 0.0f) {
                                            f2 = 0.0f;
                                            if (hvbVar17.g <= hvbVar17.h - (f() / hvbVar17.e)) {
                                                this.i1 = 15;
                                            }
                                            f3 = hvbVar17.g;
                                            i2 = Utilities.i(f3 + f, g5, max3);
                                            hvbVar17.g = i2;
                                            if (Math.abs(f3 - i2) > 0.01f) {
                                                this.p1 = true;
                                            }
                                            gvbVar3 = this.a;
                                            if (gvbVar3 != null) {
                                                gvbVar3.b2(hvbVar17.a, hvbVar17.f);
                                            }
                                            gvbVar4 = this.a;
                                            if (gvbVar4 != null) {
                                                gvbVar4.p1(hvbVar17.g, hvbVar17.a);
                                            }
                                        }
                                    } else {
                                        f = f40;
                                    }
                                    f2 = 0.0f;
                                    f3 = hvbVar17.g;
                                    i2 = Utilities.i(f3 + f, g5, max3);
                                    hvbVar17.g = i2;
                                    if (Math.abs(f3 - i2) > 0.01f) {
                                    }
                                    gvbVar3 = this.a;
                                    if (gvbVar3 != null) {
                                    }
                                    gvbVar4 = this.a;
                                    if (gvbVar4 != null) {
                                    }
                                } else {
                                    f = f40;
                                    f2 = 0.0f;
                                    if (i15 == 14) {
                                        float min7 = Math.min(1.0f, Math.max(0L, (this.f - hvbVar17.f) + min) / hvbVar17.e);
                                        float g6 = (g() / hvbVar17.e) + hvbVar17.g;
                                        if (hvbVar17 == this.w) {
                                            min7 = ow6.z(f(), hvbVar17.e, hvbVar17.g, min7);
                                            if (!this.p1 && f > 0.0f) {
                                                if (hvbVar17.h >= (f() / hvbVar17.e) + hvbVar17.g) {
                                                    this.i1 = 15;
                                                }
                                            }
                                        }
                                        float f41 = hvbVar17.h;
                                        float i16 = Utilities.i(f41 + f, min7, g6);
                                        hvbVar17.h = i16;
                                        if (Math.abs(f41 - i16) > 0.01f) {
                                            this.p1 = true;
                                        }
                                        gvb gvbVar23 = this.a;
                                        if (gvbVar23 != null) {
                                            gvbVar23.O1(hvbVar17.h, hvbVar17.a);
                                        }
                                    }
                                }
                                if (this.i1 == 15) {
                                    float min8 = f > f2 ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - hvbVar17.f) + min) / hvbVar17.e) - hvbVar17.h, f) : Math.max((Math.max(0L, this.f - hvbVar17.f) / hvbVar17.e) - hvbVar17.g, f);
                                    float f42 = hvbVar17.g + min8;
                                    hvbVar17.g = f42;
                                    hvbVar17.h += min8;
                                    gvb gvbVar24 = this.a;
                                    if (gvbVar24 != null) {
                                        gvbVar24.p1(f42, hvbVar17.a);
                                        this.a.b2(hvbVar17.a, hvbVar17.f);
                                        this.a.O1(hvbVar17.h, hvbVar17.a);
                                    }
                                    gvb gvbVar25 = this.a;
                                    if (gvbVar25 != null) {
                                        z7 = true;
                                        gvbVar25.v0(true);
                                        invalidate();
                                        if (!this.n1) {
                                            this.o1 = 1.0f;
                                        }
                                        this.n1 = z7;
                                        this.m1 = false;
                                    }
                                }
                                z7 = true;
                                invalidate();
                                if (!this.n1) {
                                }
                                this.n1 = z7;
                                this.m1 = false;
                            }
                        }
                        this.h1 = motionEvent.getX();
                    }
                    if (this.n1) {
                        hm.r(pzaVar);
                    }
                    int i17 = this.i1;
                    if ((i17 == 1 || i17 == 5 || i17 == 8) && (velocityTracker6 = this.q1) != null) {
                        velocityTracker6.addMovement(motionEvent);
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    hm.r(pzaVar);
                    vx9Var.a();
                    if (motionEvent.getAction() == 1) {
                        if ((System.currentTimeMillis() - this.g1 > ViewConfiguration.getTapTimeout() || this.n1) && this.k0) {
                            int i18 = this.i1;
                            if (i18 == 16 && (velocityTracker5 = this.q1) != null) {
                                velocityTracker5.computeCurrentVelocity(1000);
                                int xVelocity = (int) this.q1.getXVelocity();
                                this.r1 = true;
                                if (this.h != null && Math.abs(xVelocity) > hm.L(100.0f)) {
                                    long min9 = Math.min(this.h.e, getMaxScrollDuration());
                                    int i19 = this.z1;
                                    float f43 = i19;
                                    float f44 = min9;
                                    float f45 = this.v1;
                                    int i20 = (int) (((this.f / f44) * f45) + f43);
                                    int B = (int) b10.B(this.h.e - min9, f44, f45, f43);
                                    this.s1 = true;
                                    this.t1 = i20;
                                    this.X0.c(i20, 0, -xVelocity, 0, i19, B, 0, 0);
                                    z = false;
                                }
                            } else if (i18 == 1 && (velocityTracker4 = this.q1) != null) {
                                velocityTracker4.computeCurrentVelocity(1000);
                                int xVelocity2 = (int) this.q1.getXVelocity();
                                this.r1 = true;
                                if (this.h != null && Math.abs(xVelocity2) > hm.L(100.0f)) {
                                    long min10 = Math.min(this.h.e, getMaxScrollDuration());
                                    int i21 = this.z1;
                                    float f46 = i21;
                                    float f47 = min10;
                                    float f48 = this.v1;
                                    int i22 = (int) (((this.f / f47) * f48) + f46);
                                    int B2 = (int) b10.B(this.h.e - min10, f47, f48, f46);
                                    this.s1 = true;
                                    this.t1 = i22;
                                    this.X0.c(i22, 0, -xVelocity2, 0, i21, B2, 0, 0);
                                    z = false;
                                }
                            } else if ((i18 == 5 || (i18 == 8 && !this.n1)) && this.Q && (velocityTracker2 = this.q1) != null) {
                                velocityTracker2.computeCurrentVelocity(this.h == null ? 1500 : 1000);
                                int xVelocity3 = (int) this.q1.getXVelocity();
                                this.r1 = false;
                                if (Math.abs(xVelocity3) > hm.L(100.0f)) {
                                    float min11 = Math.min(getBaseDuration(), getMaxScrollDuration());
                                    int i23 = (int) (((this.R / min11) * this.v1) + this.z1 + this.y1);
                                    hvb hvbVar18 = this.h;
                                    if (hvbVar18 != null) {
                                        float f49 = hvbVar18.h;
                                        float f50 = hvbVar18.e;
                                        j = (long) ((hvbVar18.g * f50) - this.S);
                                        j2 = (long) ((f49 * f50) - 0.0f);
                                    } else if (this.F) {
                                        float f51 = this.L;
                                        float f52 = this.I;
                                        j2 = (long) ((f51 * f52) - 0.0f);
                                        j = (long) ((this.K * f52) - this.S);
                                    } else {
                                        j = -(this.S - Math.min(getBaseDuration(), getMaxScrollDuration()));
                                        j2 = 0;
                                    }
                                    this.s1 = true;
                                    this.t1 = i23;
                                    float f53 = this.z1 + this.y1;
                                    float f54 = this.v1;
                                    this.X0.c(i23, 0, xVelocity3, 0, (int) (((j / min11) * f54) + f53), (int) b10.B(j2, min11, f54, f53), 0, 0);
                                    z = false;
                                }
                            } else if ((i18 == 9 || (i18 == 12 && !this.n1)) && this.H && (velocityTracker3 = this.q1) != null) {
                                velocityTracker3.computeCurrentVelocity(this.h == null ? 1500 : 1000);
                                int xVelocity4 = (int) this.q1.getXVelocity();
                                this.r1 = false;
                                if (Math.abs(xVelocity4) > hm.L(100.0f)) {
                                    float min12 = Math.min(getBaseDuration(), getMaxScrollDuration());
                                    int i24 = (int) (((this.J / min12) * this.v1) + this.z1 + this.y1);
                                    hvb hvbVar19 = this.h;
                                    if (hvbVar19 != null) {
                                        float f55 = hvbVar19.h;
                                        float f56 = hvbVar19.e;
                                        j3 = (long) ((hvbVar19.g * f56) - this.I);
                                        j4 = (long) ((f55 * f56) - 0.0f);
                                    } else {
                                        j3 = -(this.I - Math.min(getBaseDuration(), getMaxScrollDuration()));
                                        j4 = 0;
                                    }
                                    this.s1 = true;
                                    this.t1 = i24;
                                    float f57 = this.z1 + this.y1;
                                    float f58 = this.v1;
                                    this.X0.c(i24, 0, xVelocity4, 0, (int) (((j3 / min12) * f58) + f57), (int) b10.B(j4, min12, f58, f57), 0, 0);
                                    z = false;
                                }
                            }
                            ktaVar = this.e1;
                            if (ktaVar != null) {
                                hm.r(ktaVar);
                                this.e1 = null;
                            }
                            if (this.n1 || !z || (gvbVar = this.a) == null) {
                                z2 = false;
                            } else {
                                z2 = false;
                                gvbVar.v0(false);
                            }
                            this.o1 = 1.0f;
                            this.n1 = z2;
                            this.m1 = z2;
                            this.g1 = -1L;
                            this.i1 = -1;
                            velocityTracker = this.q1;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                this.q1 = null;
                            }
                        } else if (this.k0) {
                            if (!this.Y0 || this.h == null) {
                                int i25 = this.k1;
                                if (i25 == 3) {
                                    int i26 = (this.Q || this.H) ? -1 : this.n;
                                    int i27 = this.l1;
                                    if (i26 != i27) {
                                        this.Q = false;
                                        this.H = false;
                                        this.n = i27;
                                        if (this.a != null && i27 >= 0 && i27 < arrayList.size()) {
                                            this.a.f(((hvb) arrayList.get(this.l1)).a);
                                        }
                                        invalidate();
                                    }
                                }
                                if (i25 == 2 && !this.Q) {
                                    this.Q = true;
                                    this.H = false;
                                    gvb gvbVar26 = this.a;
                                    if (gvbVar26 != null) {
                                        gvbVar26.e1(false);
                                    }
                                    invalidate();
                                } else if (i25 == 1 && !this.H) {
                                    this.Q = false;
                                    this.H = true;
                                    gvb gvbVar27 = this.a;
                                    if (gvbVar27 != null) {
                                        gvbVar27.e1(true);
                                    }
                                    invalidate();
                                } else if (i25 != 2 && this.Q) {
                                    this.Q = false;
                                    this.H = false;
                                    gvb gvbVar28 = this.a;
                                    if (gvbVar28 != null) {
                                        gvbVar28.e1(false);
                                    }
                                    invalidate();
                                } else if (i25 == 1 || !this.H) {
                                    long j6 = this.e;
                                    if (m(false, motionEvent.getX()) && Math.abs(this.e - j6) > 400) {
                                        this.d1 = j6;
                                        this.c1.e(true, 1.0f);
                                        invalidate();
                                    }
                                } else {
                                    this.Q = false;
                                    this.H = false;
                                    gvb gvbVar29 = this.a;
                                    if (gvbVar29 != null) {
                                        gvbVar29.e1(false);
                                    }
                                    invalidate();
                                }
                            } else {
                                long i28 = (long) Utilities.i(((((motionEvent.getX() - this.z1) - this.y1) / this.v1) * Math.min(getBaseDuration(), getMaxScrollDuration())) + this.f, getBaseDuration(), 0.0f);
                                hvb hvbVar20 = this.h;
                                float f59 = hvbVar20.h - hvbVar20.g;
                                hvbVar20.g = (1.0f - f59) * (i28 / getBaseDuration());
                                hvb hvbVar21 = this.h;
                                float f60 = hvbVar21.g;
                                hvbVar21.h = f59 + f60;
                                gvb gvbVar30 = this.a;
                                if (gvbVar30 != null) {
                                    gvbVar30.X(true, f60);
                                    this.a.P1(this.h.h);
                                }
                                invalidate();
                            }
                        } else if (this.k1 == 10 && (runnable = this.b) != null) {
                            runnable.run();
                        }
                    }
                    z = true;
                    ktaVar = this.e1;
                    if (ktaVar != null) {
                    }
                    if (this.n1) {
                    }
                    z2 = false;
                    this.o1 = 1.0f;
                    this.n1 = z2;
                    this.m1 = z2;
                    this.g1 = -1L;
                    this.i1 = -1;
                    velocityTracker = this.q1;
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
        if (getMeasuredWidth() > 0) {
            if (this.b0 == null || this.a0) {
                this.b0 = new fvb(this, this.P, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                this.V = false;
                this.h0.e(true, 1.0f);
            }
        }
    }

    public final void q() {
        bqa bqaVar = new bqa((byte) 10);
        ArrayList arrayList = this.s;
        Collections.sort(arrayList, bqaVar);
        hvb hvbVar = arrayList.isEmpty() ? null : (hvb) arrayList.get(0);
        this.w = hvbVar;
        if (hvbVar != null) {
            long j = hvbVar.f;
        }
    }

    public void setCollage(ArrayList<zab> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        kvb kvbVar;
        int i = 0;
        while (true) {
            arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            hvb hvbVar = (hvb) arrayList2.get(i);
            if (hvbVar != null && (kvbVar = hvbVar.c) != null) {
                kvbVar.a();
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
            fvb fvbVar = (fvb) arrayList3.get(i2);
            if (fvbVar != null) {
                fvbVar.a();
            }
            i2++;
        }
        arrayList3.clear();
        this.i0.e(true, 1.0f);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(null);
                zab zabVar = arrayList.get(i3);
                if (zabVar.K) {
                    hvb hvbVar2 = new hvb(this);
                    hvbVar2.a = i3;
                    hvbVar2.b = false;
                    hvbVar2.d = zabVar.L.getAbsolutePath();
                    hvbVar2.e = zabVar.h0;
                    hvbVar2.f = zabVar.X;
                    hvbVar2.i = zabVar.P;
                    hvbVar2.g = zabVar.V;
                    hvbVar2.h = zabVar.W;
                    hvbVar2.a(false);
                    hvbVar2.b();
                    arrayList2.add(hvbVar2);
                }
            }
        }
        q();
        this.n = 0;
    }

    public void setDelegate(gvb gvbVar) {
        this.a = gvbVar;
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
        r9.c1.e(true, 1.0f);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setProgress(long j) {
        hvb hvbVar = this.h;
        if (hvbVar != null) {
            if (j < this.e) {
                float f = j;
                float f2 = hvbVar.e;
                if (f <= (hvbVar.g * f2) + 240.0f) {
                }
            }
        }
        if (this.O && !this.F && hvbVar == null) {
            if (j < this.e) {
                float f3 = j;
                float f4 = this.S;
                if (f3 <= (this.T * f4) + 240.0f) {
                }
            }
        }
        if (this.F && hvbVar == null) {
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
        n(null, 0L, 0L, 0.0f, 0.0f, 0.0f, z);
    }

    public void setVideoLeft(float f) {
        hvb hvbVar = this.h;
        if (hvbVar == null) {
            return;
        }
        hvbVar.g = f;
        invalidate();
    }

    public void setVideoRight(float f) {
        hvb hvbVar = this.h;
        if (hvbVar == null) {
            return;
        }
        hvbVar.h = f;
        invalidate();
    }
}
