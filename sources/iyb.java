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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class iyb extends View {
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
    public final hyb J0;
    public float K;
    public final Paint K0;
    public float L;
    public final Drawable L0;
    public float M;
    public final TextPaint M0;
    public gyb N;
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
    public final n0a X0;
    public boolean Y0;
    public final m2b Z0;
    public byb a;
    public boolean a0;
    public long a1;
    public Runnable b;
    public ayb b0;
    public long b1;
    public int c;
    public int c0;
    public final tm c1;
    public Runnable d;
    public final tm d0;
    public long d1;
    public long e;
    public final tm e0;
    public hwa e1;
    public long f;
    public final tm f0;
    public long f1;
    public final tm g0;
    public long g1;
    public cyb h;
    public final tm h0;
    public float h1;
    public final tm i0;
    public int i1;
    public final tm j0;
    public int j1;
    public boolean k0;
    public int k1;
    public final qm0 l0;
    public int l1;
    public final um0 m0;
    public boolean m1;
    public int n;
    public final um0 n0;
    public boolean n1;
    public final um0 o0;
    public float o1;
    public final RectF p0;
    public boolean p1;
    private final Path q0;
    public VelocityTracker q1;
    public final ArrayList r;
    public final nqb r0;
    public boolean r1;
    public final ArrayList s;
    public final Drawable s0;
    public boolean s1;
    public final hyb t0;
    public int t1;
    public final RectF u0;
    public final float[] u1;
    public final Paint v0;
    public int v1;
    public cyb w;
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

    public iyb(Context context, ViewGroup viewGroup, bhb bhbVar, stb stbVar, qm0 qm0Var) {
        super(context);
        this.n = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new Paint(3);
        this.y = new Path();
        this.E = new Path();
        this.c0 = 1;
        j63 j63Var = j63.h;
        this.d0 = new tm(this, 0L, 360L, j63Var);
        this.e0 = new tm(360L, this, j63Var);
        this.f0 = new tm(this, 0L, 360L, j63Var);
        this.g0 = new tm(360L, this, j63Var);
        this.h0 = new tm(this, 0L, 360L, j63Var);
        this.i0 = new tm(this, 0L, 360L, j63Var);
        this.j0 = new tm(this, 0L, 320L, j63Var);
        this.k0 = true;
        this.p0 = new RectF();
        this.q0 = new Path();
        this.t0 = new hyb();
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
        this.J0 = new hyb();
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
        this.X0 = new n0a(getContext(), null);
        this.a1 = -1L;
        this.b1 = -1L;
        this.c1 = new tm(0.0f, this, 0L, 340L, j63Var);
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
        textPaint2.setTextSize(ol.M(12.0f));
        textPaint2.setTypeface(ol.o());
        textPaint2.setColor(-1);
        textPaint3.setTextSize(ol.M(12.0f));
        textPaint3.setColor(-1);
        paint6.setColor(1090519039);
        paint8.setShader(linearGradient);
        paint8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        paint.setShadowLayer(ol.M(1.0f), 0.0f, ol.M(1.0f), 436207616);
        textPaint.setTextSize(ol.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(ol.M(2.0f), 0.0f, ol.M(2.0f), TLObject.FLAG_30);
        textPaint.setTypeface(ol.o());
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint3.setColor(-16777216);
        paint5.setColor(-1);
        paint4.setColor(637534208);
        this.r0 = new nqb(pf6.M0(2131744096, null), 12.0f, ol.o());
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.timeline).mutate();
        this.s0 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.filled_widget_music).mutate();
        this.L0 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.l0 = qm0Var;
        this.m0 = new um0(qm0Var, this, 0, false);
        this.n0 = new um0(qm0Var, this, 3, false);
        this.o0 = new um0(qm0Var, this, 4, false);
        this.Z0 = new m2b(this, viewGroup, stbVar, qm0Var, bhbVar, (byte) 6);
    }

    private float getAudioHeight() {
        return ol.V1(this.g0.d(this.Q), ol.M(28.0f), ol.M(38.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getBaseDuration() {
        cyb cybVar = this.h;
        if (cybVar != null) {
            return Math.max(1L, cybVar.e);
        }
        cyb cybVar2 = this.w;
        return cybVar2 != null ? Math.max(1L, cybVar2.e) : this.F ? Math.max(1L, this.I) : Math.max(1L, this.S);
    }

    private float getCollageHeight() {
        ArrayList arrayList = this.s;
        if (arrayList.isEmpty()) {
            return 0.0f;
        }
        float f = 0.0f;
        for (int i = 0; i < arrayList.size(); i++) {
            if (f > 0.0f) {
                f += ol.M(4.0f);
            }
            f += ol.V1(((cyb) arrayList.get(i)).k.c, ol.M(28.0f), ol.M(38.0f));
        }
        return f;
    }

    private float getRoundHeight() {
        if (this.F) {
            return ol.V1(this.e0.d(this.H), ol.M(28.0f), ol.M(38.0f));
        }
        return 0.0f;
    }

    private float getVideoHeight() {
        if (this.h == null) {
            return 0.0f;
        }
        return ol.V1(r2.k.c, ol.M(28.0f), ol.M(38.0f));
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
        cyb cybVar;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = Utilities.k(this.e, getBaseDuration(), 0L);
        cyb cybVar2 = this.w;
        float f = min;
        float f2 = (this.v1 * (((k + (cybVar2 != null ? (cybVar2.g * cybVar2.e) + cybVar2.f : this.h == null ? this.R : 0L)) - this.f) / f)) + this.z1 + this.y1;
        if (!this.Y0 && x >= f2 - ol.M(12.0f) && x <= f2 + ol.M(12.0f)) {
            return 0;
        }
        boolean z2 = this.h != null && y > (((float) (this.x1 - this.A1)) - getVideoHeight()) - ((float) ol.M(2.0f));
        ArrayList arrayList = this.s;
        boolean z3 = !arrayList.isEmpty() && y > ((((((float) (this.x1 - this.A1)) - getVideoHeight()) - ((float) ol.M(4.0f))) - getCollageHeight()) - ((float) ol.M(4.0f))) - ((float) ol.M(2.0f)) && y < (((float) (this.x1 - this.A1)) - getVideoHeight()) - ((float) ol.M(2.0f));
        if (this.F) {
            if (y > (((((((this.x1 - this.A1) - getVideoHeight()) - ol.M(4.0f)) - getCollageHeight()) - ol.M(arrayList.isEmpty() ? 0.0f : 4.0f)) - getRoundHeight()) - ol.M(4.0f)) - ol.M(2.0f)) {
                if (y < ((((this.x1 - this.A1) - getVideoHeight()) - ol.M(2.0f)) - getCollageHeight()) - ol.M(arrayList.isEmpty() ? 0.0f : 4.0f)) {
                    z = true;
                    if (z3) {
                        i = 1;
                        if (z2) {
                            float f3 = this.z1 + this.y1;
                            cyb cybVar3 = this.h;
                            float f4 = cybVar3.g;
                            float f5 = cybVar3.e;
                            float f6 = this.f;
                            float f7 = this.v1;
                            float f8 = ((((f4 * f5) - f6) / f) * f7) + f3;
                            float f9 = ((((cybVar3.h * f5) - f6) / f) * f7) + f3;
                            if (this.Y0) {
                                if (getBaseDuration() < getMaxScrollDuration()) {
                                    return 4;
                                }
                                if (x < f8 - ol.M(15.0f) || x > f9 + ol.M(15.0f)) {
                                    return i;
                                }
                                return 4;
                            }
                            if (x >= f8 - ol.M(15.0f) && x <= ol.M(5.0f) + f8) {
                                return 2;
                            }
                            if (x >= f9 - ol.M(5.0f) && x <= ol.M(15.0f) + f9) {
                                return 3;
                            }
                            if (x >= f8 && x <= f9) {
                                cyb cybVar4 = this.h;
                                if (cybVar4.g > 0.01f || cybVar4.h < 0.99f) {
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
                                if (x >= f16 - ol.M(15.0f) && x <= ol.M(5.0f) + f16) {
                                    return 10;
                                }
                                if (x >= f17 - ol.M(5.0f) && x <= ol.M(15.0f) + f17) {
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
                                f17 = z00.B((j + this.I) - j2, f, f19, f18);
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
                                if (x >= f27 - ol.M(15.0f) && x <= ol.M(5.0f) + f27) {
                                    return 6;
                                }
                                if (x >= f28 - ol.M(5.0f) && x <= ol.M(15.0f) + f28) {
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
                                f28 = z00.B((j3 + this.S) - j4, f, f30, f29);
                                f27 = f31;
                            }
                            if (x >= f27 && x <= f28) {
                                return 5;
                            }
                        }
                    } else {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            cyb cybVar5 = (cyb) arrayList.get(i2);
                            RectF rectF = ol.P;
                            rectF.set(cybVar5.j);
                            rectF.inset(-ol.M(2.0f), -ol.M(2.0f));
                            if (rectF.contains(x, y)) {
                                float f32 = this.z1 + this.y1;
                                float f33 = cybVar5.f;
                                float f34 = this.v1;
                                float f35 = ((f33 / f) * f34) + f32;
                                float f36 = cybVar5.g;
                                float f37 = cybVar5.e;
                                float f38 = ((((f36 * f37) + f33) / f) * f34) + f32;
                                float f39 = ((((cybVar5.h * f37) + f33) / f) * f34) + f32;
                                float B = z00.B(r6 + r11, f, f34, f32);
                                this.j1 = i2;
                                if (x >= f38 - ol.M(15.0f) && x <= ol.M(5.0f) + f38) {
                                    return 13;
                                }
                                if (x >= f39 - ol.M(5.0f) && x <= ol.M(15.0f) + f39) {
                                    return 14;
                                }
                                if (x < f38 || x > f39 || (cybVar5.g <= 0.01f && cybVar5.h >= 0.99f)) {
                                    return (x < f35 || x > B) ? -1 : 16;
                                }
                                return 15;
                            }
                        }
                        i = 1;
                    }
                    cybVar = this.h;
                    if (cybVar != null || cybVar.e <= getMaxScrollDuration() || !z2) {
                        return -1;
                    }
                }
            }
        }
        z = false;
        if (z3) {
        }
        cybVar = this.h;
        return cybVar != null ? -1 : -1;
    }

    public final void c(float f, float f2, float f3, long j, Canvas canvas) {
        float f4;
        if (this.Y0) {
            return;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = Utilities.k(j, getBaseDuration(), 0L);
        cyb cybVar = this.w;
        if (cybVar != null) {
            f4 = (cybVar.g * cybVar.e) + cybVar.f;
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
        RectF rectF = ol.P;
        rectF.set(f5 - ol.O(1.5f), f7, ol.O(1.5f) + f5, f8);
        rectF.inset(-ol.O(0.66f), -ol.O(0.66f));
        canvas.drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), paint);
        rectF.set(f5 - ol.O(1.5f), f7, ol.O(1.5f) + f5, f8);
        canvas.drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), paint2);
    }

    @Override // android.view.View
    public final void computeScroll() {
        n0a n0aVar = this.X0;
        if (!n0aVar.b()) {
            if (this.s1) {
                this.s1 = false;
                byb bybVar = this.a;
                if (bybVar != null) {
                    bybVar.v0(false);
                    return;
                }
                return;
            }
            return;
        }
        int i = n0aVar.j;
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        if (this.r1) {
            this.f = (long) Math.max(0.0f, (((i - this.z1) - this.y1) / this.v1) * min);
        } else {
            if (!this.Q) {
                n0aVar.a();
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
        RectF rectF = ol.P;
        rectF.set(f3 - ol.M(10.0f), f, ol.M(10.0f) + f4, f2);
        canvas.saveLayerAlpha(0.0f, 0.0f, this.w1, this.x1, es7.d4, 31);
        int i = (int) (255.0f * f5);
        Paint paint2 = this.A0;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), paint2);
        rectF.inset(ol.M(this.Y0 ? 2.5f : 10.0f), ol.M(2.0f));
        boolean z = this.Y0;
        Paint paint3 = this.B0;
        if (z) {
            canvas.drawRoundRect(rectF, ol.M(3.0f), ol.M(3.0f), paint3);
        } else {
            canvas.drawRect(rectF, paint3);
        }
        float M = ol.M(2.0f);
        float M2 = ol.M(10.0f);
        Paint paint4 = this.C0;
        Paint paint5 = paint != null ? paint : paint4;
        paint4.setAlpha(es7.d4);
        paint5.setAlpha(i);
        float f6 = f + f2;
        float f7 = (f6 - M2) / 2.0f;
        float f8 = (f6 + M2) / 2.0f;
        rectF.set(jg4.x(ol.M(this.Y0 ? 2.0f : 10.0f), M, 2.0f, f3), f7, wt2.B(ol.M(this.Y0 ? 2.0f : 10.0f), M, 2.0f, f3), f8);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, ol.M(1.0f), ol.M(1.0f), paint5);
            if (paint != null && !this.Y0) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, ol.M(1.0f), ol.M(1.0f), paint4);
            }
        }
        rectF.set(cq1.z(ol.M(this.Y0 ? 2.5f : 10.0f), M, 2.0f, f4), f7, jg4.e(ol.M(this.Y0 ? 2.5f : 10.0f), M, 2.0f, f4), f8);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, ol.M(1.0f), ol.M(1.0f), paint5);
            if (paint != null) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, ol.M(1.0f), ol.M(1.0f), paint4);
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
        cyb cybVar;
        cyb cybVar2;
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
        iyb iybVar;
        float e;
        float f29;
        float f30;
        float f31;
        cyb cybVar3;
        long j;
        float f32;
        float S1;
        float z3;
        long j2;
        float f33;
        boolean z4;
        float f34;
        qm0 qm0Var;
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
        qm0 qm0Var2;
        iyb iybVar2 = this;
        Paint c = iybVar2.m0.c(1.0f);
        float d2 = iybVar2.j0.d(iybVar2.k0);
        long min = Math.min(iybVar2.getBaseDuration(), iybVar2.getMaxScrollDuration());
        if (d2 < 1.0f) {
            f2 = 1.0f;
            iybVar2.p0.set(iybVar2.z1, (iybVar2.x1 - iybVar2.A1) - ol.M(28.0f), iybVar2.w1 - iybVar2.z1, iybVar2.x1 - iybVar2.A1);
            iybVar2.q0.rewind();
            iybVar2.q0.addRoundRect(iybVar2.p0, ol.M(8.0f), ol.M(8.0f), Path.Direction.CW);
            canvas.saveLayerAlpha(iybVar2.p0, (int) ((1.0f - d2) * 255.0f), 31);
            canvas.clipPath(iybVar2.q0);
            if (iybVar2.l0.c()) {
                iybVar2.m0.a(canvas);
                canvas.drawColor(855638016);
            } else if (c == null) {
                canvas.drawColor(TLObject.FLAG_30);
            } else {
                canvas.drawRect(iybVar2.p0, c);
                canvas.drawColor(855638016);
            }
            if (!iybVar2.r.isEmpty() && (qm0Var2 = iybVar2.l0) != null && qm0Var2.c()) {
                float e2 = iybVar2.i0.e(false, hyb.c(iybVar2.r));
                hyb hybVar = iybVar2.t0;
                RectF rectF = iybVar2.p0;
                hybVar.a((((iybVar2.R - iybVar2.f) / min) * iybVar2.v1) + iybVar2.z1 + iybVar2.y1, rectF.left, rectF.right, ol.M(28.0f), e2, iybVar2.p0.bottom, iybVar2.r);
                canvas.saveLayerAlpha(iybVar2.p0, es7.m1, 31);
                canvas.clipPath(iybVar2.t0);
                iybVar2.o0.a(canvas);
                canvas.restore();
            } else if (!iybVar2.r.isEmpty()) {
                Paint c2 = iybVar2.o0.c(0.4f);
                if (c2 == null) {
                    c2 = iybVar2.I0;
                    c2.setAlpha(64);
                }
                float e3 = iybVar2.i0.e(false, hyb.c(iybVar2.r));
                f = d2;
                hyb hybVar2 = iybVar2.t0;
                RectF rectF2 = iybVar2.p0;
                hybVar2.a((((iybVar2.R - iybVar2.f) / min) * iybVar2.v1) + iybVar2.z1 + iybVar2.y1, rectF2.left, rectF2.right, ol.M(28.0f), e3, iybVar2.p0.bottom, iybVar2.r);
                canvas.drawPath(iybVar2.t0, c2);
                float M = ((iybVar2.r0.c + ol.M(3.66f)) + iybVar2.s0.getIntrinsicWidth()) / 2.0f;
                int centerX = (int) (iybVar2.p0.centerX() - M);
                int centerY = (int) iybVar2.p0.centerY();
                Drawable drawable = iybVar2.s0;
                drawable.setBounds(centerX, cq1.y(2, centerY, drawable), iybVar2.s0.getIntrinsicWidth() + centerX, cq1.i(2, centerY, iybVar2.s0));
                iybVar2.s0.setAlpha(es7.U2);
                iybVar2.s0.draw(canvas);
                z = false;
                iybVar2.r0.c(ol.M(3.66f) + (iybVar2.p0.centerX() - M) + iybVar2.s0.getIntrinsicWidth(), centerY, 0.75f, -1, canvas);
                canvas.restore();
            }
            f = d2;
            float M2 = ((iybVar2.r0.c + ol.M(3.66f)) + iybVar2.s0.getIntrinsicWidth()) / 2.0f;
            int centerX2 = (int) (iybVar2.p0.centerX() - M2);
            int centerY2 = (int) iybVar2.p0.centerY();
            Drawable drawable2 = iybVar2.s0;
            drawable2.setBounds(centerX2, cq1.y(2, centerY2, drawable2), iybVar2.s0.getIntrinsicWidth() + centerX2, cq1.i(2, centerY2, iybVar2.s0));
            iybVar2.s0.setAlpha(es7.U2);
            iybVar2.s0.draw(canvas);
            z = false;
            iybVar2.r0.c(ol.M(3.66f) + (iybVar2.p0.centerX() - M2) + iybVar2.s0.getIntrinsicWidth(), centerY2, 0.75f, -1, canvas);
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
                canvas2.saveLayerAlpha(0.0f, 0.0f, iybVar2.getWidth(), iybVar2.getHeight(), (int) (f * 255.0f), 31);
                z2 = true;
            } else {
                f4 = 0.0f;
                canvas2 = canvas;
                z2 = z;
            }
            cyb cybVar4 = iybVar2.h;
            float f52 = cybVar4 != null ? f2 : f4;
            float d3 = cybVar4 != null ? cybVar4.k.d((iybVar2.Q || iybVar2.H) ? z : true) : f4;
            float f53 = iybVar2.x1 - iybVar2.A1;
            float M3 = ol.M(4.0f);
            if (iybVar2.h != null) {
                canvas2.save();
                float videoHeight = iybVar2.getVideoHeight();
                cyb cybVar5 = iybVar2.h;
                float f54 = cybVar5.g;
                long j4 = cybVar5.e;
                float f55 = j4;
                f10 = z00.x(f54, f55, d3, f4);
                float x = z00.x(cybVar5.h, f55, d3, f4);
                if (j4 <= 0) {
                    f5 = d3;
                    f6 = f52;
                    f46 = f4;
                    f8 = f46;
                } else {
                    f8 = f4;
                    f5 = d3;
                    f6 = f52;
                    f46 = (iybVar2.z1 + iybVar2.y1) - ((iybVar2.f / min) * iybVar2.v1);
                }
                float f56 = iybVar2.y1;
                float f57 = f46 - f56;
                if (j4 <= 0) {
                    f7 = M3;
                    f11 = x;
                    f47 = f8;
                } else {
                    f7 = M3;
                    f11 = x;
                    f47 = iybVar2.z1 + r3 + (((j4 - iybVar2.f) / min) * iybVar2.v1);
                }
                iybVar2.u0.set(f57, f53 - videoHeight, f47 + f56, f53);
                float f58 = f53 - ((f7 * f6) + videoHeight);
                RectF rectF3 = iybVar2.u0;
                float f59 = (rectF3.top * f5) + f8;
                float f60 = (rectF3.bottom * f5) + f8;
                iybVar2.w0.rewind();
                iybVar2.w0.addRoundRect(iybVar2.u0, ol.M(8.0f), ol.M(8.0f), Path.Direction.CW);
                canvas2.clipPath(iybVar2.w0);
                gyb gybVar = iybVar2.h.c;
                if (gybVar != null) {
                    int i15 = gybVar.f;
                    float f61 = i15;
                    int max2 = (int) Math.max(0.0d, Math.floor((f57 - iybVar2.z1) / f61));
                    int min2 = (int) Math.min(iybVar2.h.c.c, Math.ceil(((r3 - f57) - iybVar2.z1) / f61) + 1.0d);
                    int i16 = (int) iybVar2.u0.top;
                    boolean z9 = iybVar2.h.c.d.size() >= min2;
                    boolean z10 = (i15 == 0 || !z9 || iybVar2.h.b) ? false : true;
                    f48 = f58;
                    if (z10) {
                        int i17 = max2;
                        while (true) {
                            if (i17 >= Math.min(iybVar2.h.c.d.size(), min2)) {
                                break;
                            }
                            if (((fyb) iybVar2.h.c.d.get(i17)).a == null) {
                                z10 = false;
                                break;
                            }
                            i17++;
                        }
                    }
                    if (!z10) {
                        if (iybVar2.l0.c()) {
                            iybVar2.m0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (c == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            canvas2.drawRect(iybVar2.u0, c);
                            canvas2.drawColor(855638016);
                        }
                    }
                    if (i15 != 0) {
                        float f62 = f57;
                        int i18 = max2;
                        while (i18 < Math.min(iybVar2.h.c.d.size(), min2)) {
                            fyb fybVar = (fyb) iybVar2.h.c.d.get(i18);
                            int i19 = min2;
                            if (fybVar.a != null) {
                                i14 = i18;
                                f50 = f60;
                                f51 = f59;
                                iybVar2.v0.setAlpha((int) (fybVar.b.e(false, f2) * 255.0f));
                                canvas2.drawBitmap(fybVar.a, f62, i16 - ((int) ((r2.getHeight() - videoHeight) / 2.0f)), iybVar2.v0);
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
                        iybVar2.h.c.b();
                    }
                } else {
                    f48 = f58;
                    f13 = f60;
                    f14 = f59;
                    f9 = 2.0f;
                }
                iybVar2.x0.rewind();
                if (!iybVar2.Y0) {
                    RectF rectF4 = ol.P;
                    int i20 = iybVar2.z1;
                    int i21 = iybVar2.y1;
                    float f63 = i20 + i21;
                    cyb cybVar6 = iybVar2.h;
                    float f64 = cybVar6.g;
                    float f65 = cybVar6.e;
                    int i22 = i21;
                    float f66 = iybVar2.f;
                    float f67 = (f64 * f65) - f66;
                    float f68 = min;
                    float f69 = iybVar2.v1;
                    float f70 = ((f67 / f68) * f69) + f63;
                    if (f64 <= f8) {
                        f49 = f69;
                        i13 = i22;
                    } else {
                        f49 = f69;
                        i13 = 0;
                    }
                    float f71 = f70 - i13;
                    float f72 = iybVar2.x1 - iybVar2.A1;
                    float f73 = f72 - videoHeight;
                    float f74 = cybVar6.h;
                    float f75 = ((((f65 * f74) - f66) / f68) * f49) + f63;
                    if (f74 < 1.0f) {
                        i22 = 0;
                    }
                    rectF4.set(f71, f73, f75 + i22, f72);
                    iybVar2.x0.addRoundRect(rectF4, iybVar2.u1, Path.Direction.CW);
                    canvas2.clipPath(iybVar2.x0, Region.Op.DIFFERENCE);
                    canvas2.drawColor(1342177280);
                }
                canvas2.restore();
                f12 = videoHeight;
                f53 = f48;
            } else {
                f5 = d3;
                f6 = f52;
                f7 = M3;
                f8 = f4;
                f9 = 2.0f;
                f10 = f8;
                f11 = f10;
                f12 = f11;
                f13 = f12;
                f14 = f13;
            }
            if (iybVar2.s.isEmpty()) {
                f15 = f7;
                f16 = 0.0f;
            } else {
                iybVar2.getCollageHeight();
                int i23 = 0;
                while (i23 < iybVar2.s.size()) {
                    cyb cybVar7 = (cyb) iybVar2.s.get(i23);
                    float d4 = cybVar7.k.d((iybVar2.Q || iybVar2.H || iybVar2.n != i23) ? false : true);
                    cyb cybVar8 = iybVar2.w;
                    int i24 = iybVar2.z1;
                    int i25 = iybVar2.y1;
                    if (cybVar7 != cybVar8) {
                        i8 = i23;
                        float f76 = min;
                        float S12 = ((((ol.S1(cybVar7.g, f8, d4) * cybVar7.e) + (cybVar7.f - iybVar2.f)) / f76) * iybVar2.v1) + i24 + i25;
                        paint2 = c;
                        B2 = (z00.z(ol.S1(cybVar7.h, 1.0f, d4), cybVar7.e, cybVar7.f - iybVar2.f, f76) * iybVar2.v1) + iybVar2.z1 + iybVar2.y1;
                        f39 = f7;
                        f40 = S12;
                    } else {
                        i8 = i23;
                        float f77 = f7;
                        paint2 = c;
                        float f78 = i24 + i25;
                        long j5 = cybVar7.f - iybVar2.f;
                        float f79 = min;
                        f39 = f77;
                        float f80 = iybVar2.v1;
                        float f81 = ((j5 / f79) * f80) + f78;
                        B2 = z00.B(j5 + cybVar7.e, f79, f80, f78);
                        f40 = f81;
                    }
                    canvas2.save();
                    float V1 = ol.V1(d4, ol.M(28.0f), ol.M(38.0f));
                    RectF rectF5 = cybVar7.j;
                    float f82 = iybVar2.y1;
                    rectF5.set(f40 - f82, f53 - V1, B2 + f82, f53);
                    RectF rectF6 = cybVar7.j;
                    f14 = (rectF6.top * d4) + f14;
                    f13 = (rectF6.bottom * d4) + f13;
                    float f83 = cybVar7.f;
                    float f84 = cybVar7.g;
                    float f85 = cybVar7.e;
                    float g = cq1.g(f84, f85, f83, d4, f10);
                    f11 = cq1.g(cybVar7.h, f85, f83, d4, f11);
                    iybVar2.y.rewind();
                    iybVar2.y.addRoundRect(cybVar7.j, ol.M(8.0f), ol.M(8.0f), Path.Direction.CW);
                    canvas2.clipPath(iybVar2.y);
                    gyb gybVar2 = cybVar7.c;
                    if (gybVar2 != null) {
                        long j6 = cybVar7.e;
                        if (j6 <= 0) {
                            f41 = f53;
                            j3 = j6;
                            f43 = 0.0f;
                        } else {
                            f41 = f53;
                            j3 = j6;
                            f43 = (((cybVar7.f - iybVar2.f) / min) * iybVar2.v1) + iybVar2.z1 + iybVar2.y1;
                        }
                        float f86 = f43 - iybVar2.y1;
                        if (j6 <= 0) {
                            f44 = f86;
                            f45 = 0.0f;
                        } else {
                            f44 = f86;
                            f45 = ((((cybVar7.f + j3) - iybVar2.f) / min) * iybVar2.v1) + iybVar2.z1 + r5;
                        }
                        int i26 = gybVar2.f;
                        float f87 = i26;
                        int max3 = (int) Math.max(0.0d, Math.floor((f44 - ((((cybVar7.f - iybVar2.f) / min) * iybVar2.v1) + (iybVar2.z1 + iybVar2.y1))) / f87));
                        f42 = g;
                        int min3 = (int) Math.min(cybVar7.c.c, Math.ceil(((f45 + r6) - f44) / f87) + 1.0d);
                        int i27 = (int) cybVar7.j.top;
                        boolean z11 = cybVar7.c.d.size() >= min3;
                        if (z11) {
                            int i28 = max3;
                            i9 = i28;
                            while (i28 < Math.min(cybVar7.c.d.size(), min3)) {
                                if (((fyb) cybVar7.c.d.get(i28)).a == null) {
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
                            if (iybVar2.l0.c()) {
                                iybVar2.m0.a(canvas2);
                                canvas2.drawColor(855638016);
                            } else if (paint2 == null) {
                                canvas2.drawColor(TLObject.FLAG_30);
                            } else {
                                z8 = z11;
                                paint3 = paint2;
                                canvas2.drawRect(cybVar7.j, paint3);
                                canvas2.drawColor(855638016);
                                if (i26 != 0) {
                                    int i29 = i9;
                                    while (i29 < Math.min(cybVar7.c.d.size(), min3)) {
                                        fyb fybVar2 = (fyb) cybVar7.c.d.get(i29);
                                        if (fybVar2.a != null) {
                                            i10 = i29;
                                            i11 = min3;
                                            i12 = i27;
                                            iybVar2.x.setAlpha((int) (fybVar2.b.e(false, 1.0f) * 255.0f));
                                            canvas2.drawBitmap(fybVar2.a, f44, i12 - ((int) ((r3.getHeight() - V1) / f9)), iybVar2.x);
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
                                    cybVar7.c.b();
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
                    iybVar2.E.rewind();
                    if (!iybVar2.Y0) {
                        RectF rectF7 = ol.P;
                        int i30 = iybVar2.z1;
                        int i31 = iybVar2.y1;
                        float f88 = i30 + i31;
                        float f89 = cybVar7.g;
                        int i32 = i31;
                        float f90 = cybVar7.e;
                        float f91 = f89 * f90;
                        float f92 = iybVar2.f;
                        float f93 = f91 - f92;
                        float f94 = cybVar7.f;
                        float f95 = f93 + f94;
                        float f96 = min;
                        float f97 = f95 / f96;
                        float f98 = iybVar2.v1;
                        float f99 = ((f97 * f98) + f88) - (f89 <= 0.0f ? i32 : 0);
                        RectF rectF8 = cybVar7.j;
                        float f100 = rectF8.top;
                        float f101 = cybVar7.h;
                        float f102 = (((((f90 * f101) - f92) + f94) / f96) * f98) + f88;
                        if (f101 < 1.0f) {
                            i32 = 0;
                        }
                        rectF7.set(f99, f100, f102 + i32, rectF8.bottom);
                        iybVar2.E.addRoundRect(rectF7, iybVar2.u1, Path.Direction.CW);
                        canvas2.clipPath(iybVar2.E, Region.Op.DIFFERENCE);
                        canvas2.drawColor(1342177280);
                    }
                    canvas2.restore();
                    f53 = f41 - ((f39 * 1.0f) + V1);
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
            float d5 = iybVar2.d0.d(iybVar2.F);
            float d6 = iybVar2.e0.d(iybVar2.F && iybVar2.H);
            float roundHeight = iybVar2.getRoundHeight() * d5;
            float f103 = ((iybVar2.h == null && !iybVar2.O && iybVar2.s.isEmpty()) ? 1.0f : d6) * d5;
            if (d5 > 0.0f) {
                long j7 = iybVar2.J;
                float f104 = j7;
                float f105 = iybVar2.K;
                f18 = f16;
                float f106 = iybVar2.I;
                float g2 = cq1.g(f105, f106, f104, f103, f10);
                f11 = cq1.g(iybVar2.L, f106, f104, f103, f11);
                cyb cybVar9 = iybVar2.h;
                int i33 = iybVar2.z1;
                int i34 = iybVar2.y1;
                if (cybVar9 != null) {
                    float f107 = min;
                    float S13 = ((((ol.S1(f105, 0.0f, d6) * iybVar2.I) + (j7 - iybVar2.f)) / f107) * iybVar2.v1) + i33 + i34;
                    f17 = d6;
                    B = (z00.z(ol.S1(iybVar2.L, 1.0f, d6), iybVar2.I, iybVar2.J - iybVar2.f, f107) * iybVar2.v1) + iybVar2.z1 + iybVar2.y1;
                    f35 = S13;
                } else {
                    f17 = d6;
                    float f108 = i33 + i34;
                    long j8 = j7 - iybVar2.f;
                    float f109 = min;
                    float f110 = iybVar2.v1;
                    float f111 = ((j8 / f109) * f110) + f108;
                    B = z00.B(j8 + r12, f109, f110, f108);
                    f35 = f111;
                }
                RectF rectF9 = iybVar2.y0;
                float f112 = iybVar2.y1;
                rectF9.set(f35 - f112, f53 - roundHeight, B + f112, f53);
                float f113 = f53 - ((f15 * d5) + roundHeight);
                RectF rectF10 = iybVar2.y0;
                f14 = (rectF10.top * f103) + f14;
                f13 = (rectF10.bottom * f103) + f13;
                iybVar2.z0.rewind();
                iybVar2.z0.addRoundRect(iybVar2.y0, ol.M(8.0f), ol.M(8.0f), Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(iybVar2.z0);
                gyb gybVar3 = iybVar2.N;
                if (gybVar3 != null) {
                    int i35 = (iybVar2.I > 0L ? 1 : (iybVar2.I == 0L ? 0 : -1));
                    if (i35 <= 0) {
                        i6 = i35;
                        f36 = f113;
                        f38 = 0.0f;
                    } else {
                        i6 = i35;
                        f36 = f113;
                        f38 = (((iybVar2.J - iybVar2.f) / min) * iybVar2.v1) + iybVar2.z1 + iybVar2.y1;
                    }
                    float f114 = iybVar2.y1;
                    float f115 = f38 - f114;
                    float f116 = (i6 <= 0 ? 0.0f : iybVar2.z1 + r4 + ((((iybVar2.J + r7) - iybVar2.f) / min) * iybVar2.v1)) + f114;
                    int i36 = gybVar3.f;
                    float f117 = f115 - (iybVar2.h != null ? (((iybVar2.J - iybVar2.f) / min) * iybVar2.v1) + (r7 + iybVar2.y1) : iybVar2.z1);
                    float f118 = i36;
                    int max4 = (int) Math.max(0.0d, Math.floor(f117 / f118));
                    int min4 = (int) Math.min(iybVar2.N.c, Math.ceil((f116 - f115) / f118) + 1.0d);
                    int i37 = (int) iybVar2.y0.top;
                    boolean z12 = iybVar2.N.d.size() >= min4;
                    if (z12) {
                        for (int i38 = max4; i38 < Math.min(iybVar2.N.d.size(), min4); i38++) {
                            if (((fyb) iybVar2.N.d.get(i38)).a == null) {
                                z5 = false;
                                break;
                            }
                        }
                    }
                    z5 = z12;
                    if (!z5) {
                        if (iybVar2.l0.c()) {
                            iybVar2.m0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (paint4 == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            canvas2.drawRect(iybVar2.y0, paint4);
                            canvas2.drawColor(855638016);
                        }
                    }
                    if (i36 != 0) {
                        float f119 = f115;
                        while (max4 < Math.min(iybVar2.N.d.size(), min4)) {
                            fyb fybVar3 = (fyb) iybVar2.N.d.get(max4);
                            if (fybVar3.a != null) {
                                i7 = min4;
                                z6 = z12;
                                iybVar2.v0.setAlpha((int) (fybVar3.b.e(false, 1.0f) * 255.0f));
                                canvas2.drawBitmap(fybVar3.a, f119, i37 - ((int) ((r2.getHeight() - roundHeight) / f9)), iybVar2.v0);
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
                        iybVar2.N.b();
                    }
                } else {
                    f36 = f113;
                }
                iybVar2.x0.rewind();
                RectF rectF11 = ol.P;
                int i39 = iybVar2.z1;
                int i40 = iybVar2.y1;
                float f120 = i39 + i40;
                float f121 = iybVar2.K;
                float f122 = iybVar2.I;
                float f123 = iybVar2.f;
                float f124 = iybVar2.J;
                float f125 = ((f121 * f122) - f123) + f124;
                float f126 = min;
                float f127 = iybVar2.v1;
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
                RectF rectF12 = iybVar2.y0;
                float f131 = rectF12.top;
                float f132 = iybVar2.L;
                rectF11.set(f130, f131, (((((f122 * f132) - f123) + f124) / f126) * f37) + f120 + (f132 >= 1.0f ? i40 : 0) + f129, rectF12.bottom);
                iybVar2.x0.addRoundRect(rectF11, iybVar2.u1, Path.Direction.CW);
                canvas2.clipPath(iybVar2.x0, Region.Op.DIFFERENCE);
                canvas2.drawColor(1342177280);
                canvas2.restore();
                f53 = f36;
                f10 = g2;
            } else {
                f17 = d6;
                f18 = f16;
            }
            float d7 = iybVar2.f0.d(iybVar2.O);
            float d8 = iybVar2.g0.d(iybVar2.O && iybVar2.Q);
            float audioHeight = iybVar2.getAudioHeight() * d7;
            float f133 = ((iybVar2.h == null && !iybVar2.F && iybVar2.s.isEmpty()) ? 1.0f : d8) * d7;
            if (d7 > 0.0f) {
                float f134 = iybVar2.R;
                float f135 = iybVar2.T;
                float f136 = iybVar2.S;
                float g3 = cq1.g(f135, f136, f134, f133, f10);
                float g4 = cq1.g(iybVar2.U, f136, f134, f133, f11);
                Paint c3 = iybVar2.n0.c(d7);
                canvas2.save();
                if (iybVar2.h == null && !iybVar2.F && iybVar2.s.isEmpty()) {
                    float f137 = iybVar2.z1 + iybVar2.y1;
                    paint = paint4;
                    long j9 = iybVar2.R - iybVar2.f;
                    float f138 = min;
                    float f139 = iybVar2.v1;
                    z3 = z00.B(j9 + iybVar2.S, f138, f139, f137);
                    S1 = ((j9 / f138) * f139) + f137;
                    f32 = d8;
                } else {
                    paint = paint4;
                    float f140 = min;
                    f32 = d8;
                    S1 = iybVar2.z1 + iybVar2.y1 + ((((ol.S1(iybVar2.T, 0.0f, d8) * iybVar2.S) + (iybVar2.R - iybVar2.f)) / f140) * iybVar2.v1);
                    z3 = (z00.z(ol.S1(iybVar2.U, 1.0f, d8), iybVar2.S, iybVar2.R - iybVar2.f, f140) * iybVar2.v1) + iybVar2.z1 + iybVar2.y1;
                }
                RectF rectF13 = iybVar2.G0;
                float f141 = iybVar2.y1;
                rectF13.set(S1 - f141, f53 - audioHeight, f141 + z3, f53);
                RectF rectF14 = iybVar2.G0;
                f14 = (rectF14.top * f133) + f14;
                f13 = (rectF14.bottom * f133) + f13;
                iybVar2.H0.rewind();
                iybVar2.H0.addRoundRect(iybVar2.G0, ol.M(8.0f), ol.M(8.0f), Path.Direction.CW);
                canvas2.clipPath(iybVar2.H0);
                qm0 qm0Var3 = iybVar2.l0;
                if (qm0Var3 != null && qm0Var3.c()) {
                    iybVar2.m0.a(canvas2);
                    canvas2.drawColor(xtb.p1(d7, 855638016));
                } else if (c3 == null) {
                    canvas2.drawColor(xtb.p1(d7, TLObject.FLAG_30));
                } else {
                    canvas2.drawRect(iybVar2.G0, c3);
                    canvas2.drawColor(xtb.p1(d7, 855638016));
                }
                if (iybVar2.b0 == null || (qm0Var = iybVar2.l0) == null || !qm0Var.c()) {
                    j2 = min;
                    f33 = f32;
                    z4 = true;
                    if (iybVar2.b0 != null && c3 != null) {
                        Paint c4 = iybVar2.o0.c(d7 * 0.4f);
                        if (c4 == null) {
                            c4 = iybVar2.I0;
                            c4.setAlpha((int) (64.0f * d7));
                        }
                        float e4 = iybVar2.h0.e(!iybVar2.V, iybVar2.b0.e);
                        ayb aybVar = iybVar2.b0;
                        iybVar2.V = aybVar.c > 0;
                        iybVar2.J0.b((((iybVar2.R - iybVar2.f) / j2) * iybVar2.v1) + iybVar2.z1 + iybVar2.y1, S1, z3, f33, j2, audioHeight, e4, iybVar2.G0.bottom, aybVar);
                        min = j2;
                        canvas2.drawPath(iybVar2.J0, c4);
                        if (f33 >= 1.0f) {
                            int i41 = iybVar2.z1;
                            float f142 = iybVar2.y1 + i41;
                            float f143 = iybVar2.R - iybVar2.f;
                            float f144 = iybVar2.T;
                            float f145 = iybVar2.S;
                            float f146 = min;
                            float f147 = iybVar2.v1;
                            float f148 = ((((f144 * f145) + f143) / f146) * f147) + f142;
                            float f149 = ((((iybVar2.U * f145) + f143) / f146) * f147) + f142;
                            float min5 = (Math.min(iybVar2.w1 - iybVar2.z1, f149) + Math.max(i41, f148)) / f9;
                            float centerY3 = iybVar2.G0.centerY();
                            float max5 = Math.max(0.0f, (Math.min(iybVar2.w1 - iybVar2.z1, f149) - Math.max(iybVar2.z1, f148)) - ol.M(24.0f));
                            float O = ol.O(13.0f) + ((iybVar2.N0 == null && iybVar2.R0 == null) ? 0.0f : iybVar2.S0 + ol.O(9.66f) + ol.O(3.11f) + iybVar2.O0);
                            boolean z13 = O < max5 ? z4 : false;
                            float min6 = min5 - (Math.min(O, max5) / f9);
                            iybVar2.L0.setBounds((int) min6, (int) (centerY3 - (ol.M(13.0f) / f9)), (int) (ol.M(13.0f) + min6), (int) ((ol.M(13.0f) / f9) + centerY3));
                            float f150 = 1.0f - f33;
                            float f151 = f150 * 255.0f;
                            iybVar2.L0.setAlpha((int) f151);
                            iybVar2.L0.draw(canvas2);
                            float O2 = ol.O(16.11f) + min6;
                            f19 = d7;
                            boolean z14 = z13;
                            f22 = f5;
                            f23 = 0.0f;
                            d = 0.0d;
                            f20 = f33;
                            f21 = f6;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, iybVar2.w1, iybVar2.x1, es7.d4, 31);
                            float min7 = Math.min(f149, iybVar2.w1) - ol.M(12.0f);
                            canvas2.clipRect(O2, 0.0f, min7, iybVar2.x1);
                            if (iybVar2.N0 != null) {
                                canvas2.save();
                                dn9.n(iybVar2.N0.getHeight(), 2.0f, centerY3, O2 - iybVar2.P0, canvas2);
                                iybVar2.M0.setAlpha((int) (f151 * f19));
                                iybVar2.N0.draw(canvas2);
                                canvas2.restore();
                                f34 = iybVar2.O0 + O2;
                            } else {
                                f34 = O2;
                            }
                            if (iybVar2.N0 != null && iybVar2.R0 != null) {
                                float O3 = ol.O(3.66f) + f34;
                                int alpha = iybVar2.K0.getAlpha();
                                iybVar2.K0.setAlpha((int) (alpha * f150));
                                canvas2.drawCircle(ol.M(1.0f) + O3, centerY3, ol.M(1.0f), iybVar2.K0);
                                iybVar2.K0.setAlpha(alpha);
                                f34 = ol.O(2.0f) + O3 + ol.O(4.0f);
                            }
                            if (iybVar2.R0 != null) {
                                canvas2.save();
                                dn9.n(iybVar2.R0.getHeight(), 2.0f, centerY3, f34 - iybVar2.T0, canvas2);
                                iybVar2.Q0.setAlpha((int) (f151 * f19));
                                iybVar2.R0.draw(canvas2);
                                canvas2.restore();
                            }
                            if (!z14) {
                                iybVar2.V0.reset();
                                iybVar2.V0.postScale(ol.O(8.0f) / 16.0f, 1.0f);
                                iybVar2.V0.postTranslate(min7 - ol.M(8.0f), 0.0f);
                                iybVar2.U0.setLocalMatrix(iybVar2.V0);
                                RectF rectF15 = iybVar2.G0;
                                canvas2.drawRect(min7 - ol.M(8.0f), rectF15.top, min7, rectF15.bottom, iybVar2.W0);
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
                    float e5 = iybVar2.h0.e(!iybVar2.V, iybVar2.b0.e);
                    ayb aybVar2 = iybVar2.b0;
                    iybVar2.V = aybVar2.c > 0;
                    f33 = f32;
                    iybVar2.J0.b((((iybVar2.R - iybVar2.f) / min) * iybVar2.v1) + iybVar2.z1 + iybVar2.y1, S1, z3, f33, min, audioHeight, e5, iybVar2.G0.bottom, aybVar2);
                    j2 = min;
                    canvas2.saveLayerAlpha(iybVar2.G0, es7.m1, 31);
                    canvas2.clipPath(iybVar2.J0);
                    iybVar2.o0.a(canvas2);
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
            float f154 = iybVar2.z1 + iybVar2.y1;
            float f155 = iybVar2.f;
            float f156 = min;
            float f157 = iybVar2.v1;
            float f158 = (((f10 - f155) / f156) * f157) + f154;
            float f159 = (((f11 - f155) / f156) * f157) + f154;
            if (!iybVar2.s.isEmpty()) {
                f25 = f23;
                f26 = d5;
                f24 = f19;
                f19 = f18;
            } else if (iybVar2.O && iybVar2.h == null) {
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
                if (iybVar2.h == null && !iybVar2.F && iybVar2.s.isEmpty()) {
                    f27 = f20;
                    f28 = f24 * ol.S1(0.6f, 1.0f, f27);
                } else {
                    f27 = f20;
                    f28 = 1.0f;
                }
                Paint paint5 = paint;
                iybVar2.d(canvas, paint5, f153, f152, f158, f159, f28 * f19);
                cyb cybVar10 = iybVar2.h;
                if (cybVar10 != null && ((iybVar2.O || iybVar2.F) && (f27 > f25 || f17 > f25))) {
                    float f161 = iybVar2.x1 - iybVar2.A1;
                    float f162 = iybVar2.y1 + iybVar2.z1;
                    float f163 = cybVar10.g;
                    float f164 = cybVar10.e;
                    float f165 = iybVar2.f;
                    float f166 = iybVar2.v1;
                    float f167 = ((((cybVar10.h * f164) - f165) / f156) * f166) + f162;
                    canvas3 = canvas;
                    iybVar2.d(canvas3, paint5, f161 - f12, f161, ((((f163 * f164) - f165) / f156) * f166) + f162, f167, 0.8f);
                } else if (iybVar2.w != null) {
                    i4 = 1;
                    if (iybVar2.s.size() > 1) {
                        cyb cybVar11 = iybVar2.w;
                        RectF rectF16 = cybVar11.j;
                        float f168 = rectF16.top;
                        float f169 = rectF16.bottom;
                        float f170 = iybVar2.y1 + iybVar2.z1;
                        float f171 = cybVar11.f;
                        float f172 = cybVar11.g;
                        float f173 = cybVar11.e;
                        float f174 = iybVar2.f;
                        float f175 = iybVar2.v1;
                        float f176 = (((((f172 * f173) + f171) - f174) / f156) * f175) + f170;
                        float f177 = (((((cybVar11.h * f173) + f171) - f174) / f156) * f175) + f170;
                        canvas3 = canvas;
                        iybVar2.d(canvas3, paint5, f168, f169, f176, f177, 0.8f);
                    } else {
                        canvas3 = canvas;
                    }
                    iybVar = iybVar2;
                    if (iybVar.c0 > i4 && (cybVar3 = iybVar.h) != null) {
                        float f178 = cybVar3.e;
                        float f179 = cybVar3.h;
                        float f180 = cybVar3.g;
                        j = (long) ((f179 - f180) * f178);
                        if (j > 68999) {
                            float f181 = iybVar.z1 + iybVar.y1;
                            i = i4;
                            float f182 = iybVar.f;
                            float f183 = iybVar.v1;
                            float f184 = ((((f180 * f178) - f182) / f156) * f183) + f181;
                            float f185 = ((((f179 * f178) - f182) / f156) * f183) + f181;
                            canvas3.save();
                            float f186 = iybVar.x1 - iybVar.A1;
                            canvas3.clipRect(f184, f186 - f12, f185, f186);
                            iybVar.A0.setAlpha((int) (ol.S1(0.8f, 1.0f, f22) * 255.0f));
                            long j10 = 59000;
                            int min8 = (int) Math.min(iybVar.c0 - 1, j / 59000);
                            int i42 = i;
                            while (i42 <= min8) {
                                if (Math.min(j10, j - (i42 * j10)) < 1000) {
                                    break;
                                }
                                float f187 = iybVar.z1 + iybVar.y1;
                                cyb cybVar12 = iybVar.h;
                                float f188 = ((((((long) (cybVar12.e * cybVar12.g)) + r2) - iybVar.f) / f156) * iybVar.v1) + f187;
                                Canvas canvas4 = canvas3;
                                canvas4.drawRect(f188, (iybVar.x1 - iybVar.A1) - f12, ol.M(1.0f) + f188, iybVar.x1 - iybVar.A1, iybVar.A0);
                                canvas3 = canvas4;
                                StringBuilder sb = new StringBuilder("#");
                                i42++;
                                sb.append(i42);
                                canvas3.drawText(sb.toString(), f188 + ol.M(2.0f), ((iybVar.x1 - iybVar.A1) - f12) + ol.M(14.0f), iybVar.F0);
                                j10 = 59000;
                            }
                            canvas3.restore();
                            e = iybVar.c1.e(false, f25);
                            float contentHeight = ((iybVar.x1 - iybVar.getContentHeight()) + iybVar.A1) - ol.O(2.3f);
                            float O4 = (iybVar.x1 - iybVar.A1) + ol.O(4.3f);
                            if (e > 0.0f) {
                                long j11 = iybVar.d1;
                                if (j11 == -1) {
                                    cyb cybVar13 = iybVar.h;
                                    if (cybVar13 != null) {
                                        j11 = (long) (cybVar13.e * cybVar13.h);
                                    } else {
                                        cyb cybVar14 = iybVar.w;
                                        if (cybVar14 != null) {
                                            j11 = (long) ((cybVar14.h - cybVar14.g) * cybVar14.e);
                                        } else {
                                            if (iybVar.F) {
                                                f30 = iybVar.I;
                                                f31 = iybVar.L;
                                            } else {
                                                f30 = iybVar.S;
                                                f31 = iybVar.U;
                                            }
                                            j11 = (long) (f30 * f31);
                                        }
                                    }
                                }
                                Canvas canvas5 = canvas3;
                                f29 = contentHeight;
                                iybVar2 = iybVar;
                                iybVar2.c(f29, O4, e * f19, j11, canvas5);
                            } else {
                                f29 = contentHeight;
                                iybVar2 = iybVar;
                            }
                            iybVar2.c(f29, O4, (1.0f - e) * f19, iybVar2.e, canvas);
                        }
                    }
                    i = i4;
                    e = iybVar.c1.e(false, f25);
                    float contentHeight2 = ((iybVar.x1 - iybVar.getContentHeight()) + iybVar.A1) - ol.O(2.3f);
                    float O42 = (iybVar.x1 - iybVar.A1) + ol.O(4.3f);
                    if (e > 0.0f) {
                    }
                    iybVar2.c(f29, O42, (1.0f - e) * f19, iybVar2.e, canvas);
                } else {
                    canvas3 = canvas;
                }
                iybVar = iybVar2;
                i4 = 1;
                if (iybVar.c0 > i4) {
                    float f1782 = cybVar3.e;
                    float f1792 = cybVar3.h;
                    float f1802 = cybVar3.g;
                    j = (long) ((f1792 - f1802) * f1782);
                    if (j > 68999) {
                    }
                }
                i = i4;
                e = iybVar.c1.e(false, f25);
                float contentHeight22 = ((iybVar.x1 - iybVar.getContentHeight()) + iybVar.A1) - ol.O(2.3f);
                float O422 = (iybVar.x1 - iybVar.A1) + ol.O(4.3f);
                if (e > 0.0f) {
                }
                iybVar2.c(f29, O422, (1.0f - e) * f19, iybVar2.e, canvas);
            } else {
                i = 1;
            }
            if (z2) {
                canvas.restore();
            }
        } else {
            i = 1;
        }
        if (iybVar2.n1) {
            float f189 = 1.0f / (1000.0f / ol.r);
            float f190 = iybVar2.o1;
            long M4 = (long) ((ol.M(32.0f) / iybVar2.v1) * min * f189 * f190);
            if (iybVar2.Y0) {
                iybVar2.o1 = (f189 * 0.25f) + f190;
            }
            int i43 = iybVar2.i1;
            if (i43 == 4 && (cybVar2 = iybVar2.h) != null) {
                float f191 = cybVar2.g;
                long j12 = iybVar2.f;
                long j13 = cybVar2.e;
                float f192 = j13;
                if (f191 < j12 / f192) {
                    i3 = -1;
                } else if (cybVar2.h > (j12 + min) / f192) {
                    i3 = i;
                } else {
                    iybVar2.o1 = 1.0f;
                    i3 = 0;
                }
                long j14 = i3 * M4;
                iybVar2.f = Utilities.k(j12 + j14, j13 - min, 0L);
                iybVar2.e += j14;
                cyb cybVar15 = iybVar2.h;
                float f193 = (r3 - j12) / cybVar15.e;
                if (f193 > 0.0f) {
                    f3 = 1.0f;
                    max = Math.min(1.0f - cybVar15.h, f193);
                } else {
                    f3 = 1.0f;
                    max = Math.max(0.0f - cybVar15.g, f193);
                }
                cyb cybVar16 = iybVar2.h;
                cybVar16.g = Utilities.i(cybVar16.g + max, f3, 0.0f);
                cyb cybVar17 = iybVar2.h;
                cybVar17.h = Utilities.i(cybVar17.h + max, f3, 0.0f);
                byb bybVar = iybVar2.a;
                if (bybVar != null) {
                    bybVar.X(false, iybVar2.h.g);
                    iybVar2.a.P1(iybVar2.h.h);
                }
                iybVar2.invalidate();
            } else if (i43 == 8) {
                float f194 = iybVar2.T;
                long j15 = iybVar2.R;
                float f195 = (-j15) + 100;
                long j16 = iybVar2.S;
                float f196 = j16;
                if (f194 < f195 / f196) {
                    i2 = -1;
                } else if (iybVar2.U >= ((r8 + min) - 100) / f196) {
                    i2 = i;
                } else {
                    iybVar2.o1 = 1.0f;
                    i2 = 0;
                }
                if (i2 != 0) {
                    if (iybVar2.Q && (cybVar = iybVar2.h) != null) {
                        long j17 = j15 - (i2 * M4);
                        float f197 = cybVar.h;
                        float f198 = cybVar.e;
                        k = Utilities.k(j17, (long) ((f197 * f198) - (f194 * f196)), (long) ((cybVar.g * f198) - (iybVar2.U * f196)));
                        iybVar2.R = k;
                    } else if (iybVar2.H && iybVar2.F) {
                        long j18 = j15 - (i2 * M4);
                        float f199 = iybVar2.L;
                        float f200 = iybVar2.I;
                        k = Utilities.k(j18, (long) ((f199 * f200) - (f194 * f196)), (long) ((iybVar2.K * f200) - (iybVar2.U * f196)));
                        iybVar2.R = k;
                    } else {
                        k = Utilities.k(j15 - (i2 * M4), 0L, -(j16 - Math.min(iybVar2.getBaseDuration(), iybVar2.getMaxScrollDuration())));
                        iybVar2.R = k;
                    }
                    float f201 = (-(k - j15)) / iybVar2.S;
                    float min9 = f201 > 0.0f ? Math.min(1.0f - iybVar2.U, f201) : Math.max(0.0f - iybVar2.T, f201);
                    if (iybVar2.h == null) {
                        float f202 = iybVar2.e;
                        float f203 = iybVar2.S;
                        iybVar2.e = (long) Utilities.i((min9 * f203) + f202, f203, 0.0f);
                    }
                    iybVar2.T = Utilities.i(iybVar2.T + min9, 1.0f, 0.0f);
                    iybVar2.U = Utilities.i(iybVar2.U + min9, 1.0f, 0.0f);
                    byb bybVar2 = iybVar2.a;
                    if (bybVar2 != null) {
                        bybVar2.E1(iybVar2.T);
                        iybVar2.a.s1(iybVar2.U);
                        iybVar2.a.C(iybVar2.e, false);
                    }
                    iybVar2.invalidate();
                } else {
                    iybVar2.o1 = 1.0f;
                }
            } else {
                iybVar2.o1 = 1.0f;
            }
        } else {
            iybVar2.o1 = 1.0f;
        }
        int contentHeight3 = iybVar2.getContentHeight();
        if (iybVar2.c != contentHeight3) {
            iybVar2.c = contentHeight3;
            Runnable runnable = iybVar2.d;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void e(ViewGroup viewGroup, stb stbVar, qm0 qm0Var, bhb bhbVar) {
        int i;
        int i2 = this.k1;
        final byte b = 0;
        final byte b2 = 2;
        try {
            if (i2 == 2 && this.O) {
                xsa xsaVar = new xsa(getContext(), 0);
                xsaVar.b = 0.0f;
                xsaVar.c = 1.5f;
                xsaVar.c(this.W);
                xsaVar.h = new qic(this) { // from class: zxb
                    public final /* synthetic */ iyb b;

                    {
                        this.b = this;
                    }

                    @Override // qic
                    public final void a(Object obj) {
                        byte b3 = b;
                        iyb iybVar = this.b;
                        Float f = (Float) obj;
                        switch (b3) {
                            case 0:
                                iybVar.getClass();
                                iybVar.W = f.floatValue();
                                byb bybVar = iybVar.a;
                                if (bybVar != null) {
                                    bybVar.y(f.floatValue());
                                    break;
                                }
                                break;
                            case 1:
                                iybVar.getClass();
                                iybVar.M = f.floatValue();
                                byb bybVar2 = iybVar.a;
                                if (bybVar2 != null) {
                                    bybVar2.t(f.floatValue());
                                    break;
                                }
                                break;
                            default:
                                iybVar.h.i = f.floatValue();
                                byb bybVar3 = iybVar.a;
                                if (bybVar3 != null) {
                                    bybVar3.H0(f.floatValue());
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
                float min2 = Math.min((i3 - i4) - i5, ((((ol.S1(this.U, 1.0f, this.g0.c) * this.S) + (this.R - this.f)) / min) * this.v1) + i4 + i5);
                cy5 I = cy5.I(viewGroup, stbVar, this);
                I.q(xsaVar);
                I.o(true);
                I.b(R.drawable.msg_delete, pf6.M0(2131744363, null), new yxb(this, (byte) 1), false);
                I.Y(5);
                I.f0 = true;
                I.d0((-(this.w1 - min2)) + ol.M(18.0f), this.G0.top);
                I.c0();
                I.U(qm0Var, -bhbVar.getX(), -bhbVar.getY());
                performHapticFeedback(0, 1);
            } else {
                final byte b3 = 1;
                if (i2 == 1 && this.F) {
                    xsa xsaVar2 = new xsa(getContext(), 0);
                    xsaVar2.b = 0.0f;
                    xsaVar2.c = 1.5f;
                    xsaVar2.c(this.M);
                    xsaVar2.h = new qic(this) { // from class: zxb
                        public final /* synthetic */ iyb b;

                        {
                            this.b = this;
                        }

                        @Override // qic
                        public final void a(Object obj) {
                            byte b32 = b3;
                            iyb iybVar = this.b;
                            Float f = (Float) obj;
                            switch (b32) {
                                case 0:
                                    iybVar.getClass();
                                    iybVar.W = f.floatValue();
                                    byb bybVar = iybVar.a;
                                    if (bybVar != null) {
                                        bybVar.y(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    iybVar.getClass();
                                    iybVar.M = f.floatValue();
                                    byb bybVar2 = iybVar.a;
                                    if (bybVar2 != null) {
                                        bybVar2.t(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    iybVar.h.i = f.floatValue();
                                    byb bybVar3 = iybVar.a;
                                    if (bybVar3 != null) {
                                        bybVar3.H0(f.floatValue());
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
                    float min4 = Math.min((i6 - i7) - i8, ((((ol.S1(this.L, 1.0f, this.e0.c) * this.I) + (this.J - this.f)) / min3) * this.v1) + i7 + i8);
                    cy5 I2 = cy5.I(viewGroup, stbVar, this);
                    I2.q(xsaVar2);
                    I2.o(true);
                    I2.b(R.drawable.msg_delete, pf6.M0(2131744127, null), new yxb(this, b2), false);
                    I2.Y(5);
                    I2.f0 = true;
                    I2.d0((-(this.w1 - min4)) + ol.M(18.0f), this.y0.top);
                    I2.c0();
                    I2.U(qm0Var, -bhbVar.getX(), -bhbVar.getY());
                    performHapticFeedback(0, 1);
                } else if (i2 == 0 && this.h != null) {
                    xsa xsaVar3 = new xsa(getContext(), 0);
                    xsaVar3.b = 0.0f;
                    xsaVar3.c = 1.5f;
                    xsaVar3.c(this.h.i);
                    xsaVar3.h = new qic(this) { // from class: zxb
                        public final /* synthetic */ iyb b;

                        {
                            this.b = this;
                        }

                        @Override // qic
                        public final void a(Object obj) {
                            byte b32 = b2;
                            iyb iybVar = this.b;
                            Float f = (Float) obj;
                            switch (b32) {
                                case 0:
                                    iybVar.getClass();
                                    iybVar.W = f.floatValue();
                                    byb bybVar = iybVar.a;
                                    if (bybVar != null) {
                                        bybVar.y(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    iybVar.getClass();
                                    iybVar.M = f.floatValue();
                                    byb bybVar2 = iybVar.a;
                                    if (bybVar2 != null) {
                                        bybVar2.t(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    iybVar.h.i = f.floatValue();
                                    byb bybVar3 = iybVar.a;
                                    if (bybVar3 != null) {
                                        bybVar3.H0(f.floatValue());
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    cy5 I3 = cy5.I(viewGroup, stbVar, this);
                    I3.q(xsaVar3);
                    I3.Y(5);
                    I3.f0 = true;
                    I3.d0(ol.M(18.0f), this.u0.top);
                    I3.c0();
                    I3.U(qm0Var, -bhbVar.getX(), -bhbVar.getY());
                    performHapticFeedback(0, 1);
                } else {
                    if (i2 != 3 || (i = this.l1) < 0) {
                        return;
                    }
                    ArrayList arrayList = this.s;
                    if (i >= arrayList.size()) {
                        return;
                    }
                    cyb cybVar = (cyb) arrayList.get(this.l1);
                    xsa xsaVar4 = new xsa(getContext(), 0);
                    xsaVar4.b = 0.0f;
                    xsaVar4.c = 1.5f;
                    xsaVar4.c(cybVar.i);
                    xsaVar4.h = new pw9(this, cybVar, (byte) 19);
                    cy5 I4 = cy5.I(viewGroup, stbVar, this);
                    I4.q(xsaVar4);
                    I4.Y(5);
                    I4.f0 = true;
                    I4.d0(ol.M(18.0f), cybVar.j.top);
                    I4.c0();
                    I4.U(qm0Var, -bhbVar.getX(), -bhbVar.getY());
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
        return (int) (this.A1 + (this.h != null ? getVideoHeight() + ol.M(4.0f) : 0.0f) + (this.s.isEmpty() ? 0.0f : getCollageHeight() + ol.M(4.0f)) + (this.F ? getRoundHeight() + ol.M(4.0f) : 0.0f) + (this.O ? ol.M(4.0f) + getAudioHeight() : 0.0f) + this.A1);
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
        return ol.V1(this.j0.c, ol.M(28.0f) + this.A1 + this.A1, getContentHeight());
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
        cyb cybVar = this.h;
        if (cybVar == null && !this.F) {
            long j5 = this.R;
            long k3 = Utilities.k(j5 + ((long) f), 0L, -(this.S - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.R = k3;
            float f5 = k3 - j5;
            this.T = Utilities.i(this.T - (f5 / this.S), 1.0f, 0.0f);
            this.U = Utilities.i(this.U - (f5 / this.S), 1.0f, 0.0f);
            byb bybVar = this.a;
            if (bybVar != null) {
                bybVar.E1(this.T);
                this.a.s1(this.U);
            }
        } else if (this.Q) {
            if (cybVar != null) {
                float f6 = cybVar.g;
                long j6 = cybVar.e;
                f2 = j6 * f6;
                float f7 = cybVar.h;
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
                byb bybVar2 = this.a;
                if (bybVar2 != null) {
                    bybVar2.E1(this.T);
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
                byb bybVar3 = this.a;
                if (bybVar3 != null) {
                    bybVar3.E1(this.T);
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
        byb bybVar4 = this.a;
        if (bybVar4 != null) {
            bybVar4.g2(this.R + ((long) (this.T * this.S)));
        }
        if (!this.n1) {
            byb bybVar5 = this.a;
            if (bybVar5 != null) {
                bybVar5.v0(true);
                cyb cybVar2 = this.h;
                if (cybVar2 != null) {
                    long j18 = this.R + ((long) (this.T * this.S));
                    float f17 = cybVar2.h;
                    float f18 = cybVar2.e;
                    k2 = Utilities.k(j18, (long) (f17 * f18), (long) (cybVar2.g * f18));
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
                byb bybVar6 = this.a;
                this.e = k2;
                bybVar6.C(k2, false);
                return;
            }
            if (!this.s1) {
                return;
            }
        }
        cyb cybVar3 = this.h;
        if (cybVar3 != null) {
            long j21 = this.R + ((long) (this.T * this.S));
            float f22 = cybVar3.h;
            float f23 = cybVar3.e;
            k = Utilities.k(j21, (long) (f22 * f23), (long) (cybVar3.g * f23));
            this.e = k;
        } else if (!this.F || cybVar3 == null) {
            float f24 = this.T;
            long j22 = this.S;
            k = Utilities.k((long) (f24 * j22), j22, 0L);
            this.e = k;
        } else {
            long j23 = this.R + ((long) (this.T * this.S));
            float f25 = this.L;
            float f26 = cybVar3.e;
            k = Utilities.k(j23, (long) (f25 * f26), (long) (this.K * f26));
            this.e = k;
        }
        byb bybVar7 = this.a;
        if (bybVar7 != null) {
            bybVar7.C(k, false);
        }
    }

    public final void i(cyb cybVar, float f) {
        long k;
        long k2;
        long j;
        long j2;
        long j3;
        long j4;
        if (cybVar != null) {
            cyb cybVar2 = this.w;
            if (cybVar2 != cybVar && cybVar2 != null) {
                if (this.n == this.s.indexOf(cybVar)) {
                    cyb cybVar3 = this.w;
                    float f2 = cybVar3.e;
                    float f3 = cybVar.h;
                    float f4 = cybVar.e;
                    long j5 = (long) ((f2 * 1.0f) - (f3 * f4));
                    float f5 = cybVar.g;
                    long j6 = (long) ((f2 * 0.0f) - (f5 * f4));
                    float min = Math.min(f3 - f5, ((cybVar3.h - cybVar3.g) * f2) / f4);
                    long j7 = cybVar.f;
                    long j8 = (long) f;
                    long j9 = j7 + j8;
                    if (j9 > j5) {
                        float i = Utilities.i((((this.w.h * r2.e) - j7) - j8) / cybVar.e, 1.0f, min);
                        cybVar.h = i;
                        float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                        cybVar.g = i2;
                        cyb cybVar4 = this.w;
                        float f6 = cybVar4.h;
                        float f7 = cybVar4.e;
                        float f8 = cybVar.h;
                        float f9 = cybVar.e;
                        long j10 = (long) ((f6 * f7) - (f8 * f9));
                        long j11 = (long) ((cybVar4.g * f7) - (i2 * f9));
                        if (j10 < j11) {
                            j4 = j11;
                            j3 = j10;
                        } else {
                            j3 = j11;
                            j4 = j10;
                        }
                        cybVar.f = Utilities.k(cybVar.f + j8, j4, j3);
                        byb bybVar = this.a;
                        if (bybVar != null) {
                            bybVar.p1(cybVar.g, cybVar.a);
                            this.a.O1(cybVar.h, cybVar.a);
                        }
                    } else if (j9 < j6) {
                        float i3 = Utilities.i((((this.w.g * r2.e) - j7) - j8) / cybVar.e, 1.0f - min, 0.0f);
                        cybVar.g = i3;
                        float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                        cybVar.h = i4;
                        cyb cybVar5 = this.w;
                        float f10 = cybVar5.h;
                        float f11 = cybVar5.e;
                        float f12 = cybVar.e;
                        long j12 = (long) ((f10 * f11) - (i4 * f12));
                        long j13 = (long) ((cybVar5.g * f11) - (cybVar.g * f12));
                        if (j12 < j13) {
                            j2 = j13;
                            j = j12;
                        } else {
                            j = j13;
                            j2 = j12;
                        }
                        cybVar.f = Utilities.k(cybVar.f + j8, j2, j);
                        byb bybVar2 = this.a;
                        if (bybVar2 != null) {
                            bybVar2.p1(cybVar.g, cybVar.a);
                            this.a.O1(cybVar.h, cybVar.a);
                        }
                    } else {
                        cybVar.f = j9;
                    }
                } else {
                    long j14 = cybVar.f + ((long) f);
                    float baseDuration = getBaseDuration();
                    float f13 = cybVar.e;
                    cybVar.f = Utilities.k(j14, (long) (baseDuration - (cybVar.h * f13)), (long) ((-cybVar.g) * f13));
                }
            }
            invalidate();
            byb bybVar3 = this.a;
            if (bybVar3 != null) {
                bybVar3.b2(cybVar.a, cybVar.f);
            }
            if (!this.n1) {
                byb bybVar4 = this.a;
                if (bybVar4 != null) {
                    bybVar4.v0(true);
                    cyb cybVar6 = this.w;
                    if (cybVar6 == cybVar || cybVar6 == null) {
                        float f14 = cybVar.g;
                        long j15 = cybVar.e;
                        k2 = Utilities.k((long) (f14 * j15), j15, 0L);
                    } else {
                        long j16 = cybVar.f + ((long) (cybVar.g * cybVar.e));
                        float f15 = cybVar6.h;
                        float f16 = cybVar6.e;
                        k2 = Utilities.k(j16, (long) (f15 * f16), (long) (cybVar6.g * f16));
                    }
                    cyb cybVar7 = this.w;
                    if (cybVar7 != cybVar && cybVar7 != null && Math.abs(this.e - k2) > 400) {
                        this.d1 = this.e;
                        this.c1.e(true, 1.0f);
                    }
                    byb bybVar5 = this.a;
                    this.e = k2;
                    bybVar5.C(k2, false);
                    return;
                }
                if (!this.s1) {
                    return;
                }
            }
            cyb cybVar8 = this.w;
            if (cybVar8 == cybVar || cybVar8 == null) {
                float f17 = cybVar.g;
                long j17 = cybVar.e;
                k = Utilities.k((long) (f17 * j17), j17, 0L);
                this.e = k;
            } else {
                long j18 = cybVar.f + ((long) (cybVar.g * cybVar.e));
                float f18 = cybVar8.h;
                float f19 = cybVar8.e;
                k = Utilities.k(j18, (long) (f18 * f19), (long) (cybVar8.g * f19));
                this.e = k;
            }
            byb bybVar6 = this.a;
            if (bybVar6 != null) {
                bybVar6.C(k, false);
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
        cyb cybVar = this.h;
        if (cybVar == null) {
            long j5 = this.J;
            long k3 = Utilities.k(j5 + ((long) f), 0L, -(this.I - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.J = k3;
            float f2 = k3 - j5;
            this.K = Utilities.i(this.K - (f2 / this.I), 1.0f, 0.0f);
            this.L = Utilities.i(this.L - (f2 / this.I), 1.0f, 0.0f);
            byb bybVar = this.a;
            if (bybVar != null) {
                bybVar.m0(this.K);
                this.a.Z1(this.L);
            }
        } else if (this.H) {
            float f3 = cybVar.h;
            float f4 = cybVar.e;
            float f5 = this.L;
            float f6 = this.I;
            long j6 = (long) ((f3 * f4) - (f5 * f6));
            float f7 = cybVar.g;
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
                cyb cybVar2 = this.h;
                float f9 = cybVar2.h;
                float f10 = cybVar2.e;
                float f11 = this.L;
                float f12 = this.I;
                long j11 = (long) ((f9 * f10) - (f11 * f12));
                long j12 = (long) ((cybVar2.g * f10) - (i2 * f12));
                if (j11 < j12) {
                    j4 = j12;
                    j3 = j11;
                } else {
                    j3 = j12;
                    j4 = j11;
                }
                this.J = Utilities.k(this.J + j9, j4, j3);
                byb bybVar2 = this.a;
                if (bybVar2 != null) {
                    bybVar2.m0(this.K);
                    this.a.Z1(this.L);
                }
            } else if (j10 < j7) {
                float i3 = Utilities.i((((this.h.g * r1.e) - j8) - j9) / this.I, 1.0f - min, 0.0f);
                this.K = i3;
                float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                this.L = i4;
                cyb cybVar3 = this.h;
                float f13 = cybVar3.h;
                float f14 = cybVar3.e;
                float f15 = this.I;
                long j13 = (long) ((f13 * f14) - (i4 * f15));
                long j14 = (long) ((cybVar3.g * f14) - (this.K * f15));
                if (j13 < j14) {
                    j2 = j14;
                    j = j13;
                } else {
                    j = j14;
                    j2 = j13;
                }
                this.J = Utilities.k(this.J + j9, j2, j);
                byb bybVar3 = this.a;
                if (bybVar3 != null) {
                    bybVar3.m0(this.K);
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
        byb bybVar4 = this.a;
        if (bybVar4 != null) {
            bybVar4.c1(this.J + ((long) (this.K * this.I)));
        }
        if (!this.n1) {
            byb bybVar5 = this.a;
            if (bybVar5 != null) {
                bybVar5.v0(true);
                cyb cybVar4 = this.h;
                if (cybVar4 != null) {
                    long j16 = this.J + ((long) (this.K * this.I));
                    float f17 = cybVar4.h;
                    float f18 = cybVar4.e;
                    k2 = Utilities.k(j16, (long) (f17 * f18), (long) (cybVar4.g * f18));
                } else {
                    float f19 = this.K;
                    long j17 = this.I;
                    k2 = Utilities.k((long) (f19 * j17), j17, 0L);
                }
                if (this.h != null && Math.abs(this.e - k2) > 400) {
                    this.d1 = this.e;
                    this.c1.e(true, 1.0f);
                }
                byb bybVar6 = this.a;
                this.e = k2;
                bybVar6.C(k2, false);
                return;
            }
            if (!this.s1) {
                return;
            }
        }
        cyb cybVar5 = this.h;
        if (cybVar5 != null) {
            long j18 = this.J + ((long) (this.K * this.I));
            float f20 = cybVar5.h;
            float f21 = cybVar5.e;
            k = Utilities.k(j18, (long) (f20 * f21), (long) (cybVar5.g * f21));
            this.e = k;
        } else {
            float f22 = this.K;
            long j19 = this.I;
            k = Utilities.k((long) (f22 * j19), j19, 0L);
            this.e = k;
        }
        byb bybVar7 = this.a;
        if (bybVar7 != null) {
            bybVar7.C(k, false);
        }
    }

    public final void k() {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        cyb cybVar = this.h;
        float f = (cybVar.h + cybVar.g) / 2.0f;
        long j = cybVar.e;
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
        cyb cybVar = this.h;
        ArrayList arrayList = this.s;
        if (cybVar == null && !this.O && arrayList.isEmpty()) {
            return false;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float f2 = ((f - this.z1) - this.y1) / this.v1;
        cyb cybVar2 = this.w;
        long j = cybVar2 != null ? (long) ((cybVar2.g * cybVar2.e) + cybVar2.f) : 0L;
        float f3 = f2 * min;
        if (cybVar2 == null) {
            j = this.h == null ? this.R : 0L;
        }
        long i = (long) Utilities.i((f3 - j) + this.f, getBaseDuration(), 0.0f);
        cyb cybVar3 = this.h;
        if (cybVar3 != null) {
            float f4 = i / cybVar3.e;
            if (f4 < cybVar3.g || f4 > cybVar3.h) {
                return false;
            }
        }
        cyb cybVar4 = this.w;
        if (cybVar4 != null && (i < 0 || i >= ((long) ((cybVar4.h - cybVar4.g) * cybVar4.e)))) {
            return false;
        }
        if (this.O && cybVar3 == null && arrayList.isEmpty()) {
            float f5 = i / this.S;
            if (f5 < this.T || f5 > this.U) {
                return false;
            }
        }
        this.e = i;
        invalidate();
        byb bybVar = this.a;
        if (bybVar != null) {
            bybVar.C(i, z);
        }
        hwa hwaVar = this.e1;
        if (hwaVar != null) {
            ol.r(hwaVar);
            this.e1 = null;
        }
        if (!z) {
            return true;
        }
        hwa hwaVar2 = new hwa(this, i, (byte) 7);
        this.e1 = hwaVar2;
        ol.e3(hwaVar2, 150L);
        return true;
    }

    public final void n(String str, long j, long j2, float f, float f2, float f3, boolean z) {
        boolean z2;
        long j3;
        boolean z3;
        cyb cybVar;
        if (TextUtils.equals(this.G, str)) {
            return;
        }
        gyb gybVar = this.N;
        if (gybVar != null) {
            gybVar.a();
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
            if (getMeasuredWidth() <= 0 || this.N != null || ((cybVar = this.h) != null && cybVar.e < 1)) {
                z2 = false;
                j3 = j4;
                z3 = true;
            } else {
                String str2 = this.G;
                int i = this.w1;
                int i2 = this.z1;
                int i3 = (i - i2) - i2;
                int M = ol.M(38.0f);
                long j5 = this.I;
                Long valueOf = j5 > 2 ? Long.valueOf(j5) : null;
                cyb cybVar2 = this.h;
                j3 = j4;
                z2 = false;
                z3 = true;
                this.N = new gyb(this, false, str2, i3, M, valueOf, cybVar2 != null ? cybVar2.e : getMaxScrollDuration(), -1L, -1L, new yxb(this, b));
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
        cyb cybVar = this.h;
        if (TextUtils.equals(cybVar == null ? null : cybVar.d, str)) {
            return;
        }
        cyb cybVar2 = this.h;
        if (cybVar2 != null) {
            gyb gybVar = cybVar2.c;
            if (gybVar != null) {
                gybVar.a();
                this.h.c = null;
            }
            this.h = null;
        }
        if (str != null) {
            this.f = 0L;
            cyb cybVar3 = new cyb(this);
            this.h = cybVar3;
            cybVar3.b = z;
            cybVar3.d = str;
            cybVar3.e = j;
            cybVar3.i = f;
            cybVar3.a(false);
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
        this.M0.setTextSize(ol.M(12.0f));
        this.Q0.setTextSize(ol.M(12.0f));
        int M = ol.M(12.0f);
        this.z1 = M;
        int M2 = ol.M(5.0f);
        this.A1 = M2;
        setPadding(M, M2, ol.M(12.0f), ol.M(5.0f));
        int size = View.MeasureSpec.getSize(i);
        this.w1 = size;
        int M3 = ol.M(388.0f);
        this.x1 = M3;
        setMeasuredDimension(size, M3);
        int M4 = ol.M(10.0f);
        this.y1 = M4;
        this.v1 = (this.w1 - (M4 << 1)) - (this.z1 << 1);
        cyb cybVar = this.h;
        if (cybVar != null && cybVar.d != null && cybVar.c == null) {
            cybVar.a(false);
        }
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                cyb cybVar2 = (cyb) obj;
                if (cybVar2.d != null && cybVar2.c == null) {
                    cybVar2.a(false);
                    cybVar2.b();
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
        hwa hwaVar;
        boolean z2;
        VelocityTracker velocityTracker;
        byb bybVar;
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
        byb bybVar2;
        int i;
        float f;
        float f2;
        boolean z7;
        float f3;
        float i2;
        byb bybVar3;
        byb bybVar4;
        float f4;
        float f5;
        cyb cybVar = this.h;
        ArrayList arrayList = this.s;
        if (cybVar != null || !arrayList.isEmpty() || this.O || this.F) {
            float timelineHeight = this.x1 - getTimelineHeight();
            if (motionEvent.getAction() != 0 || motionEvent.getY() >= timelineHeight) {
                long currentTimeMillis = System.currentTimeMillis();
                int action = motionEvent.getAction();
                n0a n0aVar = this.X0;
                m2b m2bVar = this.Z0;
                if (action == 0) {
                    hwa hwaVar2 = this.e1;
                    if (hwaVar2 != null) {
                        ol.r(hwaVar2);
                        this.e1 = null;
                    }
                    n0aVar.a();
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
                            if (motionEvent.getY() > (f7 - getVideoHeight()) - ol.M(2.0f)) {
                                this.k1 = 0;
                            }
                        } else {
                            f4 = 4.0f;
                        }
                        i3 = (int) (f7 - (getVideoHeight() + ol.M(f4)));
                    }
                    if (this.k1 == -1 && !arrayList.isEmpty()) {
                        int i4 = 0;
                        while (i4 < arrayList.size()) {
                            f5 = f6;
                            float V1 = ol.V1(((cyb) arrayList.get(i4)).k.c, ol.M(28.0f), ol.M(38.0f));
                            float f8 = i3;
                            if (motionEvent.getY() < f8 && motionEvent.getY() > (f8 - V1) - ol.M(f5)) {
                                this.k1 = 3;
                                this.l1 = i4;
                                break;
                            }
                            i3 = (int) (f8 - (V1 + ol.M(f4)));
                            i4++;
                            f6 = f5;
                        }
                    }
                    f5 = f6;
                    if (this.k1 == -1 && this.F) {
                        float f9 = i3;
                        if (motionEvent.getY() < f9 && motionEvent.getY() > (f9 - getRoundHeight()) - ol.M(f5)) {
                            this.k1 = 1;
                        }
                        i3 = (int) (f9 - (getRoundHeight() + ol.M(f4)));
                    }
                    if (this.k1 == -1 && this.O) {
                        float f10 = i3;
                        if (motionEvent.getY() < f10 && motionEvent.getY() > (f10 - getAudioHeight()) - ol.M(f5)) {
                            this.k1 = 2;
                        }
                        getAudioHeight();
                        Typeface typeface = ol.a;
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
                        ol.r(m2bVar);
                        ol.e3(m2bVar, ViewConfiguration.getLongPressTimeout());
                    }
                } else if (motionEvent.getAction() == 2) {
                    float x3 = motionEvent.getX() - this.h1;
                    if (this.k0 && (this.n1 || Math.abs(x3) > ol.e)) {
                        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
                        cyb cybVar2 = this.h;
                        if (cybVar2 != null) {
                            int i6 = this.i1;
                            if (i6 == 1) {
                                this.f = (long) Utilities.i(this.f - ((x3 / this.v1) * min), cybVar2.e - min, 0.0f);
                                invalidate();
                                if (!this.n1) {
                                    this.o1 = 1.0f;
                                }
                                this.n1 = true;
                                this.m1 = false;
                            } else if (i6 == 2 || i6 == 3 || i6 == 4) {
                                float f11 = cybVar2.e;
                                float f12 = (min / f11) * (x3 / this.v1);
                                if (i6 == 2) {
                                    cybVar2.g = Utilities.i(cybVar2.g + f12, cybVar2.h - (1000.0f / f11), 0.0f);
                                    byb bybVar5 = this.a;
                                    if (bybVar5 != null) {
                                        bybVar5.X(false, this.h.g);
                                    }
                                    cyb cybVar3 = this.h;
                                    float f13 = cybVar3.h - cybVar3.g;
                                    float f14 = f();
                                    cyb cybVar4 = this.h;
                                    if (f13 > f14 / cybVar4.e) {
                                        cybVar4.h = ny6.z(f(), this.h.e, cybVar4.g, 1.0f);
                                        byb bybVar6 = this.a;
                                        if (bybVar6 != null) {
                                            bybVar6.P1(this.h.h);
                                        }
                                    }
                                } else if (i6 == 3) {
                                    cybVar2.h = Utilities.i(cybVar2.h + f12, 1.0f, (1000.0f / f11) + cybVar2.g);
                                    byb bybVar7 = this.a;
                                    if (bybVar7 != null) {
                                        bybVar7.P1(this.h.h);
                                    }
                                    cyb cybVar5 = this.h;
                                    float f15 = cybVar5.h - cybVar5.g;
                                    float f16 = f();
                                    cyb cybVar6 = this.h;
                                    if (f15 > f16 / cybVar6.e) {
                                        cybVar6.g = cq1.x(f(), this.h.e, cybVar6.h, 0.0f);
                                        byb bybVar8 = this.a;
                                        if (bybVar8 != null) {
                                            bybVar8.X(false, this.h.g);
                                        }
                                    }
                                } else if (i6 == 4) {
                                    float min2 = f12 > 0.0f ? Math.min(1.0f - cybVar2.h, f12) : Math.max(-cybVar2.g, f12);
                                    cyb cybVar7 = this.h;
                                    float f17 = cybVar7.g + min2;
                                    cybVar7.g = f17;
                                    cybVar7.h += min2;
                                    byb bybVar9 = this.a;
                                    if (bybVar9 != null) {
                                        bybVar9.X(false, f17);
                                        this.a.P1(this.h.h);
                                    }
                                }
                                float f18 = this.e;
                                cyb cybVar8 = this.h;
                                float f19 = cybVar8.e;
                                float f20 = f18 / f19;
                                float f21 = cybVar8.g;
                                if (f20 < f21 || f20 > cybVar8.h) {
                                    long j5 = (long) (f21 * f19);
                                    this.e = j5;
                                    byb bybVar10 = this.a;
                                    if (bybVar10 != null) {
                                        bybVar10.C(j5, false);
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
                                cyb cybVar9 = this.h;
                                if (cybVar9 != null) {
                                    x = cq1.f((cybVar9.g * cybVar9.e) + this.f, this.R, f23, f24);
                                } else {
                                    cyb cybVar10 = this.w;
                                    if (cybVar10 != null) {
                                        x = cq1.f((cybVar10.g * cybVar10.e) + this.f, this.R, f23, f24);
                                    } else if (this.F) {
                                        x = cq1.f((this.K * this.I) + this.f, this.R, f23, f24);
                                    } else {
                                        x = cq1.x(f(), this.S, this.U, f24);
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
                                byb bybVar11 = this.a;
                                if (bybVar11 != null) {
                                    bybVar11.g2(this.R + ((long) (this.T * this.S)));
                                }
                                byb bybVar12 = this.a;
                                if (bybVar12 != null) {
                                    bybVar12.E1(this.T);
                                }
                            } else if (i7 == 7) {
                                float min3 = Math.min(1.0f, Math.max(0L, (this.f - this.R) + min) / this.S);
                                float f26 = this.T;
                                float g2 = g();
                                float f27 = this.S;
                                float f28 = (g2 / f27) + f26;
                                cyb cybVar11 = this.h;
                                if (cybVar11 != null) {
                                    z3 = Math.min(min3, (((cybVar11.h * cybVar11.e) + this.f) - this.R) / f27);
                                } else {
                                    cyb cybVar12 = this.w;
                                    if (cybVar12 != null) {
                                        z3 = Math.min(min3, (((cybVar12.h * cybVar12.e) + this.f) - this.R) / f27);
                                    } else if (this.F) {
                                        z3 = Math.min(min3, (((this.L * this.I) + this.f) - this.R) / f27);
                                    } else {
                                        z3 = ny6.z(f(), this.S, this.T, min3);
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
                                byb bybVar13 = this.a;
                                if (bybVar13 != null) {
                                    bybVar13.s1(this.U);
                                }
                            }
                            if (this.i1 == 8) {
                                float min4 = f22 > 0.0f ? Math.min(Math.max(0.0f, Math.min(1.0f, Math.max(0L, (this.f - this.R) + min) / this.S) - this.U), f22) : Math.max(Math.min(0.0f, (Math.max(0L, this.f - this.R) / this.S) - this.T), f22);
                                float f30 = this.T + min4;
                                this.T = f30;
                                this.U += min4;
                                byb bybVar14 = this.a;
                                if (bybVar14 != null) {
                                    bybVar14.E1(f30);
                                    this.a.g2(this.R + ((long) (this.T * this.S)));
                                    this.a.s1(this.U);
                                }
                                byb bybVar15 = this.a;
                                if (bybVar15 != null) {
                                    bybVar15.v0(true);
                                }
                            }
                            if (this.h == null && !this.F) {
                                this.e = (long) (this.T * this.S);
                                byb bybVar16 = this.a;
                                if (bybVar16 != null) {
                                    bybVar16.v0(true);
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
                                cyb cybVar13 = this.h;
                                if (cybVar13 != null) {
                                    x2 = cq1.f((cybVar13.g * cybVar13.e) + this.f, this.J, f32, f33);
                                } else {
                                    cyb cybVar14 = this.w;
                                    if (cybVar14 != null) {
                                        x2 = cq1.f((cybVar14.g * cybVar14.e) + this.f, this.J, f32, f33);
                                    } else {
                                        x2 = cq1.x(f(), this.I, this.L, f33);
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
                                byb bybVar17 = this.a;
                                if (bybVar17 != null) {
                                    bybVar17.c1(this.J + ((long) (this.K * this.I)));
                                }
                                byb bybVar18 = this.a;
                                if (bybVar18 != null) {
                                    bybVar18.m0(this.K);
                                }
                            } else if (i7 == 11) {
                                float min5 = Math.min(1.0f, Math.max(0L, (this.f - this.J) + min) / this.I);
                                float f35 = this.K;
                                float g4 = g();
                                float f36 = this.I;
                                float f37 = (g4 / f36) + f35;
                                cyb cybVar15 = this.h;
                                if (cybVar15 != null) {
                                    min5 = Math.min(min5, (((cybVar15.h * cybVar15.e) + this.f) - this.J) / f36);
                                }
                                cyb cybVar16 = this.w;
                                if (cybVar16 != null) {
                                    z4 = Math.min(min5, (((cybVar16.h * cybVar16.e) + this.f) - this.J) / this.I);
                                } else {
                                    z4 = ny6.z(f(), this.I, this.K, min5);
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
                                byb bybVar19 = this.a;
                                if (bybVar19 != null) {
                                    bybVar19.Z1(this.L);
                                }
                            }
                            if (this.i1 == 12) {
                                float min6 = f31 > 0.0f ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - this.J) + min) / this.I) - this.L, f31) : Math.max((Math.max(0L, this.f - this.J) / this.I) - this.K, f31);
                                float f39 = this.K + min6;
                                this.K = f39;
                                this.L += min6;
                                byb bybVar20 = this.a;
                                if (bybVar20 != null) {
                                    bybVar20.m0(f39);
                                    this.a.c1(this.J + ((long) (this.K * this.I)));
                                    this.a.Z1(this.L);
                                }
                                byb bybVar21 = this.a;
                                if (bybVar21 != null) {
                                    bybVar21.v0(true);
                                }
                            }
                            if (this.h == null) {
                                this.e = (long) (this.K * this.I);
                                byb bybVar22 = this.a;
                                if (bybVar22 != null) {
                                    bybVar22.v0(true);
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
                                        i((cyb) arrayList.get(this.j1), (x3 / this.v1) * min);
                                        if (!this.n1) {
                                            this.o1 = 1.0f;
                                        }
                                        this.n1 = true;
                                        this.m1 = false;
                                    } else if (this.m1) {
                                        m(currentTimeMillis - this.f1 < 350, motionEvent.getX());
                                        if (this.n1 || (bybVar2 = this.a) == null) {
                                            z6 = true;
                                        } else {
                                            z6 = true;
                                            bybVar2.v0(true);
                                        }
                                        if (!this.n1) {
                                            this.o1 = 1.0f;
                                        }
                                        this.n1 = z6;
                                    }
                                }
                            } else {
                                cyb cybVar17 = (cyb) arrayList.get(this.j1);
                                float f40 = (min / cybVar17.e) * (x3 / this.v1);
                                int i15 = this.i1;
                                if (i15 == 13) {
                                    float g5 = cybVar17.h - (g() / cybVar17.e);
                                    float max3 = Math.max(0L, this.f - cybVar17.f) / cybVar17.e;
                                    if (cybVar17 == this.w) {
                                        f = f40;
                                        max3 = cq1.x(f(), cybVar17.e, cybVar17.h, max3);
                                        if (!this.p1 && f < 0.0f) {
                                            f2 = 0.0f;
                                            if (cybVar17.g <= cybVar17.h - (f() / cybVar17.e)) {
                                                this.i1 = 15;
                                            }
                                            f3 = cybVar17.g;
                                            i2 = Utilities.i(f3 + f, g5, max3);
                                            cybVar17.g = i2;
                                            if (Math.abs(f3 - i2) > 0.01f) {
                                                this.p1 = true;
                                            }
                                            bybVar3 = this.a;
                                            if (bybVar3 != null) {
                                                bybVar3.b2(cybVar17.a, cybVar17.f);
                                            }
                                            bybVar4 = this.a;
                                            if (bybVar4 != null) {
                                                bybVar4.p1(cybVar17.g, cybVar17.a);
                                            }
                                        }
                                    } else {
                                        f = f40;
                                    }
                                    f2 = 0.0f;
                                    f3 = cybVar17.g;
                                    i2 = Utilities.i(f3 + f, g5, max3);
                                    cybVar17.g = i2;
                                    if (Math.abs(f3 - i2) > 0.01f) {
                                    }
                                    bybVar3 = this.a;
                                    if (bybVar3 != null) {
                                    }
                                    bybVar4 = this.a;
                                    if (bybVar4 != null) {
                                    }
                                } else {
                                    f = f40;
                                    f2 = 0.0f;
                                    if (i15 == 14) {
                                        float min7 = Math.min(1.0f, Math.max(0L, (this.f - cybVar17.f) + min) / cybVar17.e);
                                        float g6 = (g() / cybVar17.e) + cybVar17.g;
                                        if (cybVar17 == this.w) {
                                            min7 = ny6.z(f(), cybVar17.e, cybVar17.g, min7);
                                            if (!this.p1 && f > 0.0f) {
                                                if (cybVar17.h >= (f() / cybVar17.e) + cybVar17.g) {
                                                    this.i1 = 15;
                                                }
                                            }
                                        }
                                        float f41 = cybVar17.h;
                                        float i16 = Utilities.i(f41 + f, min7, g6);
                                        cybVar17.h = i16;
                                        if (Math.abs(f41 - i16) > 0.01f) {
                                            this.p1 = true;
                                        }
                                        byb bybVar23 = this.a;
                                        if (bybVar23 != null) {
                                            bybVar23.O1(cybVar17.h, cybVar17.a);
                                        }
                                    }
                                }
                                if (this.i1 == 15) {
                                    float min8 = f > f2 ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - cybVar17.f) + min) / cybVar17.e) - cybVar17.h, f) : Math.max((Math.max(0L, this.f - cybVar17.f) / cybVar17.e) - cybVar17.g, f);
                                    float f42 = cybVar17.g + min8;
                                    cybVar17.g = f42;
                                    cybVar17.h += min8;
                                    byb bybVar24 = this.a;
                                    if (bybVar24 != null) {
                                        bybVar24.p1(f42, cybVar17.a);
                                        this.a.b2(cybVar17.a, cybVar17.f);
                                        this.a.O1(cybVar17.h, cybVar17.a);
                                    }
                                    byb bybVar25 = this.a;
                                    if (bybVar25 != null) {
                                        z7 = true;
                                        bybVar25.v0(true);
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
                        ol.r(m2bVar);
                    }
                    int i17 = this.i1;
                    if ((i17 == 1 || i17 == 5 || i17 == 8) && (velocityTracker6 = this.q1) != null) {
                        velocityTracker6.addMovement(motionEvent);
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    ol.r(m2bVar);
                    n0aVar.a();
                    if (motionEvent.getAction() == 1) {
                        if ((System.currentTimeMillis() - this.g1 > ViewConfiguration.getTapTimeout() || this.n1) && this.k0) {
                            int i18 = this.i1;
                            if (i18 == 16 && (velocityTracker5 = this.q1) != null) {
                                velocityTracker5.computeCurrentVelocity(1000);
                                int xVelocity = (int) this.q1.getXVelocity();
                                this.r1 = true;
                                if (this.h != null && Math.abs(xVelocity) > ol.M(100.0f)) {
                                    long min9 = Math.min(this.h.e, getMaxScrollDuration());
                                    int i19 = this.z1;
                                    float f43 = i19;
                                    float f44 = min9;
                                    float f45 = this.v1;
                                    int i20 = (int) (((this.f / f44) * f45) + f43);
                                    int B = (int) z00.B(this.h.e - min9, f44, f45, f43);
                                    this.s1 = true;
                                    this.t1 = i20;
                                    this.X0.c(i20, 0, -xVelocity, 0, i19, B, 0, 0);
                                    z = false;
                                }
                            } else if (i18 == 1 && (velocityTracker4 = this.q1) != null) {
                                velocityTracker4.computeCurrentVelocity(1000);
                                int xVelocity2 = (int) this.q1.getXVelocity();
                                this.r1 = true;
                                if (this.h != null && Math.abs(xVelocity2) > ol.M(100.0f)) {
                                    long min10 = Math.min(this.h.e, getMaxScrollDuration());
                                    int i21 = this.z1;
                                    float f46 = i21;
                                    float f47 = min10;
                                    float f48 = this.v1;
                                    int i22 = (int) (((this.f / f47) * f48) + f46);
                                    int B2 = (int) z00.B(this.h.e - min10, f47, f48, f46);
                                    this.s1 = true;
                                    this.t1 = i22;
                                    this.X0.c(i22, 0, -xVelocity2, 0, i21, B2, 0, 0);
                                    z = false;
                                }
                            } else if ((i18 == 5 || (i18 == 8 && !this.n1)) && this.Q && (velocityTracker2 = this.q1) != null) {
                                velocityTracker2.computeCurrentVelocity(this.h == null ? 1500 : 1000);
                                int xVelocity3 = (int) this.q1.getXVelocity();
                                this.r1 = false;
                                if (Math.abs(xVelocity3) > ol.M(100.0f)) {
                                    float min11 = Math.min(getBaseDuration(), getMaxScrollDuration());
                                    int i23 = (int) (((this.R / min11) * this.v1) + this.z1 + this.y1);
                                    cyb cybVar18 = this.h;
                                    if (cybVar18 != null) {
                                        float f49 = cybVar18.h;
                                        float f50 = cybVar18.e;
                                        j = (long) ((cybVar18.g * f50) - this.S);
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
                                    this.X0.c(i23, 0, xVelocity3, 0, (int) (((j / min11) * f54) + f53), (int) z00.B(j2, min11, f54, f53), 0, 0);
                                    z = false;
                                }
                            } else if ((i18 == 9 || (i18 == 12 && !this.n1)) && this.H && (velocityTracker3 = this.q1) != null) {
                                velocityTracker3.computeCurrentVelocity(this.h == null ? 1500 : 1000);
                                int xVelocity4 = (int) this.q1.getXVelocity();
                                this.r1 = false;
                                if (Math.abs(xVelocity4) > ol.M(100.0f)) {
                                    float min12 = Math.min(getBaseDuration(), getMaxScrollDuration());
                                    int i24 = (int) (((this.J / min12) * this.v1) + this.z1 + this.y1);
                                    cyb cybVar19 = this.h;
                                    if (cybVar19 != null) {
                                        float f55 = cybVar19.h;
                                        float f56 = cybVar19.e;
                                        j3 = (long) ((cybVar19.g * f56) - this.I);
                                        j4 = (long) ((f55 * f56) - 0.0f);
                                    } else {
                                        j3 = -(this.I - Math.min(getBaseDuration(), getMaxScrollDuration()));
                                        j4 = 0;
                                    }
                                    this.s1 = true;
                                    this.t1 = i24;
                                    float f57 = this.z1 + this.y1;
                                    float f58 = this.v1;
                                    this.X0.c(i24, 0, xVelocity4, 0, (int) (((j3 / min12) * f58) + f57), (int) z00.B(j4, min12, f58, f57), 0, 0);
                                    z = false;
                                }
                            }
                            hwaVar = this.e1;
                            if (hwaVar != null) {
                                ol.r(hwaVar);
                                this.e1 = null;
                            }
                            if (this.n1 || !z || (bybVar = this.a) == null) {
                                z2 = false;
                            } else {
                                z2 = false;
                                bybVar.v0(false);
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
                                            this.a.j(((cyb) arrayList.get(this.l1)).a);
                                        }
                                        invalidate();
                                    }
                                }
                                if (i25 == 2 && !this.Q) {
                                    this.Q = true;
                                    this.H = false;
                                    byb bybVar26 = this.a;
                                    if (bybVar26 != null) {
                                        bybVar26.e1(false);
                                    }
                                    invalidate();
                                } else if (i25 == 1 && !this.H) {
                                    this.Q = false;
                                    this.H = true;
                                    byb bybVar27 = this.a;
                                    if (bybVar27 != null) {
                                        bybVar27.e1(true);
                                    }
                                    invalidate();
                                } else if (i25 != 2 && this.Q) {
                                    this.Q = false;
                                    this.H = false;
                                    byb bybVar28 = this.a;
                                    if (bybVar28 != null) {
                                        bybVar28.e1(false);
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
                                    byb bybVar29 = this.a;
                                    if (bybVar29 != null) {
                                        bybVar29.e1(false);
                                    }
                                    invalidate();
                                }
                            } else {
                                long i28 = (long) Utilities.i(((((motionEvent.getX() - this.z1) - this.y1) / this.v1) * Math.min(getBaseDuration(), getMaxScrollDuration())) + this.f, getBaseDuration(), 0.0f);
                                cyb cybVar20 = this.h;
                                float f59 = cybVar20.h - cybVar20.g;
                                cybVar20.g = (1.0f - f59) * (i28 / getBaseDuration());
                                cyb cybVar21 = this.h;
                                float f60 = cybVar21.g;
                                cybVar21.h = f59 + f60;
                                byb bybVar30 = this.a;
                                if (bybVar30 != null) {
                                    bybVar30.X(true, f60);
                                    this.a.P1(this.h.h);
                                }
                                invalidate();
                            }
                        } else if (this.k1 == 10 && (runnable = this.b) != null) {
                            runnable.run();
                        }
                    }
                    z = true;
                    hwaVar = this.e1;
                    if (hwaVar != null) {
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
                this.b0 = new ayb(this, this.P, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                this.V = false;
                this.h0.e(true, 1.0f);
            }
        }
    }

    public final void q() {
        ysa ysaVar = new ysa((byte) 10);
        ArrayList arrayList = this.s;
        Collections.sort(arrayList, ysaVar);
        cyb cybVar = arrayList.isEmpty() ? null : (cyb) arrayList.get(0);
        this.w = cybVar;
        if (cybVar != null) {
            long j = cybVar.f;
        }
    }

    public void setCollage(ArrayList<wdb> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        gyb gybVar;
        int i = 0;
        while (true) {
            arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            cyb cybVar = (cyb) arrayList2.get(i);
            if (cybVar != null && (gybVar = cybVar.c) != null) {
                gybVar.a();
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
            ayb aybVar = (ayb) arrayList3.get(i2);
            if (aybVar != null) {
                aybVar.a();
            }
            i2++;
        }
        arrayList3.clear();
        this.i0.e(true, 1.0f);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(null);
                wdb wdbVar = arrayList.get(i3);
                if (wdbVar.K) {
                    cyb cybVar2 = new cyb(this);
                    cybVar2.a = i3;
                    cybVar2.b = false;
                    cybVar2.d = wdbVar.L.getAbsolutePath();
                    cybVar2.e = wdbVar.h0;
                    cybVar2.f = wdbVar.X;
                    cybVar2.i = wdbVar.P;
                    cybVar2.g = wdbVar.V;
                    cybVar2.h = wdbVar.W;
                    cybVar2.a(false);
                    cybVar2.b();
                    arrayList2.add(cybVar2);
                }
            }
        }
        q();
        this.n = 0;
    }

    public void setDelegate(byb bybVar) {
        this.a = bybVar;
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
        cyb cybVar = this.h;
        if (cybVar != null) {
            if (j < this.e) {
                float f = j;
                float f2 = cybVar.e;
                if (f <= (cybVar.g * f2) + 240.0f) {
                }
            }
        }
        if (this.O && !this.F && cybVar == null) {
            if (j < this.e) {
                float f3 = j;
                float f4 = this.S;
                if (f3 <= (this.T * f4) + 240.0f) {
                }
            }
        }
        if (this.F && cybVar == null) {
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
        cyb cybVar = this.h;
        if (cybVar == null) {
            return;
        }
        cybVar.g = f;
        invalidate();
    }

    public void setVideoRight(float f) {
        cyb cybVar = this.h;
        if (cybVar == null) {
            return;
        }
        cybVar.h = f;
        invalidate();
    }
}
