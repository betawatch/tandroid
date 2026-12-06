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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class e0c extends View {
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
    public final d0c J0;
    public float K;
    public final Paint K0;
    public float L;
    public final Drawable L0;
    public float M;
    public final TextPaint M0;
    public c0c N;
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
    public final f2a X0;
    public boolean Y0;
    public final h4b Z0;
    public yzb a;
    public boolean a0;
    public long a1;
    public Runnable b;
    public xzb b0;
    public long b1;
    public int c;
    public int c0;
    public final zm c1;
    public Runnable d;
    public final zm d0;
    public long d1;
    public long e;
    public final zm e0;
    public dya e1;
    public long f;
    public final zm f0;
    public long f1;
    public final zm g0;
    public long g1;
    public zzb h;
    public final zm h0;
    public float h1;
    public final zm i0;
    public int i1;
    public final zm j0;
    public int j1;
    public boolean k0;
    public int k1;
    public final wm0 l0;
    public int l1;
    public final an0 m0;
    public boolean m1;
    public int n;
    public final an0 n0;
    public boolean n1;
    public final an0 o0;
    public float o1;
    public final RectF p0;
    public boolean p1;
    private final Path q0;
    public VelocityTracker q1;
    public final ArrayList r;
    public final hsb r0;
    public boolean r1;
    public final ArrayList s;
    public final Drawable s0;
    public boolean s1;
    public final d0c t0;
    public int t1;
    public final RectF u0;
    public final float[] u1;
    public final Paint v0;
    public int v1;
    public zzb w;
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

    public e0c(Context context, ViewGroup viewGroup, xib xibVar, nvb nvbVar, wm0 wm0Var) {
        super(context);
        this.n = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new Paint(3);
        this.y = new Path();
        this.E = new Path();
        this.c0 = 1;
        n63 n63Var = n63.h;
        this.d0 = new zm(this, 0L, 360L, n63Var);
        this.e0 = new zm(360L, this, n63Var);
        this.f0 = new zm(this, 0L, 360L, n63Var);
        this.g0 = new zm(360L, this, n63Var);
        this.h0 = new zm(this, 0L, 360L, n63Var);
        this.i0 = new zm(this, 0L, 360L, n63Var);
        this.j0 = new zm(this, 0L, 320L, n63Var);
        this.k0 = true;
        this.p0 = new RectF();
        this.q0 = new Path();
        this.t0 = new d0c();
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
        this.J0 = new d0c();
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
        this.X0 = new f2a(getContext(), null);
        this.a1 = -1L;
        this.b1 = -1L;
        this.c1 = new zm(0.0f, this, 0L, 340L, n63Var);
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
        textPaint2.setTextSize(ul.M(12.0f));
        textPaint2.setTypeface(ul.o());
        textPaint2.setColor(-1);
        textPaint3.setTextSize(ul.M(12.0f));
        textPaint3.setColor(-1);
        paint6.setColor(1090519039);
        paint8.setShader(linearGradient);
        paint8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        paint.setShadowLayer(ul.M(1.0f), 0.0f, ul.M(1.0f), 436207616);
        textPaint.setTextSize(ul.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(ul.M(2.0f), 0.0f, ul.M(2.0f), TLObject.FLAG_30);
        textPaint.setTypeface(ul.o());
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint3.setColor(-16777216);
        paint5.setColor(-1);
        paint4.setColor(637534208);
        this.r0 = new hsb(fg6.M0(2131744052, null), 12.0f, ul.o());
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.timeline).mutate();
        this.s0 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.filled_widget_music).mutate();
        this.L0 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.l0 = wm0Var;
        this.m0 = new an0(wm0Var, this, 0, false);
        this.n0 = new an0(wm0Var, this, 3, false);
        this.o0 = new an0(wm0Var, this, 4, false);
        this.Z0 = new h4b((Object) this, (Object) viewGroup, (Object) nvbVar, (Object) wm0Var, (Object) xibVar, (byte) 7);
    }

    private float getAudioHeight() {
        return ul.W1(this.g0.d(this.Q), ul.M(28.0f), ul.M(38.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getBaseDuration() {
        zzb zzbVar = this.h;
        if (zzbVar != null) {
            return Math.max(1L, zzbVar.e);
        }
        zzb zzbVar2 = this.w;
        return zzbVar2 != null ? Math.max(1L, zzbVar2.e) : this.F ? Math.max(1L, this.I) : Math.max(1L, this.S);
    }

    private float getCollageHeight() {
        ArrayList arrayList = this.s;
        if (arrayList.isEmpty()) {
            return 0.0f;
        }
        float f = 0.0f;
        for (int i = 0; i < arrayList.size(); i++) {
            if (f > 0.0f) {
                f += ul.M(4.0f);
            }
            f += ul.W1(((zzb) arrayList.get(i)).k.c, ul.M(28.0f), ul.M(38.0f));
        }
        return f;
    }

    private float getRoundHeight() {
        if (this.F) {
            return ul.W1(this.e0.d(this.H), ul.M(28.0f), ul.M(38.0f));
        }
        return 0.0f;
    }

    private float getVideoHeight() {
        if (this.h == null) {
            return 0.0f;
        }
        return ul.W1(r2.k.c, ul.M(28.0f), ul.M(38.0f));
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
        zzb zzbVar;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = Utilities.k(this.e, getBaseDuration(), 0L);
        zzb zzbVar2 = this.w;
        float f = min;
        float f2 = (this.v1 * (((k + (zzbVar2 != null ? (zzbVar2.g * zzbVar2.e) + zzbVar2.f : this.h == null ? this.R : 0L)) - this.f) / f)) + this.z1 + this.y1;
        if (!this.Y0 && x >= f2 - ul.M(12.0f) && x <= f2 + ul.M(12.0f)) {
            return 0;
        }
        boolean z2 = this.h != null && y > (((float) (this.x1 - this.A1)) - getVideoHeight()) - ((float) ul.M(2.0f));
        ArrayList arrayList = this.s;
        boolean z3 = !arrayList.isEmpty() && y > ((((((float) (this.x1 - this.A1)) - getVideoHeight()) - ((float) ul.M(4.0f))) - getCollageHeight()) - ((float) ul.M(4.0f))) - ((float) ul.M(2.0f)) && y < (((float) (this.x1 - this.A1)) - getVideoHeight()) - ((float) ul.M(2.0f));
        if (this.F) {
            if (y > (((((((this.x1 - this.A1) - getVideoHeight()) - ul.M(4.0f)) - getCollageHeight()) - ul.M(arrayList.isEmpty() ? 0.0f : 4.0f)) - getRoundHeight()) - ul.M(4.0f)) - ul.M(2.0f)) {
                if (y < ((((this.x1 - this.A1) - getVideoHeight()) - ul.M(2.0f)) - getCollageHeight()) - ul.M(arrayList.isEmpty() ? 0.0f : 4.0f)) {
                    z = true;
                    if (z3) {
                        i = 1;
                        if (z2) {
                            float f3 = this.z1 + this.y1;
                            zzb zzbVar3 = this.h;
                            float f4 = zzbVar3.g;
                            float f5 = zzbVar3.e;
                            float f6 = this.f;
                            float f7 = this.v1;
                            float f8 = ((((f4 * f5) - f6) / f) * f7) + f3;
                            float f9 = ((((zzbVar3.h * f5) - f6) / f) * f7) + f3;
                            if (this.Y0) {
                                if (getBaseDuration() < getMaxScrollDuration()) {
                                    return 4;
                                }
                                if (x < f8 - ul.M(15.0f) || x > f9 + ul.M(15.0f)) {
                                    return i;
                                }
                                return 4;
                            }
                            if (x >= f8 - ul.M(15.0f) && x <= ul.M(5.0f) + f8) {
                                return 2;
                            }
                            if (x >= f9 - ul.M(5.0f) && x <= ul.M(15.0f) + f9) {
                                return 3;
                            }
                            if (x >= f8 && x <= f9) {
                                zzb zzbVar4 = this.h;
                                if (zzbVar4.g > 0.01f || zzbVar4.h < 0.99f) {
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
                                if (x >= f16 - ul.M(15.0f) && x <= ul.M(5.0f) + f16) {
                                    return 10;
                                }
                                if (x >= f17 - ul.M(5.0f) && x <= ul.M(15.0f) + f17) {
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
                                f17 = f10.B((j + this.I) - j2, f, f19, f18);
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
                                if (x >= f27 - ul.M(15.0f) && x <= ul.M(5.0f) + f27) {
                                    return 6;
                                }
                                if (x >= f28 - ul.M(5.0f) && x <= ul.M(15.0f) + f28) {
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
                                f28 = f10.B((j3 + this.S) - j4, f, f30, f29);
                                f27 = f31;
                            }
                            if (x >= f27 && x <= f28) {
                                return 5;
                            }
                        }
                    } else {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            zzb zzbVar5 = (zzb) arrayList.get(i2);
                            RectF rectF = ul.P;
                            rectF.set(zzbVar5.j);
                            rectF.inset(-ul.M(2.0f), -ul.M(2.0f));
                            if (rectF.contains(x, y)) {
                                float f32 = this.z1 + this.y1;
                                float f33 = zzbVar5.f;
                                float f34 = this.v1;
                                float f35 = ((f33 / f) * f34) + f32;
                                float f36 = zzbVar5.g;
                                float f37 = zzbVar5.e;
                                float f38 = ((((f36 * f37) + f33) / f) * f34) + f32;
                                float f39 = ((((zzbVar5.h * f37) + f33) / f) * f34) + f32;
                                float B = f10.B(r6 + r11, f, f34, f32);
                                this.j1 = i2;
                                if (x >= f38 - ul.M(15.0f) && x <= ul.M(5.0f) + f38) {
                                    return 13;
                                }
                                if (x >= f39 - ul.M(5.0f) && x <= ul.M(15.0f) + f39) {
                                    return 14;
                                }
                                if (x < f38 || x > f39 || (zzbVar5.g <= 0.01f && zzbVar5.h >= 0.99f)) {
                                    return (x < f35 || x > B) ? -1 : 16;
                                }
                                return 15;
                            }
                        }
                        i = 1;
                    }
                    zzbVar = this.h;
                    if (zzbVar != null || zzbVar.e <= getMaxScrollDuration() || !z2) {
                        return -1;
                    }
                }
            }
        }
        z = false;
        if (z3) {
        }
        zzbVar = this.h;
        return zzbVar != null ? -1 : -1;
    }

    public final void c(float f, float f2, float f3, long j, Canvas canvas) {
        float f4;
        if (this.Y0) {
            return;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = Utilities.k(j, getBaseDuration(), 0L);
        zzb zzbVar = this.w;
        if (zzbVar != null) {
            f4 = (zzbVar.g * zzbVar.e) + zzbVar.f;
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
        RectF rectF = ul.P;
        rectF.set(f5 - ul.O(1.5f), f7, ul.O(1.5f) + f5, f8);
        rectF.inset(-ul.O(0.66f), -ul.O(0.66f));
        canvas.drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), paint);
        rectF.set(f5 - ul.O(1.5f), f7, ul.O(1.5f) + f5, f8);
        canvas.drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), paint2);
    }

    @Override // android.view.View
    public final void computeScroll() {
        f2a f2aVar = this.X0;
        if (!f2aVar.b()) {
            if (this.s1) {
                this.s1 = false;
                yzb yzbVar = this.a;
                if (yzbVar != null) {
                    yzbVar.u0(false);
                    return;
                }
                return;
            }
            return;
        }
        int i = f2aVar.j;
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        if (this.r1) {
            this.f = (long) Math.max(0.0f, (((i - this.z1) - this.y1) / this.v1) * min);
        } else {
            if (!this.Q) {
                f2aVar.a();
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
        RectF rectF = ul.P;
        rectF.set(f3 - ul.M(10.0f), f, ul.M(10.0f) + f4, f2);
        canvas.saveLayerAlpha(0.0f, 0.0f, this.w1, this.x1, yt7.d4, 31);
        int i = (int) (255.0f * f5);
        Paint paint2 = this.A0;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), paint2);
        rectF.inset(ul.M(this.Y0 ? 2.5f : 10.0f), ul.M(2.0f));
        boolean z = this.Y0;
        Paint paint3 = this.B0;
        if (z) {
            canvas.drawRoundRect(rectF, ul.M(3.0f), ul.M(3.0f), paint3);
        } else {
            canvas.drawRect(rectF, paint3);
        }
        float M = ul.M(2.0f);
        float M2 = ul.M(10.0f);
        Paint paint4 = this.C0;
        Paint paint5 = paint != null ? paint : paint4;
        paint4.setAlpha(yt7.d4);
        paint5.setAlpha(i);
        float f6 = f + f2;
        float f7 = (f6 - M2) / 2.0f;
        float f8 = (f6 + M2) / 2.0f;
        rectF.set(xg4.x(ul.M(this.Y0 ? 2.0f : 10.0f), M, 2.0f, f3), f7, gu2.A(ul.M(this.Y0 ? 2.0f : 10.0f), M, 2.0f, f3), f8);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, ul.M(1.0f), ul.M(1.0f), paint5);
            if (paint != null && !this.Y0) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, ul.M(1.0f), ul.M(1.0f), paint4);
            }
        }
        rectF.set(iq1.y(ul.M(this.Y0 ? 2.5f : 10.0f), M, 2.0f, f4), f7, xg4.e(ul.M(this.Y0 ? 2.5f : 10.0f), M, 2.0f, f4), f8);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, ul.M(1.0f), ul.M(1.0f), paint5);
            if (paint != null) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, ul.M(1.0f), ul.M(1.0f), paint4);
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
        zzb zzbVar;
        zzb zzbVar2;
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
        e0c e0cVar;
        float e;
        float f29;
        float f30;
        float f31;
        zzb zzbVar3;
        long j;
        float f32;
        float T1;
        float z3;
        long j2;
        float f33;
        boolean z4;
        float f34;
        wm0 wm0Var;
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
        wm0 wm0Var2;
        e0c e0cVar2 = this;
        Paint c = e0cVar2.m0.c(1.0f);
        float d2 = e0cVar2.j0.d(e0cVar2.k0);
        long min = Math.min(e0cVar2.getBaseDuration(), e0cVar2.getMaxScrollDuration());
        if (d2 < 1.0f) {
            f2 = 1.0f;
            e0cVar2.p0.set(e0cVar2.z1, (e0cVar2.x1 - e0cVar2.A1) - ul.M(28.0f), e0cVar2.w1 - e0cVar2.z1, e0cVar2.x1 - e0cVar2.A1);
            e0cVar2.q0.rewind();
            e0cVar2.q0.addRoundRect(e0cVar2.p0, ul.M(8.0f), ul.M(8.0f), Path.Direction.CW);
            canvas.saveLayerAlpha(e0cVar2.p0, (int) ((1.0f - d2) * 255.0f), 31);
            canvas.clipPath(e0cVar2.q0);
            if (e0cVar2.l0.c()) {
                e0cVar2.m0.a(canvas);
                canvas.drawColor(855638016);
            } else if (c == null) {
                canvas.drawColor(TLObject.FLAG_30);
            } else {
                canvas.drawRect(e0cVar2.p0, c);
                canvas.drawColor(855638016);
            }
            if (!e0cVar2.r.isEmpty() && (wm0Var2 = e0cVar2.l0) != null && wm0Var2.c()) {
                float e2 = e0cVar2.i0.e(false, d0c.c(e0cVar2.r));
                d0c d0cVar = e0cVar2.t0;
                RectF rectF = e0cVar2.p0;
                d0cVar.a((((e0cVar2.R - e0cVar2.f) / min) * e0cVar2.v1) + e0cVar2.z1 + e0cVar2.y1, rectF.left, rectF.right, ul.M(28.0f), e2, e0cVar2.p0.bottom, e0cVar2.r);
                canvas.saveLayerAlpha(e0cVar2.p0, yt7.m1, 31);
                canvas.clipPath(e0cVar2.t0);
                e0cVar2.o0.a(canvas);
                canvas.restore();
            } else if (!e0cVar2.r.isEmpty()) {
                Paint c2 = e0cVar2.o0.c(0.4f);
                if (c2 == null) {
                    c2 = e0cVar2.I0;
                    c2.setAlpha(64);
                }
                float e3 = e0cVar2.i0.e(false, d0c.c(e0cVar2.r));
                f = d2;
                d0c d0cVar2 = e0cVar2.t0;
                RectF rectF2 = e0cVar2.p0;
                d0cVar2.a((((e0cVar2.R - e0cVar2.f) / min) * e0cVar2.v1) + e0cVar2.z1 + e0cVar2.y1, rectF2.left, rectF2.right, ul.M(28.0f), e3, e0cVar2.p0.bottom, e0cVar2.r);
                canvas.drawPath(e0cVar2.t0, c2);
                float M = ((e0cVar2.r0.c + ul.M(3.66f)) + e0cVar2.s0.getIntrinsicWidth()) / 2.0f;
                int centerX = (int) (e0cVar2.p0.centerX() - M);
                int centerY = (int) e0cVar2.p0.centerY();
                Drawable drawable = e0cVar2.s0;
                drawable.setBounds(centerX, iq1.z(2, centerY, drawable), e0cVar2.s0.getIntrinsicWidth() + centerX, iq1.k(2, centerY, e0cVar2.s0));
                e0cVar2.s0.setAlpha(yt7.U2);
                e0cVar2.s0.draw(canvas);
                z = false;
                e0cVar2.r0.c(ul.M(3.66f) + (e0cVar2.p0.centerX() - M) + e0cVar2.s0.getIntrinsicWidth(), centerY, 0.75f, -1, canvas);
                canvas.restore();
            }
            f = d2;
            float M2 = ((e0cVar2.r0.c + ul.M(3.66f)) + e0cVar2.s0.getIntrinsicWidth()) / 2.0f;
            int centerX2 = (int) (e0cVar2.p0.centerX() - M2);
            int centerY2 = (int) e0cVar2.p0.centerY();
            Drawable drawable2 = e0cVar2.s0;
            drawable2.setBounds(centerX2, iq1.z(2, centerY2, drawable2), e0cVar2.s0.getIntrinsicWidth() + centerX2, iq1.k(2, centerY2, e0cVar2.s0));
            e0cVar2.s0.setAlpha(yt7.U2);
            e0cVar2.s0.draw(canvas);
            z = false;
            e0cVar2.r0.c(ul.M(3.66f) + (e0cVar2.p0.centerX() - M2) + e0cVar2.s0.getIntrinsicWidth(), centerY2, 0.75f, -1, canvas);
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
                canvas2.saveLayerAlpha(0.0f, 0.0f, e0cVar2.getWidth(), e0cVar2.getHeight(), (int) (f * 255.0f), 31);
                z2 = true;
            } else {
                f4 = 0.0f;
                canvas2 = canvas;
                z2 = z;
            }
            zzb zzbVar4 = e0cVar2.h;
            float f52 = zzbVar4 != null ? f2 : f4;
            float d3 = zzbVar4 != null ? zzbVar4.k.d((e0cVar2.Q || e0cVar2.H) ? z : true) : f4;
            float f53 = e0cVar2.x1 - e0cVar2.A1;
            float M3 = ul.M(4.0f);
            if (e0cVar2.h != null) {
                canvas2.save();
                float videoHeight = e0cVar2.getVideoHeight();
                zzb zzbVar5 = e0cVar2.h;
                float f54 = zzbVar5.g;
                long j4 = zzbVar5.e;
                float f55 = j4;
                f10 = f10.x(f54, f55, d3, f4);
                float x = f10.x(zzbVar5.h, f55, d3, f4);
                if (j4 <= 0) {
                    f5 = d3;
                    f6 = f52;
                    f46 = f4;
                    f8 = f46;
                } else {
                    f8 = f4;
                    f5 = d3;
                    f6 = f52;
                    f46 = (e0cVar2.z1 + e0cVar2.y1) - ((e0cVar2.f / min) * e0cVar2.v1);
                }
                float f56 = e0cVar2.y1;
                float f57 = f46 - f56;
                if (j4 <= 0) {
                    f7 = M3;
                    f11 = x;
                    f47 = f8;
                } else {
                    f7 = M3;
                    f11 = x;
                    f47 = e0cVar2.z1 + r3 + (((j4 - e0cVar2.f) / min) * e0cVar2.v1);
                }
                e0cVar2.u0.set(f57, f53 - videoHeight, f47 + f56, f53);
                float f58 = f53 - ((f7 * f6) + videoHeight);
                RectF rectF3 = e0cVar2.u0;
                float f59 = (rectF3.top * f5) + f8;
                float f60 = (rectF3.bottom * f5) + f8;
                e0cVar2.w0.rewind();
                e0cVar2.w0.addRoundRect(e0cVar2.u0, ul.M(8.0f), ul.M(8.0f), Path.Direction.CW);
                canvas2.clipPath(e0cVar2.w0);
                c0c c0cVar = e0cVar2.h.c;
                if (c0cVar != null) {
                    int i15 = c0cVar.f;
                    float f61 = i15;
                    int max2 = (int) Math.max(0.0d, Math.floor((f57 - e0cVar2.z1) / f61));
                    int min2 = (int) Math.min(e0cVar2.h.c.c, Math.ceil(((r3 - f57) - e0cVar2.z1) / f61) + 1.0d);
                    int i16 = (int) e0cVar2.u0.top;
                    boolean z9 = e0cVar2.h.c.d.size() >= min2;
                    boolean z10 = (i15 == 0 || !z9 || e0cVar2.h.b) ? false : true;
                    f48 = f58;
                    if (z10) {
                        int i17 = max2;
                        while (true) {
                            if (i17 >= Math.min(e0cVar2.h.c.d.size(), min2)) {
                                break;
                            }
                            if (((b0c) e0cVar2.h.c.d.get(i17)).a == null) {
                                z10 = false;
                                break;
                            }
                            i17++;
                        }
                    }
                    if (!z10) {
                        if (e0cVar2.l0.c()) {
                            e0cVar2.m0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (c == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            canvas2.drawRect(e0cVar2.u0, c);
                            canvas2.drawColor(855638016);
                        }
                    }
                    if (i15 != 0) {
                        float f62 = f57;
                        int i18 = max2;
                        while (i18 < Math.min(e0cVar2.h.c.d.size(), min2)) {
                            b0c b0cVar = (b0c) e0cVar2.h.c.d.get(i18);
                            int i19 = min2;
                            if (b0cVar.a != null) {
                                i14 = i18;
                                f50 = f60;
                                f51 = f59;
                                e0cVar2.v0.setAlpha((int) (b0cVar.b.e(false, f2) * 255.0f));
                                canvas2.drawBitmap(b0cVar.a, f62, i16 - ((int) ((r2.getHeight() - videoHeight) / 2.0f)), e0cVar2.v0);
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
                        e0cVar2.h.c.b();
                    }
                } else {
                    f48 = f58;
                    f13 = f60;
                    f14 = f59;
                    f9 = 2.0f;
                }
                e0cVar2.x0.rewind();
                if (!e0cVar2.Y0) {
                    RectF rectF4 = ul.P;
                    int i20 = e0cVar2.z1;
                    int i21 = e0cVar2.y1;
                    float f63 = i20 + i21;
                    zzb zzbVar6 = e0cVar2.h;
                    float f64 = zzbVar6.g;
                    float f65 = zzbVar6.e;
                    int i22 = i21;
                    float f66 = e0cVar2.f;
                    float f67 = (f64 * f65) - f66;
                    float f68 = min;
                    float f69 = e0cVar2.v1;
                    float f70 = ((f67 / f68) * f69) + f63;
                    if (f64 <= f8) {
                        f49 = f69;
                        i13 = i22;
                    } else {
                        f49 = f69;
                        i13 = 0;
                    }
                    float f71 = f70 - i13;
                    float f72 = e0cVar2.x1 - e0cVar2.A1;
                    float f73 = f72 - videoHeight;
                    float f74 = zzbVar6.h;
                    float f75 = ((((f65 * f74) - f66) / f68) * f49) + f63;
                    if (f74 < 1.0f) {
                        i22 = 0;
                    }
                    rectF4.set(f71, f73, f75 + i22, f72);
                    e0cVar2.x0.addRoundRect(rectF4, e0cVar2.u1, Path.Direction.CW);
                    canvas2.clipPath(e0cVar2.x0, Region.Op.DIFFERENCE);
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
            if (e0cVar2.s.isEmpty()) {
                f15 = f7;
                f16 = 0.0f;
            } else {
                e0cVar2.getCollageHeight();
                int i23 = 0;
                while (i23 < e0cVar2.s.size()) {
                    zzb zzbVar7 = (zzb) e0cVar2.s.get(i23);
                    float d4 = zzbVar7.k.d((e0cVar2.Q || e0cVar2.H || e0cVar2.n != i23) ? false : true);
                    zzb zzbVar8 = e0cVar2.w;
                    int i24 = e0cVar2.z1;
                    int i25 = e0cVar2.y1;
                    if (zzbVar7 != zzbVar8) {
                        i8 = i23;
                        float f76 = min;
                        float T12 = ((((ul.T1(zzbVar7.g, f8, d4) * zzbVar7.e) + (zzbVar7.f - e0cVar2.f)) / f76) * e0cVar2.v1) + i24 + i25;
                        paint2 = c;
                        B2 = (f10.z(ul.T1(zzbVar7.h, 1.0f, d4), zzbVar7.e, zzbVar7.f - e0cVar2.f, f76) * e0cVar2.v1) + e0cVar2.z1 + e0cVar2.y1;
                        f39 = f7;
                        f40 = T12;
                    } else {
                        i8 = i23;
                        float f77 = f7;
                        paint2 = c;
                        float f78 = i24 + i25;
                        long j5 = zzbVar7.f - e0cVar2.f;
                        float f79 = min;
                        f39 = f77;
                        float f80 = e0cVar2.v1;
                        float f81 = ((j5 / f79) * f80) + f78;
                        B2 = f10.B(j5 + zzbVar7.e, f79, f80, f78);
                        f40 = f81;
                    }
                    canvas2.save();
                    float W1 = ul.W1(d4, ul.M(28.0f), ul.M(38.0f));
                    RectF rectF5 = zzbVar7.j;
                    float f82 = e0cVar2.y1;
                    rectF5.set(f40 - f82, f53 - W1, B2 + f82, f53);
                    RectF rectF6 = zzbVar7.j;
                    f14 = (rectF6.top * d4) + f14;
                    f13 = (rectF6.bottom * d4) + f13;
                    float f83 = zzbVar7.f;
                    float f84 = zzbVar7.g;
                    float f85 = zzbVar7.e;
                    float i26 = iq1.i(f84, f85, f83, d4, f10);
                    f11 = iq1.i(zzbVar7.h, f85, f83, d4, f11);
                    e0cVar2.y.rewind();
                    e0cVar2.y.addRoundRect(zzbVar7.j, ul.M(8.0f), ul.M(8.0f), Path.Direction.CW);
                    canvas2.clipPath(e0cVar2.y);
                    c0c c0cVar2 = zzbVar7.c;
                    if (c0cVar2 != null) {
                        long j6 = zzbVar7.e;
                        if (j6 <= 0) {
                            f41 = f53;
                            j3 = j6;
                            f43 = 0.0f;
                        } else {
                            f41 = f53;
                            j3 = j6;
                            f43 = (((zzbVar7.f - e0cVar2.f) / min) * e0cVar2.v1) + e0cVar2.z1 + e0cVar2.y1;
                        }
                        float f86 = f43 - e0cVar2.y1;
                        if (j6 <= 0) {
                            f44 = f86;
                            f45 = 0.0f;
                        } else {
                            f44 = f86;
                            f45 = ((((zzbVar7.f + j3) - e0cVar2.f) / min) * e0cVar2.v1) + e0cVar2.z1 + r5;
                        }
                        int i27 = c0cVar2.f;
                        float f87 = i27;
                        int max3 = (int) Math.max(0.0d, Math.floor((f44 - ((((zzbVar7.f - e0cVar2.f) / min) * e0cVar2.v1) + (e0cVar2.z1 + e0cVar2.y1))) / f87));
                        f42 = i26;
                        int min3 = (int) Math.min(zzbVar7.c.c, Math.ceil(((f45 + r6) - f44) / f87) + 1.0d);
                        int i28 = (int) zzbVar7.j.top;
                        boolean z11 = zzbVar7.c.d.size() >= min3;
                        if (z11) {
                            int i29 = max3;
                            i9 = i29;
                            while (i29 < Math.min(zzbVar7.c.d.size(), min3)) {
                                if (((b0c) zzbVar7.c.d.get(i29)).a == null) {
                                    z7 = false;
                                    break;
                                }
                                i29++;
                            }
                        } else {
                            i9 = max3;
                        }
                        z7 = z11;
                        if (!z7) {
                            if (e0cVar2.l0.c()) {
                                e0cVar2.m0.a(canvas2);
                                canvas2.drawColor(855638016);
                            } else if (paint2 == null) {
                                canvas2.drawColor(TLObject.FLAG_30);
                            } else {
                                z8 = z11;
                                paint3 = paint2;
                                canvas2.drawRect(zzbVar7.j, paint3);
                                canvas2.drawColor(855638016);
                                if (i27 != 0) {
                                    int i30 = i9;
                                    while (i30 < Math.min(zzbVar7.c.d.size(), min3)) {
                                        b0c b0cVar2 = (b0c) zzbVar7.c.d.get(i30);
                                        if (b0cVar2.a != null) {
                                            i10 = i30;
                                            i11 = min3;
                                            i12 = i28;
                                            e0cVar2.x.setAlpha((int) (b0cVar2.b.e(false, 1.0f) * 255.0f));
                                            canvas2.drawBitmap(b0cVar2.a, f44, i12 - ((int) ((r3.getHeight() - W1) / f9)), e0cVar2.x);
                                        } else {
                                            i10 = i30;
                                            i11 = min3;
                                            i12 = i28;
                                        }
                                        f44 += f87;
                                        i30 = i10 + 1;
                                        min3 = i11;
                                        i28 = i12;
                                    }
                                }
                                if (!z8) {
                                    zzbVar7.c.b();
                                }
                            }
                        }
                        z8 = z11;
                        paint3 = paint2;
                        if (i27 != 0) {
                        }
                        if (!z8) {
                        }
                    } else {
                        f41 = f53;
                        f42 = i26;
                        paint3 = paint2;
                    }
                    e0cVar2.E.rewind();
                    if (!e0cVar2.Y0) {
                        RectF rectF7 = ul.P;
                        int i31 = e0cVar2.z1;
                        int i32 = e0cVar2.y1;
                        float f88 = i31 + i32;
                        float f89 = zzbVar7.g;
                        int i33 = i32;
                        float f90 = zzbVar7.e;
                        float f91 = f89 * f90;
                        float f92 = e0cVar2.f;
                        float f93 = f91 - f92;
                        float f94 = zzbVar7.f;
                        float f95 = f93 + f94;
                        float f96 = min;
                        float f97 = f95 / f96;
                        float f98 = e0cVar2.v1;
                        float f99 = ((f97 * f98) + f88) - (f89 <= 0.0f ? i33 : 0);
                        RectF rectF8 = zzbVar7.j;
                        float f100 = rectF8.top;
                        float f101 = zzbVar7.h;
                        float f102 = (((((f90 * f101) - f92) + f94) / f96) * f98) + f88;
                        if (f101 < 1.0f) {
                            i33 = 0;
                        }
                        rectF7.set(f99, f100, f102 + i33, rectF8.bottom);
                        e0cVar2.E.addRoundRect(rectF7, e0cVar2.u1, Path.Direction.CW);
                        canvas2.clipPath(e0cVar2.E, Region.Op.DIFFERENCE);
                        canvas2.drawColor(1342177280);
                    }
                    canvas2.restore();
                    f53 = f41 - ((f39 * 1.0f) + W1);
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
            float d5 = e0cVar2.d0.d(e0cVar2.F);
            float d6 = e0cVar2.e0.d(e0cVar2.F && e0cVar2.H);
            float roundHeight = e0cVar2.getRoundHeight() * d5;
            float f103 = ((e0cVar2.h == null && !e0cVar2.O && e0cVar2.s.isEmpty()) ? 1.0f : d6) * d5;
            if (d5 > 0.0f) {
                long j7 = e0cVar2.J;
                float f104 = j7;
                float f105 = e0cVar2.K;
                f18 = f16;
                float f106 = e0cVar2.I;
                float i34 = iq1.i(f105, f106, f104, f103, f10);
                f11 = iq1.i(e0cVar2.L, f106, f104, f103, f11);
                zzb zzbVar9 = e0cVar2.h;
                int i35 = e0cVar2.z1;
                int i36 = e0cVar2.y1;
                if (zzbVar9 != null) {
                    float f107 = min;
                    float T13 = ((((ul.T1(f105, 0.0f, d6) * e0cVar2.I) + (j7 - e0cVar2.f)) / f107) * e0cVar2.v1) + i35 + i36;
                    f17 = d6;
                    B = (f10.z(ul.T1(e0cVar2.L, 1.0f, d6), e0cVar2.I, e0cVar2.J - e0cVar2.f, f107) * e0cVar2.v1) + e0cVar2.z1 + e0cVar2.y1;
                    f35 = T13;
                } else {
                    f17 = d6;
                    float f108 = i35 + i36;
                    long j8 = j7 - e0cVar2.f;
                    float f109 = min;
                    float f110 = e0cVar2.v1;
                    float f111 = ((j8 / f109) * f110) + f108;
                    B = f10.B(j8 + r12, f109, f110, f108);
                    f35 = f111;
                }
                RectF rectF9 = e0cVar2.y0;
                float f112 = e0cVar2.y1;
                rectF9.set(f35 - f112, f53 - roundHeight, B + f112, f53);
                float f113 = f53 - ((f15 * d5) + roundHeight);
                RectF rectF10 = e0cVar2.y0;
                f14 = (rectF10.top * f103) + f14;
                f13 = (rectF10.bottom * f103) + f13;
                e0cVar2.z0.rewind();
                e0cVar2.z0.addRoundRect(e0cVar2.y0, ul.M(8.0f), ul.M(8.0f), Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(e0cVar2.z0);
                c0c c0cVar3 = e0cVar2.N;
                if (c0cVar3 != null) {
                    int i37 = (e0cVar2.I > 0L ? 1 : (e0cVar2.I == 0L ? 0 : -1));
                    if (i37 <= 0) {
                        i6 = i37;
                        f36 = f113;
                        f38 = 0.0f;
                    } else {
                        i6 = i37;
                        f36 = f113;
                        f38 = (((e0cVar2.J - e0cVar2.f) / min) * e0cVar2.v1) + e0cVar2.z1 + e0cVar2.y1;
                    }
                    float f114 = e0cVar2.y1;
                    float f115 = f38 - f114;
                    float f116 = (i6 <= 0 ? 0.0f : e0cVar2.z1 + r4 + ((((e0cVar2.J + r7) - e0cVar2.f) / min) * e0cVar2.v1)) + f114;
                    int i38 = c0cVar3.f;
                    float f117 = f115 - (e0cVar2.h != null ? (((e0cVar2.J - e0cVar2.f) / min) * e0cVar2.v1) + (r7 + e0cVar2.y1) : e0cVar2.z1);
                    float f118 = i38;
                    int max4 = (int) Math.max(0.0d, Math.floor(f117 / f118));
                    int min4 = (int) Math.min(e0cVar2.N.c, Math.ceil((f116 - f115) / f118) + 1.0d);
                    int i39 = (int) e0cVar2.y0.top;
                    boolean z12 = e0cVar2.N.d.size() >= min4;
                    if (z12) {
                        for (int i40 = max4; i40 < Math.min(e0cVar2.N.d.size(), min4); i40++) {
                            if (((b0c) e0cVar2.N.d.get(i40)).a == null) {
                                z5 = false;
                                break;
                            }
                        }
                    }
                    z5 = z12;
                    if (!z5) {
                        if (e0cVar2.l0.c()) {
                            e0cVar2.m0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (paint4 == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            canvas2.drawRect(e0cVar2.y0, paint4);
                            canvas2.drawColor(855638016);
                        }
                    }
                    if (i38 != 0) {
                        float f119 = f115;
                        while (max4 < Math.min(e0cVar2.N.d.size(), min4)) {
                            b0c b0cVar3 = (b0c) e0cVar2.N.d.get(max4);
                            if (b0cVar3.a != null) {
                                i7 = min4;
                                z6 = z12;
                                e0cVar2.v0.setAlpha((int) (b0cVar3.b.e(false, 1.0f) * 255.0f));
                                canvas2.drawBitmap(b0cVar3.a, f119, i39 - ((int) ((r2.getHeight() - roundHeight) / f9)), e0cVar2.v0);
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
                        e0cVar2.N.b();
                    }
                } else {
                    f36 = f113;
                }
                e0cVar2.x0.rewind();
                RectF rectF11 = ul.P;
                int i41 = e0cVar2.z1;
                int i42 = e0cVar2.y1;
                float f120 = i41 + i42;
                float f121 = e0cVar2.K;
                float f122 = e0cVar2.I;
                float f123 = e0cVar2.f;
                float f124 = e0cVar2.J;
                float f125 = ((f121 * f122) - f123) + f124;
                float f126 = min;
                float f127 = e0cVar2.v1;
                float f128 = ((f125 / f126) * f127) + f120;
                if (f121 <= 0.0f) {
                    f37 = f127;
                    i5 = i42;
                } else {
                    f37 = f127;
                    i5 = 0;
                }
                float f129 = (1.0f - f17) * i42;
                float f130 = (f128 - i5) - f129;
                RectF rectF12 = e0cVar2.y0;
                float f131 = rectF12.top;
                float f132 = e0cVar2.L;
                rectF11.set(f130, f131, (((((f122 * f132) - f123) + f124) / f126) * f37) + f120 + (f132 >= 1.0f ? i42 : 0) + f129, rectF12.bottom);
                e0cVar2.x0.addRoundRect(rectF11, e0cVar2.u1, Path.Direction.CW);
                canvas2.clipPath(e0cVar2.x0, Region.Op.DIFFERENCE);
                canvas2.drawColor(1342177280);
                canvas2.restore();
                f53 = f36;
                f10 = i34;
            } else {
                f17 = d6;
                f18 = f16;
            }
            float d7 = e0cVar2.f0.d(e0cVar2.O);
            float d8 = e0cVar2.g0.d(e0cVar2.O && e0cVar2.Q);
            float audioHeight = e0cVar2.getAudioHeight() * d7;
            float f133 = ((e0cVar2.h == null && !e0cVar2.F && e0cVar2.s.isEmpty()) ? 1.0f : d8) * d7;
            if (d7 > 0.0f) {
                float f134 = e0cVar2.R;
                float f135 = e0cVar2.T;
                float f136 = e0cVar2.S;
                float i43 = iq1.i(f135, f136, f134, f133, f10);
                float i44 = iq1.i(e0cVar2.U, f136, f134, f133, f11);
                Paint c3 = e0cVar2.n0.c(d7);
                canvas2.save();
                if (e0cVar2.h == null && !e0cVar2.F && e0cVar2.s.isEmpty()) {
                    float f137 = e0cVar2.z1 + e0cVar2.y1;
                    paint = paint4;
                    long j9 = e0cVar2.R - e0cVar2.f;
                    float f138 = min;
                    float f139 = e0cVar2.v1;
                    z3 = f10.B(j9 + e0cVar2.S, f138, f139, f137);
                    T1 = ((j9 / f138) * f139) + f137;
                    f32 = d8;
                } else {
                    paint = paint4;
                    float f140 = min;
                    f32 = d8;
                    T1 = e0cVar2.z1 + e0cVar2.y1 + ((((ul.T1(e0cVar2.T, 0.0f, d8) * e0cVar2.S) + (e0cVar2.R - e0cVar2.f)) / f140) * e0cVar2.v1);
                    z3 = (f10.z(ul.T1(e0cVar2.U, 1.0f, d8), e0cVar2.S, e0cVar2.R - e0cVar2.f, f140) * e0cVar2.v1) + e0cVar2.z1 + e0cVar2.y1;
                }
                RectF rectF13 = e0cVar2.G0;
                float f141 = e0cVar2.y1;
                rectF13.set(T1 - f141, f53 - audioHeight, f141 + z3, f53);
                RectF rectF14 = e0cVar2.G0;
                f14 = (rectF14.top * f133) + f14;
                f13 = (rectF14.bottom * f133) + f13;
                e0cVar2.H0.rewind();
                e0cVar2.H0.addRoundRect(e0cVar2.G0, ul.M(8.0f), ul.M(8.0f), Path.Direction.CW);
                canvas2.clipPath(e0cVar2.H0);
                wm0 wm0Var3 = e0cVar2.l0;
                if (wm0Var3 != null && wm0Var3.c()) {
                    e0cVar2.m0.a(canvas2);
                    canvas2.drawColor(svb.r1(d7, 855638016));
                } else if (c3 == null) {
                    canvas2.drawColor(svb.r1(d7, TLObject.FLAG_30));
                } else {
                    canvas2.drawRect(e0cVar2.G0, c3);
                    canvas2.drawColor(svb.r1(d7, 855638016));
                }
                if (e0cVar2.b0 == null || (wm0Var = e0cVar2.l0) == null || !wm0Var.c()) {
                    j2 = min;
                    f33 = f32;
                    z4 = true;
                    if (e0cVar2.b0 != null && c3 != null) {
                        Paint c4 = e0cVar2.o0.c(d7 * 0.4f);
                        if (c4 == null) {
                            c4 = e0cVar2.I0;
                            c4.setAlpha((int) (64.0f * d7));
                        }
                        float e4 = e0cVar2.h0.e(!e0cVar2.V, e0cVar2.b0.e);
                        xzb xzbVar = e0cVar2.b0;
                        e0cVar2.V = xzbVar.c > 0;
                        e0cVar2.J0.b((((e0cVar2.R - e0cVar2.f) / j2) * e0cVar2.v1) + e0cVar2.z1 + e0cVar2.y1, T1, z3, f33, j2, audioHeight, e4, e0cVar2.G0.bottom, xzbVar);
                        min = j2;
                        canvas2.drawPath(e0cVar2.J0, c4);
                        if (f33 >= 1.0f) {
                            int i45 = e0cVar2.z1;
                            float f142 = e0cVar2.y1 + i45;
                            float f143 = e0cVar2.R - e0cVar2.f;
                            float f144 = e0cVar2.T;
                            float f145 = e0cVar2.S;
                            float f146 = min;
                            float f147 = e0cVar2.v1;
                            float f148 = ((((f144 * f145) + f143) / f146) * f147) + f142;
                            float f149 = ((((e0cVar2.U * f145) + f143) / f146) * f147) + f142;
                            float min5 = (Math.min(e0cVar2.w1 - e0cVar2.z1, f149) + Math.max(i45, f148)) / f9;
                            float centerY3 = e0cVar2.G0.centerY();
                            float max5 = Math.max(0.0f, (Math.min(e0cVar2.w1 - e0cVar2.z1, f149) - Math.max(e0cVar2.z1, f148)) - ul.M(24.0f));
                            float O = ul.O(13.0f) + ((e0cVar2.N0 == null && e0cVar2.R0 == null) ? 0.0f : e0cVar2.S0 + ul.O(9.66f) + ul.O(3.11f) + e0cVar2.O0);
                            boolean z13 = O < max5 ? z4 : false;
                            float min6 = min5 - (Math.min(O, max5) / f9);
                            e0cVar2.L0.setBounds((int) min6, (int) (centerY3 - (ul.M(13.0f) / f9)), (int) (ul.M(13.0f) + min6), (int) ((ul.M(13.0f) / f9) + centerY3));
                            float f150 = 1.0f - f33;
                            float f151 = f150 * 255.0f;
                            e0cVar2.L0.setAlpha((int) f151);
                            e0cVar2.L0.draw(canvas2);
                            float O2 = ul.O(16.11f) + min6;
                            f19 = d7;
                            boolean z14 = z13;
                            f22 = f5;
                            f23 = 0.0f;
                            d = 0.0d;
                            f20 = f33;
                            f21 = f6;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, e0cVar2.w1, e0cVar2.x1, yt7.d4, 31);
                            float min7 = Math.min(f149, e0cVar2.w1) - ul.M(12.0f);
                            canvas2.clipRect(O2, 0.0f, min7, e0cVar2.x1);
                            if (e0cVar2.N0 != null) {
                                canvas2.save();
                                to9.n(e0cVar2.N0.getHeight(), 2.0f, centerY3, O2 - e0cVar2.P0, canvas2);
                                e0cVar2.M0.setAlpha((int) (f151 * f19));
                                e0cVar2.N0.draw(canvas2);
                                canvas2.restore();
                                f34 = e0cVar2.O0 + O2;
                            } else {
                                f34 = O2;
                            }
                            if (e0cVar2.N0 != null && e0cVar2.R0 != null) {
                                float O3 = ul.O(3.66f) + f34;
                                int alpha = e0cVar2.K0.getAlpha();
                                e0cVar2.K0.setAlpha((int) (alpha * f150));
                                canvas2.drawCircle(ul.M(1.0f) + O3, centerY3, ul.M(1.0f), e0cVar2.K0);
                                e0cVar2.K0.setAlpha(alpha);
                                f34 = ul.O(2.0f) + O3 + ul.O(4.0f);
                            }
                            if (e0cVar2.R0 != null) {
                                canvas2.save();
                                to9.n(e0cVar2.R0.getHeight(), 2.0f, centerY3, f34 - e0cVar2.T0, canvas2);
                                e0cVar2.Q0.setAlpha((int) (f151 * f19));
                                e0cVar2.R0.draw(canvas2);
                                canvas2.restore();
                            }
                            if (!z14) {
                                e0cVar2.V0.reset();
                                e0cVar2.V0.postScale(ul.O(8.0f) / 16.0f, 1.0f);
                                e0cVar2.V0.postTranslate(min7 - ul.M(8.0f), 0.0f);
                                e0cVar2.U0.setLocalMatrix(e0cVar2.V0);
                                RectF rectF15 = e0cVar2.G0;
                                canvas2.drawRect(min7 - ul.M(8.0f), rectF15.top, min7, rectF15.bottom, e0cVar2.W0);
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
                        f10 = i43;
                        f11 = i44;
                    }
                } else {
                    z4 = true;
                    float e5 = e0cVar2.h0.e(!e0cVar2.V, e0cVar2.b0.e);
                    xzb xzbVar2 = e0cVar2.b0;
                    e0cVar2.V = xzbVar2.c > 0;
                    f33 = f32;
                    e0cVar2.J0.b((((e0cVar2.R - e0cVar2.f) / min) * e0cVar2.v1) + e0cVar2.z1 + e0cVar2.y1, T1, z3, f33, min, audioHeight, e5, e0cVar2.G0.bottom, xzbVar2);
                    j2 = min;
                    canvas2.saveLayerAlpha(e0cVar2.G0, yt7.m1, 31);
                    canvas2.clipPath(e0cVar2.J0);
                    e0cVar2.o0.a(canvas2);
                    canvas2.restore();
                }
                min = j2;
                if (f33 >= 1.0f) {
                }
                canvas.restore();
                f10 = i43;
                f11 = i44;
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
            float f154 = e0cVar2.z1 + e0cVar2.y1;
            float f155 = e0cVar2.f;
            float f156 = min;
            float f157 = e0cVar2.v1;
            float f158 = (((f10 - f155) / f156) * f157) + f154;
            float f159 = (((f11 - f155) / f156) * f157) + f154;
            if (!e0cVar2.s.isEmpty()) {
                f25 = f23;
                f26 = d5;
                f24 = f19;
                f19 = f18;
            } else if (e0cVar2.O && e0cVar2.h == null) {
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
                if (e0cVar2.h == null && !e0cVar2.F && e0cVar2.s.isEmpty()) {
                    f27 = f20;
                    f28 = f24 * ul.T1(0.6f, 1.0f, f27);
                } else {
                    f27 = f20;
                    f28 = 1.0f;
                }
                Paint paint5 = paint;
                e0cVar2.d(canvas, paint5, f153, f152, f158, f159, f28 * f19);
                zzb zzbVar10 = e0cVar2.h;
                if (zzbVar10 != null && ((e0cVar2.O || e0cVar2.F) && (f27 > f25 || f17 > f25))) {
                    float f161 = e0cVar2.x1 - e0cVar2.A1;
                    float f162 = e0cVar2.y1 + e0cVar2.z1;
                    float f163 = zzbVar10.g;
                    float f164 = zzbVar10.e;
                    float f165 = e0cVar2.f;
                    float f166 = e0cVar2.v1;
                    float f167 = ((((zzbVar10.h * f164) - f165) / f156) * f166) + f162;
                    canvas3 = canvas;
                    e0cVar2.d(canvas3, paint5, f161 - f12, f161, ((((f163 * f164) - f165) / f156) * f166) + f162, f167, 0.8f);
                } else if (e0cVar2.w != null) {
                    i4 = 1;
                    if (e0cVar2.s.size() > 1) {
                        zzb zzbVar11 = e0cVar2.w;
                        RectF rectF16 = zzbVar11.j;
                        float f168 = rectF16.top;
                        float f169 = rectF16.bottom;
                        float f170 = e0cVar2.y1 + e0cVar2.z1;
                        float f171 = zzbVar11.f;
                        float f172 = zzbVar11.g;
                        float f173 = zzbVar11.e;
                        float f174 = e0cVar2.f;
                        float f175 = e0cVar2.v1;
                        float f176 = (((((f172 * f173) + f171) - f174) / f156) * f175) + f170;
                        float f177 = (((((zzbVar11.h * f173) + f171) - f174) / f156) * f175) + f170;
                        canvas3 = canvas;
                        e0cVar2.d(canvas3, paint5, f168, f169, f176, f177, 0.8f);
                    } else {
                        canvas3 = canvas;
                    }
                    e0cVar = e0cVar2;
                    if (e0cVar.c0 > i4 && (zzbVar3 = e0cVar.h) != null) {
                        float f178 = zzbVar3.e;
                        float f179 = zzbVar3.h;
                        float f180 = zzbVar3.g;
                        j = (long) ((f179 - f180) * f178);
                        if (j > 68999) {
                            float f181 = e0cVar.z1 + e0cVar.y1;
                            i = i4;
                            float f182 = e0cVar.f;
                            float f183 = e0cVar.v1;
                            float f184 = ((((f180 * f178) - f182) / f156) * f183) + f181;
                            float f185 = ((((f179 * f178) - f182) / f156) * f183) + f181;
                            canvas3.save();
                            float f186 = e0cVar.x1 - e0cVar.A1;
                            canvas3.clipRect(f184, f186 - f12, f185, f186);
                            e0cVar.A0.setAlpha((int) (ul.T1(0.8f, 1.0f, f22) * 255.0f));
                            long j10 = 59000;
                            int min8 = (int) Math.min(e0cVar.c0 - 1, j / 59000);
                            int i46 = i;
                            while (i46 <= min8) {
                                if (Math.min(j10, j - (i46 * j10)) < 1000) {
                                    break;
                                }
                                float f187 = e0cVar.z1 + e0cVar.y1;
                                zzb zzbVar12 = e0cVar.h;
                                float f188 = ((((((long) (zzbVar12.e * zzbVar12.g)) + r2) - e0cVar.f) / f156) * e0cVar.v1) + f187;
                                Canvas canvas4 = canvas3;
                                canvas4.drawRect(f188, (e0cVar.x1 - e0cVar.A1) - f12, ul.M(1.0f) + f188, e0cVar.x1 - e0cVar.A1, e0cVar.A0);
                                canvas3 = canvas4;
                                StringBuilder sb = new StringBuilder("#");
                                i46++;
                                sb.append(i46);
                                canvas3.drawText(sb.toString(), f188 + ul.M(2.0f), ((e0cVar.x1 - e0cVar.A1) - f12) + ul.M(14.0f), e0cVar.F0);
                                j10 = 59000;
                            }
                            canvas3.restore();
                            e = e0cVar.c1.e(false, f25);
                            float contentHeight = ((e0cVar.x1 - e0cVar.getContentHeight()) + e0cVar.A1) - ul.O(2.3f);
                            float O4 = (e0cVar.x1 - e0cVar.A1) + ul.O(4.3f);
                            if (e > 0.0f) {
                                long j11 = e0cVar.d1;
                                if (j11 == -1) {
                                    zzb zzbVar13 = e0cVar.h;
                                    if (zzbVar13 != null) {
                                        j11 = (long) (zzbVar13.e * zzbVar13.h);
                                    } else {
                                        zzb zzbVar14 = e0cVar.w;
                                        if (zzbVar14 != null) {
                                            j11 = (long) ((zzbVar14.h - zzbVar14.g) * zzbVar14.e);
                                        } else {
                                            if (e0cVar.F) {
                                                f30 = e0cVar.I;
                                                f31 = e0cVar.L;
                                            } else {
                                                f30 = e0cVar.S;
                                                f31 = e0cVar.U;
                                            }
                                            j11 = (long) (f30 * f31);
                                        }
                                    }
                                }
                                Canvas canvas5 = canvas3;
                                f29 = contentHeight;
                                e0cVar2 = e0cVar;
                                e0cVar2.c(f29, O4, e * f19, j11, canvas5);
                            } else {
                                f29 = contentHeight;
                                e0cVar2 = e0cVar;
                            }
                            e0cVar2.c(f29, O4, (1.0f - e) * f19, e0cVar2.e, canvas);
                        }
                    }
                    i = i4;
                    e = e0cVar.c1.e(false, f25);
                    float contentHeight2 = ((e0cVar.x1 - e0cVar.getContentHeight()) + e0cVar.A1) - ul.O(2.3f);
                    float O42 = (e0cVar.x1 - e0cVar.A1) + ul.O(4.3f);
                    if (e > 0.0f) {
                    }
                    e0cVar2.c(f29, O42, (1.0f - e) * f19, e0cVar2.e, canvas);
                } else {
                    canvas3 = canvas;
                }
                e0cVar = e0cVar2;
                i4 = 1;
                if (e0cVar.c0 > i4) {
                    float f1782 = zzbVar3.e;
                    float f1792 = zzbVar3.h;
                    float f1802 = zzbVar3.g;
                    j = (long) ((f1792 - f1802) * f1782);
                    if (j > 68999) {
                    }
                }
                i = i4;
                e = e0cVar.c1.e(false, f25);
                float contentHeight22 = ((e0cVar.x1 - e0cVar.getContentHeight()) + e0cVar.A1) - ul.O(2.3f);
                float O422 = (e0cVar.x1 - e0cVar.A1) + ul.O(4.3f);
                if (e > 0.0f) {
                }
                e0cVar2.c(f29, O422, (1.0f - e) * f19, e0cVar2.e, canvas);
            } else {
                i = 1;
            }
            if (z2) {
                canvas.restore();
            }
        } else {
            i = 1;
        }
        if (e0cVar2.n1) {
            float f189 = 1.0f / (1000.0f / ul.r);
            float f190 = e0cVar2.o1;
            long M4 = (long) ((ul.M(32.0f) / e0cVar2.v1) * min * f189 * f190);
            if (e0cVar2.Y0) {
                e0cVar2.o1 = (f189 * 0.25f) + f190;
            }
            int i47 = e0cVar2.i1;
            if (i47 == 4 && (zzbVar2 = e0cVar2.h) != null) {
                float f191 = zzbVar2.g;
                long j12 = e0cVar2.f;
                long j13 = zzbVar2.e;
                float f192 = j13;
                if (f191 < j12 / f192) {
                    i3 = -1;
                } else if (zzbVar2.h > (j12 + min) / f192) {
                    i3 = i;
                } else {
                    e0cVar2.o1 = 1.0f;
                    i3 = 0;
                }
                long j14 = i3 * M4;
                e0cVar2.f = Utilities.k(j12 + j14, j13 - min, 0L);
                e0cVar2.e += j14;
                zzb zzbVar15 = e0cVar2.h;
                float f193 = (r3 - j12) / zzbVar15.e;
                if (f193 > 0.0f) {
                    f3 = 1.0f;
                    max = Math.min(1.0f - zzbVar15.h, f193);
                } else {
                    f3 = 1.0f;
                    max = Math.max(0.0f - zzbVar15.g, f193);
                }
                zzb zzbVar16 = e0cVar2.h;
                zzbVar16.g = Utilities.i(zzbVar16.g + max, f3, 0.0f);
                zzb zzbVar17 = e0cVar2.h;
                zzbVar17.h = Utilities.i(zzbVar17.h + max, f3, 0.0f);
                yzb yzbVar = e0cVar2.a;
                if (yzbVar != null) {
                    yzbVar.W(false, e0cVar2.h.g);
                    e0cVar2.a.O1(e0cVar2.h.h);
                }
                e0cVar2.invalidate();
            } else if (i47 == 8) {
                float f194 = e0cVar2.T;
                long j15 = e0cVar2.R;
                float f195 = (-j15) + 100;
                long j16 = e0cVar2.S;
                float f196 = j16;
                if (f194 < f195 / f196) {
                    i2 = -1;
                } else if (e0cVar2.U >= ((r8 + min) - 100) / f196) {
                    i2 = i;
                } else {
                    e0cVar2.o1 = 1.0f;
                    i2 = 0;
                }
                if (i2 != 0) {
                    if (e0cVar2.Q && (zzbVar = e0cVar2.h) != null) {
                        long j17 = j15 - (i2 * M4);
                        float f197 = zzbVar.h;
                        float f198 = zzbVar.e;
                        k = Utilities.k(j17, (long) ((f197 * f198) - (f194 * f196)), (long) ((zzbVar.g * f198) - (e0cVar2.U * f196)));
                        e0cVar2.R = k;
                    } else if (e0cVar2.H && e0cVar2.F) {
                        long j18 = j15 - (i2 * M4);
                        float f199 = e0cVar2.L;
                        float f200 = e0cVar2.I;
                        k = Utilities.k(j18, (long) ((f199 * f200) - (f194 * f196)), (long) ((e0cVar2.K * f200) - (e0cVar2.U * f196)));
                        e0cVar2.R = k;
                    } else {
                        k = Utilities.k(j15 - (i2 * M4), 0L, -(j16 - Math.min(e0cVar2.getBaseDuration(), e0cVar2.getMaxScrollDuration())));
                        e0cVar2.R = k;
                    }
                    float f201 = (-(k - j15)) / e0cVar2.S;
                    float min9 = f201 > 0.0f ? Math.min(1.0f - e0cVar2.U, f201) : Math.max(0.0f - e0cVar2.T, f201);
                    if (e0cVar2.h == null) {
                        float f202 = e0cVar2.e;
                        float f203 = e0cVar2.S;
                        e0cVar2.e = (long) Utilities.i((min9 * f203) + f202, f203, 0.0f);
                    }
                    e0cVar2.T = Utilities.i(e0cVar2.T + min9, 1.0f, 0.0f);
                    e0cVar2.U = Utilities.i(e0cVar2.U + min9, 1.0f, 0.0f);
                    yzb yzbVar2 = e0cVar2.a;
                    if (yzbVar2 != null) {
                        yzbVar2.D1(e0cVar2.T);
                        e0cVar2.a.k1(e0cVar2.U);
                        e0cVar2.a.C(e0cVar2.e, false);
                    }
                    e0cVar2.invalidate();
                } else {
                    e0cVar2.o1 = 1.0f;
                }
            } else {
                e0cVar2.o1 = 1.0f;
            }
        } else {
            e0cVar2.o1 = 1.0f;
        }
        int contentHeight3 = e0cVar2.getContentHeight();
        if (e0cVar2.c != contentHeight3) {
            e0cVar2.c = contentHeight3;
            Runnable runnable = e0cVar2.d;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void e(ViewGroup viewGroup, nvb nvbVar, wm0 wm0Var, xib xibVar) {
        int i;
        int i2 = this.k1;
        final byte b = 0;
        final byte b2 = 2;
        try {
            if (i2 == 2 && this.O) {
                sua suaVar = new sua(getContext(), 0);
                suaVar.b = 0.0f;
                suaVar.c = 1.5f;
                suaVar.c(this.W);
                suaVar.h = new mkc(this) { // from class: wzb
                    public final /* synthetic */ e0c b;

                    {
                        this.b = this;
                    }

                    @Override // mkc
                    public final void a(Object obj) {
                        byte b3 = b;
                        e0c e0cVar = this.b;
                        Float f = (Float) obj;
                        switch (b3) {
                            case 0:
                                e0cVar.getClass();
                                e0cVar.W = f.floatValue();
                                yzb yzbVar = e0cVar.a;
                                if (yzbVar != null) {
                                    yzbVar.y(f.floatValue());
                                    break;
                                }
                                break;
                            case 1:
                                e0cVar.getClass();
                                e0cVar.M = f.floatValue();
                                yzb yzbVar2 = e0cVar.a;
                                if (yzbVar2 != null) {
                                    yzbVar2.s(f.floatValue());
                                    break;
                                }
                                break;
                            default:
                                e0cVar.h.i = f.floatValue();
                                yzb yzbVar3 = e0cVar.a;
                                if (yzbVar3 != null) {
                                    yzbVar3.G0(f.floatValue());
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
                float min2 = Math.min((i3 - i4) - i5, ((((ul.T1(this.U, 1.0f, this.g0.c) * this.S) + (this.R - this.f)) / min) * this.v1) + i4 + i5);
                sy5 I = sy5.I(viewGroup, nvbVar, this);
                I.q(suaVar);
                I.o(true);
                I.b(R.drawable.msg_delete, fg6.M0(2131744319, null), new vzb(this, (byte) 1), false);
                I.Y(5);
                I.l0 = true;
                I.d0((-(this.w1 - min2)) + ul.M(18.0f), this.G0.top);
                I.c0();
                I.U(wm0Var, -xibVar.getX(), -xibVar.getY());
                performHapticFeedback(0, 1);
            } else {
                final byte b3 = 1;
                if (i2 == 1 && this.F) {
                    sua suaVar2 = new sua(getContext(), 0);
                    suaVar2.b = 0.0f;
                    suaVar2.c = 1.5f;
                    suaVar2.c(this.M);
                    suaVar2.h = new mkc(this) { // from class: wzb
                        public final /* synthetic */ e0c b;

                        {
                            this.b = this;
                        }

                        @Override // mkc
                        public final void a(Object obj) {
                            byte b32 = b3;
                            e0c e0cVar = this.b;
                            Float f = (Float) obj;
                            switch (b32) {
                                case 0:
                                    e0cVar.getClass();
                                    e0cVar.W = f.floatValue();
                                    yzb yzbVar = e0cVar.a;
                                    if (yzbVar != null) {
                                        yzbVar.y(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    e0cVar.getClass();
                                    e0cVar.M = f.floatValue();
                                    yzb yzbVar2 = e0cVar.a;
                                    if (yzbVar2 != null) {
                                        yzbVar2.s(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    e0cVar.h.i = f.floatValue();
                                    yzb yzbVar3 = e0cVar.a;
                                    if (yzbVar3 != null) {
                                        yzbVar3.G0(f.floatValue());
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
                    float min4 = Math.min((i6 - i7) - i8, ((((ul.T1(this.L, 1.0f, this.e0.c) * this.I) + (this.J - this.f)) / min3) * this.v1) + i7 + i8);
                    sy5 I2 = sy5.I(viewGroup, nvbVar, this);
                    I2.q(suaVar2);
                    I2.o(true);
                    I2.b(R.drawable.msg_delete, fg6.M0(2131744083, null), new vzb(this, b2), false);
                    I2.Y(5);
                    I2.l0 = true;
                    I2.d0((-(this.w1 - min4)) + ul.M(18.0f), this.y0.top);
                    I2.c0();
                    I2.U(wm0Var, -xibVar.getX(), -xibVar.getY());
                    performHapticFeedback(0, 1);
                } else if (i2 == 0 && this.h != null) {
                    sua suaVar3 = new sua(getContext(), 0);
                    suaVar3.b = 0.0f;
                    suaVar3.c = 1.5f;
                    suaVar3.c(this.h.i);
                    suaVar3.h = new mkc(this) { // from class: wzb
                        public final /* synthetic */ e0c b;

                        {
                            this.b = this;
                        }

                        @Override // mkc
                        public final void a(Object obj) {
                            byte b32 = b2;
                            e0c e0cVar = this.b;
                            Float f = (Float) obj;
                            switch (b32) {
                                case 0:
                                    e0cVar.getClass();
                                    e0cVar.W = f.floatValue();
                                    yzb yzbVar = e0cVar.a;
                                    if (yzbVar != null) {
                                        yzbVar.y(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    e0cVar.getClass();
                                    e0cVar.M = f.floatValue();
                                    yzb yzbVar2 = e0cVar.a;
                                    if (yzbVar2 != null) {
                                        yzbVar2.s(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    e0cVar.h.i = f.floatValue();
                                    yzb yzbVar3 = e0cVar.a;
                                    if (yzbVar3 != null) {
                                        yzbVar3.G0(f.floatValue());
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    sy5 I3 = sy5.I(viewGroup, nvbVar, this);
                    I3.q(suaVar3);
                    I3.Y(5);
                    I3.l0 = true;
                    I3.d0(ul.M(18.0f), this.u0.top);
                    I3.c0();
                    I3.U(wm0Var, -xibVar.getX(), -xibVar.getY());
                    performHapticFeedback(0, 1);
                } else {
                    if (i2 != 3 || (i = this.l1) < 0) {
                        return;
                    }
                    ArrayList arrayList = this.s;
                    if (i >= arrayList.size()) {
                        return;
                    }
                    zzb zzbVar = (zzb) arrayList.get(this.l1);
                    sua suaVar4 = new sua(getContext(), 0);
                    suaVar4.b = 0.0f;
                    suaVar4.c = 1.5f;
                    suaVar4.c(zzbVar.i);
                    suaVar4.h = new iy9(this, zzbVar, (byte) 19);
                    sy5 I4 = sy5.I(viewGroup, nvbVar, this);
                    I4.q(suaVar4);
                    I4.Y(5);
                    I4.l0 = true;
                    I4.d0(ul.M(18.0f), zzbVar.j.top);
                    I4.c0();
                    I4.U(wm0Var, -xibVar.getX(), -xibVar.getY());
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
        return (int) (this.A1 + (this.h != null ? getVideoHeight() + ul.M(4.0f) : 0.0f) + (this.s.isEmpty() ? 0.0f : getCollageHeight() + ul.M(4.0f)) + (this.F ? getRoundHeight() + ul.M(4.0f) : 0.0f) + (this.O ? ul.M(4.0f) + getAudioHeight() : 0.0f) + this.A1);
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
        return ul.W1(this.j0.c, ul.M(28.0f) + this.A1 + this.A1, getContentHeight());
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
        zzb zzbVar = this.h;
        if (zzbVar == null && !this.F) {
            long j5 = this.R;
            long k3 = Utilities.k(j5 + ((long) f), 0L, -(this.S - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.R = k3;
            float f5 = k3 - j5;
            this.T = Utilities.i(this.T - (f5 / this.S), 1.0f, 0.0f);
            this.U = Utilities.i(this.U - (f5 / this.S), 1.0f, 0.0f);
            yzb yzbVar = this.a;
            if (yzbVar != null) {
                yzbVar.D1(this.T);
                this.a.k1(this.U);
            }
        } else if (this.Q) {
            if (zzbVar != null) {
                float f6 = zzbVar.g;
                long j6 = zzbVar.e;
                f2 = j6 * f6;
                float f7 = zzbVar.h;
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
                yzb yzbVar2 = this.a;
                if (yzbVar2 != null) {
                    yzbVar2.D1(this.T);
                    this.a.k1(this.U);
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
                yzb yzbVar3 = this.a;
                if (yzbVar3 != null) {
                    yzbVar3.D1(this.T);
                    this.a.k1(this.U);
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
        yzb yzbVar4 = this.a;
        if (yzbVar4 != null) {
            yzbVar4.f2(this.R + ((long) (this.T * this.S)));
        }
        if (!this.n1) {
            yzb yzbVar5 = this.a;
            if (yzbVar5 != null) {
                yzbVar5.u0(true);
                zzb zzbVar2 = this.h;
                if (zzbVar2 != null) {
                    long j18 = this.R + ((long) (this.T * this.S));
                    float f17 = zzbVar2.h;
                    float f18 = zzbVar2.e;
                    k2 = Utilities.k(j18, (long) (f17 * f18), (long) (zzbVar2.g * f18));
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
                yzb yzbVar6 = this.a;
                this.e = k2;
                yzbVar6.C(k2, false);
                return;
            }
            if (!this.s1) {
                return;
            }
        }
        zzb zzbVar3 = this.h;
        if (zzbVar3 != null) {
            long j21 = this.R + ((long) (this.T * this.S));
            float f22 = zzbVar3.h;
            float f23 = zzbVar3.e;
            k = Utilities.k(j21, (long) (f22 * f23), (long) (zzbVar3.g * f23));
            this.e = k;
        } else if (!this.F || zzbVar3 == null) {
            float f24 = this.T;
            long j22 = this.S;
            k = Utilities.k((long) (f24 * j22), j22, 0L);
            this.e = k;
        } else {
            long j23 = this.R + ((long) (this.T * this.S));
            float f25 = this.L;
            float f26 = zzbVar3.e;
            k = Utilities.k(j23, (long) (f25 * f26), (long) (this.K * f26));
            this.e = k;
        }
        yzb yzbVar7 = this.a;
        if (yzbVar7 != null) {
            yzbVar7.C(k, false);
        }
    }

    public final void i(zzb zzbVar, float f) {
        long k;
        long k2;
        long j;
        long j2;
        long j3;
        long j4;
        if (zzbVar != null) {
            zzb zzbVar2 = this.w;
            if (zzbVar2 != zzbVar && zzbVar2 != null) {
                if (this.n == this.s.indexOf(zzbVar)) {
                    zzb zzbVar3 = this.w;
                    float f2 = zzbVar3.e;
                    float f3 = zzbVar.h;
                    float f4 = zzbVar.e;
                    long j5 = (long) ((f2 * 1.0f) - (f3 * f4));
                    float f5 = zzbVar.g;
                    long j6 = (long) ((f2 * 0.0f) - (f5 * f4));
                    float min = Math.min(f3 - f5, ((zzbVar3.h - zzbVar3.g) * f2) / f4);
                    long j7 = zzbVar.f;
                    long j8 = (long) f;
                    long j9 = j7 + j8;
                    if (j9 > j5) {
                        float i = Utilities.i((((this.w.h * r2.e) - j7) - j8) / zzbVar.e, 1.0f, min);
                        zzbVar.h = i;
                        float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                        zzbVar.g = i2;
                        zzb zzbVar4 = this.w;
                        float f6 = zzbVar4.h;
                        float f7 = zzbVar4.e;
                        float f8 = zzbVar.h;
                        float f9 = zzbVar.e;
                        long j10 = (long) ((f6 * f7) - (f8 * f9));
                        long j11 = (long) ((zzbVar4.g * f7) - (i2 * f9));
                        if (j10 < j11) {
                            j4 = j11;
                            j3 = j10;
                        } else {
                            j3 = j11;
                            j4 = j10;
                        }
                        zzbVar.f = Utilities.k(zzbVar.f + j8, j4, j3);
                        yzb yzbVar = this.a;
                        if (yzbVar != null) {
                            yzbVar.h1(zzbVar.g, zzbVar.a);
                            this.a.N1(zzbVar.h, zzbVar.a);
                        }
                    } else if (j9 < j6) {
                        float i3 = Utilities.i((((this.w.g * r2.e) - j7) - j8) / zzbVar.e, 1.0f - min, 0.0f);
                        zzbVar.g = i3;
                        float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                        zzbVar.h = i4;
                        zzb zzbVar5 = this.w;
                        float f10 = zzbVar5.h;
                        float f11 = zzbVar5.e;
                        float f12 = zzbVar.e;
                        long j12 = (long) ((f10 * f11) - (i4 * f12));
                        long j13 = (long) ((zzbVar5.g * f11) - (zzbVar.g * f12));
                        if (j12 < j13) {
                            j2 = j13;
                            j = j12;
                        } else {
                            j = j13;
                            j2 = j12;
                        }
                        zzbVar.f = Utilities.k(zzbVar.f + j8, j2, j);
                        yzb yzbVar2 = this.a;
                        if (yzbVar2 != null) {
                            yzbVar2.h1(zzbVar.g, zzbVar.a);
                            this.a.N1(zzbVar.h, zzbVar.a);
                        }
                    } else {
                        zzbVar.f = j9;
                    }
                } else {
                    long j14 = zzbVar.f + ((long) f);
                    float baseDuration = getBaseDuration();
                    float f13 = zzbVar.e;
                    zzbVar.f = Utilities.k(j14, (long) (baseDuration - (zzbVar.h * f13)), (long) ((-zzbVar.g) * f13));
                }
            }
            invalidate();
            yzb yzbVar3 = this.a;
            if (yzbVar3 != null) {
                yzbVar3.a2(zzbVar.a, zzbVar.f);
            }
            if (!this.n1) {
                yzb yzbVar4 = this.a;
                if (yzbVar4 != null) {
                    yzbVar4.u0(true);
                    zzb zzbVar6 = this.w;
                    if (zzbVar6 == zzbVar || zzbVar6 == null) {
                        float f14 = zzbVar.g;
                        long j15 = zzbVar.e;
                        k2 = Utilities.k((long) (f14 * j15), j15, 0L);
                    } else {
                        long j16 = zzbVar.f + ((long) (zzbVar.g * zzbVar.e));
                        float f15 = zzbVar6.h;
                        float f16 = zzbVar6.e;
                        k2 = Utilities.k(j16, (long) (f15 * f16), (long) (zzbVar6.g * f16));
                    }
                    zzb zzbVar7 = this.w;
                    if (zzbVar7 != zzbVar && zzbVar7 != null && Math.abs(this.e - k2) > 400) {
                        this.d1 = this.e;
                        this.c1.e(true, 1.0f);
                    }
                    yzb yzbVar5 = this.a;
                    this.e = k2;
                    yzbVar5.C(k2, false);
                    return;
                }
                if (!this.s1) {
                    return;
                }
            }
            zzb zzbVar8 = this.w;
            if (zzbVar8 == zzbVar || zzbVar8 == null) {
                float f17 = zzbVar.g;
                long j17 = zzbVar.e;
                k = Utilities.k((long) (f17 * j17), j17, 0L);
                this.e = k;
            } else {
                long j18 = zzbVar.f + ((long) (zzbVar.g * zzbVar.e));
                float f18 = zzbVar8.h;
                float f19 = zzbVar8.e;
                k = Utilities.k(j18, (long) (f18 * f19), (long) (zzbVar8.g * f19));
                this.e = k;
            }
            yzb yzbVar6 = this.a;
            if (yzbVar6 != null) {
                yzbVar6.C(k, false);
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
        zzb zzbVar = this.h;
        if (zzbVar == null) {
            long j5 = this.J;
            long k3 = Utilities.k(j5 + ((long) f), 0L, -(this.I - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.J = k3;
            float f2 = k3 - j5;
            this.K = Utilities.i(this.K - (f2 / this.I), 1.0f, 0.0f);
            this.L = Utilities.i(this.L - (f2 / this.I), 1.0f, 0.0f);
            yzb yzbVar = this.a;
            if (yzbVar != null) {
                yzbVar.l0(this.K);
                this.a.Y1(this.L);
            }
        } else if (this.H) {
            float f3 = zzbVar.h;
            float f4 = zzbVar.e;
            float f5 = this.L;
            float f6 = this.I;
            long j6 = (long) ((f3 * f4) - (f5 * f6));
            float f7 = zzbVar.g;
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
                zzb zzbVar2 = this.h;
                float f9 = zzbVar2.h;
                float f10 = zzbVar2.e;
                float f11 = this.L;
                float f12 = this.I;
                long j11 = (long) ((f9 * f10) - (f11 * f12));
                long j12 = (long) ((zzbVar2.g * f10) - (i2 * f12));
                if (j11 < j12) {
                    j4 = j12;
                    j3 = j11;
                } else {
                    j3 = j12;
                    j4 = j11;
                }
                this.J = Utilities.k(this.J + j9, j4, j3);
                yzb yzbVar2 = this.a;
                if (yzbVar2 != null) {
                    yzbVar2.l0(this.K);
                    this.a.Y1(this.L);
                }
            } else if (j10 < j7) {
                float i3 = Utilities.i((((this.h.g * r1.e) - j8) - j9) / this.I, 1.0f - min, 0.0f);
                this.K = i3;
                float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                this.L = i4;
                zzb zzbVar3 = this.h;
                float f13 = zzbVar3.h;
                float f14 = zzbVar3.e;
                float f15 = this.I;
                long j13 = (long) ((f13 * f14) - (i4 * f15));
                long j14 = (long) ((zzbVar3.g * f14) - (this.K * f15));
                if (j13 < j14) {
                    j2 = j14;
                    j = j13;
                } else {
                    j = j14;
                    j2 = j13;
                }
                this.J = Utilities.k(this.J + j9, j2, j);
                yzb yzbVar3 = this.a;
                if (yzbVar3 != null) {
                    yzbVar3.l0(this.K);
                    this.a.Y1(this.L);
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
        yzb yzbVar4 = this.a;
        if (yzbVar4 != null) {
            yzbVar4.Y0(this.J + ((long) (this.K * this.I)));
        }
        if (!this.n1) {
            yzb yzbVar5 = this.a;
            if (yzbVar5 != null) {
                yzbVar5.u0(true);
                zzb zzbVar4 = this.h;
                if (zzbVar4 != null) {
                    long j16 = this.J + ((long) (this.K * this.I));
                    float f17 = zzbVar4.h;
                    float f18 = zzbVar4.e;
                    k2 = Utilities.k(j16, (long) (f17 * f18), (long) (zzbVar4.g * f18));
                } else {
                    float f19 = this.K;
                    long j17 = this.I;
                    k2 = Utilities.k((long) (f19 * j17), j17, 0L);
                }
                if (this.h != null && Math.abs(this.e - k2) > 400) {
                    this.d1 = this.e;
                    this.c1.e(true, 1.0f);
                }
                yzb yzbVar6 = this.a;
                this.e = k2;
                yzbVar6.C(k2, false);
                return;
            }
            if (!this.s1) {
                return;
            }
        }
        zzb zzbVar5 = this.h;
        if (zzbVar5 != null) {
            long j18 = this.J + ((long) (this.K * this.I));
            float f20 = zzbVar5.h;
            float f21 = zzbVar5.e;
            k = Utilities.k(j18, (long) (f20 * f21), (long) (zzbVar5.g * f21));
            this.e = k;
        } else {
            float f22 = this.K;
            long j19 = this.I;
            k = Utilities.k((long) (f22 * j19), j19, 0L);
            this.e = k;
        }
        yzb yzbVar7 = this.a;
        if (yzbVar7 != null) {
            yzbVar7.C(k, false);
        }
    }

    public final void k() {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        zzb zzbVar = this.h;
        float f = (zzbVar.h + zzbVar.g) / 2.0f;
        long j = zzbVar.e;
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
        zzb zzbVar = this.h;
        ArrayList arrayList = this.s;
        if (zzbVar == null && !this.O && arrayList.isEmpty()) {
            return false;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float f2 = ((f - this.z1) - this.y1) / this.v1;
        zzb zzbVar2 = this.w;
        long j = zzbVar2 != null ? (long) ((zzbVar2.g * zzbVar2.e) + zzbVar2.f) : 0L;
        float f3 = f2 * min;
        if (zzbVar2 == null) {
            j = this.h == null ? this.R : 0L;
        }
        long i = (long) Utilities.i((f3 - j) + this.f, getBaseDuration(), 0.0f);
        zzb zzbVar3 = this.h;
        if (zzbVar3 != null) {
            float f4 = i / zzbVar3.e;
            if (f4 < zzbVar3.g || f4 > zzbVar3.h) {
                return false;
            }
        }
        zzb zzbVar4 = this.w;
        if (zzbVar4 != null && (i < 0 || i >= ((long) ((zzbVar4.h - zzbVar4.g) * zzbVar4.e)))) {
            return false;
        }
        if (this.O && zzbVar3 == null && arrayList.isEmpty()) {
            float f5 = i / this.S;
            if (f5 < this.T || f5 > this.U) {
                return false;
            }
        }
        this.e = i;
        invalidate();
        yzb yzbVar = this.a;
        if (yzbVar != null) {
            yzbVar.C(i, z);
        }
        dya dyaVar = this.e1;
        if (dyaVar != null) {
            ul.r(dyaVar);
            this.e1 = null;
        }
        if (!z) {
            return true;
        }
        dya dyaVar2 = new dya(this, i, (byte) 7);
        this.e1 = dyaVar2;
        ul.f3(dyaVar2, 150L);
        return true;
    }

    public final void n(String str, long j, long j2, float f, float f2, float f3, boolean z) {
        boolean z2;
        long j3;
        boolean z3;
        zzb zzbVar;
        if (TextUtils.equals(this.G, str)) {
            return;
        }
        c0c c0cVar = this.N;
        if (c0cVar != null) {
            c0cVar.a();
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
            if (getMeasuredWidth() <= 0 || this.N != null || ((zzbVar = this.h) != null && zzbVar.e < 1)) {
                z2 = false;
                j3 = j4;
                z3 = true;
            } else {
                String str2 = this.G;
                int i = this.w1;
                int i2 = this.z1;
                int i3 = (i - i2) - i2;
                int M = ul.M(38.0f);
                long j5 = this.I;
                Long valueOf = j5 > 2 ? Long.valueOf(j5) : null;
                zzb zzbVar2 = this.h;
                j3 = j4;
                z2 = false;
                z3 = true;
                this.N = new c0c(this, false, str2, i3, M, valueOf, zzbVar2 != null ? zzbVar2.e : getMaxScrollDuration(), -1L, -1L, new vzb(this, b));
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
        zzb zzbVar = this.h;
        if (TextUtils.equals(zzbVar == null ? null : zzbVar.d, str)) {
            return;
        }
        zzb zzbVar2 = this.h;
        if (zzbVar2 != null) {
            c0c c0cVar = zzbVar2.c;
            if (c0cVar != null) {
                c0cVar.a();
                this.h.c = null;
            }
            this.h = null;
        }
        if (str != null) {
            this.f = 0L;
            zzb zzbVar3 = new zzb(this);
            this.h = zzbVar3;
            zzbVar3.b = z;
            zzbVar3.d = str;
            zzbVar3.e = j;
            zzbVar3.i = f;
            zzbVar3.a(false);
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
        this.M0.setTextSize(ul.M(12.0f));
        this.Q0.setTextSize(ul.M(12.0f));
        int M = ul.M(12.0f);
        this.z1 = M;
        int M2 = ul.M(5.0f);
        this.A1 = M2;
        setPadding(M, M2, ul.M(12.0f), ul.M(5.0f));
        int size = View.MeasureSpec.getSize(i);
        this.w1 = size;
        int M3 = ul.M(388.0f);
        this.x1 = M3;
        setMeasuredDimension(size, M3);
        int M4 = ul.M(10.0f);
        this.y1 = M4;
        this.v1 = (this.w1 - (M4 << 1)) - (this.z1 << 1);
        zzb zzbVar = this.h;
        if (zzbVar != null && zzbVar.d != null && zzbVar.c == null) {
            zzbVar.a(false);
        }
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                zzb zzbVar2 = (zzb) obj;
                if (zzbVar2.d != null && zzbVar2.c == null) {
                    zzbVar2.a(false);
                    zzbVar2.b();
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
        dya dyaVar;
        boolean z2;
        VelocityTracker velocityTracker;
        yzb yzbVar;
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
        float w;
        float z4;
        boolean z5;
        float w2;
        boolean z6;
        yzb yzbVar2;
        int i;
        float f;
        float f2;
        boolean z7;
        float f3;
        float i2;
        yzb yzbVar3;
        yzb yzbVar4;
        float f4;
        float f5;
        zzb zzbVar = this.h;
        ArrayList arrayList = this.s;
        if (zzbVar != null || !arrayList.isEmpty() || this.O || this.F) {
            float timelineHeight = this.x1 - getTimelineHeight();
            if (motionEvent.getAction() != 0 || motionEvent.getY() >= timelineHeight) {
                long currentTimeMillis = System.currentTimeMillis();
                int action = motionEvent.getAction();
                f2a f2aVar = this.X0;
                h4b h4bVar = this.Z0;
                if (action == 0) {
                    dya dyaVar2 = this.e1;
                    if (dyaVar2 != null) {
                        ul.r(dyaVar2);
                        this.e1 = null;
                    }
                    f2aVar.a();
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
                            if (motionEvent.getY() > (f7 - getVideoHeight()) - ul.M(2.0f)) {
                                this.k1 = 0;
                            }
                        } else {
                            f4 = 4.0f;
                        }
                        i3 = (int) (f7 - (getVideoHeight() + ul.M(f4)));
                    }
                    if (this.k1 == -1 && !arrayList.isEmpty()) {
                        int i4 = 0;
                        while (i4 < arrayList.size()) {
                            f5 = f6;
                            float W1 = ul.W1(((zzb) arrayList.get(i4)).k.c, ul.M(28.0f), ul.M(38.0f));
                            float f8 = i3;
                            if (motionEvent.getY() < f8 && motionEvent.getY() > (f8 - W1) - ul.M(f5)) {
                                this.k1 = 3;
                                this.l1 = i4;
                                break;
                            }
                            i3 = (int) (f8 - (W1 + ul.M(f4)));
                            i4++;
                            f6 = f5;
                        }
                    }
                    f5 = f6;
                    if (this.k1 == -1 && this.F) {
                        float f9 = i3;
                        if (motionEvent.getY() < f9 && motionEvent.getY() > (f9 - getRoundHeight()) - ul.M(f5)) {
                            this.k1 = 1;
                        }
                        i3 = (int) (f9 - (getRoundHeight() + ul.M(f4)));
                    }
                    if (this.k1 == -1 && this.O) {
                        float f10 = i3;
                        if (motionEvent.getY() < f10 && motionEvent.getY() > (f10 - getAudioHeight()) - ul.M(f5)) {
                            this.k1 = 2;
                        }
                        getAudioHeight();
                        Typeface typeface = ul.a;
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
                        ul.r(h4bVar);
                        ul.f3(h4bVar, ViewConfiguration.getLongPressTimeout());
                    }
                } else if (motionEvent.getAction() == 2) {
                    float x = motionEvent.getX() - this.h1;
                    if (this.k0 && (this.n1 || Math.abs(x) > ul.e)) {
                        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
                        zzb zzbVar2 = this.h;
                        if (zzbVar2 != null) {
                            int i6 = this.i1;
                            if (i6 == 1) {
                                this.f = (long) Utilities.i(this.f - ((x / this.v1) * min), zzbVar2.e - min, 0.0f);
                                invalidate();
                                if (!this.n1) {
                                    this.o1 = 1.0f;
                                }
                                this.n1 = true;
                                this.m1 = false;
                            } else if (i6 == 2 || i6 == 3 || i6 == 4) {
                                float f11 = zzbVar2.e;
                                float f12 = (min / f11) * (x / this.v1);
                                if (i6 == 2) {
                                    zzbVar2.g = Utilities.i(zzbVar2.g + f12, zzbVar2.h - (1000.0f / f11), 0.0f);
                                    yzb yzbVar5 = this.a;
                                    if (yzbVar5 != null) {
                                        yzbVar5.W(false, this.h.g);
                                    }
                                    zzb zzbVar3 = this.h;
                                    float f13 = zzbVar3.h - zzbVar3.g;
                                    float f14 = f();
                                    zzb zzbVar4 = this.h;
                                    if (f13 > f14 / zzbVar4.e) {
                                        zzbVar4.h = ez6.z(f(), this.h.e, zzbVar4.g, 1.0f);
                                        yzb yzbVar6 = this.a;
                                        if (yzbVar6 != null) {
                                            yzbVar6.O1(this.h.h);
                                        }
                                    }
                                } else if (i6 == 3) {
                                    zzbVar2.h = Utilities.i(zzbVar2.h + f12, 1.0f, (1000.0f / f11) + zzbVar2.g);
                                    yzb yzbVar7 = this.a;
                                    if (yzbVar7 != null) {
                                        yzbVar7.O1(this.h.h);
                                    }
                                    zzb zzbVar5 = this.h;
                                    float f15 = zzbVar5.h - zzbVar5.g;
                                    float f16 = f();
                                    zzb zzbVar6 = this.h;
                                    if (f15 > f16 / zzbVar6.e) {
                                        zzbVar6.g = iq1.w(f(), this.h.e, zzbVar6.h, 0.0f);
                                        yzb yzbVar8 = this.a;
                                        if (yzbVar8 != null) {
                                            yzbVar8.W(false, this.h.g);
                                        }
                                    }
                                } else if (i6 == 4) {
                                    float min2 = f12 > 0.0f ? Math.min(1.0f - zzbVar2.h, f12) : Math.max(-zzbVar2.g, f12);
                                    zzb zzbVar7 = this.h;
                                    float f17 = zzbVar7.g + min2;
                                    zzbVar7.g = f17;
                                    zzbVar7.h += min2;
                                    yzb yzbVar9 = this.a;
                                    if (yzbVar9 != null) {
                                        yzbVar9.W(false, f17);
                                        this.a.O1(this.h.h);
                                    }
                                }
                                float f18 = this.e;
                                zzb zzbVar8 = this.h;
                                float f19 = zzbVar8.e;
                                float f20 = f18 / f19;
                                float f21 = zzbVar8.g;
                                if (f20 < f21 || f20 > zzbVar8.h) {
                                    long j5 = (long) (f21 * f19);
                                    this.e = j5;
                                    yzb yzbVar10 = this.a;
                                    if (yzbVar10 != null) {
                                        yzbVar10.C(j5, false);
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
                            float f22 = (min / this.S) * (x / this.v1);
                            if (i7 == 6) {
                                float g = this.U - (g() / this.S);
                                float max = Math.max(0L, this.f - this.R);
                                float f23 = this.S;
                                float f24 = max / f23;
                                zzb zzbVar9 = this.h;
                                if (zzbVar9 != null) {
                                    w = gu2.B((zzbVar9.g * zzbVar9.e) + this.f, this.R, f23, f24);
                                } else {
                                    zzb zzbVar10 = this.w;
                                    if (zzbVar10 != null) {
                                        w = gu2.B((zzbVar10.g * zzbVar10.e) + this.f, this.R, f23, f24);
                                    } else if (this.F) {
                                        w = gu2.B((this.K * this.I) + this.f, this.R, f23, f24);
                                    } else {
                                        w = iq1.w(f(), this.S, this.U, f24);
                                        if (!this.p1 && f22 < 0.0f && this.T <= this.U - (f() / this.S)) {
                                            this.i1 = 8;
                                        }
                                    }
                                }
                                float f25 = this.T;
                                float i8 = Utilities.i(f25 + f22, g, w);
                                this.T = i8;
                                if (Math.abs(f25 - i8) > 0.01f) {
                                    this.p1 = true;
                                }
                                yzb yzbVar11 = this.a;
                                if (yzbVar11 != null) {
                                    yzbVar11.f2(this.R + ((long) (this.T * this.S)));
                                }
                                yzb yzbVar12 = this.a;
                                if (yzbVar12 != null) {
                                    yzbVar12.D1(this.T);
                                }
                            } else if (i7 == 7) {
                                float min3 = Math.min(1.0f, Math.max(0L, (this.f - this.R) + min) / this.S);
                                float f26 = this.T;
                                float g2 = g();
                                float f27 = this.S;
                                float f28 = (g2 / f27) + f26;
                                zzb zzbVar11 = this.h;
                                if (zzbVar11 != null) {
                                    z3 = Math.min(min3, (((zzbVar11.h * zzbVar11.e) + this.f) - this.R) / f27);
                                } else {
                                    zzb zzbVar12 = this.w;
                                    if (zzbVar12 != null) {
                                        z3 = Math.min(min3, (((zzbVar12.h * zzbVar12.e) + this.f) - this.R) / f27);
                                    } else if (this.F) {
                                        z3 = Math.min(min3, (((this.L * this.I) + this.f) - this.R) / f27);
                                    } else {
                                        z3 = ez6.z(f(), this.S, this.T, min3);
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
                                yzb yzbVar13 = this.a;
                                if (yzbVar13 != null) {
                                    yzbVar13.k1(this.U);
                                }
                            }
                            if (this.i1 == 8) {
                                float min4 = f22 > 0.0f ? Math.min(Math.max(0.0f, Math.min(1.0f, Math.max(0L, (this.f - this.R) + min) / this.S) - this.U), f22) : Math.max(Math.min(0.0f, (Math.max(0L, this.f - this.R) / this.S) - this.T), f22);
                                float f30 = this.T + min4;
                                this.T = f30;
                                this.U += min4;
                                yzb yzbVar14 = this.a;
                                if (yzbVar14 != null) {
                                    yzbVar14.D1(f30);
                                    this.a.f2(this.R + ((long) (this.T * this.S)));
                                    this.a.k1(this.U);
                                }
                                yzb yzbVar15 = this.a;
                                if (yzbVar15 != null) {
                                    yzbVar15.u0(true);
                                }
                            }
                            if (this.h == null && !this.F) {
                                this.e = (long) (this.T * this.S);
                                yzb yzbVar16 = this.a;
                                if (yzbVar16 != null) {
                                    yzbVar16.u0(true);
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
                            float f31 = (min / this.I) * (x / this.v1);
                            if (i7 == 10) {
                                float g3 = this.L - (g() / this.I);
                                float max2 = Math.max(0L, this.f - this.J);
                                float f32 = this.I;
                                float f33 = max2 / f32;
                                zzb zzbVar13 = this.h;
                                if (zzbVar13 != null) {
                                    w2 = gu2.B((zzbVar13.g * zzbVar13.e) + this.f, this.J, f32, f33);
                                } else {
                                    zzb zzbVar14 = this.w;
                                    if (zzbVar14 != null) {
                                        w2 = gu2.B((zzbVar14.g * zzbVar14.e) + this.f, this.J, f32, f33);
                                    } else {
                                        w2 = iq1.w(f(), this.I, this.L, f33);
                                        if (!this.p1 && f31 < 0.0f && this.K <= this.L - (f() / this.I)) {
                                            this.i1 = 8;
                                        }
                                    }
                                }
                                float f34 = this.K;
                                float i10 = Utilities.i(f34 + f31, g3, w2);
                                this.K = i10;
                                if (Math.abs(f34 - i10) > 0.01f) {
                                    this.p1 = true;
                                }
                                yzb yzbVar17 = this.a;
                                if (yzbVar17 != null) {
                                    yzbVar17.Y0(this.J + ((long) (this.K * this.I)));
                                }
                                yzb yzbVar18 = this.a;
                                if (yzbVar18 != null) {
                                    yzbVar18.l0(this.K);
                                }
                            } else if (i7 == 11) {
                                float min5 = Math.min(1.0f, Math.max(0L, (this.f - this.J) + min) / this.I);
                                float f35 = this.K;
                                float g4 = g();
                                float f36 = this.I;
                                float f37 = (g4 / f36) + f35;
                                zzb zzbVar15 = this.h;
                                if (zzbVar15 != null) {
                                    min5 = Math.min(min5, (((zzbVar15.h * zzbVar15.e) + this.f) - this.J) / f36);
                                }
                                zzb zzbVar16 = this.w;
                                if (zzbVar16 != null) {
                                    z4 = Math.min(min5, (((zzbVar16.h * zzbVar16.e) + this.f) - this.J) / this.I);
                                } else {
                                    z4 = ez6.z(f(), this.I, this.K, min5);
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
                                yzb yzbVar19 = this.a;
                                if (yzbVar19 != null) {
                                    yzbVar19.Y1(this.L);
                                }
                            }
                            if (this.i1 == 12) {
                                float min6 = f31 > 0.0f ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - this.J) + min) / this.I) - this.L, f31) : Math.max((Math.max(0L, this.f - this.J) / this.I) - this.K, f31);
                                float f39 = this.K + min6;
                                this.K = f39;
                                this.L += min6;
                                yzb yzbVar20 = this.a;
                                if (yzbVar20 != null) {
                                    yzbVar20.l0(f39);
                                    this.a.Y0(this.J + ((long) (this.K * this.I)));
                                    this.a.Y1(this.L);
                                }
                                yzb yzbVar21 = this.a;
                                if (yzbVar21 != null) {
                                    yzbVar21.u0(true);
                                }
                            }
                            if (this.h == null) {
                                this.e = (long) (this.K * this.I);
                                yzb yzbVar22 = this.a;
                                if (yzbVar22 != null) {
                                    yzbVar22.u0(true);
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
                                    h((x / this.v1) * min);
                                    if (!this.n1) {
                                        this.o1 = 1.0f;
                                    }
                                    this.n1 = true;
                                    this.m1 = false;
                                } else if (i13 == 9) {
                                    j((x / this.v1) * min);
                                    if (!this.n1) {
                                        this.o1 = 1.0f;
                                    }
                                    this.n1 = true;
                                    this.m1 = false;
                                } else {
                                    int i14 = this.j1;
                                    if (i14 >= 0 && i14 < arrayList.size() && this.i1 == 16) {
                                        i((zzb) arrayList.get(this.j1), (x / this.v1) * min);
                                        if (!this.n1) {
                                            this.o1 = 1.0f;
                                        }
                                        this.n1 = true;
                                        this.m1 = false;
                                    } else if (this.m1) {
                                        m(currentTimeMillis - this.f1 < 350, motionEvent.getX());
                                        if (this.n1 || (yzbVar2 = this.a) == null) {
                                            z6 = true;
                                        } else {
                                            z6 = true;
                                            yzbVar2.u0(true);
                                        }
                                        if (!this.n1) {
                                            this.o1 = 1.0f;
                                        }
                                        this.n1 = z6;
                                    }
                                }
                            } else {
                                zzb zzbVar17 = (zzb) arrayList.get(this.j1);
                                float f40 = (min / zzbVar17.e) * (x / this.v1);
                                int i15 = this.i1;
                                if (i15 == 13) {
                                    float g5 = zzbVar17.h - (g() / zzbVar17.e);
                                    float max3 = Math.max(0L, this.f - zzbVar17.f) / zzbVar17.e;
                                    if (zzbVar17 == this.w) {
                                        f = f40;
                                        max3 = iq1.w(f(), zzbVar17.e, zzbVar17.h, max3);
                                        if (!this.p1 && f < 0.0f) {
                                            f2 = 0.0f;
                                            if (zzbVar17.g <= zzbVar17.h - (f() / zzbVar17.e)) {
                                                this.i1 = 15;
                                            }
                                            f3 = zzbVar17.g;
                                            i2 = Utilities.i(f3 + f, g5, max3);
                                            zzbVar17.g = i2;
                                            if (Math.abs(f3 - i2) > 0.01f) {
                                                this.p1 = true;
                                            }
                                            yzbVar3 = this.a;
                                            if (yzbVar3 != null) {
                                                yzbVar3.a2(zzbVar17.a, zzbVar17.f);
                                            }
                                            yzbVar4 = this.a;
                                            if (yzbVar4 != null) {
                                                yzbVar4.h1(zzbVar17.g, zzbVar17.a);
                                            }
                                        }
                                    } else {
                                        f = f40;
                                    }
                                    f2 = 0.0f;
                                    f3 = zzbVar17.g;
                                    i2 = Utilities.i(f3 + f, g5, max3);
                                    zzbVar17.g = i2;
                                    if (Math.abs(f3 - i2) > 0.01f) {
                                    }
                                    yzbVar3 = this.a;
                                    if (yzbVar3 != null) {
                                    }
                                    yzbVar4 = this.a;
                                    if (yzbVar4 != null) {
                                    }
                                } else {
                                    f = f40;
                                    f2 = 0.0f;
                                    if (i15 == 14) {
                                        float min7 = Math.min(1.0f, Math.max(0L, (this.f - zzbVar17.f) + min) / zzbVar17.e);
                                        float g6 = (g() / zzbVar17.e) + zzbVar17.g;
                                        if (zzbVar17 == this.w) {
                                            min7 = ez6.z(f(), zzbVar17.e, zzbVar17.g, min7);
                                            if (!this.p1 && f > 0.0f) {
                                                if (zzbVar17.h >= (f() / zzbVar17.e) + zzbVar17.g) {
                                                    this.i1 = 15;
                                                }
                                            }
                                        }
                                        float f41 = zzbVar17.h;
                                        float i16 = Utilities.i(f41 + f, min7, g6);
                                        zzbVar17.h = i16;
                                        if (Math.abs(f41 - i16) > 0.01f) {
                                            this.p1 = true;
                                        }
                                        yzb yzbVar23 = this.a;
                                        if (yzbVar23 != null) {
                                            yzbVar23.N1(zzbVar17.h, zzbVar17.a);
                                        }
                                    }
                                }
                                if (this.i1 == 15) {
                                    float min8 = f > f2 ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - zzbVar17.f) + min) / zzbVar17.e) - zzbVar17.h, f) : Math.max((Math.max(0L, this.f - zzbVar17.f) / zzbVar17.e) - zzbVar17.g, f);
                                    float f42 = zzbVar17.g + min8;
                                    zzbVar17.g = f42;
                                    zzbVar17.h += min8;
                                    yzb yzbVar24 = this.a;
                                    if (yzbVar24 != null) {
                                        yzbVar24.h1(f42, zzbVar17.a);
                                        this.a.a2(zzbVar17.a, zzbVar17.f);
                                        this.a.N1(zzbVar17.h, zzbVar17.a);
                                    }
                                    yzb yzbVar25 = this.a;
                                    if (yzbVar25 != null) {
                                        z7 = true;
                                        yzbVar25.u0(true);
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
                        ul.r(h4bVar);
                    }
                    int i17 = this.i1;
                    if ((i17 == 1 || i17 == 5 || i17 == 8) && (velocityTracker6 = this.q1) != null) {
                        velocityTracker6.addMovement(motionEvent);
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    ul.r(h4bVar);
                    f2aVar.a();
                    if (motionEvent.getAction() == 1) {
                        if ((System.currentTimeMillis() - this.g1 > ViewConfiguration.getTapTimeout() || this.n1) && this.k0) {
                            int i18 = this.i1;
                            if (i18 == 16 && (velocityTracker5 = this.q1) != null) {
                                velocityTracker5.computeCurrentVelocity(1000);
                                int xVelocity = (int) this.q1.getXVelocity();
                                this.r1 = true;
                                if (this.h != null && Math.abs(xVelocity) > ul.M(100.0f)) {
                                    long min9 = Math.min(this.h.e, getMaxScrollDuration());
                                    int i19 = this.z1;
                                    float f43 = i19;
                                    float f44 = min9;
                                    float f45 = this.v1;
                                    int i20 = (int) (((this.f / f44) * f45) + f43);
                                    int B = (int) f10.B(this.h.e - min9, f44, f45, f43);
                                    this.s1 = true;
                                    this.t1 = i20;
                                    this.X0.c(i20, 0, -xVelocity, 0, i19, B, 0, 0);
                                    z = false;
                                }
                            } else if (i18 == 1 && (velocityTracker4 = this.q1) != null) {
                                velocityTracker4.computeCurrentVelocity(1000);
                                int xVelocity2 = (int) this.q1.getXVelocity();
                                this.r1 = true;
                                if (this.h != null && Math.abs(xVelocity2) > ul.M(100.0f)) {
                                    long min10 = Math.min(this.h.e, getMaxScrollDuration());
                                    int i21 = this.z1;
                                    float f46 = i21;
                                    float f47 = min10;
                                    float f48 = this.v1;
                                    int i22 = (int) (((this.f / f47) * f48) + f46);
                                    int B2 = (int) f10.B(this.h.e - min10, f47, f48, f46);
                                    this.s1 = true;
                                    this.t1 = i22;
                                    this.X0.c(i22, 0, -xVelocity2, 0, i21, B2, 0, 0);
                                    z = false;
                                }
                            } else if ((i18 == 5 || (i18 == 8 && !this.n1)) && this.Q && (velocityTracker2 = this.q1) != null) {
                                velocityTracker2.computeCurrentVelocity(this.h == null ? 1500 : 1000);
                                int xVelocity3 = (int) this.q1.getXVelocity();
                                this.r1 = false;
                                if (Math.abs(xVelocity3) > ul.M(100.0f)) {
                                    float min11 = Math.min(getBaseDuration(), getMaxScrollDuration());
                                    int i23 = (int) (((this.R / min11) * this.v1) + this.z1 + this.y1);
                                    zzb zzbVar18 = this.h;
                                    if (zzbVar18 != null) {
                                        float f49 = zzbVar18.h;
                                        float f50 = zzbVar18.e;
                                        j = (long) ((zzbVar18.g * f50) - this.S);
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
                                    this.X0.c(i23, 0, xVelocity3, 0, (int) (((j / min11) * f54) + f53), (int) f10.B(j2, min11, f54, f53), 0, 0);
                                    z = false;
                                }
                            } else if ((i18 == 9 || (i18 == 12 && !this.n1)) && this.H && (velocityTracker3 = this.q1) != null) {
                                velocityTracker3.computeCurrentVelocity(this.h == null ? 1500 : 1000);
                                int xVelocity4 = (int) this.q1.getXVelocity();
                                this.r1 = false;
                                if (Math.abs(xVelocity4) > ul.M(100.0f)) {
                                    float min12 = Math.min(getBaseDuration(), getMaxScrollDuration());
                                    int i24 = (int) (((this.J / min12) * this.v1) + this.z1 + this.y1);
                                    zzb zzbVar19 = this.h;
                                    if (zzbVar19 != null) {
                                        float f55 = zzbVar19.h;
                                        float f56 = zzbVar19.e;
                                        j3 = (long) ((zzbVar19.g * f56) - this.I);
                                        j4 = (long) ((f55 * f56) - 0.0f);
                                    } else {
                                        j3 = -(this.I - Math.min(getBaseDuration(), getMaxScrollDuration()));
                                        j4 = 0;
                                    }
                                    this.s1 = true;
                                    this.t1 = i24;
                                    float f57 = this.z1 + this.y1;
                                    float f58 = this.v1;
                                    this.X0.c(i24, 0, xVelocity4, 0, (int) (((j3 / min12) * f58) + f57), (int) f10.B(j4, min12, f58, f57), 0, 0);
                                    z = false;
                                }
                            }
                            dyaVar = this.e1;
                            if (dyaVar != null) {
                                ul.r(dyaVar);
                                this.e1 = null;
                            }
                            if (this.n1 || !z || (yzbVar = this.a) == null) {
                                z2 = false;
                            } else {
                                z2 = false;
                                yzbVar.u0(false);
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
                                            this.a.e(((zzb) arrayList.get(this.l1)).a);
                                        }
                                        invalidate();
                                    }
                                }
                                if (i25 == 2 && !this.Q) {
                                    this.Q = true;
                                    this.H = false;
                                    yzb yzbVar26 = this.a;
                                    if (yzbVar26 != null) {
                                        yzbVar26.b1(false);
                                    }
                                    invalidate();
                                } else if (i25 == 1 && !this.H) {
                                    this.Q = false;
                                    this.H = true;
                                    yzb yzbVar27 = this.a;
                                    if (yzbVar27 != null) {
                                        yzbVar27.b1(true);
                                    }
                                    invalidate();
                                } else if (i25 != 2 && this.Q) {
                                    this.Q = false;
                                    this.H = false;
                                    yzb yzbVar28 = this.a;
                                    if (yzbVar28 != null) {
                                        yzbVar28.b1(false);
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
                                    yzb yzbVar29 = this.a;
                                    if (yzbVar29 != null) {
                                        yzbVar29.b1(false);
                                    }
                                    invalidate();
                                }
                            } else {
                                long i28 = (long) Utilities.i(((((motionEvent.getX() - this.z1) - this.y1) / this.v1) * Math.min(getBaseDuration(), getMaxScrollDuration())) + this.f, getBaseDuration(), 0.0f);
                                zzb zzbVar20 = this.h;
                                float f59 = zzbVar20.h - zzbVar20.g;
                                zzbVar20.g = (1.0f - f59) * (i28 / getBaseDuration());
                                zzb zzbVar21 = this.h;
                                float f60 = zzbVar21.g;
                                zzbVar21.h = f59 + f60;
                                yzb yzbVar30 = this.a;
                                if (yzbVar30 != null) {
                                    yzbVar30.W(true, f60);
                                    this.a.O1(this.h.h);
                                }
                                invalidate();
                            }
                        } else if (this.k1 == 10 && (runnable = this.b) != null) {
                            runnable.run();
                        }
                    }
                    z = true;
                    dyaVar = this.e1;
                    if (dyaVar != null) {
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
                this.b0 = new xzb(this, this.P, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                this.V = false;
                this.h0.e(true, 1.0f);
            }
        }
    }

    public final void q() {
        ena enaVar = new ena((byte) 11);
        ArrayList arrayList = this.s;
        Collections.sort(arrayList, enaVar);
        zzb zzbVar = arrayList.isEmpty() ? null : (zzb) arrayList.get(0);
        this.w = zzbVar;
        if (zzbVar != null) {
            long j = zzbVar.f;
        }
    }

    public void setCollage(ArrayList<ufb> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        c0c c0cVar;
        int i = 0;
        while (true) {
            arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            zzb zzbVar = (zzb) arrayList2.get(i);
            if (zzbVar != null && (c0cVar = zzbVar.c) != null) {
                c0cVar.a();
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
            xzb xzbVar = (xzb) arrayList3.get(i2);
            if (xzbVar != null) {
                xzbVar.a();
            }
            i2++;
        }
        arrayList3.clear();
        this.i0.e(true, 1.0f);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(null);
                ufb ufbVar = arrayList.get(i3);
                if (ufbVar.K) {
                    zzb zzbVar2 = new zzb(this);
                    zzbVar2.a = i3;
                    zzbVar2.b = false;
                    zzbVar2.d = ufbVar.L.getAbsolutePath();
                    zzbVar2.e = ufbVar.h0;
                    zzbVar2.f = ufbVar.X;
                    zzbVar2.i = ufbVar.P;
                    zzbVar2.g = ufbVar.V;
                    zzbVar2.h = ufbVar.W;
                    zzbVar2.a(false);
                    zzbVar2.b();
                    arrayList2.add(zzbVar2);
                }
            }
        }
        q();
        this.n = 0;
    }

    public void setDelegate(yzb yzbVar) {
        this.a = yzbVar;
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
        zzb zzbVar = this.h;
        if (zzbVar != null) {
            if (j < this.e) {
                float f = j;
                float f2 = zzbVar.e;
                if (f <= (zzbVar.g * f2) + 240.0f) {
                }
            }
        }
        if (this.O && !this.F && zzbVar == null) {
            if (j < this.e) {
                float f3 = j;
                float f4 = this.S;
                if (f3 <= (this.T * f4) + 240.0f) {
                }
            }
        }
        if (this.F && zzbVar == null) {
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
        zzb zzbVar = this.h;
        if (zzbVar == null) {
            return;
        }
        zzbVar.g = f;
        invalidate();
    }

    public void setVideoRight(float f) {
        zzb zzbVar = this.h;
        if (zzbVar == null) {
            return;
        }
        zzbVar.h = f;
        invalidate();
    }
}
