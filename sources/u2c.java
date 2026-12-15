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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class u2c extends View {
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
    public final t2c J0;
    public float K;
    public final Paint K0;
    public float L;
    public final Drawable L0;
    public float M;
    public final TextPaint M0;
    public s2c N;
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
    public final b4a X0;
    public boolean Y0;
    public final o6b Z0;
    public o2c a;
    public boolean a0;
    public long a1;
    public Runnable b;
    public n2c b0;
    public long b1;
    public int c;
    public int c0;
    public final gn c1;
    public Runnable d;
    public final gn d0;
    public long d1;
    public long e;
    public final gn e0;
    public h0b e1;
    public long f;
    public final gn f0;
    public long f1;
    public final gn g0;
    public long g1;
    public p2c h;
    public final gn h0;
    public float h1;
    public final gn i0;
    public int i1;
    public final gn j0;
    public int j1;
    public boolean k0;
    public int k1;
    public final cn0 l0;
    public int l1;
    public final gn0 m0;
    public boolean m1;
    public int n;
    public final gn0 n0;
    public boolean n1;
    public final gn0 o0;
    public float o1;
    public final RectF p0;
    public boolean p1;
    private final Path q0;
    public VelocityTracker q1;
    public final ArrayList r;
    public final vub r0;
    public boolean r1;
    public final ArrayList s;
    public final Drawable s0;
    public boolean s1;
    public final t2c t0;
    public int t1;
    public final RectF u0;
    public final float[] u1;
    public final Paint v0;
    public int v1;
    public p2c w;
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

    public u2c(Context context, ViewGroup viewGroup, klb klbVar, ayb aybVar, cn0 cn0Var) {
        super(context);
        this.n = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new Paint(3);
        this.y = new Path();
        this.E = new Path();
        this.c0 = 1;
        f73 f73Var = f73.h;
        this.d0 = new gn(this, 0L, 360L, f73Var);
        this.e0 = new gn(360L, this, f73Var);
        this.f0 = new gn(this, 0L, 360L, f73Var);
        this.g0 = new gn(360L, this, f73Var);
        this.h0 = new gn(this, 0L, 360L, f73Var);
        this.i0 = new gn(this, 0L, 360L, f73Var);
        this.j0 = new gn(this, 0L, 320L, f73Var);
        this.k0 = true;
        this.p0 = new RectF();
        this.q0 = new Path();
        this.t0 = new t2c();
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
        this.J0 = new t2c();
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
        this.X0 = new b4a(getContext(), null);
        this.a1 = -1L;
        this.b1 = -1L;
        this.c1 = new gn(0.0f, this, 0L, 340L, f73Var);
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
        this.r0 = new vub(ii6.M0(2131744013, null), 12.0f, bm.o());
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.timeline).mutate();
        this.s0 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.filled_widget_music).mutate();
        this.L0 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.l0 = cn0Var;
        this.m0 = new gn0(cn0Var, this, 0, false);
        this.n0 = new gn0(cn0Var, this, 3, false);
        this.o0 = new gn0(cn0Var, this, 4, false);
        this.Z0 = new o6b((Object) this, (Object) viewGroup, (Object) aybVar, (Object) cn0Var, (Object) klbVar, (byte) 7);
    }

    private float getAudioHeight() {
        return bm.X1(this.g0.d(this.Q), bm.M(28.0f), bm.M(38.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getBaseDuration() {
        p2c p2cVar = this.h;
        if (p2cVar != null) {
            return Math.max(1L, p2cVar.e);
        }
        p2c p2cVar2 = this.w;
        return p2cVar2 != null ? Math.max(1L, p2cVar2.e) : this.F ? Math.max(1L, this.I) : Math.max(1L, this.S);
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
            f += bm.X1(((p2c) arrayList.get(i)).k.c, bm.M(28.0f), bm.M(38.0f));
        }
        return f;
    }

    private float getRoundHeight() {
        if (this.F) {
            return bm.X1(this.e0.d(this.H), bm.M(28.0f), bm.M(38.0f));
        }
        return 0.0f;
    }

    private float getVideoHeight() {
        if (this.h == null) {
            return 0.0f;
        }
        return bm.X1(r2.k.c, bm.M(28.0f), bm.M(38.0f));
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
        p2c p2cVar;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = Utilities.k(this.e, getBaseDuration(), 0L);
        p2c p2cVar2 = this.w;
        float f = min;
        float f2 = (this.v1 * (((k + (p2cVar2 != null ? (p2cVar2.g * p2cVar2.e) + p2cVar2.f : this.h == null ? this.R : 0L)) - this.f) / f)) + this.z1 + this.y1;
        if (!this.Y0 && x >= f2 - bm.M(12.0f) && x <= f2 + bm.M(12.0f)) {
            return 0;
        }
        boolean z2 = this.h != null && y > (((float) (this.x1 - this.A1)) - getVideoHeight()) - ((float) bm.M(2.0f));
        ArrayList arrayList = this.s;
        boolean z3 = !arrayList.isEmpty() && y > ((((((float) (this.x1 - this.A1)) - getVideoHeight()) - ((float) bm.M(4.0f))) - getCollageHeight()) - ((float) bm.M(4.0f))) - ((float) bm.M(2.0f)) && y < (((float) (this.x1 - this.A1)) - getVideoHeight()) - ((float) bm.M(2.0f));
        if (this.F) {
            if (y > (((((((this.x1 - this.A1) - getVideoHeight()) - bm.M(4.0f)) - getCollageHeight()) - bm.M(arrayList.isEmpty() ? 0.0f : 4.0f)) - getRoundHeight()) - bm.M(4.0f)) - bm.M(2.0f)) {
                if (y < ((((this.x1 - this.A1) - getVideoHeight()) - bm.M(2.0f)) - getCollageHeight()) - bm.M(arrayList.isEmpty() ? 0.0f : 4.0f)) {
                    z = true;
                    if (z3) {
                        i = 1;
                        if (z2) {
                            float f3 = this.z1 + this.y1;
                            p2c p2cVar3 = this.h;
                            float f4 = p2cVar3.g;
                            float f5 = p2cVar3.e;
                            float f6 = this.f;
                            float f7 = this.v1;
                            float f8 = ((((f4 * f5) - f6) / f) * f7) + f3;
                            float f9 = ((((p2cVar3.h * f5) - f6) / f) * f7) + f3;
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
                                p2c p2cVar4 = this.h;
                                if (p2cVar4.g > 0.01f || p2cVar4.h < 0.99f) {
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
                                if (x >= f16 - bm.M(15.0f) && x <= bm.M(5.0f) + f16) {
                                    return 10;
                                }
                                if (x >= f17 - bm.M(5.0f) && x <= bm.M(15.0f) + f17) {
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
                                f17 = o40.B((j + this.I) - j2, f, f19, f18);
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
                                if (x >= f27 - bm.M(15.0f) && x <= bm.M(5.0f) + f27) {
                                    return 6;
                                }
                                if (x >= f28 - bm.M(5.0f) && x <= bm.M(15.0f) + f28) {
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
                                f28 = o40.B((j3 + this.S) - j4, f, f30, f29);
                                f27 = f31;
                            }
                            if (x >= f27 && x <= f28) {
                                return 5;
                            }
                        }
                    } else {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            p2c p2cVar5 = (p2c) arrayList.get(i2);
                            RectF rectF = bm.P;
                            rectF.set(p2cVar5.j);
                            rectF.inset(-bm.M(2.0f), -bm.M(2.0f));
                            if (rectF.contains(x, y)) {
                                float f32 = this.z1 + this.y1;
                                float f33 = p2cVar5.f;
                                float f34 = this.v1;
                                float f35 = ((f33 / f) * f34) + f32;
                                float f36 = p2cVar5.g;
                                float f37 = p2cVar5.e;
                                float f38 = ((((f36 * f37) + f33) / f) * f34) + f32;
                                float f39 = ((((p2cVar5.h * f37) + f33) / f) * f34) + f32;
                                float B = o40.B(r6 + r11, f, f34, f32);
                                this.j1 = i2;
                                if (x >= f38 - bm.M(15.0f) && x <= bm.M(5.0f) + f38) {
                                    return 13;
                                }
                                if (x >= f39 - bm.M(5.0f) && x <= bm.M(15.0f) + f39) {
                                    return 14;
                                }
                                if (x < f38 || x > f39 || (p2cVar5.g <= 0.01f && p2cVar5.h >= 0.99f)) {
                                    return (x < f35 || x > B) ? -1 : 16;
                                }
                                return 15;
                            }
                        }
                        i = 1;
                    }
                    p2cVar = this.h;
                    if (p2cVar != null || p2cVar.e <= getMaxScrollDuration() || !z2) {
                        return -1;
                    }
                }
            }
        }
        z = false;
        if (z3) {
        }
        p2cVar = this.h;
        return p2cVar != null ? -1 : -1;
    }

    public final void c(float f, float f2, float f3, long j, Canvas canvas) {
        float f4;
        if (this.Y0) {
            return;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = Utilities.k(j, getBaseDuration(), 0L);
        p2c p2cVar = this.w;
        if (p2cVar != null) {
            f4 = (p2cVar.g * p2cVar.e) + p2cVar.f;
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
        RectF rectF = bm.P;
        rectF.set(f5 - bm.O(1.5f), f7, bm.O(1.5f) + f5, f8);
        rectF.inset(-bm.O(0.66f), -bm.O(0.66f));
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
        rectF.set(f5 - bm.O(1.5f), f7, bm.O(1.5f) + f5, f8);
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint2);
    }

    @Override // android.view.View
    public final void computeScroll() {
        b4a b4aVar = this.X0;
        if (!b4aVar.b()) {
            if (this.s1) {
                this.s1 = false;
                o2c o2cVar = this.a;
                if (o2cVar != null) {
                    o2cVar.G(false);
                    return;
                }
                return;
            }
            return;
        }
        int i = b4aVar.j;
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        if (this.r1) {
            this.f = (long) Math.max(0.0f, (((i - this.z1) - this.y1) / this.v1) * min);
        } else {
            if (!this.Q) {
                b4aVar.a();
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
        RectF rectF = bm.P;
        rectF.set(f3 - bm.M(10.0f), f, bm.M(10.0f) + f4, f2);
        canvas.saveLayerAlpha(0.0f, 0.0f, this.w1, this.x1, sv7.d4, 31);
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
        paint4.setAlpha(sv7.d4);
        paint5.setAlpha(i);
        float f6 = f + f2;
        float f7 = (f6 - M2) / 2.0f;
        float f8 = (f6 + M2) / 2.0f;
        rectF.set(jo4.w(bm.M(this.Y0 ? 2.0f : 10.0f), M, 2.0f, f3), f7, zu2.A(bm.M(this.Y0 ? 2.0f : 10.0f), M, 2.0f, f3), f8);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, bm.M(1.0f), bm.M(1.0f), paint5);
            if (paint != null && !this.Y0) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, bm.M(1.0f), bm.M(1.0f), paint4);
            }
        }
        rectF.set(ds1.y(bm.M(this.Y0 ? 2.5f : 10.0f), M, 2.0f, f4), f7, jo4.f(bm.M(this.Y0 ? 2.5f : 10.0f), M, 2.0f, f4), f8);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, bm.M(1.0f), bm.M(1.0f), paint5);
            if (paint != null) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, bm.M(1.0f), bm.M(1.0f), paint4);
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
        p2c p2cVar;
        p2c p2cVar2;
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
        u2c u2cVar;
        float e;
        float f29;
        float f30;
        float f31;
        p2c p2cVar3;
        long j;
        float f32;
        float U1;
        float A;
        long j2;
        float f33;
        boolean z3;
        float f34;
        cn0 cn0Var;
        float B;
        float f35;
        float f36;
        float f37;
        int i5;
        int i6;
        float f38;
        boolean z4;
        int i7;
        boolean z5;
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
        boolean z6;
        boolean z7;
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
        cn0 cn0Var2;
        u2c u2cVar2 = this;
        Paint c = u2cVar2.m0.c(1.0f);
        float d2 = u2cVar2.j0.d(u2cVar2.k0);
        long min = Math.min(u2cVar2.getBaseDuration(), u2cVar2.getMaxScrollDuration());
        if (d2 < 1.0f) {
            f2 = 1.0f;
            u2cVar2.p0.set(u2cVar2.z1, (u2cVar2.x1 - u2cVar2.A1) - bm.M(28.0f), u2cVar2.w1 - u2cVar2.z1, u2cVar2.x1 - u2cVar2.A1);
            u2cVar2.q0.rewind();
            u2cVar2.q0.addRoundRect(u2cVar2.p0, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
            canvas.saveLayerAlpha(u2cVar2.p0, (int) ((1.0f - d2) * 255.0f), 31);
            canvas.clipPath(u2cVar2.q0);
            if (u2cVar2.l0.c()) {
                u2cVar2.m0.a(canvas);
                canvas.drawColor(855638016);
            } else if (c == null) {
                canvas.drawColor(TLObject.FLAG_30);
            } else {
                canvas.drawRect(u2cVar2.p0, c);
                canvas.drawColor(855638016);
            }
            if (!u2cVar2.r.isEmpty() && (cn0Var2 = u2cVar2.l0) != null && cn0Var2.c()) {
                float e2 = u2cVar2.i0.e(false, t2c.c(u2cVar2.r));
                t2c t2cVar = u2cVar2.t0;
                RectF rectF = u2cVar2.p0;
                t2cVar.a((((u2cVar2.R - u2cVar2.f) / min) * u2cVar2.v1) + u2cVar2.z1 + u2cVar2.y1, rectF.left, rectF.right, bm.M(28.0f), e2, u2cVar2.p0.bottom, u2cVar2.r);
                canvas.saveLayerAlpha(u2cVar2.p0, sv7.m1, 31);
                canvas.clipPath(u2cVar2.t0);
                u2cVar2.o0.a(canvas);
                canvas.restore();
            } else if (!u2cVar2.r.isEmpty()) {
                Paint c2 = u2cVar2.o0.c(0.4f);
                if (c2 == null) {
                    c2 = u2cVar2.I0;
                    c2.setAlpha(64);
                }
                float e3 = u2cVar2.i0.e(false, t2c.c(u2cVar2.r));
                f = d2;
                t2c t2cVar2 = u2cVar2.t0;
                RectF rectF2 = u2cVar2.p0;
                t2cVar2.a((((u2cVar2.R - u2cVar2.f) / min) * u2cVar2.v1) + u2cVar2.z1 + u2cVar2.y1, rectF2.left, rectF2.right, bm.M(28.0f), e3, u2cVar2.p0.bottom, u2cVar2.r);
                canvas.drawPath(u2cVar2.t0, c2);
                float M = ((u2cVar2.r0.c + bm.M(3.66f)) + u2cVar2.s0.getIntrinsicWidth()) / 2.0f;
                int centerX = (int) (u2cVar2.p0.centerX() - M);
                int centerY = (int) u2cVar2.p0.centerY();
                Drawable drawable = u2cVar2.s0;
                drawable.setBounds(centerX, ds1.z(2, centerY, drawable), u2cVar2.s0.getIntrinsicWidth() + centerX, ds1.m(2, centerY, u2cVar2.s0));
                u2cVar2.s0.setAlpha(sv7.U2);
                u2cVar2.s0.draw(canvas);
                z = false;
                u2cVar2.r0.c(bm.M(3.66f) + (u2cVar2.p0.centerX() - M) + u2cVar2.s0.getIntrinsicWidth(), centerY, 0.75f, -1, canvas);
                canvas.restore();
            }
            f = d2;
            float M2 = ((u2cVar2.r0.c + bm.M(3.66f)) + u2cVar2.s0.getIntrinsicWidth()) / 2.0f;
            int centerX2 = (int) (u2cVar2.p0.centerX() - M2);
            int centerY2 = (int) u2cVar2.p0.centerY();
            Drawable drawable2 = u2cVar2.s0;
            drawable2.setBounds(centerX2, ds1.z(2, centerY2, drawable2), u2cVar2.s0.getIntrinsicWidth() + centerX2, ds1.m(2, centerY2, u2cVar2.s0));
            u2cVar2.s0.setAlpha(sv7.U2);
            u2cVar2.s0.draw(canvas);
            z = false;
            u2cVar2.r0.c(bm.M(3.66f) + (u2cVar2.p0.centerX() - M2) + u2cVar2.s0.getIntrinsicWidth(), centerY2, 0.75f, -1, canvas);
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
                canvas2.saveLayerAlpha(0.0f, 0.0f, u2cVar2.getWidth(), u2cVar2.getHeight(), (int) (f * 255.0f), 31);
                z2 = true;
            } else {
                f4 = 0.0f;
                canvas2 = canvas;
                z2 = z;
            }
            p2c p2cVar4 = u2cVar2.h;
            float f52 = p2cVar4 != null ? f2 : f4;
            float d3 = p2cVar4 != null ? p2cVar4.k.d((u2cVar2.Q || u2cVar2.H) ? z : true) : f4;
            float f53 = u2cVar2.x1 - u2cVar2.A1;
            float M3 = bm.M(4.0f);
            if (u2cVar2.h != null) {
                canvas2.save();
                float videoHeight = u2cVar2.getVideoHeight();
                p2c p2cVar5 = u2cVar2.h;
                float f54 = p2cVar5.g;
                long j4 = p2cVar5.e;
                float f55 = j4;
                f10 = o40.y(f54, f55, d3, f4);
                float y = o40.y(p2cVar5.h, f55, d3, f4);
                if (j4 <= 0) {
                    f5 = d3;
                    f6 = f52;
                    f46 = f4;
                    f8 = f46;
                } else {
                    f8 = f4;
                    f5 = d3;
                    f6 = f52;
                    f46 = (u2cVar2.z1 + u2cVar2.y1) - ((u2cVar2.f / min) * u2cVar2.v1);
                }
                float f56 = u2cVar2.y1;
                float f57 = f46 - f56;
                if (j4 <= 0) {
                    f7 = M3;
                    f11 = y;
                    f47 = f8;
                } else {
                    f7 = M3;
                    f11 = y;
                    f47 = u2cVar2.z1 + r3 + (((j4 - u2cVar2.f) / min) * u2cVar2.v1);
                }
                u2cVar2.u0.set(f57, f53 - videoHeight, f47 + f56, f53);
                float f58 = f53 - ((f7 * f6) + videoHeight);
                RectF rectF3 = u2cVar2.u0;
                float f59 = (rectF3.top * f5) + f8;
                float f60 = (rectF3.bottom * f5) + f8;
                u2cVar2.w0.rewind();
                u2cVar2.w0.addRoundRect(u2cVar2.u0, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
                canvas2.clipPath(u2cVar2.w0);
                s2c s2cVar = u2cVar2.h.c;
                if (s2cVar != null) {
                    int i15 = s2cVar.f;
                    float f61 = i15;
                    int max2 = (int) Math.max(0.0d, Math.floor((f57 - u2cVar2.z1) / f61));
                    int min2 = (int) Math.min(u2cVar2.h.c.c, Math.ceil(((r3 - f57) - u2cVar2.z1) / f61) + 1.0d);
                    int i16 = (int) u2cVar2.u0.top;
                    boolean z8 = u2cVar2.h.c.d.size() >= min2;
                    boolean z9 = (i15 == 0 || !z8 || u2cVar2.h.b) ? false : true;
                    f48 = f58;
                    if (z9) {
                        int i17 = max2;
                        while (true) {
                            if (i17 >= Math.min(u2cVar2.h.c.d.size(), min2)) {
                                break;
                            }
                            if (((r2c) u2cVar2.h.c.d.get(i17)).a == null) {
                                z9 = false;
                                break;
                            }
                            i17++;
                        }
                    }
                    if (!z9) {
                        if (u2cVar2.l0.c()) {
                            u2cVar2.m0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (c == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            canvas2.drawRect(u2cVar2.u0, c);
                            canvas2.drawColor(855638016);
                        }
                    }
                    if (i15 != 0) {
                        float f62 = f57;
                        int i18 = max2;
                        while (i18 < Math.min(u2cVar2.h.c.d.size(), min2)) {
                            r2c r2cVar = (r2c) u2cVar2.h.c.d.get(i18);
                            int i19 = min2;
                            if (r2cVar.a != null) {
                                i14 = i18;
                                f50 = f60;
                                f51 = f59;
                                u2cVar2.v0.setAlpha((int) (r2cVar.b.e(false, f2) * 255.0f));
                                canvas2.drawBitmap(r2cVar.a, f62, i16 - ((int) ((r2.getHeight() - videoHeight) / 2.0f)), u2cVar2.v0);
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
                    if (!z8) {
                        u2cVar2.h.c.b();
                    }
                } else {
                    f48 = f58;
                    f13 = f60;
                    f14 = f59;
                    f9 = 2.0f;
                }
                u2cVar2.x0.rewind();
                if (!u2cVar2.Y0) {
                    RectF rectF4 = bm.P;
                    int i20 = u2cVar2.z1;
                    int i21 = u2cVar2.y1;
                    float f63 = i20 + i21;
                    p2c p2cVar6 = u2cVar2.h;
                    float f64 = p2cVar6.g;
                    float f65 = p2cVar6.e;
                    int i22 = i21;
                    float f66 = u2cVar2.f;
                    float f67 = (f64 * f65) - f66;
                    float f68 = min;
                    float f69 = u2cVar2.v1;
                    float f70 = ((f67 / f68) * f69) + f63;
                    if (f64 <= f8) {
                        f49 = f69;
                        i13 = i22;
                    } else {
                        f49 = f69;
                        i13 = 0;
                    }
                    float f71 = f70 - i13;
                    float f72 = u2cVar2.x1 - u2cVar2.A1;
                    float f73 = f72 - videoHeight;
                    float f74 = p2cVar6.h;
                    float f75 = ((((f65 * f74) - f66) / f68) * f49) + f63;
                    if (f74 < 1.0f) {
                        i22 = 0;
                    }
                    rectF4.set(f71, f73, f75 + i22, f72);
                    u2cVar2.x0.addRoundRect(rectF4, u2cVar2.u1, Path.Direction.CW);
                    canvas2.clipPath(u2cVar2.x0, Region.Op.DIFFERENCE);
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
            if (u2cVar2.s.isEmpty()) {
                f15 = f7;
                f16 = 0.0f;
            } else {
                u2cVar2.getCollageHeight();
                int i23 = 0;
                while (i23 < u2cVar2.s.size()) {
                    p2c p2cVar7 = (p2c) u2cVar2.s.get(i23);
                    float d4 = p2cVar7.k.d((u2cVar2.Q || u2cVar2.H || u2cVar2.n != i23) ? false : true);
                    p2c p2cVar8 = u2cVar2.w;
                    int i24 = u2cVar2.z1;
                    int i25 = u2cVar2.y1;
                    if (p2cVar7 != p2cVar8) {
                        i8 = i23;
                        float f76 = min;
                        float U12 = ((((bm.U1(p2cVar7.g, f8, d4) * p2cVar7.e) + (p2cVar7.f - u2cVar2.f)) / f76) * u2cVar2.v1) + i24 + i25;
                        paint2 = c;
                        B2 = (o40.A(bm.U1(p2cVar7.h, 1.0f, d4), p2cVar7.e, p2cVar7.f - u2cVar2.f, f76) * u2cVar2.v1) + u2cVar2.z1 + u2cVar2.y1;
                        f39 = f7;
                        f40 = U12;
                    } else {
                        i8 = i23;
                        float f77 = f7;
                        paint2 = c;
                        float f78 = i24 + i25;
                        long j5 = p2cVar7.f - u2cVar2.f;
                        float f79 = min;
                        f39 = f77;
                        float f80 = u2cVar2.v1;
                        float f81 = ((j5 / f79) * f80) + f78;
                        B2 = o40.B(j5 + p2cVar7.e, f79, f80, f78);
                        f40 = f81;
                    }
                    canvas2.save();
                    float X1 = bm.X1(d4, bm.M(28.0f), bm.M(38.0f));
                    RectF rectF5 = p2cVar7.j;
                    float f82 = u2cVar2.y1;
                    rectF5.set(f40 - f82, f53 - X1, B2 + f82, f53);
                    RectF rectF6 = p2cVar7.j;
                    f14 = (rectF6.top * d4) + f14;
                    f13 = (rectF6.bottom * d4) + f13;
                    float f83 = p2cVar7.f;
                    float f84 = p2cVar7.g;
                    float f85 = p2cVar7.e;
                    float j6 = ds1.j(f84, f85, f83, d4, f10);
                    f11 = ds1.j(p2cVar7.h, f85, f83, d4, f11);
                    u2cVar2.y.rewind();
                    u2cVar2.y.addRoundRect(p2cVar7.j, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
                    canvas2.clipPath(u2cVar2.y);
                    s2c s2cVar2 = p2cVar7.c;
                    if (s2cVar2 != null) {
                        long j7 = p2cVar7.e;
                        if (j7 <= 0) {
                            f41 = f53;
                            j3 = j7;
                            f43 = 0.0f;
                        } else {
                            f41 = f53;
                            j3 = j7;
                            f43 = (((p2cVar7.f - u2cVar2.f) / min) * u2cVar2.v1) + u2cVar2.z1 + u2cVar2.y1;
                        }
                        float f86 = f43 - u2cVar2.y1;
                        if (j7 <= 0) {
                            f44 = f86;
                            f45 = 0.0f;
                        } else {
                            f44 = f86;
                            f45 = ((((p2cVar7.f + j3) - u2cVar2.f) / min) * u2cVar2.v1) + u2cVar2.z1 + r5;
                        }
                        int i26 = s2cVar2.f;
                        float f87 = i26;
                        int max3 = (int) Math.max(0.0d, Math.floor((f44 - ((((p2cVar7.f - u2cVar2.f) / min) * u2cVar2.v1) + (u2cVar2.z1 + u2cVar2.y1))) / f87));
                        f42 = j6;
                        int min3 = (int) Math.min(p2cVar7.c.c, Math.ceil(((f45 + r6) - f44) / f87) + 1.0d);
                        int i27 = (int) p2cVar7.j.top;
                        boolean z10 = p2cVar7.c.d.size() >= min3;
                        if (z10) {
                            int i28 = max3;
                            i9 = i28;
                            while (i28 < Math.min(p2cVar7.c.d.size(), min3)) {
                                if (((r2c) p2cVar7.c.d.get(i28)).a == null) {
                                    z6 = false;
                                    break;
                                }
                                i28++;
                            }
                        } else {
                            i9 = max3;
                        }
                        z6 = z10;
                        if (!z6) {
                            if (u2cVar2.l0.c()) {
                                u2cVar2.m0.a(canvas2);
                                canvas2.drawColor(855638016);
                            } else if (paint2 == null) {
                                canvas2.drawColor(TLObject.FLAG_30);
                            } else {
                                z7 = z10;
                                paint3 = paint2;
                                canvas2.drawRect(p2cVar7.j, paint3);
                                canvas2.drawColor(855638016);
                                if (i26 != 0) {
                                    int i29 = i9;
                                    while (i29 < Math.min(p2cVar7.c.d.size(), min3)) {
                                        r2c r2cVar2 = (r2c) p2cVar7.c.d.get(i29);
                                        if (r2cVar2.a != null) {
                                            i10 = i29;
                                            i11 = min3;
                                            i12 = i27;
                                            u2cVar2.x.setAlpha((int) (r2cVar2.b.e(false, 1.0f) * 255.0f));
                                            canvas2.drawBitmap(r2cVar2.a, f44, i12 - ((int) ((r3.getHeight() - X1) / f9)), u2cVar2.x);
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
                                if (!z7) {
                                    p2cVar7.c.b();
                                }
                            }
                        }
                        z7 = z10;
                        paint3 = paint2;
                        if (i26 != 0) {
                        }
                        if (!z7) {
                        }
                    } else {
                        f41 = f53;
                        f42 = j6;
                        paint3 = paint2;
                    }
                    u2cVar2.E.rewind();
                    if (!u2cVar2.Y0) {
                        RectF rectF7 = bm.P;
                        int i30 = u2cVar2.z1;
                        int i31 = u2cVar2.y1;
                        float f88 = i30 + i31;
                        float f89 = p2cVar7.g;
                        int i32 = i31;
                        float f90 = p2cVar7.e;
                        float f91 = f89 * f90;
                        float f92 = u2cVar2.f;
                        float f93 = f91 - f92;
                        float f94 = p2cVar7.f;
                        float f95 = f93 + f94;
                        float f96 = min;
                        float f97 = f95 / f96;
                        float f98 = u2cVar2.v1;
                        float f99 = ((f97 * f98) + f88) - (f89 <= 0.0f ? i32 : 0);
                        RectF rectF8 = p2cVar7.j;
                        float f100 = rectF8.top;
                        float f101 = p2cVar7.h;
                        float f102 = (((((f90 * f101) - f92) + f94) / f96) * f98) + f88;
                        if (f101 < 1.0f) {
                            i32 = 0;
                        }
                        rectF7.set(f99, f100, f102 + i32, rectF8.bottom);
                        u2cVar2.E.addRoundRect(rectF7, u2cVar2.u1, Path.Direction.CW);
                        canvas2.clipPath(u2cVar2.E, Region.Op.DIFFERENCE);
                        canvas2.drawColor(1342177280);
                    }
                    canvas2.restore();
                    f53 = f41 - ((f39 * 1.0f) + X1);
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
            float d5 = u2cVar2.d0.d(u2cVar2.F);
            float d6 = u2cVar2.e0.d(u2cVar2.F && u2cVar2.H);
            float roundHeight = u2cVar2.getRoundHeight() * d5;
            float f103 = ((u2cVar2.h == null && !u2cVar2.O && u2cVar2.s.isEmpty()) ? 1.0f : d6) * d5;
            if (d5 > 0.0f) {
                long j8 = u2cVar2.J;
                float f104 = j8;
                float f105 = u2cVar2.K;
                f18 = f16;
                float f106 = u2cVar2.I;
                float j9 = ds1.j(f105, f106, f104, f103, f10);
                f11 = ds1.j(u2cVar2.L, f106, f104, f103, f11);
                p2c p2cVar9 = u2cVar2.h;
                int i33 = u2cVar2.z1;
                int i34 = u2cVar2.y1;
                if (p2cVar9 != null) {
                    float f107 = min;
                    float U13 = ((((bm.U1(f105, 0.0f, d6) * u2cVar2.I) + (j8 - u2cVar2.f)) / f107) * u2cVar2.v1) + i33 + i34;
                    f17 = d6;
                    B = (o40.A(bm.U1(u2cVar2.L, 1.0f, d6), u2cVar2.I, u2cVar2.J - u2cVar2.f, f107) * u2cVar2.v1) + u2cVar2.z1 + u2cVar2.y1;
                    f35 = U13;
                } else {
                    f17 = d6;
                    float f108 = i33 + i34;
                    long j10 = j8 - u2cVar2.f;
                    float f109 = min;
                    float f110 = u2cVar2.v1;
                    float f111 = ((j10 / f109) * f110) + f108;
                    B = o40.B(j10 + r12, f109, f110, f108);
                    f35 = f111;
                }
                RectF rectF9 = u2cVar2.y0;
                float f112 = u2cVar2.y1;
                rectF9.set(f35 - f112, f53 - roundHeight, B + f112, f53);
                float f113 = f53 - ((f15 * d5) + roundHeight);
                RectF rectF10 = u2cVar2.y0;
                f14 = (rectF10.top * f103) + f14;
                f13 = (rectF10.bottom * f103) + f13;
                u2cVar2.z0.rewind();
                u2cVar2.z0.addRoundRect(u2cVar2.y0, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(u2cVar2.z0);
                s2c s2cVar3 = u2cVar2.N;
                if (s2cVar3 != null) {
                    int i35 = (u2cVar2.I > 0L ? 1 : (u2cVar2.I == 0L ? 0 : -1));
                    if (i35 <= 0) {
                        i6 = i35;
                        f36 = f113;
                        f38 = 0.0f;
                    } else {
                        i6 = i35;
                        f36 = f113;
                        f38 = (((u2cVar2.J - u2cVar2.f) / min) * u2cVar2.v1) + u2cVar2.z1 + u2cVar2.y1;
                    }
                    float f114 = u2cVar2.y1;
                    float f115 = f38 - f114;
                    float f116 = (i6 <= 0 ? 0.0f : u2cVar2.z1 + r4 + ((((u2cVar2.J + r7) - u2cVar2.f) / min) * u2cVar2.v1)) + f114;
                    int i36 = s2cVar3.f;
                    float f117 = f115 - (u2cVar2.h != null ? (((u2cVar2.J - u2cVar2.f) / min) * u2cVar2.v1) + (r7 + u2cVar2.y1) : u2cVar2.z1);
                    float f118 = i36;
                    int max4 = (int) Math.max(0.0d, Math.floor(f117 / f118));
                    int min4 = (int) Math.min(u2cVar2.N.c, Math.ceil((f116 - f115) / f118) + 1.0d);
                    int i37 = (int) u2cVar2.y0.top;
                    boolean z11 = u2cVar2.N.d.size() >= min4;
                    if (z11) {
                        for (int i38 = max4; i38 < Math.min(u2cVar2.N.d.size(), min4); i38++) {
                            if (((r2c) u2cVar2.N.d.get(i38)).a == null) {
                                z4 = false;
                                break;
                            }
                        }
                    }
                    z4 = z11;
                    if (!z4) {
                        if (u2cVar2.l0.c()) {
                            u2cVar2.m0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (paint4 == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            canvas2.drawRect(u2cVar2.y0, paint4);
                            canvas2.drawColor(855638016);
                        }
                    }
                    if (i36 != 0) {
                        float f119 = f115;
                        while (max4 < Math.min(u2cVar2.N.d.size(), min4)) {
                            r2c r2cVar3 = (r2c) u2cVar2.N.d.get(max4);
                            if (r2cVar3.a != null) {
                                i7 = min4;
                                z5 = z11;
                                u2cVar2.v0.setAlpha((int) (r2cVar3.b.e(false, 1.0f) * 255.0f));
                                canvas2.drawBitmap(r2cVar3.a, f119, i37 - ((int) ((r2.getHeight() - roundHeight) / f9)), u2cVar2.v0);
                            } else {
                                i7 = min4;
                                z5 = z11;
                            }
                            f119 += f118;
                            max4++;
                            min4 = i7;
                            z11 = z5;
                        }
                    }
                    if (!z11) {
                        u2cVar2.N.b();
                    }
                } else {
                    f36 = f113;
                }
                u2cVar2.x0.rewind();
                RectF rectF11 = bm.P;
                int i39 = u2cVar2.z1;
                int i40 = u2cVar2.y1;
                float f120 = i39 + i40;
                float f121 = u2cVar2.K;
                float f122 = u2cVar2.I;
                float f123 = u2cVar2.f;
                float f124 = u2cVar2.J;
                float f125 = ((f121 * f122) - f123) + f124;
                float f126 = min;
                float f127 = u2cVar2.v1;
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
                RectF rectF12 = u2cVar2.y0;
                float f131 = rectF12.top;
                float f132 = u2cVar2.L;
                rectF11.set(f130, f131, (((((f122 * f132) - f123) + f124) / f126) * f37) + f120 + (f132 >= 1.0f ? i40 : 0) + f129, rectF12.bottom);
                u2cVar2.x0.addRoundRect(rectF11, u2cVar2.u1, Path.Direction.CW);
                canvas2.clipPath(u2cVar2.x0, Region.Op.DIFFERENCE);
                canvas2.drawColor(1342177280);
                canvas2.restore();
                f53 = f36;
                f10 = j9;
            } else {
                f17 = d6;
                f18 = f16;
            }
            float d7 = u2cVar2.f0.d(u2cVar2.O);
            float d8 = u2cVar2.g0.d(u2cVar2.O && u2cVar2.Q);
            float audioHeight = u2cVar2.getAudioHeight() * d7;
            float f133 = ((u2cVar2.h == null && !u2cVar2.F && u2cVar2.s.isEmpty()) ? 1.0f : d8) * d7;
            if (d7 > 0.0f) {
                float f134 = u2cVar2.R;
                float f135 = u2cVar2.T;
                float f136 = u2cVar2.S;
                float j11 = ds1.j(f135, f136, f134, f133, f10);
                float j12 = ds1.j(u2cVar2.U, f136, f134, f133, f11);
                Paint c3 = u2cVar2.n0.c(d7);
                canvas2.save();
                if (u2cVar2.h == null && !u2cVar2.F && u2cVar2.s.isEmpty()) {
                    float f137 = u2cVar2.z1 + u2cVar2.y1;
                    paint = paint4;
                    long j13 = u2cVar2.R - u2cVar2.f;
                    float f138 = min;
                    float f139 = u2cVar2.v1;
                    A = o40.B(j13 + u2cVar2.S, f138, f139, f137);
                    U1 = ((j13 / f138) * f139) + f137;
                    f32 = d8;
                } else {
                    paint = paint4;
                    float f140 = min;
                    f32 = d8;
                    U1 = u2cVar2.z1 + u2cVar2.y1 + ((((bm.U1(u2cVar2.T, 0.0f, d8) * u2cVar2.S) + (u2cVar2.R - u2cVar2.f)) / f140) * u2cVar2.v1);
                    A = (o40.A(bm.U1(u2cVar2.U, 1.0f, d8), u2cVar2.S, u2cVar2.R - u2cVar2.f, f140) * u2cVar2.v1) + u2cVar2.z1 + u2cVar2.y1;
                }
                RectF rectF13 = u2cVar2.G0;
                float f141 = u2cVar2.y1;
                rectF13.set(U1 - f141, f53 - audioHeight, f141 + A, f53);
                RectF rectF14 = u2cVar2.G0;
                f14 = (rectF14.top * f133) + f14;
                f13 = (rectF14.bottom * f133) + f13;
                u2cVar2.H0.rewind();
                u2cVar2.H0.addRoundRect(u2cVar2.G0, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
                canvas2.clipPath(u2cVar2.H0);
                cn0 cn0Var3 = u2cVar2.l0;
                if (cn0Var3 != null && cn0Var3.c()) {
                    u2cVar2.m0.a(canvas2);
                    canvas2.drawColor(eyb.p1(d7, 855638016));
                } else if (c3 == null) {
                    canvas2.drawColor(eyb.p1(d7, TLObject.FLAG_30));
                } else {
                    canvas2.drawRect(u2cVar2.G0, c3);
                    canvas2.drawColor(eyb.p1(d7, 855638016));
                }
                if (u2cVar2.b0 == null || (cn0Var = u2cVar2.l0) == null || !cn0Var.c()) {
                    j2 = min;
                    f33 = f32;
                    z3 = true;
                    if (u2cVar2.b0 != null && c3 != null) {
                        Paint c4 = u2cVar2.o0.c(d7 * 0.4f);
                        if (c4 == null) {
                            c4 = u2cVar2.I0;
                            c4.setAlpha((int) (64.0f * d7));
                        }
                        float e4 = u2cVar2.h0.e(!u2cVar2.V, u2cVar2.b0.e);
                        n2c n2cVar = u2cVar2.b0;
                        u2cVar2.V = n2cVar.c > 0;
                        u2cVar2.J0.b((((u2cVar2.R - u2cVar2.f) / j2) * u2cVar2.v1) + u2cVar2.z1 + u2cVar2.y1, U1, A, f33, j2, audioHeight, e4, u2cVar2.G0.bottom, n2cVar);
                        min = j2;
                        canvas2.drawPath(u2cVar2.J0, c4);
                        if (f33 >= 1.0f) {
                            int i41 = u2cVar2.z1;
                            float f142 = u2cVar2.y1 + i41;
                            float f143 = u2cVar2.R - u2cVar2.f;
                            float f144 = u2cVar2.T;
                            float f145 = u2cVar2.S;
                            float f146 = min;
                            float f147 = u2cVar2.v1;
                            float f148 = ((((f144 * f145) + f143) / f146) * f147) + f142;
                            float f149 = ((((u2cVar2.U * f145) + f143) / f146) * f147) + f142;
                            float min5 = (Math.min(u2cVar2.w1 - u2cVar2.z1, f149) + Math.max(i41, f148)) / f9;
                            float centerY3 = u2cVar2.G0.centerY();
                            float max5 = Math.max(0.0f, (Math.min(u2cVar2.w1 - u2cVar2.z1, f149) - Math.max(u2cVar2.z1, f148)) - bm.M(24.0f));
                            float O = bm.O(13.0f) + ((u2cVar2.N0 == null && u2cVar2.R0 == null) ? 0.0f : u2cVar2.S0 + bm.O(9.66f) + bm.O(3.11f) + u2cVar2.O0);
                            boolean z12 = O < max5 ? z3 : false;
                            float min6 = min5 - (Math.min(O, max5) / f9);
                            u2cVar2.L0.setBounds((int) min6, (int) (centerY3 - (bm.M(13.0f) / f9)), (int) (bm.M(13.0f) + min6), (int) ((bm.M(13.0f) / f9) + centerY3));
                            float f150 = 1.0f - f33;
                            float f151 = f150 * 255.0f;
                            u2cVar2.L0.setAlpha((int) f151);
                            u2cVar2.L0.draw(canvas2);
                            float O2 = bm.O(16.11f) + min6;
                            f19 = d7;
                            boolean z13 = z12;
                            f22 = f5;
                            f23 = 0.0f;
                            d = 0.0d;
                            f20 = f33;
                            f21 = f6;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, u2cVar2.w1, u2cVar2.x1, sv7.d4, 31);
                            float min7 = Math.min(f149, u2cVar2.w1) - bm.M(12.0f);
                            canvas2.clipRect(O2, 0.0f, min7, u2cVar2.x1);
                            if (u2cVar2.N0 != null) {
                                canvas2.save();
                                qs9.m(u2cVar2.N0.getHeight(), 2.0f, centerY3, O2 - u2cVar2.P0, canvas2);
                                u2cVar2.M0.setAlpha((int) (f151 * f19));
                                u2cVar2.N0.draw(canvas2);
                                canvas2.restore();
                                f34 = u2cVar2.O0 + O2;
                            } else {
                                f34 = O2;
                            }
                            if (u2cVar2.N0 != null && u2cVar2.R0 != null) {
                                float O3 = bm.O(3.66f) + f34;
                                int alpha = u2cVar2.K0.getAlpha();
                                u2cVar2.K0.setAlpha((int) (alpha * f150));
                                canvas2.drawCircle(bm.M(1.0f) + O3, centerY3, bm.M(1.0f), u2cVar2.K0);
                                u2cVar2.K0.setAlpha(alpha);
                                f34 = bm.O(2.0f) + O3 + bm.O(4.0f);
                            }
                            if (u2cVar2.R0 != null) {
                                canvas2.save();
                                qs9.m(u2cVar2.R0.getHeight(), 2.0f, centerY3, f34 - u2cVar2.T0, canvas2);
                                u2cVar2.Q0.setAlpha((int) (f151 * f19));
                                u2cVar2.R0.draw(canvas2);
                                canvas2.restore();
                            }
                            if (!z13) {
                                u2cVar2.V0.reset();
                                u2cVar2.V0.postScale(bm.O(8.0f) / 16.0f, 1.0f);
                                u2cVar2.V0.postTranslate(min7 - bm.M(8.0f), 0.0f);
                                u2cVar2.U0.setLocalMatrix(u2cVar2.V0);
                                RectF rectF15 = u2cVar2.G0;
                                canvas2.drawRect(min7 - bm.M(8.0f), rectF15.top, min7, rectF15.bottom, u2cVar2.W0);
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
                        f10 = j11;
                        f11 = j12;
                    }
                } else {
                    z3 = true;
                    float e5 = u2cVar2.h0.e(!u2cVar2.V, u2cVar2.b0.e);
                    n2c n2cVar2 = u2cVar2.b0;
                    u2cVar2.V = n2cVar2.c > 0;
                    f33 = f32;
                    u2cVar2.J0.b((((u2cVar2.R - u2cVar2.f) / min) * u2cVar2.v1) + u2cVar2.z1 + u2cVar2.y1, U1, A, f33, min, audioHeight, e5, u2cVar2.G0.bottom, n2cVar2);
                    j2 = min;
                    canvas2.saveLayerAlpha(u2cVar2.G0, sv7.m1, 31);
                    canvas2.clipPath(u2cVar2.J0);
                    u2cVar2.o0.a(canvas2);
                    canvas2.restore();
                }
                min = j2;
                if (f33 >= 1.0f) {
                }
                canvas.restore();
                f10 = j11;
                f11 = j12;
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
            float f154 = u2cVar2.z1 + u2cVar2.y1;
            float f155 = u2cVar2.f;
            float f156 = min;
            float f157 = u2cVar2.v1;
            float f158 = (((f10 - f155) / f156) * f157) + f154;
            float f159 = (((f11 - f155) / f156) * f157) + f154;
            if (!u2cVar2.s.isEmpty()) {
                f25 = f23;
                f26 = d5;
                f24 = f19;
                f19 = f18;
            } else if (u2cVar2.O && u2cVar2.h == null) {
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
                if (u2cVar2.h == null && !u2cVar2.F && u2cVar2.s.isEmpty()) {
                    f27 = f20;
                    f28 = f24 * bm.U1(0.6f, 1.0f, f27);
                } else {
                    f27 = f20;
                    f28 = 1.0f;
                }
                Paint paint5 = paint;
                u2cVar2.d(canvas, paint5, f153, f152, f158, f159, f28 * f19);
                p2c p2cVar10 = u2cVar2.h;
                if (p2cVar10 != null && ((u2cVar2.O || u2cVar2.F) && (f27 > f25 || f17 > f25))) {
                    float f161 = u2cVar2.x1 - u2cVar2.A1;
                    float f162 = u2cVar2.y1 + u2cVar2.z1;
                    float f163 = p2cVar10.g;
                    float f164 = p2cVar10.e;
                    float f165 = u2cVar2.f;
                    float f166 = u2cVar2.v1;
                    float f167 = ((((p2cVar10.h * f164) - f165) / f156) * f166) + f162;
                    canvas3 = canvas;
                    u2cVar2.d(canvas3, paint5, f161 - f12, f161, ((((f163 * f164) - f165) / f156) * f166) + f162, f167, 0.8f);
                } else if (u2cVar2.w != null) {
                    i4 = 1;
                    if (u2cVar2.s.size() > 1) {
                        p2c p2cVar11 = u2cVar2.w;
                        RectF rectF16 = p2cVar11.j;
                        float f168 = rectF16.top;
                        float f169 = rectF16.bottom;
                        float f170 = u2cVar2.y1 + u2cVar2.z1;
                        float f171 = p2cVar11.f;
                        float f172 = p2cVar11.g;
                        float f173 = p2cVar11.e;
                        float f174 = u2cVar2.f;
                        float f175 = u2cVar2.v1;
                        float f176 = (((((f172 * f173) + f171) - f174) / f156) * f175) + f170;
                        float f177 = (((((p2cVar11.h * f173) + f171) - f174) / f156) * f175) + f170;
                        canvas3 = canvas;
                        u2cVar2.d(canvas3, paint5, f168, f169, f176, f177, 0.8f);
                    } else {
                        canvas3 = canvas;
                    }
                    u2cVar = u2cVar2;
                    if (u2cVar.c0 > i4 && (p2cVar3 = u2cVar.h) != null) {
                        float f178 = p2cVar3.e;
                        float f179 = p2cVar3.h;
                        float f180 = p2cVar3.g;
                        j = (long) ((f179 - f180) * f178);
                        if (j > 68999) {
                            float f181 = u2cVar.z1 + u2cVar.y1;
                            i = i4;
                            float f182 = u2cVar.f;
                            float f183 = u2cVar.v1;
                            float f184 = ((((f180 * f178) - f182) / f156) * f183) + f181;
                            float f185 = ((((f179 * f178) - f182) / f156) * f183) + f181;
                            canvas3.save();
                            float f186 = u2cVar.x1 - u2cVar.A1;
                            canvas3.clipRect(f184, f186 - f12, f185, f186);
                            u2cVar.A0.setAlpha((int) (bm.U1(0.8f, 1.0f, f22) * 255.0f));
                            long j14 = 59000;
                            int min8 = (int) Math.min(u2cVar.c0 - 1, j / 59000);
                            int i42 = i;
                            while (i42 <= min8) {
                                if (Math.min(j14, j - (i42 * j14)) < 1000) {
                                    break;
                                }
                                float f187 = u2cVar.z1 + u2cVar.y1;
                                p2c p2cVar12 = u2cVar.h;
                                float f188 = ((((((long) (p2cVar12.e * p2cVar12.g)) + r2) - u2cVar.f) / f156) * u2cVar.v1) + f187;
                                Canvas canvas4 = canvas3;
                                canvas4.drawRect(f188, (u2cVar.x1 - u2cVar.A1) - f12, bm.M(1.0f) + f188, u2cVar.x1 - u2cVar.A1, u2cVar.A0);
                                canvas3 = canvas4;
                                StringBuilder sb = new StringBuilder("#");
                                i42++;
                                sb.append(i42);
                                canvas3.drawText(sb.toString(), f188 + bm.M(2.0f), ((u2cVar.x1 - u2cVar.A1) - f12) + bm.M(14.0f), u2cVar.F0);
                                j14 = 59000;
                            }
                            canvas3.restore();
                            e = u2cVar.c1.e(false, f25);
                            float contentHeight = ((u2cVar.x1 - u2cVar.getContentHeight()) + u2cVar.A1) - bm.O(2.3f);
                            float O4 = (u2cVar.x1 - u2cVar.A1) + bm.O(4.3f);
                            if (e > 0.0f) {
                                long j15 = u2cVar.d1;
                                if (j15 == -1) {
                                    p2c p2cVar13 = u2cVar.h;
                                    if (p2cVar13 != null) {
                                        j15 = (long) (p2cVar13.e * p2cVar13.h);
                                    } else {
                                        p2c p2cVar14 = u2cVar.w;
                                        if (p2cVar14 != null) {
                                            j15 = (long) ((p2cVar14.h - p2cVar14.g) * p2cVar14.e);
                                        } else {
                                            if (u2cVar.F) {
                                                f30 = u2cVar.I;
                                                f31 = u2cVar.L;
                                            } else {
                                                f30 = u2cVar.S;
                                                f31 = u2cVar.U;
                                            }
                                            j15 = (long) (f30 * f31);
                                        }
                                    }
                                }
                                Canvas canvas5 = canvas3;
                                f29 = contentHeight;
                                u2cVar2 = u2cVar;
                                u2cVar2.c(f29, O4, e * f19, j15, canvas5);
                            } else {
                                f29 = contentHeight;
                                u2cVar2 = u2cVar;
                            }
                            u2cVar2.c(f29, O4, (1.0f - e) * f19, u2cVar2.e, canvas);
                        }
                    }
                    i = i4;
                    e = u2cVar.c1.e(false, f25);
                    float contentHeight2 = ((u2cVar.x1 - u2cVar.getContentHeight()) + u2cVar.A1) - bm.O(2.3f);
                    float O42 = (u2cVar.x1 - u2cVar.A1) + bm.O(4.3f);
                    if (e > 0.0f) {
                    }
                    u2cVar2.c(f29, O42, (1.0f - e) * f19, u2cVar2.e, canvas);
                } else {
                    canvas3 = canvas;
                }
                u2cVar = u2cVar2;
                i4 = 1;
                if (u2cVar.c0 > i4) {
                    float f1782 = p2cVar3.e;
                    float f1792 = p2cVar3.h;
                    float f1802 = p2cVar3.g;
                    j = (long) ((f1792 - f1802) * f1782);
                    if (j > 68999) {
                    }
                }
                i = i4;
                e = u2cVar.c1.e(false, f25);
                float contentHeight22 = ((u2cVar.x1 - u2cVar.getContentHeight()) + u2cVar.A1) - bm.O(2.3f);
                float O422 = (u2cVar.x1 - u2cVar.A1) + bm.O(4.3f);
                if (e > 0.0f) {
                }
                u2cVar2.c(f29, O422, (1.0f - e) * f19, u2cVar2.e, canvas);
            } else {
                i = 1;
            }
            if (z2) {
                canvas.restore();
            }
        } else {
            i = 1;
        }
        if (u2cVar2.n1) {
            float f189 = 1.0f / (1000.0f / bm.r);
            float f190 = u2cVar2.o1;
            long M4 = (long) ((bm.M(32.0f) / u2cVar2.v1) * min * f189 * f190);
            if (u2cVar2.Y0) {
                u2cVar2.o1 = (f189 * 0.25f) + f190;
            }
            int i43 = u2cVar2.i1;
            if (i43 == 4 && (p2cVar2 = u2cVar2.h) != null) {
                float f191 = p2cVar2.g;
                long j16 = u2cVar2.f;
                long j17 = p2cVar2.e;
                float f192 = j17;
                if (f191 < j16 / f192) {
                    i3 = -1;
                } else if (p2cVar2.h > (j16 + min) / f192) {
                    i3 = i;
                } else {
                    u2cVar2.o1 = 1.0f;
                    i3 = 0;
                }
                long j18 = i3 * M4;
                u2cVar2.f = Utilities.k(j16 + j18, j17 - min, 0L);
                u2cVar2.e += j18;
                p2c p2cVar15 = u2cVar2.h;
                float f193 = (r3 - j16) / p2cVar15.e;
                if (f193 > 0.0f) {
                    f3 = 1.0f;
                    max = Math.min(1.0f - p2cVar15.h, f193);
                } else {
                    f3 = 1.0f;
                    max = Math.max(0.0f - p2cVar15.g, f193);
                }
                p2c p2cVar16 = u2cVar2.h;
                p2cVar16.g = Utilities.i(p2cVar16.g + max, f3, 0.0f);
                p2c p2cVar17 = u2cVar2.h;
                p2cVar17.h = Utilities.i(p2cVar17.h + max, f3, 0.0f);
                o2c o2cVar = u2cVar2.a;
                if (o2cVar != null) {
                    o2cVar.B(false, u2cVar2.h.g);
                    u2cVar2.a.a0(u2cVar2.h.h);
                }
                u2cVar2.invalidate();
            } else if (i43 == 8) {
                float f194 = u2cVar2.T;
                long j19 = u2cVar2.R;
                float f195 = (-j19) + 100;
                long j20 = u2cVar2.S;
                float f196 = j20;
                if (f194 < f195 / f196) {
                    i2 = -1;
                } else if (u2cVar2.U >= ((r8 + min) - 100) / f196) {
                    i2 = i;
                } else {
                    u2cVar2.o1 = 1.0f;
                    i2 = 0;
                }
                if (i2 != 0) {
                    if (u2cVar2.Q && (p2cVar = u2cVar2.h) != null) {
                        long j21 = j19 - (i2 * M4);
                        float f197 = p2cVar.h;
                        float f198 = p2cVar.e;
                        k = Utilities.k(j21, (long) ((f197 * f198) - (f194 * f196)), (long) ((p2cVar.g * f198) - (u2cVar2.U * f196)));
                        u2cVar2.R = k;
                    } else if (u2cVar2.H && u2cVar2.F) {
                        long j22 = j19 - (i2 * M4);
                        float f199 = u2cVar2.L;
                        float f200 = u2cVar2.I;
                        k = Utilities.k(j22, (long) ((f199 * f200) - (f194 * f196)), (long) ((u2cVar2.K * f200) - (u2cVar2.U * f196)));
                        u2cVar2.R = k;
                    } else {
                        k = Utilities.k(j19 - (i2 * M4), 0L, -(j20 - Math.min(u2cVar2.getBaseDuration(), u2cVar2.getMaxScrollDuration())));
                        u2cVar2.R = k;
                    }
                    float f201 = (-(k - j19)) / u2cVar2.S;
                    float min9 = f201 > 0.0f ? Math.min(1.0f - u2cVar2.U, f201) : Math.max(0.0f - u2cVar2.T, f201);
                    if (u2cVar2.h == null) {
                        float f202 = u2cVar2.e;
                        float f203 = u2cVar2.S;
                        u2cVar2.e = (long) Utilities.i((min9 * f203) + f202, f203, 0.0f);
                    }
                    u2cVar2.T = Utilities.i(u2cVar2.T + min9, 1.0f, 0.0f);
                    u2cVar2.U = Utilities.i(u2cVar2.U + min9, 1.0f, 0.0f);
                    o2c o2cVar2 = u2cVar2.a;
                    if (o2cVar2 != null) {
                        o2cVar2.X(u2cVar2.T);
                        u2cVar2.a.U(u2cVar2.U);
                        u2cVar2.a.p(u2cVar2.e, false);
                    }
                    u2cVar2.invalidate();
                } else {
                    u2cVar2.o1 = 1.0f;
                }
            } else {
                u2cVar2.o1 = 1.0f;
            }
        } else {
            u2cVar2.o1 = 1.0f;
        }
        int contentHeight3 = u2cVar2.getContentHeight();
        if (u2cVar2.c != contentHeight3) {
            u2cVar2.c = contentHeight3;
            Runnable runnable = u2cVar2.d;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void e(ViewGroup viewGroup, ayb aybVar, cn0 cn0Var, klb klbVar) {
        int i;
        int i2 = this.k1;
        final byte b = 0;
        final byte b2 = 2;
        try {
            if (i2 == 2 && this.O) {
                vwa vwaVar = new vwa(getContext(), 0);
                vwaVar.b = 0.0f;
                vwaVar.c = 1.5f;
                vwaVar.c(this.W);
                vwaVar.h = new zmc(this) { // from class: l2c
                    public final /* synthetic */ u2c b;

                    {
                        this.b = this;
                    }

                    @Override // zmc
                    public final void a(Object obj) {
                        byte b3 = b;
                        u2c u2cVar = this.b;
                        Float f = (Float) obj;
                        switch (b3) {
                            case 0:
                                u2cVar.getClass();
                                u2cVar.W = f.floatValue();
                                o2c o2cVar = u2cVar.a;
                                if (o2cVar != null) {
                                    o2cVar.n(f.floatValue());
                                    break;
                                }
                                break;
                            case 1:
                                u2cVar.getClass();
                                u2cVar.M = f.floatValue();
                                o2c o2cVar2 = u2cVar.a;
                                if (o2cVar2 != null) {
                                    o2cVar2.j(f.floatValue());
                                    break;
                                }
                                break;
                            default:
                                u2cVar.h.i = f.floatValue();
                                o2c o2cVar3 = u2cVar.a;
                                if (o2cVar3 != null) {
                                    o2cVar3.L(f.floatValue());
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
                float min2 = Math.min((i3 - i4) - i5, ((((bm.U1(this.U, 1.0f, this.g0.c) * this.S) + (this.R - this.f)) / min) * this.v1) + i4 + i5);
                t06 I = t06.I(viewGroup, aybVar, this);
                I.q(vwaVar);
                I.o(true);
                I.b(R.drawable.msg_delete, ii6.M0(2131744280, null), new k2c(this, (byte) 1), false);
                I.Y(5);
                I.l0 = true;
                I.d0((-(this.w1 - min2)) + bm.M(18.0f), this.G0.top);
                I.c0();
                I.U(cn0Var, -klbVar.getX(), -klbVar.getY());
                performHapticFeedback(0, 1);
            } else {
                final byte b3 = 1;
                if (i2 == 1 && this.F) {
                    vwa vwaVar2 = new vwa(getContext(), 0);
                    vwaVar2.b = 0.0f;
                    vwaVar2.c = 1.5f;
                    vwaVar2.c(this.M);
                    vwaVar2.h = new zmc(this) { // from class: l2c
                        public final /* synthetic */ u2c b;

                        {
                            this.b = this;
                        }

                        @Override // zmc
                        public final void a(Object obj) {
                            byte b32 = b3;
                            u2c u2cVar = this.b;
                            Float f = (Float) obj;
                            switch (b32) {
                                case 0:
                                    u2cVar.getClass();
                                    u2cVar.W = f.floatValue();
                                    o2c o2cVar = u2cVar.a;
                                    if (o2cVar != null) {
                                        o2cVar.n(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    u2cVar.getClass();
                                    u2cVar.M = f.floatValue();
                                    o2c o2cVar2 = u2cVar.a;
                                    if (o2cVar2 != null) {
                                        o2cVar2.j(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    u2cVar.h.i = f.floatValue();
                                    o2c o2cVar3 = u2cVar.a;
                                    if (o2cVar3 != null) {
                                        o2cVar3.L(f.floatValue());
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
                    float min4 = Math.min((i6 - i7) - i8, ((((bm.U1(this.L, 1.0f, this.e0.c) * this.I) + (this.J - this.f)) / min3) * this.v1) + i7 + i8);
                    t06 I2 = t06.I(viewGroup, aybVar, this);
                    I2.q(vwaVar2);
                    I2.o(true);
                    I2.b(R.drawable.msg_delete, ii6.M0(2131744044, null), new k2c(this, b2), false);
                    I2.Y(5);
                    I2.l0 = true;
                    I2.d0((-(this.w1 - min4)) + bm.M(18.0f), this.y0.top);
                    I2.c0();
                    I2.U(cn0Var, -klbVar.getX(), -klbVar.getY());
                    performHapticFeedback(0, 1);
                } else if (i2 == 0 && this.h != null) {
                    vwa vwaVar3 = new vwa(getContext(), 0);
                    vwaVar3.b = 0.0f;
                    vwaVar3.c = 1.5f;
                    vwaVar3.c(this.h.i);
                    vwaVar3.h = new zmc(this) { // from class: l2c
                        public final /* synthetic */ u2c b;

                        {
                            this.b = this;
                        }

                        @Override // zmc
                        public final void a(Object obj) {
                            byte b32 = b2;
                            u2c u2cVar = this.b;
                            Float f = (Float) obj;
                            switch (b32) {
                                case 0:
                                    u2cVar.getClass();
                                    u2cVar.W = f.floatValue();
                                    o2c o2cVar = u2cVar.a;
                                    if (o2cVar != null) {
                                        o2cVar.n(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    u2cVar.getClass();
                                    u2cVar.M = f.floatValue();
                                    o2c o2cVar2 = u2cVar.a;
                                    if (o2cVar2 != null) {
                                        o2cVar2.j(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    u2cVar.h.i = f.floatValue();
                                    o2c o2cVar3 = u2cVar.a;
                                    if (o2cVar3 != null) {
                                        o2cVar3.L(f.floatValue());
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    t06 I3 = t06.I(viewGroup, aybVar, this);
                    I3.q(vwaVar3);
                    I3.Y(5);
                    I3.l0 = true;
                    I3.d0(bm.M(18.0f), this.u0.top);
                    I3.c0();
                    I3.U(cn0Var, -klbVar.getX(), -klbVar.getY());
                    performHapticFeedback(0, 1);
                } else {
                    if (i2 != 3 || (i = this.l1) < 0) {
                        return;
                    }
                    ArrayList arrayList = this.s;
                    if (i >= arrayList.size()) {
                        return;
                    }
                    p2c p2cVar = (p2c) arrayList.get(this.l1);
                    vwa vwaVar4 = new vwa(getContext(), 0);
                    vwaVar4.b = 0.0f;
                    vwaVar4.c = 1.5f;
                    vwaVar4.c(p2cVar.i);
                    vwaVar4.h = new uo9(this, p2cVar, (byte) 22);
                    t06 I4 = t06.I(viewGroup, aybVar, this);
                    I4.q(vwaVar4);
                    I4.Y(5);
                    I4.l0 = true;
                    I4.d0(bm.M(18.0f), p2cVar.j.top);
                    I4.c0();
                    I4.U(cn0Var, -klbVar.getX(), -klbVar.getY());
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
        return (int) (this.A1 + (this.h != null ? getVideoHeight() + bm.M(4.0f) : 0.0f) + (this.s.isEmpty() ? 0.0f : getCollageHeight() + bm.M(4.0f)) + (this.F ? getRoundHeight() + bm.M(4.0f) : 0.0f) + (this.O ? bm.M(4.0f) + getAudioHeight() : 0.0f) + this.A1);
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
        return bm.X1(this.j0.c, bm.M(28.0f) + this.A1 + this.A1, getContentHeight());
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
        p2c p2cVar = this.h;
        if (p2cVar == null && !this.F) {
            long j5 = this.R;
            long k3 = Utilities.k(j5 + ((long) f), 0L, -(this.S - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.R = k3;
            float f5 = k3 - j5;
            this.T = Utilities.i(this.T - (f5 / this.S), 1.0f, 0.0f);
            this.U = Utilities.i(this.U - (f5 / this.S), 1.0f, 0.0f);
            o2c o2cVar = this.a;
            if (o2cVar != null) {
                o2cVar.X(this.T);
                this.a.U(this.U);
            }
        } else if (this.Q) {
            if (p2cVar != null) {
                float f6 = p2cVar.g;
                long j6 = p2cVar.e;
                f2 = j6 * f6;
                float f7 = p2cVar.h;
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
                o2c o2cVar2 = this.a;
                if (o2cVar2 != null) {
                    o2cVar2.X(this.T);
                    this.a.U(this.U);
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
                o2c o2cVar3 = this.a;
                if (o2cVar3 != null) {
                    o2cVar3.X(this.T);
                    this.a.U(this.U);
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
        o2c o2cVar4 = this.a;
        if (o2cVar4 != null) {
            o2cVar4.k0(this.R + ((long) (this.T * this.S)));
        }
        if (!this.n1) {
            o2c o2cVar5 = this.a;
            if (o2cVar5 != null) {
                o2cVar5.G(true);
                p2c p2cVar2 = this.h;
                if (p2cVar2 != null) {
                    long j18 = this.R + ((long) (this.T * this.S));
                    float f17 = p2cVar2.h;
                    float f18 = p2cVar2.e;
                    k2 = Utilities.k(j18, (long) (f17 * f18), (long) (p2cVar2.g * f18));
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
                o2c o2cVar6 = this.a;
                this.e = k2;
                o2cVar6.p(k2, false);
                return;
            }
            if (!this.s1) {
                return;
            }
        }
        p2c p2cVar3 = this.h;
        if (p2cVar3 != null) {
            long j21 = this.R + ((long) (this.T * this.S));
            float f22 = p2cVar3.h;
            float f23 = p2cVar3.e;
            k = Utilities.k(j21, (long) (f22 * f23), (long) (p2cVar3.g * f23));
            this.e = k;
        } else if (!this.F || p2cVar3 == null) {
            float f24 = this.T;
            long j22 = this.S;
            k = Utilities.k((long) (f24 * j22), j22, 0L);
            this.e = k;
        } else {
            long j23 = this.R + ((long) (this.T * this.S));
            float f25 = this.L;
            float f26 = p2cVar3.e;
            k = Utilities.k(j23, (long) (f25 * f26), (long) (this.K * f26));
            this.e = k;
        }
        o2c o2cVar7 = this.a;
        if (o2cVar7 != null) {
            o2cVar7.p(k, false);
        }
    }

    public final void i(p2c p2cVar, float f) {
        long k;
        long k2;
        long j;
        long j2;
        long j3;
        long j4;
        if (p2cVar != null) {
            p2c p2cVar2 = this.w;
            if (p2cVar2 != p2cVar && p2cVar2 != null) {
                if (this.n == this.s.indexOf(p2cVar)) {
                    p2c p2cVar3 = this.w;
                    float f2 = p2cVar3.e;
                    float f3 = p2cVar.h;
                    float f4 = p2cVar.e;
                    long j5 = (long) ((f2 * 1.0f) - (f3 * f4));
                    float f5 = p2cVar.g;
                    long j6 = (long) ((f2 * 0.0f) - (f5 * f4));
                    float min = Math.min(f3 - f5, ((p2cVar3.h - p2cVar3.g) * f2) / f4);
                    long j7 = p2cVar.f;
                    long j8 = (long) f;
                    long j9 = j7 + j8;
                    if (j9 > j5) {
                        float i = Utilities.i((((this.w.h * r2.e) - j7) - j8) / p2cVar.e, 1.0f, min);
                        p2cVar.h = i;
                        float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                        p2cVar.g = i2;
                        p2c p2cVar4 = this.w;
                        float f6 = p2cVar4.h;
                        float f7 = p2cVar4.e;
                        float f8 = p2cVar.h;
                        float f9 = p2cVar.e;
                        long j10 = (long) ((f6 * f7) - (f8 * f9));
                        long j11 = (long) ((p2cVar4.g * f7) - (i2 * f9));
                        if (j10 < j11) {
                            j4 = j11;
                            j3 = j10;
                        } else {
                            j3 = j11;
                            j4 = j10;
                        }
                        p2cVar.f = Utilities.k(p2cVar.f + j8, j4, j3);
                        o2c o2cVar = this.a;
                        if (o2cVar != null) {
                            o2cVar.R(p2cVar.g, p2cVar.a);
                            this.a.Z(p2cVar.h, p2cVar.a);
                        }
                    } else if (j9 < j6) {
                        float i3 = Utilities.i((((this.w.g * r2.e) - j7) - j8) / p2cVar.e, 1.0f - min, 0.0f);
                        p2cVar.g = i3;
                        float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                        p2cVar.h = i4;
                        p2c p2cVar5 = this.w;
                        float f10 = p2cVar5.h;
                        float f11 = p2cVar5.e;
                        float f12 = p2cVar.e;
                        long j12 = (long) ((f10 * f11) - (i4 * f12));
                        long j13 = (long) ((p2cVar5.g * f11) - (p2cVar.g * f12));
                        if (j12 < j13) {
                            j2 = j13;
                            j = j12;
                        } else {
                            j = j13;
                            j2 = j12;
                        }
                        p2cVar.f = Utilities.k(p2cVar.f + j8, j2, j);
                        o2c o2cVar2 = this.a;
                        if (o2cVar2 != null) {
                            o2cVar2.R(p2cVar.g, p2cVar.a);
                            this.a.Z(p2cVar.h, p2cVar.a);
                        }
                    } else {
                        p2cVar.f = j9;
                    }
                } else {
                    long j14 = p2cVar.f + ((long) f);
                    float baseDuration = getBaseDuration();
                    float f13 = p2cVar.e;
                    p2cVar.f = Utilities.k(j14, (long) (baseDuration - (p2cVar.h * f13)), (long) ((-p2cVar.g) * f13));
                }
            }
            invalidate();
            o2c o2cVar3 = this.a;
            if (o2cVar3 != null) {
                o2cVar3.f0(p2cVar.a, p2cVar.f);
            }
            if (!this.n1) {
                o2c o2cVar4 = this.a;
                if (o2cVar4 != null) {
                    o2cVar4.G(true);
                    p2c p2cVar6 = this.w;
                    if (p2cVar6 == p2cVar || p2cVar6 == null) {
                        float f14 = p2cVar.g;
                        long j15 = p2cVar.e;
                        k2 = Utilities.k((long) (f14 * j15), j15, 0L);
                    } else {
                        long j16 = p2cVar.f + ((long) (p2cVar.g * p2cVar.e));
                        float f15 = p2cVar6.h;
                        float f16 = p2cVar6.e;
                        k2 = Utilities.k(j16, (long) (f15 * f16), (long) (p2cVar6.g * f16));
                    }
                    p2c p2cVar7 = this.w;
                    if (p2cVar7 != p2cVar && p2cVar7 != null && Math.abs(this.e - k2) > 400) {
                        this.d1 = this.e;
                        this.c1.e(true, 1.0f);
                    }
                    o2c o2cVar5 = this.a;
                    this.e = k2;
                    o2cVar5.p(k2, false);
                    return;
                }
                if (!this.s1) {
                    return;
                }
            }
            p2c p2cVar8 = this.w;
            if (p2cVar8 == p2cVar || p2cVar8 == null) {
                float f17 = p2cVar.g;
                long j17 = p2cVar.e;
                k = Utilities.k((long) (f17 * j17), j17, 0L);
                this.e = k;
            } else {
                long j18 = p2cVar.f + ((long) (p2cVar.g * p2cVar.e));
                float f18 = p2cVar8.h;
                float f19 = p2cVar8.e;
                k = Utilities.k(j18, (long) (f18 * f19), (long) (p2cVar8.g * f19));
                this.e = k;
            }
            o2c o2cVar6 = this.a;
            if (o2cVar6 != null) {
                o2cVar6.p(k, false);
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
        p2c p2cVar = this.h;
        if (p2cVar == null) {
            long j5 = this.J;
            long k3 = Utilities.k(j5 + ((long) f), 0L, -(this.I - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.J = k3;
            float f2 = k3 - j5;
            this.K = Utilities.i(this.K - (f2 / this.I), 1.0f, 0.0f);
            this.L = Utilities.i(this.L - (f2 / this.I), 1.0f, 0.0f);
            o2c o2cVar = this.a;
            if (o2cVar != null) {
                o2cVar.F(this.K);
                this.a.e0(this.L);
            }
        } else if (this.H) {
            float f3 = p2cVar.h;
            float f4 = p2cVar.e;
            float f5 = this.L;
            float f6 = this.I;
            long j6 = (long) ((f3 * f4) - (f5 * f6));
            float f7 = p2cVar.g;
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
                p2c p2cVar2 = this.h;
                float f9 = p2cVar2.h;
                float f10 = p2cVar2.e;
                float f11 = this.L;
                float f12 = this.I;
                long j11 = (long) ((f9 * f10) - (f11 * f12));
                long j12 = (long) ((p2cVar2.g * f10) - (i2 * f12));
                if (j11 < j12) {
                    j4 = j12;
                    j3 = j11;
                } else {
                    j3 = j12;
                    j4 = j11;
                }
                this.J = Utilities.k(this.J + j9, j4, j3);
                o2c o2cVar2 = this.a;
                if (o2cVar2 != null) {
                    o2cVar2.F(this.K);
                    this.a.e0(this.L);
                }
            } else if (j10 < j7) {
                float i3 = Utilities.i((((this.h.g * r1.e) - j8) - j9) / this.I, 1.0f - min, 0.0f);
                this.K = i3;
                float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                this.L = i4;
                p2c p2cVar3 = this.h;
                float f13 = p2cVar3.h;
                float f14 = p2cVar3.e;
                float f15 = this.I;
                long j13 = (long) ((f13 * f14) - (i4 * f15));
                long j14 = (long) ((p2cVar3.g * f14) - (this.K * f15));
                if (j13 < j14) {
                    j2 = j14;
                    j = j13;
                } else {
                    j = j14;
                    j2 = j13;
                }
                this.J = Utilities.k(this.J + j9, j2, j);
                o2c o2cVar3 = this.a;
                if (o2cVar3 != null) {
                    o2cVar3.F(this.K);
                    this.a.e0(this.L);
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
        o2c o2cVar4 = this.a;
        if (o2cVar4 != null) {
            o2cVar4.P(this.J + ((long) (this.K * this.I)));
        }
        if (!this.n1) {
            o2c o2cVar5 = this.a;
            if (o2cVar5 != null) {
                o2cVar5.G(true);
                p2c p2cVar4 = this.h;
                if (p2cVar4 != null) {
                    long j16 = this.J + ((long) (this.K * this.I));
                    float f17 = p2cVar4.h;
                    float f18 = p2cVar4.e;
                    k2 = Utilities.k(j16, (long) (f17 * f18), (long) (p2cVar4.g * f18));
                } else {
                    float f19 = this.K;
                    long j17 = this.I;
                    k2 = Utilities.k((long) (f19 * j17), j17, 0L);
                }
                if (this.h != null && Math.abs(this.e - k2) > 400) {
                    this.d1 = this.e;
                    this.c1.e(true, 1.0f);
                }
                o2c o2cVar6 = this.a;
                this.e = k2;
                o2cVar6.p(k2, false);
                return;
            }
            if (!this.s1) {
                return;
            }
        }
        p2c p2cVar5 = this.h;
        if (p2cVar5 != null) {
            long j18 = this.J + ((long) (this.K * this.I));
            float f20 = p2cVar5.h;
            float f21 = p2cVar5.e;
            k = Utilities.k(j18, (long) (f20 * f21), (long) (p2cVar5.g * f21));
            this.e = k;
        } else {
            float f22 = this.K;
            long j19 = this.I;
            k = Utilities.k((long) (f22 * j19), j19, 0L);
            this.e = k;
        }
        o2c o2cVar7 = this.a;
        if (o2cVar7 != null) {
            o2cVar7.p(k, false);
        }
    }

    public final void k() {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        p2c p2cVar = this.h;
        float f = (p2cVar.h + p2cVar.g) / 2.0f;
        long j = p2cVar.e;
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
        p2c p2cVar = this.h;
        ArrayList arrayList = this.s;
        if (p2cVar == null && !this.O && arrayList.isEmpty()) {
            return false;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float f2 = ((f - this.z1) - this.y1) / this.v1;
        p2c p2cVar2 = this.w;
        long j = p2cVar2 != null ? (long) ((p2cVar2.g * p2cVar2.e) + p2cVar2.f) : 0L;
        float f3 = f2 * min;
        if (p2cVar2 == null) {
            j = this.h == null ? this.R : 0L;
        }
        long i = (long) Utilities.i((f3 - j) + this.f, getBaseDuration(), 0.0f);
        p2c p2cVar3 = this.h;
        if (p2cVar3 != null) {
            float f4 = i / p2cVar3.e;
            if (f4 < p2cVar3.g || f4 > p2cVar3.h) {
                return false;
            }
        }
        p2c p2cVar4 = this.w;
        if (p2cVar4 != null && (i < 0 || i >= ((long) ((p2cVar4.h - p2cVar4.g) * p2cVar4.e)))) {
            return false;
        }
        if (this.O && p2cVar3 == null && arrayList.isEmpty()) {
            float f5 = i / this.S;
            if (f5 < this.T || f5 > this.U) {
                return false;
            }
        }
        this.e = i;
        invalidate();
        o2c o2cVar = this.a;
        if (o2cVar != null) {
            o2cVar.p(i, z);
        }
        h0b h0bVar = this.e1;
        if (h0bVar != null) {
            bm.r(h0bVar);
            this.e1 = null;
        }
        if (!z) {
            return true;
        }
        h0b h0bVar2 = new h0b(this, i, (byte) 7);
        this.e1 = h0bVar2;
        bm.g3(h0bVar2, 150L);
        return true;
    }

    public final void n(String str, long j, long j2, float f, float f2, float f3, boolean z) {
        boolean z2;
        long j3;
        boolean z3;
        p2c p2cVar;
        if (TextUtils.equals(this.G, str)) {
            return;
        }
        s2c s2cVar = this.N;
        if (s2cVar != null) {
            s2cVar.a();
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
            if (getMeasuredWidth() <= 0 || this.N != null || ((p2cVar = this.h) != null && p2cVar.e < 1)) {
                z2 = false;
                j3 = j4;
                z3 = true;
            } else {
                String str2 = this.G;
                int i = this.w1;
                int i2 = this.z1;
                int i3 = (i - i2) - i2;
                int M = bm.M(38.0f);
                long j5 = this.I;
                Long valueOf = j5 > 2 ? Long.valueOf(j5) : null;
                p2c p2cVar2 = this.h;
                j3 = j4;
                z2 = false;
                z3 = true;
                this.N = new s2c(this, false, str2, i3, M, valueOf, p2cVar2 != null ? p2cVar2.e : getMaxScrollDuration(), -1L, -1L, new k2c(this, b));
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
        p2c p2cVar = this.h;
        if (TextUtils.equals(p2cVar == null ? null : p2cVar.d, str)) {
            return;
        }
        p2c p2cVar2 = this.h;
        if (p2cVar2 != null) {
            s2c s2cVar = p2cVar2.c;
            if (s2cVar != null) {
                s2cVar.a();
                this.h.c = null;
            }
            this.h = null;
        }
        if (str != null) {
            this.f = 0L;
            p2c p2cVar3 = new p2c(this);
            this.h = p2cVar3;
            p2cVar3.b = z;
            p2cVar3.d = str;
            p2cVar3.e = j;
            p2cVar3.i = f;
            p2cVar3.a(false);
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
        this.M0.setTextSize(bm.M(12.0f));
        this.Q0.setTextSize(bm.M(12.0f));
        int M = bm.M(12.0f);
        this.z1 = M;
        int M2 = bm.M(5.0f);
        this.A1 = M2;
        setPadding(M, M2, bm.M(12.0f), bm.M(5.0f));
        int size = View.MeasureSpec.getSize(i);
        this.w1 = size;
        int M3 = bm.M(388.0f);
        this.x1 = M3;
        setMeasuredDimension(size, M3);
        int M4 = bm.M(10.0f);
        this.y1 = M4;
        this.v1 = (this.w1 - (M4 << 1)) - (this.z1 << 1);
        p2c p2cVar = this.h;
        if (p2cVar != null && p2cVar.d != null && p2cVar.c == null) {
            p2cVar.a(false);
        }
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                p2c p2cVar2 = (p2c) obj;
                if (p2cVar2.d != null && p2cVar2.c == null) {
                    p2cVar2.a(false);
                    p2cVar2.b();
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
        h0b h0bVar;
        boolean z2;
        VelocityTracker velocityTracker;
        o2c o2cVar;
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
        float w;
        float w2;
        float w3;
        boolean z3;
        float w4;
        boolean z4;
        o2c o2cVar2;
        int i;
        float f;
        float f2;
        boolean z5;
        float f3;
        float i2;
        o2c o2cVar3;
        o2c o2cVar4;
        float f4;
        float f5;
        p2c p2cVar = this.h;
        ArrayList arrayList = this.s;
        if (p2cVar != null || !arrayList.isEmpty() || this.O || this.F) {
            float timelineHeight = this.x1 - getTimelineHeight();
            if (motionEvent.getAction() != 0 || motionEvent.getY() >= timelineHeight) {
                long currentTimeMillis = System.currentTimeMillis();
                int action = motionEvent.getAction();
                b4a b4aVar = this.X0;
                o6b o6bVar = this.Z0;
                if (action == 0) {
                    h0b h0bVar2 = this.e1;
                    if (h0bVar2 != null) {
                        bm.r(h0bVar2);
                        this.e1 = null;
                    }
                    b4aVar.a();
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
                            if (motionEvent.getY() > (f7 - getVideoHeight()) - bm.M(2.0f)) {
                                this.k1 = 0;
                            }
                        } else {
                            f4 = 4.0f;
                        }
                        i3 = (int) (f7 - (getVideoHeight() + bm.M(f4)));
                    }
                    if (this.k1 == -1 && !arrayList.isEmpty()) {
                        int i4 = 0;
                        while (i4 < arrayList.size()) {
                            f5 = f6;
                            float X1 = bm.X1(((p2c) arrayList.get(i4)).k.c, bm.M(28.0f), bm.M(38.0f));
                            float f8 = i3;
                            if (motionEvent.getY() < f8 && motionEvent.getY() > (f8 - X1) - bm.M(f5)) {
                                this.k1 = 3;
                                this.l1 = i4;
                                break;
                            }
                            i3 = (int) (f8 - (X1 + bm.M(f4)));
                            i4++;
                            f6 = f5;
                        }
                    }
                    f5 = f6;
                    if (this.k1 == -1 && this.F) {
                        float f9 = i3;
                        if (motionEvent.getY() < f9 && motionEvent.getY() > (f9 - getRoundHeight()) - bm.M(f5)) {
                            this.k1 = 1;
                        }
                        i3 = (int) (f9 - (getRoundHeight() + bm.M(f4)));
                    }
                    if (this.k1 == -1 && this.O) {
                        float f10 = i3;
                        if (motionEvent.getY() < f10 && motionEvent.getY() > (f10 - getAudioHeight()) - bm.M(f5)) {
                            this.k1 = 2;
                        }
                        getAudioHeight();
                        Typeface typeface = bm.a;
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
                        bm.r(o6bVar);
                        bm.g3(o6bVar, ViewConfiguration.getLongPressTimeout());
                    }
                } else if (motionEvent.getAction() == 2) {
                    float x = motionEvent.getX() - this.h1;
                    if (this.k0 && (this.n1 || Math.abs(x) > bm.e)) {
                        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
                        p2c p2cVar2 = this.h;
                        if (p2cVar2 != null) {
                            int i6 = this.i1;
                            if (i6 == 1) {
                                this.f = (long) Utilities.i(this.f - ((x / this.v1) * min), p2cVar2.e - min, 0.0f);
                                invalidate();
                                if (!this.n1) {
                                    this.o1 = 1.0f;
                                }
                                this.n1 = true;
                                this.m1 = false;
                            } else if (i6 == 2 || i6 == 3 || i6 == 4) {
                                float f11 = p2cVar2.e;
                                float f12 = (min / f11) * (x / this.v1);
                                if (i6 == 2) {
                                    p2cVar2.g = Utilities.i(p2cVar2.g + f12, p2cVar2.h - (1000.0f / f11), 0.0f);
                                    o2c o2cVar5 = this.a;
                                    if (o2cVar5 != null) {
                                        o2cVar5.B(false, this.h.g);
                                    }
                                    p2c p2cVar3 = this.h;
                                    float f13 = p2cVar3.h - p2cVar3.g;
                                    float f14 = f();
                                    p2c p2cVar4 = this.h;
                                    if (f13 > f14 / p2cVar4.e) {
                                        p2cVar4.h = e37.w(f(), this.h.e, p2cVar4.g, 1.0f);
                                        o2c o2cVar6 = this.a;
                                        if (o2cVar6 != null) {
                                            o2cVar6.a0(this.h.h);
                                        }
                                    }
                                } else if (i6 == 3) {
                                    p2cVar2.h = Utilities.i(p2cVar2.h + f12, 1.0f, (1000.0f / f11) + p2cVar2.g);
                                    o2c o2cVar7 = this.a;
                                    if (o2cVar7 != null) {
                                        o2cVar7.a0(this.h.h);
                                    }
                                    p2c p2cVar5 = this.h;
                                    float f15 = p2cVar5.h - p2cVar5.g;
                                    float f16 = f();
                                    p2c p2cVar6 = this.h;
                                    if (f15 > f16 / p2cVar6.e) {
                                        p2cVar6.g = ds1.w(f(), this.h.e, p2cVar6.h, 0.0f);
                                        o2c o2cVar8 = this.a;
                                        if (o2cVar8 != null) {
                                            o2cVar8.B(false, this.h.g);
                                        }
                                    }
                                } else if (i6 == 4) {
                                    float min2 = f12 > 0.0f ? Math.min(1.0f - p2cVar2.h, f12) : Math.max(-p2cVar2.g, f12);
                                    p2c p2cVar7 = this.h;
                                    float f17 = p2cVar7.g + min2;
                                    p2cVar7.g = f17;
                                    p2cVar7.h += min2;
                                    o2c o2cVar9 = this.a;
                                    if (o2cVar9 != null) {
                                        o2cVar9.B(false, f17);
                                        this.a.a0(this.h.h);
                                    }
                                }
                                float f18 = this.e;
                                p2c p2cVar8 = this.h;
                                float f19 = p2cVar8.e;
                                float f20 = f18 / f19;
                                float f21 = p2cVar8.g;
                                if (f20 < f21 || f20 > p2cVar8.h) {
                                    long j5 = (long) (f21 * f19);
                                    this.e = j5;
                                    o2c o2cVar10 = this.a;
                                    if (o2cVar10 != null) {
                                        o2cVar10.p(j5, false);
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
                                p2c p2cVar9 = this.h;
                                if (p2cVar9 != null) {
                                    w2 = zu2.B((p2cVar9.g * p2cVar9.e) + this.f, this.R, f23, f24);
                                } else {
                                    p2c p2cVar10 = this.w;
                                    if (p2cVar10 != null) {
                                        w2 = zu2.B((p2cVar10.g * p2cVar10.e) + this.f, this.R, f23, f24);
                                    } else if (this.F) {
                                        w2 = zu2.B((this.K * this.I) + this.f, this.R, f23, f24);
                                    } else {
                                        w2 = ds1.w(f(), this.S, this.U, f24);
                                        if (!this.p1 && f22 < 0.0f && this.T <= this.U - (f() / this.S)) {
                                            this.i1 = 8;
                                        }
                                    }
                                }
                                float f25 = this.T;
                                float i8 = Utilities.i(f25 + f22, g, w2);
                                this.T = i8;
                                if (Math.abs(f25 - i8) > 0.01f) {
                                    this.p1 = true;
                                }
                                o2c o2cVar11 = this.a;
                                if (o2cVar11 != null) {
                                    o2cVar11.k0(this.R + ((long) (this.T * this.S)));
                                }
                                o2c o2cVar12 = this.a;
                                if (o2cVar12 != null) {
                                    o2cVar12.X(this.T);
                                }
                            } else if (i7 == 7) {
                                float min3 = Math.min(1.0f, Math.max(0L, (this.f - this.R) + min) / this.S);
                                float f26 = this.T;
                                float g2 = g();
                                float f27 = this.S;
                                float f28 = (g2 / f27) + f26;
                                p2c p2cVar11 = this.h;
                                if (p2cVar11 != null) {
                                    w = Math.min(min3, (((p2cVar11.h * p2cVar11.e) + this.f) - this.R) / f27);
                                } else {
                                    p2c p2cVar12 = this.w;
                                    if (p2cVar12 != null) {
                                        w = Math.min(min3, (((p2cVar12.h * p2cVar12.e) + this.f) - this.R) / f27);
                                    } else if (this.F) {
                                        w = Math.min(min3, (((this.L * this.I) + this.f) - this.R) / f27);
                                    } else {
                                        w = e37.w(f(), this.S, this.T, min3);
                                        if (!this.p1 && f22 > 0.0f) {
                                            if (this.U >= (f() / this.S) + this.T) {
                                                this.i1 = 8;
                                            }
                                        }
                                    }
                                }
                                float f29 = this.U;
                                float i9 = Utilities.i(f29 + f22, w, f28);
                                this.U = i9;
                                if (Math.abs(f29 - i9) > 0.01f) {
                                    this.p1 = true;
                                }
                                o2c o2cVar13 = this.a;
                                if (o2cVar13 != null) {
                                    o2cVar13.U(this.U);
                                }
                            }
                            if (this.i1 == 8) {
                                float min4 = f22 > 0.0f ? Math.min(Math.max(0.0f, Math.min(1.0f, Math.max(0L, (this.f - this.R) + min) / this.S) - this.U), f22) : Math.max(Math.min(0.0f, (Math.max(0L, this.f - this.R) / this.S) - this.T), f22);
                                float f30 = this.T + min4;
                                this.T = f30;
                                this.U += min4;
                                o2c o2cVar14 = this.a;
                                if (o2cVar14 != null) {
                                    o2cVar14.X(f30);
                                    this.a.k0(this.R + ((long) (this.T * this.S)));
                                    this.a.U(this.U);
                                }
                                o2c o2cVar15 = this.a;
                                if (o2cVar15 != null) {
                                    o2cVar15.G(true);
                                }
                            }
                            if (this.h == null && !this.F) {
                                this.e = (long) (this.T * this.S);
                                o2c o2cVar16 = this.a;
                                if (o2cVar16 != null) {
                                    o2cVar16.G(true);
                                    this.a.p(this.e, false);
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
                                p2c p2cVar13 = this.h;
                                if (p2cVar13 != null) {
                                    w4 = zu2.B((p2cVar13.g * p2cVar13.e) + this.f, this.J, f32, f33);
                                } else {
                                    p2c p2cVar14 = this.w;
                                    if (p2cVar14 != null) {
                                        w4 = zu2.B((p2cVar14.g * p2cVar14.e) + this.f, this.J, f32, f33);
                                    } else {
                                        w4 = ds1.w(f(), this.I, this.L, f33);
                                        if (!this.p1 && f31 < 0.0f && this.K <= this.L - (f() / this.I)) {
                                            this.i1 = 8;
                                        }
                                    }
                                }
                                float f34 = this.K;
                                float i10 = Utilities.i(f34 + f31, g3, w4);
                                this.K = i10;
                                if (Math.abs(f34 - i10) > 0.01f) {
                                    this.p1 = true;
                                }
                                o2c o2cVar17 = this.a;
                                if (o2cVar17 != null) {
                                    o2cVar17.P(this.J + ((long) (this.K * this.I)));
                                }
                                o2c o2cVar18 = this.a;
                                if (o2cVar18 != null) {
                                    o2cVar18.F(this.K);
                                }
                            } else if (i7 == 11) {
                                float min5 = Math.min(1.0f, Math.max(0L, (this.f - this.J) + min) / this.I);
                                float f35 = this.K;
                                float g4 = g();
                                float f36 = this.I;
                                float f37 = (g4 / f36) + f35;
                                p2c p2cVar15 = this.h;
                                if (p2cVar15 != null) {
                                    min5 = Math.min(min5, (((p2cVar15.h * p2cVar15.e) + this.f) - this.J) / f36);
                                }
                                p2c p2cVar16 = this.w;
                                if (p2cVar16 != null) {
                                    w3 = Math.min(min5, (((p2cVar16.h * p2cVar16.e) + this.f) - this.J) / this.I);
                                } else {
                                    w3 = e37.w(f(), this.I, this.K, min5);
                                    if (!this.p1 && f31 > 0.0f) {
                                        if (this.L >= (f() / this.I) + this.K) {
                                            this.i1 = 8;
                                        }
                                    }
                                }
                                float f38 = this.L;
                                float i11 = Utilities.i(f38 + f31, w3, f37);
                                this.L = i11;
                                if (Math.abs(f38 - i11) > 0.01f) {
                                    this.p1 = true;
                                }
                                o2c o2cVar19 = this.a;
                                if (o2cVar19 != null) {
                                    o2cVar19.e0(this.L);
                                }
                            }
                            if (this.i1 == 12) {
                                float min6 = f31 > 0.0f ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - this.J) + min) / this.I) - this.L, f31) : Math.max((Math.max(0L, this.f - this.J) / this.I) - this.K, f31);
                                float f39 = this.K + min6;
                                this.K = f39;
                                this.L += min6;
                                o2c o2cVar20 = this.a;
                                if (o2cVar20 != null) {
                                    o2cVar20.F(f39);
                                    this.a.P(this.J + ((long) (this.K * this.I)));
                                    this.a.e0(this.L);
                                }
                                o2c o2cVar21 = this.a;
                                if (o2cVar21 != null) {
                                    o2cVar21.G(true);
                                }
                            }
                            if (this.h == null) {
                                this.e = (long) (this.K * this.I);
                                o2c o2cVar22 = this.a;
                                if (o2cVar22 != null) {
                                    o2cVar22.G(true);
                                    z3 = false;
                                    this.a.p(this.e, false);
                                    invalidate();
                                    if (!this.n1) {
                                        this.o1 = 1.0f;
                                    }
                                    this.n1 = true;
                                    this.m1 = z3;
                                }
                            }
                            z3 = false;
                            invalidate();
                            if (!this.n1) {
                            }
                            this.n1 = true;
                            this.m1 = z3;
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
                                        i((p2c) arrayList.get(this.j1), (x / this.v1) * min);
                                        if (!this.n1) {
                                            this.o1 = 1.0f;
                                        }
                                        this.n1 = true;
                                        this.m1 = false;
                                    } else if (this.m1) {
                                        m(currentTimeMillis - this.f1 < 350, motionEvent.getX());
                                        if (this.n1 || (o2cVar2 = this.a) == null) {
                                            z4 = true;
                                        } else {
                                            z4 = true;
                                            o2cVar2.G(true);
                                        }
                                        if (!this.n1) {
                                            this.o1 = 1.0f;
                                        }
                                        this.n1 = z4;
                                    }
                                }
                            } else {
                                p2c p2cVar17 = (p2c) arrayList.get(this.j1);
                                float f40 = (min / p2cVar17.e) * (x / this.v1);
                                int i15 = this.i1;
                                if (i15 == 13) {
                                    float g5 = p2cVar17.h - (g() / p2cVar17.e);
                                    float max3 = Math.max(0L, this.f - p2cVar17.f) / p2cVar17.e;
                                    if (p2cVar17 == this.w) {
                                        f = f40;
                                        max3 = ds1.w(f(), p2cVar17.e, p2cVar17.h, max3);
                                        if (!this.p1 && f < 0.0f) {
                                            f2 = 0.0f;
                                            if (p2cVar17.g <= p2cVar17.h - (f() / p2cVar17.e)) {
                                                this.i1 = 15;
                                            }
                                            f3 = p2cVar17.g;
                                            i2 = Utilities.i(f3 + f, g5, max3);
                                            p2cVar17.g = i2;
                                            if (Math.abs(f3 - i2) > 0.01f) {
                                                this.p1 = true;
                                            }
                                            o2cVar3 = this.a;
                                            if (o2cVar3 != null) {
                                                o2cVar3.f0(p2cVar17.a, p2cVar17.f);
                                            }
                                            o2cVar4 = this.a;
                                            if (o2cVar4 != null) {
                                                o2cVar4.R(p2cVar17.g, p2cVar17.a);
                                            }
                                        }
                                    } else {
                                        f = f40;
                                    }
                                    f2 = 0.0f;
                                    f3 = p2cVar17.g;
                                    i2 = Utilities.i(f3 + f, g5, max3);
                                    p2cVar17.g = i2;
                                    if (Math.abs(f3 - i2) > 0.01f) {
                                    }
                                    o2cVar3 = this.a;
                                    if (o2cVar3 != null) {
                                    }
                                    o2cVar4 = this.a;
                                    if (o2cVar4 != null) {
                                    }
                                } else {
                                    f = f40;
                                    f2 = 0.0f;
                                    if (i15 == 14) {
                                        float min7 = Math.min(1.0f, Math.max(0L, (this.f - p2cVar17.f) + min) / p2cVar17.e);
                                        float g6 = (g() / p2cVar17.e) + p2cVar17.g;
                                        if (p2cVar17 == this.w) {
                                            min7 = e37.w(f(), p2cVar17.e, p2cVar17.g, min7);
                                            if (!this.p1 && f > 0.0f) {
                                                if (p2cVar17.h >= (f() / p2cVar17.e) + p2cVar17.g) {
                                                    this.i1 = 15;
                                                }
                                            }
                                        }
                                        float f41 = p2cVar17.h;
                                        float i16 = Utilities.i(f41 + f, min7, g6);
                                        p2cVar17.h = i16;
                                        if (Math.abs(f41 - i16) > 0.01f) {
                                            this.p1 = true;
                                        }
                                        o2c o2cVar23 = this.a;
                                        if (o2cVar23 != null) {
                                            o2cVar23.Z(p2cVar17.h, p2cVar17.a);
                                        }
                                    }
                                }
                                if (this.i1 == 15) {
                                    float min8 = f > f2 ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - p2cVar17.f) + min) / p2cVar17.e) - p2cVar17.h, f) : Math.max((Math.max(0L, this.f - p2cVar17.f) / p2cVar17.e) - p2cVar17.g, f);
                                    float f42 = p2cVar17.g + min8;
                                    p2cVar17.g = f42;
                                    p2cVar17.h += min8;
                                    o2c o2cVar24 = this.a;
                                    if (o2cVar24 != null) {
                                        o2cVar24.R(f42, p2cVar17.a);
                                        this.a.f0(p2cVar17.a, p2cVar17.f);
                                        this.a.Z(p2cVar17.h, p2cVar17.a);
                                    }
                                    o2c o2cVar25 = this.a;
                                    if (o2cVar25 != null) {
                                        z5 = true;
                                        o2cVar25.G(true);
                                        invalidate();
                                        if (!this.n1) {
                                            this.o1 = 1.0f;
                                        }
                                        this.n1 = z5;
                                        this.m1 = false;
                                    }
                                }
                                z5 = true;
                                invalidate();
                                if (!this.n1) {
                                }
                                this.n1 = z5;
                                this.m1 = false;
                            }
                        }
                        this.h1 = motionEvent.getX();
                    }
                    if (this.n1) {
                        bm.r(o6bVar);
                    }
                    int i17 = this.i1;
                    if ((i17 == 1 || i17 == 5 || i17 == 8) && (velocityTracker6 = this.q1) != null) {
                        velocityTracker6.addMovement(motionEvent);
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    bm.r(o6bVar);
                    b4aVar.a();
                    if (motionEvent.getAction() == 1) {
                        if ((System.currentTimeMillis() - this.g1 > ViewConfiguration.getTapTimeout() || this.n1) && this.k0) {
                            int i18 = this.i1;
                            if (i18 == 16 && (velocityTracker5 = this.q1) != null) {
                                velocityTracker5.computeCurrentVelocity(1000);
                                int xVelocity = (int) this.q1.getXVelocity();
                                this.r1 = true;
                                if (this.h != null && Math.abs(xVelocity) > bm.M(100.0f)) {
                                    long min9 = Math.min(this.h.e, getMaxScrollDuration());
                                    int i19 = this.z1;
                                    float f43 = i19;
                                    float f44 = min9;
                                    float f45 = this.v1;
                                    int i20 = (int) (((this.f / f44) * f45) + f43);
                                    int B = (int) o40.B(this.h.e - min9, f44, f45, f43);
                                    this.s1 = true;
                                    this.t1 = i20;
                                    this.X0.c(i20, 0, -xVelocity, 0, i19, B, 0, 0);
                                    z = false;
                                }
                            } else if (i18 == 1 && (velocityTracker4 = this.q1) != null) {
                                velocityTracker4.computeCurrentVelocity(1000);
                                int xVelocity2 = (int) this.q1.getXVelocity();
                                this.r1 = true;
                                if (this.h != null && Math.abs(xVelocity2) > bm.M(100.0f)) {
                                    long min10 = Math.min(this.h.e, getMaxScrollDuration());
                                    int i21 = this.z1;
                                    float f46 = i21;
                                    float f47 = min10;
                                    float f48 = this.v1;
                                    int i22 = (int) (((this.f / f47) * f48) + f46);
                                    int B2 = (int) o40.B(this.h.e - min10, f47, f48, f46);
                                    this.s1 = true;
                                    this.t1 = i22;
                                    this.X0.c(i22, 0, -xVelocity2, 0, i21, B2, 0, 0);
                                    z = false;
                                }
                            } else if ((i18 == 5 || (i18 == 8 && !this.n1)) && this.Q && (velocityTracker2 = this.q1) != null) {
                                velocityTracker2.computeCurrentVelocity(this.h == null ? 1500 : 1000);
                                int xVelocity3 = (int) this.q1.getXVelocity();
                                this.r1 = false;
                                if (Math.abs(xVelocity3) > bm.M(100.0f)) {
                                    float min11 = Math.min(getBaseDuration(), getMaxScrollDuration());
                                    int i23 = (int) (((this.R / min11) * this.v1) + this.z1 + this.y1);
                                    p2c p2cVar18 = this.h;
                                    if (p2cVar18 != null) {
                                        float f49 = p2cVar18.h;
                                        float f50 = p2cVar18.e;
                                        j = (long) ((p2cVar18.g * f50) - this.S);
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
                                    this.X0.c(i23, 0, xVelocity3, 0, (int) (((j / min11) * f54) + f53), (int) o40.B(j2, min11, f54, f53), 0, 0);
                                    z = false;
                                }
                            } else if ((i18 == 9 || (i18 == 12 && !this.n1)) && this.H && (velocityTracker3 = this.q1) != null) {
                                velocityTracker3.computeCurrentVelocity(this.h == null ? 1500 : 1000);
                                int xVelocity4 = (int) this.q1.getXVelocity();
                                this.r1 = false;
                                if (Math.abs(xVelocity4) > bm.M(100.0f)) {
                                    float min12 = Math.min(getBaseDuration(), getMaxScrollDuration());
                                    int i24 = (int) (((this.J / min12) * this.v1) + this.z1 + this.y1);
                                    p2c p2cVar19 = this.h;
                                    if (p2cVar19 != null) {
                                        float f55 = p2cVar19.h;
                                        float f56 = p2cVar19.e;
                                        j3 = (long) ((p2cVar19.g * f56) - this.I);
                                        j4 = (long) ((f55 * f56) - 0.0f);
                                    } else {
                                        j3 = -(this.I - Math.min(getBaseDuration(), getMaxScrollDuration()));
                                        j4 = 0;
                                    }
                                    this.s1 = true;
                                    this.t1 = i24;
                                    float f57 = this.z1 + this.y1;
                                    float f58 = this.v1;
                                    this.X0.c(i24, 0, xVelocity4, 0, (int) (((j3 / min12) * f58) + f57), (int) o40.B(j4, min12, f58, f57), 0, 0);
                                    z = false;
                                }
                            }
                            h0bVar = this.e1;
                            if (h0bVar != null) {
                                bm.r(h0bVar);
                                this.e1 = null;
                            }
                            if (this.n1 || !z || (o2cVar = this.a) == null) {
                                z2 = false;
                            } else {
                                z2 = false;
                                o2cVar.G(false);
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
                                            this.a.c(((p2c) arrayList.get(this.l1)).a);
                                        }
                                        invalidate();
                                    }
                                }
                                if (i25 == 2 && !this.Q) {
                                    this.Q = true;
                                    this.H = false;
                                    o2c o2cVar26 = this.a;
                                    if (o2cVar26 != null) {
                                        o2cVar26.Q(false);
                                    }
                                    invalidate();
                                } else if (i25 == 1 && !this.H) {
                                    this.Q = false;
                                    this.H = true;
                                    o2c o2cVar27 = this.a;
                                    if (o2cVar27 != null) {
                                        o2cVar27.Q(true);
                                    }
                                    invalidate();
                                } else if (i25 != 2 && this.Q) {
                                    this.Q = false;
                                    this.H = false;
                                    o2c o2cVar28 = this.a;
                                    if (o2cVar28 != null) {
                                        o2cVar28.Q(false);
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
                                    o2c o2cVar29 = this.a;
                                    if (o2cVar29 != null) {
                                        o2cVar29.Q(false);
                                    }
                                    invalidate();
                                }
                            } else {
                                long i28 = (long) Utilities.i(((((motionEvent.getX() - this.z1) - this.y1) / this.v1) * Math.min(getBaseDuration(), getMaxScrollDuration())) + this.f, getBaseDuration(), 0.0f);
                                p2c p2cVar20 = this.h;
                                float f59 = p2cVar20.h - p2cVar20.g;
                                p2cVar20.g = (1.0f - f59) * (i28 / getBaseDuration());
                                p2c p2cVar21 = this.h;
                                float f60 = p2cVar21.g;
                                p2cVar21.h = f59 + f60;
                                o2c o2cVar30 = this.a;
                                if (o2cVar30 != null) {
                                    o2cVar30.B(true, f60);
                                    this.a.a0(this.h.h);
                                }
                                invalidate();
                            }
                        } else if (this.k1 == 10 && (runnable = this.b) != null) {
                            runnable.run();
                        }
                    }
                    z = true;
                    h0bVar = this.e1;
                    if (h0bVar != null) {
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
                this.b0 = new n2c(this, this.P, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                this.V = false;
                this.h0.e(true, 1.0f);
            }
        }
    }

    public final void q() {
        ona onaVar = new ona((byte) 13);
        ArrayList arrayList = this.s;
        Collections.sort(arrayList, onaVar);
        p2c p2cVar = arrayList.isEmpty() ? null : (p2c) arrayList.get(0);
        this.w = p2cVar;
        if (p2cVar != null) {
            long j = p2cVar.f;
        }
    }

    public void setCollage(ArrayList<gib> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        s2c s2cVar;
        int i = 0;
        while (true) {
            arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            p2c p2cVar = (p2c) arrayList2.get(i);
            if (p2cVar != null && (s2cVar = p2cVar.c) != null) {
                s2cVar.a();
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
            n2c n2cVar = (n2c) arrayList3.get(i2);
            if (n2cVar != null) {
                n2cVar.a();
            }
            i2++;
        }
        arrayList3.clear();
        this.i0.e(true, 1.0f);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(null);
                gib gibVar = arrayList.get(i3);
                if (gibVar.K) {
                    p2c p2cVar2 = new p2c(this);
                    p2cVar2.a = i3;
                    p2cVar2.b = false;
                    p2cVar2.d = gibVar.L.getAbsolutePath();
                    p2cVar2.e = gibVar.h0;
                    p2cVar2.f = gibVar.X;
                    p2cVar2.i = gibVar.P;
                    p2cVar2.g = gibVar.V;
                    p2cVar2.h = gibVar.W;
                    p2cVar2.a(false);
                    p2cVar2.b();
                    arrayList2.add(p2cVar2);
                }
            }
        }
        q();
        this.n = 0;
    }

    public void setDelegate(o2c o2cVar) {
        this.a = o2cVar;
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
        p2c p2cVar = this.h;
        if (p2cVar != null) {
            if (j < this.e) {
                float f = j;
                float f2 = p2cVar.e;
                if (f <= (p2cVar.g * f2) + 240.0f) {
                }
            }
        }
        if (this.O && !this.F && p2cVar == null) {
            if (j < this.e) {
                float f3 = j;
                float f4 = this.S;
                if (f3 <= (this.T * f4) + 240.0f) {
                }
            }
        }
        if (this.F && p2cVar == null) {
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
        p2c p2cVar = this.h;
        if (p2cVar == null) {
            return;
        }
        p2cVar.g = f;
        invalidate();
    }

    public void setVideoRight(float f) {
        p2c p2cVar = this.h;
        if (p2cVar == null) {
            return;
        }
        p2cVar.h = f;
        invalidate();
    }
}
