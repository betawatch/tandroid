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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class fbc extends View {
    private final Path A0;
    public int A1;
    public final RectF B0;
    public int B1;
    private final Path C0;
    public int C1;
    public final Paint D0;
    public int D1;
    public final Paint E0;
    public final Paint F0;
    public final Paint G0;
    private final Path H;
    public final Paint H0;
    public boolean I;
    public final TextPaint I0;
    public String J;
    public final RectF J0;
    public boolean K;
    private final Path K0;
    public long L;
    public final Paint L0;
    public long M;
    public final ebc M0;
    public float N;
    public final Paint N0;
    public float O;
    public final Drawable O0;
    public float P;
    public final TextPaint P0;
    public dbc Q;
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
    public zac a;
    public float a0;
    public final tba a1;
    public Runnable b;
    public boolean b0;
    public boolean b1;
    public int c;
    public float c0;
    public final keb c1;
    public Runnable d;
    public boolean d0;
    public long d1;
    public long e;
    public yac e0;
    public long e1;
    public long f;
    public int f0;
    public final hn f1;
    public final hn g0;
    public long g1;
    public abc h;
    public final hn h0;
    public hw9 h1;
    public final hn i0;
    public long i1;
    public final hn j0;
    public long j1;
    public final hn k0;
    public float k1;
    public final hn l0;
    public int l1;
    public final hn m0;
    public int m1;
    public int n;
    public boolean n0;
    public int n1;
    public final tn0 o0;
    public int o1;
    public final xn0 p0;
    public boolean p1;
    public final xn0 q0;
    public boolean q1;
    public final ArrayList r;
    public final xn0 r0;
    public float r1;
    public final ArrayList s;
    public final RectF s0;
    public boolean s1;
    private final Path t0;
    public VelocityTracker t1;
    public final y2c u0;
    public boolean u1;
    public final Drawable v0;
    public boolean v1;
    public abc w;
    public final ebc w0;
    public int w1;
    public final Paint x;
    public final RectF x0;
    public final float[] x1;
    private final Path y;
    public final Paint y0;
    public int y1;
    private final Path z0;
    public int z1;

    public fbc(Context context, ViewGroup viewGroup, etb etbVar, f6c f6cVar, tn0 tn0Var) {
        super(context);
        this.n = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new Paint(3);
        this.y = new Path();
        this.H = new Path();
        this.f0 = 1;
        i83 i83Var = i83.h;
        this.g0 = new hn(this, 0L, 360L, i83Var);
        this.h0 = new hn(360L, this, i83Var);
        this.i0 = new hn(this, 0L, 360L, i83Var);
        this.j0 = new hn(360L, this, i83Var);
        this.k0 = new hn(this, 0L, 360L, i83Var);
        this.l0 = new hn(this, 0L, 360L, i83Var);
        this.m0 = new hn(this, 0L, 320L, i83Var);
        this.n0 = true;
        this.s0 = new RectF();
        this.t0 = new Path();
        this.w0 = new ebc();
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
        this.M0 = new ebc();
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
        this.a1 = new tba(getContext(), null);
        this.d1 = -1L;
        this.e1 = -1L;
        this.f1 = new hn(0.0f, this, 0L, 340L, i83Var);
        this.g1 = -1L;
        this.l1 = -1;
        this.m1 = -1;
        this.n1 = -1;
        this.o1 = -1;
        this.r1 = 1.0f;
        this.u1 = true;
        this.v1 = false;
        this.x1 = new float[8];
        paint7.setColor(ConnectionsManager.DEFAULT_DATACENTER_ID);
        textPaint2.setTextSize(cm.M(12.0f));
        textPaint2.setTypeface(cm.o());
        textPaint2.setColor(-1);
        textPaint3.setTextSize(cm.M(12.0f));
        textPaint3.setColor(-1);
        paint6.setColor(1090519039);
        paint8.setShader(linearGradient);
        paint8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        paint.setShadowLayer(cm.M(1.0f), 0.0f, cm.M(1.0f), 436207616);
        textPaint.setTextSize(cm.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(cm.M(2.0f), 0.0f, cm.M(2.0f), TLObject.FLAG_30);
        textPaint.setTypeface(cm.o());
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint3.setColor(-16777216);
        paint5.setColor(-1);
        paint4.setColor(637534208);
        this.u0 = new y2c(on6.M0(2131743977, null), 12.0f, cm.o());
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
        this.c1 = new keb((Object) this, (Object) viewGroup, (Object) f6cVar, (Object) tn0Var, (Object) etbVar, (byte) 7);
    }

    private float getAudioHeight() {
        return cm.X1(this.j0.d(this.T), cm.M(28.0f), cm.M(38.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getBaseDuration() {
        abc abcVar = this.h;
        if (abcVar != null) {
            return Math.max(1L, abcVar.e);
        }
        abc abcVar2 = this.w;
        return abcVar2 != null ? Math.max(1L, abcVar2.e) : this.I ? Math.max(1L, this.L) : Math.max(1L, this.V);
    }

    private float getCollageHeight() {
        ArrayList arrayList = this.s;
        if (arrayList.isEmpty()) {
            return 0.0f;
        }
        float f = 0.0f;
        for (int i = 0; i < arrayList.size(); i++) {
            if (f > 0.0f) {
                f += cm.M(4.0f);
            }
            f += cm.X1(((abc) arrayList.get(i)).k.c, cm.M(28.0f), cm.M(38.0f));
        }
        return f;
    }

    private float getRoundHeight() {
        if (this.I) {
            return cm.X1(this.h0.d(this.K), cm.M(28.0f), cm.M(38.0f));
        }
        return 0.0f;
    }

    private float getVideoHeight() {
        if (this.h == null) {
            return 0.0f;
        }
        return cm.X1(r2.k.c, cm.M(28.0f), cm.M(38.0f));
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
        abc abcVar;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = Utilities.k(this.e, getBaseDuration(), 0L);
        abc abcVar2 = this.w;
        float f = min;
        float f2 = (this.y1 * (((k + (abcVar2 != null ? (abcVar2.g * abcVar2.e) + abcVar2.f : this.h == null ? this.U : 0L)) - this.f) / f)) + this.C1 + this.B1;
        if (!this.b1 && x >= f2 - cm.M(12.0f) && x <= f2 + cm.M(12.0f)) {
            return 0;
        }
        boolean z2 = this.h != null && y > (((float) (this.A1 - this.D1)) - getVideoHeight()) - ((float) cm.M(2.0f));
        ArrayList arrayList = this.s;
        boolean z3 = !arrayList.isEmpty() && y > ((((((float) (this.A1 - this.D1)) - getVideoHeight()) - ((float) cm.M(4.0f))) - getCollageHeight()) - ((float) cm.M(4.0f))) - ((float) cm.M(2.0f)) && y < (((float) (this.A1 - this.D1)) - getVideoHeight()) - ((float) cm.M(2.0f));
        if (this.I) {
            if (y > (((((((this.A1 - this.D1) - getVideoHeight()) - cm.M(4.0f)) - getCollageHeight()) - cm.M(arrayList.isEmpty() ? 0.0f : 4.0f)) - getRoundHeight()) - cm.M(4.0f)) - cm.M(2.0f)) {
                if (y < ((((this.A1 - this.D1) - getVideoHeight()) - cm.M(2.0f)) - getCollageHeight()) - cm.M(arrayList.isEmpty() ? 0.0f : 4.0f)) {
                    z = true;
                    if (z3) {
                        i = 1;
                        if (z2) {
                            float f3 = this.C1 + this.B1;
                            abc abcVar3 = this.h;
                            float f4 = abcVar3.g;
                            float f5 = abcVar3.e;
                            float f6 = this.f;
                            float f7 = this.y1;
                            float f8 = ((((f4 * f5) - f6) / f) * f7) + f3;
                            float f9 = ((((abcVar3.h * f5) - f6) / f) * f7) + f3;
                            if (this.b1) {
                                if (getBaseDuration() < getMaxScrollDuration()) {
                                    return 4;
                                }
                                if (x < f8 - cm.M(15.0f) || x > f9 + cm.M(15.0f)) {
                                    return i;
                                }
                                return 4;
                            }
                            if (x >= f8 - cm.M(15.0f) && x <= cm.M(5.0f) + f8) {
                                return 2;
                            }
                            if (x >= f9 - cm.M(5.0f) && x <= cm.M(15.0f) + f9) {
                                return 3;
                            }
                            if (x >= f8 && x <= f9) {
                                abc abcVar4 = this.h;
                                if (abcVar4.g > 0.01f || abcVar4.h < 0.99f) {
                                    return 4;
                                }
                            }
                        } else if (z) {
                            float f10 = this.C1 + this.B1;
                            float f11 = this.M;
                            float f12 = this.N;
                            float f13 = this.L;
                            float f14 = this.f;
                            float f15 = this.y1;
                            float f16 = (((((f12 * f13) + f11) - f14) / f) * f15) + f10;
                            float f17 = (((((this.O * f13) + f11) - f14) / f) * f15) + f10;
                            if (this.K || this.h == null) {
                                if (x >= f16 - cm.M(15.0f) && x <= cm.M(5.0f) + f16) {
                                    return 10;
                                }
                                if (x >= f17 - cm.M(5.0f) && x <= cm.M(15.0f) + f17) {
                                    return 11;
                                }
                                if (x >= f16 && x <= f17) {
                                    return this.h == null ? 12 : 9;
                                }
                                float f18 = this.C1 + this.B1;
                                long j = this.M;
                                long j2 = this.f;
                                float f19 = this.y1;
                                float f20 = (((j - j2) / f) * f19) + f18;
                                f17 = y40.B((j + this.L) - j2, f, f19, f18);
                                f16 = f20;
                            }
                            if (x >= f16 && x <= f17) {
                                return 9;
                            }
                        } else if (this.R) {
                            float f21 = this.C1 + this.B1;
                            float f22 = this.U;
                            float f23 = this.W;
                            float f24 = this.V;
                            float f25 = this.f;
                            float f26 = this.y1;
                            float f27 = (((((f23 * f24) + f22) - f25) / f) * f26) + f21;
                            float f28 = (((((this.a0 * f24) + f22) - f25) / f) * f26) + f21;
                            if (this.T || (this.h == null && !this.I)) {
                                if (x >= f27 - cm.M(15.0f) && x <= cm.M(5.0f) + f27) {
                                    return 6;
                                }
                                if (x >= f28 - cm.M(5.0f) && x <= cm.M(15.0f) + f28) {
                                    return 7;
                                }
                                if (x >= f27 && x <= f28) {
                                    return this.h == null ? 8 : 5;
                                }
                                float f29 = this.C1 + this.B1;
                                long j3 = this.U;
                                long j4 = this.f;
                                float f30 = this.y1;
                                float f31 = (((j3 - j4) / f) * f30) + f29;
                                f28 = y40.B((j3 + this.V) - j4, f, f30, f29);
                                f27 = f31;
                            }
                            if (x >= f27 && x <= f28) {
                                return 5;
                            }
                        }
                    } else {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            abc abcVar5 = (abc) arrayList.get(i2);
                            RectF rectF = cm.P;
                            rectF.set(abcVar5.j);
                            rectF.inset(-cm.M(2.0f), -cm.M(2.0f));
                            if (rectF.contains(x, y)) {
                                float f32 = this.C1 + this.B1;
                                float f33 = abcVar5.f;
                                float f34 = this.y1;
                                float f35 = ((f33 / f) * f34) + f32;
                                float f36 = abcVar5.g;
                                float f37 = abcVar5.e;
                                float f38 = ((((f36 * f37) + f33) / f) * f34) + f32;
                                float f39 = ((((abcVar5.h * f37) + f33) / f) * f34) + f32;
                                float B = y40.B(r6 + r11, f, f34, f32);
                                this.m1 = i2;
                                if (x >= f38 - cm.M(15.0f) && x <= cm.M(5.0f) + f38) {
                                    return 13;
                                }
                                if (x >= f39 - cm.M(5.0f) && x <= cm.M(15.0f) + f39) {
                                    return 14;
                                }
                                if (x < f38 || x > f39 || (abcVar5.g <= 0.01f && abcVar5.h >= 0.99f)) {
                                    return (x < f35 || x > B) ? -1 : 16;
                                }
                                return 15;
                            }
                        }
                        i = 1;
                    }
                    abcVar = this.h;
                    if (abcVar != null || abcVar.e <= getMaxScrollDuration() || !z2) {
                        return -1;
                    }
                }
            }
        }
        z = false;
        if (z3) {
        }
        abcVar = this.h;
        return abcVar != null ? -1 : -1;
    }

    public final void c(float f, float f2, float f3, long j, Canvas canvas) {
        float f4;
        if (this.b1) {
            return;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = Utilities.k(j, getBaseDuration(), 0L);
        abc abcVar = this.w;
        if (abcVar != null) {
            f4 = (abcVar.g * abcVar.e) + abcVar.f;
        } else {
            f4 = this.h == null ? this.U : 0L;
        }
        float f5 = (this.y1 * (((k + f4) - this.f) / min)) + this.C1 + this.B1;
        float f6 = (1.0f - f3) * (((f2 - f) / 2.0f) / 2.0f);
        float f7 = f + f6;
        float f8 = f2 - f6;
        Paint paint = this.G0;
        paint.setAlpha((int) (38.0f * f3));
        Paint paint2 = this.H0;
        paint2.setAlpha((int) (f3 * 255.0f));
        RectF rectF = cm.P;
        rectF.set(f5 - cm.O(1.5f), f7, cm.O(1.5f) + f5, f8);
        rectF.inset(-cm.O(0.66f), -cm.O(0.66f));
        canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint);
        rectF.set(f5 - cm.O(1.5f), f7, cm.O(1.5f) + f5, f8);
        canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint2);
    }

    @Override // android.view.View
    public final void computeScroll() {
        tba tbaVar = this.a1;
        if (!tbaVar.b()) {
            if (this.v1) {
                this.v1 = false;
                zac zacVar = this.a;
                if (zacVar != null) {
                    zacVar.Q(false);
                    return;
                }
                return;
            }
            return;
        }
        int i = tbaVar.j;
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        if (this.u1) {
            this.f = (long) Math.max(0.0f, (((i - this.C1) - this.B1) / this.y1) * min);
        } else {
            if (!this.T) {
                tbaVar.a();
                return;
            }
            int i2 = this.C1;
            int i3 = this.B1;
            float f = this.y1;
            float f2 = min;
            h(((((i - i2) - i3) / f) * f2) - ((((this.w1 - i2) - i3) / f) * f2));
        }
        invalidate();
        this.w1 = i;
    }

    public final void d(Canvas canvas, Paint paint, float f, float f2, float f3, float f4, float f5) {
        if (f5 <= 0.0f) {
            return;
        }
        RectF rectF = cm.P;
        rectF.set(f3 - cm.M(10.0f), f, cm.M(10.0f) + f4, f2);
        canvas.saveLayerAlpha(0.0f, 0.0f, this.z1, this.A1, v18.d4, 31);
        int i = (int) (255.0f * f5);
        Paint paint2 = this.D0;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint2);
        rectF.inset(cm.M(this.b1 ? 2.5f : 10.0f), cm.M(2.0f));
        boolean z = this.b1;
        Paint paint3 = this.E0;
        if (z) {
            canvas.drawRoundRect(rectF, cm.M(3.0f), cm.M(3.0f), paint3);
        } else {
            canvas.drawRect(rectF, paint3);
        }
        float M = cm.M(2.0f);
        float M2 = cm.M(10.0f);
        Paint paint4 = this.F0;
        Paint paint5 = paint != null ? paint : paint4;
        paint4.setAlpha(v18.d4);
        paint5.setAlpha(i);
        float f6 = f + f2;
        float f7 = (f6 - M2) / 2.0f;
        float f8 = (f6 + M2) / 2.0f;
        rectF.set(nk4.y(cm.M(this.b1 ? 2.0f : 10.0f), M, 2.0f, f3), f7, xv2.B(cm.M(this.b1 ? 2.0f : 10.0f), M, 2.0f, f3), f8);
        if (!this.b1) {
            canvas.drawRoundRect(rectF, cm.M(1.0f), cm.M(1.0f), paint5);
            if (paint != null && !this.b1) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, cm.M(1.0f), cm.M(1.0f), paint4);
            }
        }
        rectF.set(fr1.x(cm.M(this.b1 ? 2.5f : 10.0f), M, 2.0f, f4), f7, nk4.x(cm.M(this.b1 ? 2.5f : 10.0f), M, 2.0f, f4), f8);
        if (!this.b1) {
            canvas.drawRoundRect(rectF, cm.M(1.0f), cm.M(1.0f), paint5);
            if (paint != null) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, cm.M(1.0f), cm.M(1.0f), paint4);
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
        abc abcVar;
        abc abcVar2;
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
        fbc fbcVar;
        float e;
        float f29;
        float f30;
        float f31;
        abc abcVar3;
        long j;
        float f32;
        float U1;
        float A;
        long j2;
        float f33;
        boolean z3;
        float f34;
        tn0 tn0Var;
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
        tn0 tn0Var2;
        fbc fbcVar2 = this;
        Paint c = fbcVar2.p0.c(1.0f);
        float d2 = fbcVar2.m0.d(fbcVar2.n0);
        long min = Math.min(fbcVar2.getBaseDuration(), fbcVar2.getMaxScrollDuration());
        if (d2 < 1.0f) {
            f2 = 1.0f;
            fbcVar2.s0.set(fbcVar2.C1, (fbcVar2.A1 - fbcVar2.D1) - cm.M(28.0f), fbcVar2.z1 - fbcVar2.C1, fbcVar2.A1 - fbcVar2.D1);
            fbcVar2.t0.rewind();
            fbcVar2.t0.addRoundRect(fbcVar2.s0, cm.M(8.0f), cm.M(8.0f), Path.Direction.CW);
            canvas.saveLayerAlpha(fbcVar2.s0, (int) ((1.0f - d2) * 255.0f), 31);
            canvas.clipPath(fbcVar2.t0);
            if (fbcVar2.o0.c()) {
                fbcVar2.p0.a(canvas);
                canvas.drawColor(855638016);
            } else if (c == null) {
                canvas.drawColor(TLObject.FLAG_30);
            } else {
                canvas.drawRect(fbcVar2.s0, c);
                canvas.drawColor(855638016);
            }
            if (!fbcVar2.r.isEmpty() && (tn0Var2 = fbcVar2.o0) != null && tn0Var2.c()) {
                float e2 = fbcVar2.l0.e(false, ebc.c(fbcVar2.r));
                ebc ebcVar = fbcVar2.w0;
                RectF rectF = fbcVar2.s0;
                ebcVar.a((((fbcVar2.U - fbcVar2.f) / min) * fbcVar2.y1) + fbcVar2.C1 + fbcVar2.B1, rectF.left, rectF.right, cm.M(28.0f), e2, fbcVar2.s0.bottom, fbcVar2.r);
                canvas.saveLayerAlpha(fbcVar2.s0, v18.m1, 31);
                canvas.clipPath(fbcVar2.w0);
                fbcVar2.r0.a(canvas);
                canvas.restore();
            } else if (!fbcVar2.r.isEmpty()) {
                Paint c2 = fbcVar2.r0.c(0.4f);
                if (c2 == null) {
                    c2 = fbcVar2.L0;
                    c2.setAlpha(64);
                }
                float e3 = fbcVar2.l0.e(false, ebc.c(fbcVar2.r));
                f = d2;
                ebc ebcVar2 = fbcVar2.w0;
                RectF rectF2 = fbcVar2.s0;
                ebcVar2.a((((fbcVar2.U - fbcVar2.f) / min) * fbcVar2.y1) + fbcVar2.C1 + fbcVar2.B1, rectF2.left, rectF2.right, cm.M(28.0f), e3, fbcVar2.s0.bottom, fbcVar2.r);
                canvas.drawPath(fbcVar2.w0, c2);
                float M = ((fbcVar2.u0.c + cm.M(3.66f)) + fbcVar2.v0.getIntrinsicWidth()) / 2.0f;
                int centerX = (int) (fbcVar2.s0.centerX() - M);
                int centerY = (int) fbcVar2.s0.centerY();
                Drawable drawable = fbcVar2.v0;
                drawable.setBounds(centerX, fr1.y(2, centerY, drawable), fbcVar2.v0.getIntrinsicWidth() + centerX, fr1.j(2, centerY, fbcVar2.v0));
                fbcVar2.v0.setAlpha(v18.U2);
                fbcVar2.v0.draw(canvas);
                z = false;
                fbcVar2.u0.c(cm.M(3.66f) + (fbcVar2.s0.centerX() - M) + fbcVar2.v0.getIntrinsicWidth(), centerY, 0.75f, -1, canvas);
                canvas.restore();
            }
            f = d2;
            float M2 = ((fbcVar2.u0.c + cm.M(3.66f)) + fbcVar2.v0.getIntrinsicWidth()) / 2.0f;
            int centerX2 = (int) (fbcVar2.s0.centerX() - M2);
            int centerY2 = (int) fbcVar2.s0.centerY();
            Drawable drawable2 = fbcVar2.v0;
            drawable2.setBounds(centerX2, fr1.y(2, centerY2, drawable2), fbcVar2.v0.getIntrinsicWidth() + centerX2, fr1.j(2, centerY2, fbcVar2.v0));
            fbcVar2.v0.setAlpha(v18.U2);
            fbcVar2.v0.draw(canvas);
            z = false;
            fbcVar2.u0.c(cm.M(3.66f) + (fbcVar2.s0.centerX() - M2) + fbcVar2.v0.getIntrinsicWidth(), centerY2, 0.75f, -1, canvas);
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
                canvas2.saveLayerAlpha(0.0f, 0.0f, fbcVar2.getWidth(), fbcVar2.getHeight(), (int) (f * 255.0f), 31);
                z2 = true;
            } else {
                f4 = 0.0f;
                canvas2 = canvas;
                z2 = z;
            }
            abc abcVar4 = fbcVar2.h;
            float f52 = abcVar4 != null ? f2 : f4;
            float d3 = abcVar4 != null ? abcVar4.k.d((fbcVar2.T || fbcVar2.K) ? z : true) : f4;
            float f53 = fbcVar2.A1 - fbcVar2.D1;
            float M3 = cm.M(4.0f);
            if (fbcVar2.h != null) {
                canvas2.save();
                float videoHeight = fbcVar2.getVideoHeight();
                abc abcVar5 = fbcVar2.h;
                float f54 = abcVar5.g;
                long j4 = abcVar5.e;
                float f55 = j4;
                f10 = y40.y(f54, f55, d3, f4);
                float y = y40.y(abcVar5.h, f55, d3, f4);
                if (j4 <= 0) {
                    f5 = d3;
                    f6 = f52;
                    f46 = f4;
                    f8 = f46;
                } else {
                    f8 = f4;
                    f5 = d3;
                    f6 = f52;
                    f46 = (fbcVar2.C1 + fbcVar2.B1) - ((fbcVar2.f / min) * fbcVar2.y1);
                }
                float f56 = fbcVar2.B1;
                float f57 = f46 - f56;
                if (j4 <= 0) {
                    f7 = M3;
                    f11 = y;
                    f47 = f8;
                } else {
                    f7 = M3;
                    f11 = y;
                    f47 = fbcVar2.C1 + r3 + (((j4 - fbcVar2.f) / min) * fbcVar2.y1);
                }
                fbcVar2.x0.set(f57, f53 - videoHeight, f47 + f56, f53);
                float f58 = f53 - ((f7 * f6) + videoHeight);
                RectF rectF3 = fbcVar2.x0;
                float f59 = (rectF3.top * f5) + f8;
                float f60 = (rectF3.bottom * f5) + f8;
                fbcVar2.z0.rewind();
                fbcVar2.z0.addRoundRect(fbcVar2.x0, cm.M(8.0f), cm.M(8.0f), Path.Direction.CW);
                canvas2.clipPath(fbcVar2.z0);
                dbc dbcVar = fbcVar2.h.c;
                if (dbcVar != null) {
                    int i15 = dbcVar.f;
                    float f61 = i15;
                    int max2 = (int) Math.max(0.0d, Math.floor((f57 - fbcVar2.C1) / f61));
                    int min2 = (int) Math.min(fbcVar2.h.c.c, Math.ceil(((r3 - f57) - fbcVar2.C1) / f61) + 1.0d);
                    int i16 = (int) fbcVar2.x0.top;
                    boolean z8 = fbcVar2.h.c.d.size() >= min2;
                    boolean z9 = (i15 == 0 || !z8 || fbcVar2.h.b) ? false : true;
                    f48 = f58;
                    if (z9) {
                        int i17 = max2;
                        while (true) {
                            if (i17 >= Math.min(fbcVar2.h.c.d.size(), min2)) {
                                break;
                            }
                            if (((cbc) fbcVar2.h.c.d.get(i17)).a == null) {
                                z9 = false;
                                break;
                            }
                            i17++;
                        }
                    }
                    if (!z9) {
                        if (fbcVar2.o0.c()) {
                            fbcVar2.p0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (c == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            canvas2.drawRect(fbcVar2.x0, c);
                            canvas2.drawColor(855638016);
                        }
                    }
                    if (i15 != 0) {
                        float f62 = f57;
                        int i18 = max2;
                        while (i18 < Math.min(fbcVar2.h.c.d.size(), min2)) {
                            cbc cbcVar = (cbc) fbcVar2.h.c.d.get(i18);
                            int i19 = min2;
                            if (cbcVar.a != null) {
                                i14 = i18;
                                f50 = f60;
                                f51 = f59;
                                fbcVar2.y0.setAlpha((int) (cbcVar.b.e(false, f2) * 255.0f));
                                canvas2.drawBitmap(cbcVar.a, f62, i16 - ((int) ((r2.getHeight() - videoHeight) / 2.0f)), fbcVar2.y0);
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
                        fbcVar2.h.c.b();
                    }
                } else {
                    f48 = f58;
                    f13 = f60;
                    f14 = f59;
                    f9 = 2.0f;
                }
                fbcVar2.A0.rewind();
                if (!fbcVar2.b1) {
                    RectF rectF4 = cm.P;
                    int i20 = fbcVar2.C1;
                    int i21 = fbcVar2.B1;
                    float f63 = i20 + i21;
                    abc abcVar6 = fbcVar2.h;
                    float f64 = abcVar6.g;
                    float f65 = abcVar6.e;
                    int i22 = i21;
                    float f66 = fbcVar2.f;
                    float f67 = (f64 * f65) - f66;
                    float f68 = min;
                    float f69 = fbcVar2.y1;
                    float f70 = ((f67 / f68) * f69) + f63;
                    if (f64 <= f8) {
                        f49 = f69;
                        i13 = i22;
                    } else {
                        f49 = f69;
                        i13 = 0;
                    }
                    float f71 = f70 - i13;
                    float f72 = fbcVar2.A1 - fbcVar2.D1;
                    float f73 = f72 - videoHeight;
                    float f74 = abcVar6.h;
                    float f75 = ((((f65 * f74) - f66) / f68) * f49) + f63;
                    if (f74 < 1.0f) {
                        i22 = 0;
                    }
                    rectF4.set(f71, f73, f75 + i22, f72);
                    fbcVar2.A0.addRoundRect(rectF4, fbcVar2.x1, Path.Direction.CW);
                    canvas2.clipPath(fbcVar2.A0, Region.Op.DIFFERENCE);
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
            if (fbcVar2.s.isEmpty()) {
                f15 = f7;
                f16 = 0.0f;
            } else {
                fbcVar2.getCollageHeight();
                int i23 = 0;
                while (i23 < fbcVar2.s.size()) {
                    abc abcVar7 = (abc) fbcVar2.s.get(i23);
                    float d4 = abcVar7.k.d((fbcVar2.T || fbcVar2.K || fbcVar2.n != i23) ? false : true);
                    abc abcVar8 = fbcVar2.w;
                    int i24 = fbcVar2.C1;
                    int i25 = fbcVar2.B1;
                    if (abcVar7 != abcVar8) {
                        i8 = i23;
                        float f76 = min;
                        float U12 = ((((cm.U1(abcVar7.g, f8, d4) * abcVar7.e) + (abcVar7.f - fbcVar2.f)) / f76) * fbcVar2.y1) + i24 + i25;
                        paint2 = c;
                        B2 = (y40.A(cm.U1(abcVar7.h, 1.0f, d4), abcVar7.e, abcVar7.f - fbcVar2.f, f76) * fbcVar2.y1) + fbcVar2.C1 + fbcVar2.B1;
                        f39 = f7;
                        f40 = U12;
                    } else {
                        i8 = i23;
                        float f77 = f7;
                        paint2 = c;
                        float f78 = i24 + i25;
                        long j5 = abcVar7.f - fbcVar2.f;
                        float f79 = min;
                        f39 = f77;
                        float f80 = fbcVar2.y1;
                        float f81 = ((j5 / f79) * f80) + f78;
                        B2 = y40.B(j5 + abcVar7.e, f79, f80, f78);
                        f40 = f81;
                    }
                    canvas2.save();
                    float X1 = cm.X1(d4, cm.M(28.0f), cm.M(38.0f));
                    RectF rectF5 = abcVar7.j;
                    float f82 = fbcVar2.B1;
                    rectF5.set(f40 - f82, f53 - X1, B2 + f82, f53);
                    RectF rectF6 = abcVar7.j;
                    f14 = (rectF6.top * d4) + f14;
                    f13 = (rectF6.bottom * d4) + f13;
                    float f83 = abcVar7.f;
                    float f84 = abcVar7.g;
                    float f85 = abcVar7.e;
                    float g = fr1.g(f84, f85, f83, d4, f10);
                    f11 = fr1.g(abcVar7.h, f85, f83, d4, f11);
                    fbcVar2.y.rewind();
                    fbcVar2.y.addRoundRect(abcVar7.j, cm.M(8.0f), cm.M(8.0f), Path.Direction.CW);
                    canvas2.clipPath(fbcVar2.y);
                    dbc dbcVar2 = abcVar7.c;
                    if (dbcVar2 != null) {
                        long j6 = abcVar7.e;
                        if (j6 <= 0) {
                            f41 = f53;
                            j3 = j6;
                            f43 = 0.0f;
                        } else {
                            f41 = f53;
                            j3 = j6;
                            f43 = (((abcVar7.f - fbcVar2.f) / min) * fbcVar2.y1) + fbcVar2.C1 + fbcVar2.B1;
                        }
                        float f86 = f43 - fbcVar2.B1;
                        if (j6 <= 0) {
                            f44 = f86;
                            f45 = 0.0f;
                        } else {
                            f44 = f86;
                            f45 = ((((abcVar7.f + j3) - fbcVar2.f) / min) * fbcVar2.y1) + fbcVar2.C1 + r5;
                        }
                        int i26 = dbcVar2.f;
                        float f87 = i26;
                        int max3 = (int) Math.max(0.0d, Math.floor((f44 - ((((abcVar7.f - fbcVar2.f) / min) * fbcVar2.y1) + (fbcVar2.C1 + fbcVar2.B1))) / f87));
                        f42 = g;
                        int min3 = (int) Math.min(abcVar7.c.c, Math.ceil(((f45 + r6) - f44) / f87) + 1.0d);
                        int i27 = (int) abcVar7.j.top;
                        boolean z10 = abcVar7.c.d.size() >= min3;
                        if (z10) {
                            int i28 = max3;
                            i9 = i28;
                            while (i28 < Math.min(abcVar7.c.d.size(), min3)) {
                                if (((cbc) abcVar7.c.d.get(i28)).a == null) {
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
                            if (fbcVar2.o0.c()) {
                                fbcVar2.p0.a(canvas2);
                                canvas2.drawColor(855638016);
                            } else if (paint2 == null) {
                                canvas2.drawColor(TLObject.FLAG_30);
                            } else {
                                z7 = z10;
                                paint3 = paint2;
                                canvas2.drawRect(abcVar7.j, paint3);
                                canvas2.drawColor(855638016);
                                if (i26 != 0) {
                                    int i29 = i9;
                                    while (i29 < Math.min(abcVar7.c.d.size(), min3)) {
                                        cbc cbcVar2 = (cbc) abcVar7.c.d.get(i29);
                                        if (cbcVar2.a != null) {
                                            i10 = i29;
                                            i11 = min3;
                                            i12 = i27;
                                            fbcVar2.x.setAlpha((int) (cbcVar2.b.e(false, 1.0f) * 255.0f));
                                            canvas2.drawBitmap(cbcVar2.a, f44, i12 - ((int) ((r3.getHeight() - X1) / f9)), fbcVar2.x);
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
                                    abcVar7.c.b();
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
                        f42 = g;
                        paint3 = paint2;
                    }
                    fbcVar2.H.rewind();
                    if (!fbcVar2.b1) {
                        RectF rectF7 = cm.P;
                        int i30 = fbcVar2.C1;
                        int i31 = fbcVar2.B1;
                        float f88 = i30 + i31;
                        float f89 = abcVar7.g;
                        int i32 = i31;
                        float f90 = abcVar7.e;
                        float f91 = f89 * f90;
                        float f92 = fbcVar2.f;
                        float f93 = f91 - f92;
                        float f94 = abcVar7.f;
                        float f95 = f93 + f94;
                        float f96 = min;
                        float f97 = f95 / f96;
                        float f98 = fbcVar2.y1;
                        float f99 = ((f97 * f98) + f88) - (f89 <= 0.0f ? i32 : 0);
                        RectF rectF8 = abcVar7.j;
                        float f100 = rectF8.top;
                        float f101 = abcVar7.h;
                        float f102 = (((((f90 * f101) - f92) + f94) / f96) * f98) + f88;
                        if (f101 < 1.0f) {
                            i32 = 0;
                        }
                        rectF7.set(f99, f100, f102 + i32, rectF8.bottom);
                        fbcVar2.H.addRoundRect(rectF7, fbcVar2.x1, Path.Direction.CW);
                        canvas2.clipPath(fbcVar2.H, Region.Op.DIFFERENCE);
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
            float d5 = fbcVar2.g0.d(fbcVar2.I);
            float d6 = fbcVar2.h0.d(fbcVar2.I && fbcVar2.K);
            float roundHeight = fbcVar2.getRoundHeight() * d5;
            float f103 = ((fbcVar2.h == null && !fbcVar2.R && fbcVar2.s.isEmpty()) ? 1.0f : d6) * d5;
            if (d5 > 0.0f) {
                long j7 = fbcVar2.M;
                float f104 = j7;
                float f105 = fbcVar2.N;
                f18 = f16;
                float f106 = fbcVar2.L;
                float g2 = fr1.g(f105, f106, f104, f103, f10);
                f11 = fr1.g(fbcVar2.O, f106, f104, f103, f11);
                abc abcVar9 = fbcVar2.h;
                int i33 = fbcVar2.C1;
                int i34 = fbcVar2.B1;
                if (abcVar9 != null) {
                    float f107 = min;
                    float U13 = ((((cm.U1(f105, 0.0f, d6) * fbcVar2.L) + (j7 - fbcVar2.f)) / f107) * fbcVar2.y1) + i33 + i34;
                    f17 = d6;
                    B = (y40.A(cm.U1(fbcVar2.O, 1.0f, d6), fbcVar2.L, fbcVar2.M - fbcVar2.f, f107) * fbcVar2.y1) + fbcVar2.C1 + fbcVar2.B1;
                    f35 = U13;
                } else {
                    f17 = d6;
                    float f108 = i33 + i34;
                    long j8 = j7 - fbcVar2.f;
                    float f109 = min;
                    float f110 = fbcVar2.y1;
                    float f111 = ((j8 / f109) * f110) + f108;
                    B = y40.B(j8 + r12, f109, f110, f108);
                    f35 = f111;
                }
                RectF rectF9 = fbcVar2.B0;
                float f112 = fbcVar2.B1;
                rectF9.set(f35 - f112, f53 - roundHeight, B + f112, f53);
                float f113 = f53 - ((f15 * d5) + roundHeight);
                RectF rectF10 = fbcVar2.B0;
                f14 = (rectF10.top * f103) + f14;
                f13 = (rectF10.bottom * f103) + f13;
                fbcVar2.C0.rewind();
                fbcVar2.C0.addRoundRect(fbcVar2.B0, cm.M(8.0f), cm.M(8.0f), Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(fbcVar2.C0);
                dbc dbcVar3 = fbcVar2.Q;
                if (dbcVar3 != null) {
                    int i35 = (fbcVar2.L > 0L ? 1 : (fbcVar2.L == 0L ? 0 : -1));
                    if (i35 <= 0) {
                        i6 = i35;
                        f36 = f113;
                        f38 = 0.0f;
                    } else {
                        i6 = i35;
                        f36 = f113;
                        f38 = (((fbcVar2.M - fbcVar2.f) / min) * fbcVar2.y1) + fbcVar2.C1 + fbcVar2.B1;
                    }
                    float f114 = fbcVar2.B1;
                    float f115 = f38 - f114;
                    float f116 = (i6 <= 0 ? 0.0f : fbcVar2.C1 + r4 + ((((fbcVar2.M + r7) - fbcVar2.f) / min) * fbcVar2.y1)) + f114;
                    int i36 = dbcVar3.f;
                    float f117 = f115 - (fbcVar2.h != null ? (((fbcVar2.M - fbcVar2.f) / min) * fbcVar2.y1) + (r7 + fbcVar2.B1) : fbcVar2.C1);
                    float f118 = i36;
                    int max4 = (int) Math.max(0.0d, Math.floor(f117 / f118));
                    int min4 = (int) Math.min(fbcVar2.Q.c, Math.ceil((f116 - f115) / f118) + 1.0d);
                    int i37 = (int) fbcVar2.B0.top;
                    boolean z11 = fbcVar2.Q.d.size() >= min4;
                    if (z11) {
                        for (int i38 = max4; i38 < Math.min(fbcVar2.Q.d.size(), min4); i38++) {
                            if (((cbc) fbcVar2.Q.d.get(i38)).a == null) {
                                z4 = false;
                                break;
                            }
                        }
                    }
                    z4 = z11;
                    if (!z4) {
                        if (fbcVar2.o0.c()) {
                            fbcVar2.p0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (paint4 == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            canvas2.drawRect(fbcVar2.B0, paint4);
                            canvas2.drawColor(855638016);
                        }
                    }
                    if (i36 != 0) {
                        float f119 = f115;
                        while (max4 < Math.min(fbcVar2.Q.d.size(), min4)) {
                            cbc cbcVar3 = (cbc) fbcVar2.Q.d.get(max4);
                            if (cbcVar3.a != null) {
                                i7 = min4;
                                z5 = z11;
                                fbcVar2.y0.setAlpha((int) (cbcVar3.b.e(false, 1.0f) * 255.0f));
                                canvas2.drawBitmap(cbcVar3.a, f119, i37 - ((int) ((r2.getHeight() - roundHeight) / f9)), fbcVar2.y0);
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
                        fbcVar2.Q.b();
                    }
                } else {
                    f36 = f113;
                }
                fbcVar2.A0.rewind();
                RectF rectF11 = cm.P;
                int i39 = fbcVar2.C1;
                int i40 = fbcVar2.B1;
                float f120 = i39 + i40;
                float f121 = fbcVar2.N;
                float f122 = fbcVar2.L;
                float f123 = fbcVar2.f;
                float f124 = fbcVar2.M;
                float f125 = ((f121 * f122) - f123) + f124;
                float f126 = min;
                float f127 = fbcVar2.y1;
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
                RectF rectF12 = fbcVar2.B0;
                float f131 = rectF12.top;
                float f132 = fbcVar2.O;
                rectF11.set(f130, f131, (((((f122 * f132) - f123) + f124) / f126) * f37) + f120 + (f132 >= 1.0f ? i40 : 0) + f129, rectF12.bottom);
                fbcVar2.A0.addRoundRect(rectF11, fbcVar2.x1, Path.Direction.CW);
                canvas2.clipPath(fbcVar2.A0, Region.Op.DIFFERENCE);
                canvas2.drawColor(1342177280);
                canvas2.restore();
                f53 = f36;
                f10 = g2;
            } else {
                f17 = d6;
                f18 = f16;
            }
            float d7 = fbcVar2.i0.d(fbcVar2.R);
            float d8 = fbcVar2.j0.d(fbcVar2.R && fbcVar2.T);
            float audioHeight = fbcVar2.getAudioHeight() * d7;
            float f133 = ((fbcVar2.h == null && !fbcVar2.I && fbcVar2.s.isEmpty()) ? 1.0f : d8) * d7;
            if (d7 > 0.0f) {
                float f134 = fbcVar2.U;
                float f135 = fbcVar2.W;
                float f136 = fbcVar2.V;
                float g3 = fr1.g(f135, f136, f134, f133, f10);
                float g4 = fr1.g(fbcVar2.a0, f136, f134, f133, f11);
                Paint c3 = fbcVar2.q0.c(d7);
                canvas2.save();
                if (fbcVar2.h == null && !fbcVar2.I && fbcVar2.s.isEmpty()) {
                    float f137 = fbcVar2.C1 + fbcVar2.B1;
                    paint = paint4;
                    long j9 = fbcVar2.U - fbcVar2.f;
                    float f138 = min;
                    float f139 = fbcVar2.y1;
                    A = y40.B(j9 + fbcVar2.V, f138, f139, f137);
                    U1 = ((j9 / f138) * f139) + f137;
                    f32 = d8;
                } else {
                    paint = paint4;
                    float f140 = min;
                    f32 = d8;
                    U1 = fbcVar2.C1 + fbcVar2.B1 + ((((cm.U1(fbcVar2.W, 0.0f, d8) * fbcVar2.V) + (fbcVar2.U - fbcVar2.f)) / f140) * fbcVar2.y1);
                    A = (y40.A(cm.U1(fbcVar2.a0, 1.0f, d8), fbcVar2.V, fbcVar2.U - fbcVar2.f, f140) * fbcVar2.y1) + fbcVar2.C1 + fbcVar2.B1;
                }
                RectF rectF13 = fbcVar2.J0;
                float f141 = fbcVar2.B1;
                rectF13.set(U1 - f141, f53 - audioHeight, f141 + A, f53);
                RectF rectF14 = fbcVar2.J0;
                f14 = (rectF14.top * f133) + f14;
                f13 = (rectF14.bottom * f133) + f13;
                fbcVar2.K0.rewind();
                fbcVar2.K0.addRoundRect(fbcVar2.J0, cm.M(8.0f), cm.M(8.0f), Path.Direction.CW);
                canvas2.clipPath(fbcVar2.K0);
                tn0 tn0Var3 = fbcVar2.o0;
                if (tn0Var3 != null && tn0Var3.c()) {
                    fbcVar2.p0.a(canvas2);
                    canvas2.drawColor(j6c.p1(d7, 855638016));
                } else if (c3 == null) {
                    canvas2.drawColor(j6c.p1(d7, TLObject.FLAG_30));
                } else {
                    canvas2.drawRect(fbcVar2.J0, c3);
                    canvas2.drawColor(j6c.p1(d7, 855638016));
                }
                if (fbcVar2.e0 == null || (tn0Var = fbcVar2.o0) == null || !tn0Var.c()) {
                    j2 = min;
                    f33 = f32;
                    z3 = true;
                    if (fbcVar2.e0 != null && c3 != null) {
                        Paint c4 = fbcVar2.r0.c(d7 * 0.4f);
                        if (c4 == null) {
                            c4 = fbcVar2.L0;
                            c4.setAlpha((int) (64.0f * d7));
                        }
                        float e4 = fbcVar2.k0.e(!fbcVar2.b0, fbcVar2.e0.e);
                        yac yacVar = fbcVar2.e0;
                        fbcVar2.b0 = yacVar.c > 0;
                        fbcVar2.M0.b((((fbcVar2.U - fbcVar2.f) / j2) * fbcVar2.y1) + fbcVar2.C1 + fbcVar2.B1, U1, A, f33, j2, audioHeight, e4, fbcVar2.J0.bottom, yacVar);
                        min = j2;
                        canvas2.drawPath(fbcVar2.M0, c4);
                        if (f33 >= 1.0f) {
                            int i41 = fbcVar2.C1;
                            float f142 = fbcVar2.B1 + i41;
                            float f143 = fbcVar2.U - fbcVar2.f;
                            float f144 = fbcVar2.W;
                            float f145 = fbcVar2.V;
                            float f146 = min;
                            float f147 = fbcVar2.y1;
                            float f148 = ((((f144 * f145) + f143) / f146) * f147) + f142;
                            float f149 = ((((fbcVar2.a0 * f145) + f143) / f146) * f147) + f142;
                            float min5 = (Math.min(fbcVar2.z1 - fbcVar2.C1, f149) + Math.max(i41, f148)) / f9;
                            float centerY3 = fbcVar2.J0.centerY();
                            float max5 = Math.max(0.0f, (Math.min(fbcVar2.z1 - fbcVar2.C1, f149) - Math.max(fbcVar2.C1, f148)) - cm.M(24.0f));
                            float O = cm.O(13.0f) + ((fbcVar2.Q0 == null && fbcVar2.U0 == null) ? 0.0f : fbcVar2.V0 + cm.O(9.66f) + cm.O(3.11f) + fbcVar2.R0);
                            boolean z12 = O < max5 ? z3 : false;
                            float min6 = min5 - (Math.min(O, max5) / f9);
                            fbcVar2.O0.setBounds((int) min6, (int) (centerY3 - (cm.M(13.0f) / f9)), (int) (cm.M(13.0f) + min6), (int) ((cm.M(13.0f) / f9) + centerY3));
                            float f150 = 1.0f - f33;
                            float f151 = f150 * 255.0f;
                            fbcVar2.O0.setAlpha((int) f151);
                            fbcVar2.O0.draw(canvas2);
                            float O2 = cm.O(16.11f) + min6;
                            f19 = d7;
                            boolean z13 = z12;
                            f22 = f5;
                            f23 = 0.0f;
                            d = 0.0d;
                            f20 = f33;
                            f21 = f6;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, fbcVar2.z1, fbcVar2.A1, v18.d4, 31);
                            float min7 = Math.min(f149, fbcVar2.z1) - cm.M(12.0f);
                            canvas2.clipRect(O2, 0.0f, min7, fbcVar2.A1);
                            if (fbcVar2.Q0 != null) {
                                canvas2.save();
                                le9.n(fbcVar2.Q0.getHeight(), 2.0f, centerY3, O2 - fbcVar2.S0, canvas2);
                                fbcVar2.P0.setAlpha((int) (f151 * f19));
                                fbcVar2.Q0.draw(canvas2);
                                canvas2.restore();
                                f34 = fbcVar2.R0 + O2;
                            } else {
                                f34 = O2;
                            }
                            if (fbcVar2.Q0 != null && fbcVar2.U0 != null) {
                                float O3 = cm.O(3.66f) + f34;
                                int alpha = fbcVar2.N0.getAlpha();
                                fbcVar2.N0.setAlpha((int) (alpha * f150));
                                canvas2.drawCircle(cm.M(1.0f) + O3, centerY3, cm.M(1.0f), fbcVar2.N0);
                                fbcVar2.N0.setAlpha(alpha);
                                f34 = cm.O(2.0f) + O3 + cm.O(4.0f);
                            }
                            if (fbcVar2.U0 != null) {
                                canvas2.save();
                                le9.n(fbcVar2.U0.getHeight(), 2.0f, centerY3, f34 - fbcVar2.W0, canvas2);
                                fbcVar2.T0.setAlpha((int) (f151 * f19));
                                fbcVar2.U0.draw(canvas2);
                                canvas2.restore();
                            }
                            if (!z13) {
                                fbcVar2.Y0.reset();
                                fbcVar2.Y0.postScale(cm.O(8.0f) / 16.0f, 1.0f);
                                fbcVar2.Y0.postTranslate(min7 - cm.M(8.0f), 0.0f);
                                fbcVar2.X0.setLocalMatrix(fbcVar2.Y0);
                                RectF rectF15 = fbcVar2.J0;
                                canvas2.drawRect(min7 - cm.M(8.0f), rectF15.top, min7, rectF15.bottom, fbcVar2.Z0);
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
                    z3 = true;
                    float e5 = fbcVar2.k0.e(!fbcVar2.b0, fbcVar2.e0.e);
                    yac yacVar2 = fbcVar2.e0;
                    fbcVar2.b0 = yacVar2.c > 0;
                    f33 = f32;
                    fbcVar2.M0.b((((fbcVar2.U - fbcVar2.f) / min) * fbcVar2.y1) + fbcVar2.C1 + fbcVar2.B1, U1, A, f33, min, audioHeight, e5, fbcVar2.J0.bottom, yacVar2);
                    j2 = min;
                    canvas2.saveLayerAlpha(fbcVar2.J0, v18.m1, 31);
                    canvas2.clipPath(fbcVar2.M0);
                    fbcVar2.r0.a(canvas2);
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
            float f154 = fbcVar2.C1 + fbcVar2.B1;
            float f155 = fbcVar2.f;
            float f156 = min;
            float f157 = fbcVar2.y1;
            float f158 = (((f10 - f155) / f156) * f157) + f154;
            float f159 = (((f11 - f155) / f156) * f157) + f154;
            if (!fbcVar2.s.isEmpty()) {
                f25 = f23;
                f26 = d5;
                f24 = f19;
                f19 = f18;
            } else if (fbcVar2.R && fbcVar2.h == null) {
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
                if (fbcVar2.h == null && !fbcVar2.I && fbcVar2.s.isEmpty()) {
                    f27 = f20;
                    f28 = f24 * cm.U1(0.6f, 1.0f, f27);
                } else {
                    f27 = f20;
                    f28 = 1.0f;
                }
                Paint paint5 = paint;
                fbcVar2.d(canvas, paint5, f153, f152, f158, f159, f28 * f19);
                abc abcVar10 = fbcVar2.h;
                if (abcVar10 != null && ((fbcVar2.R || fbcVar2.I) && (f27 > f25 || f17 > f25))) {
                    float f161 = fbcVar2.A1 - fbcVar2.D1;
                    float f162 = fbcVar2.B1 + fbcVar2.C1;
                    float f163 = abcVar10.g;
                    float f164 = abcVar10.e;
                    float f165 = fbcVar2.f;
                    float f166 = fbcVar2.y1;
                    float f167 = ((((abcVar10.h * f164) - f165) / f156) * f166) + f162;
                    canvas3 = canvas;
                    fbcVar2.d(canvas3, paint5, f161 - f12, f161, ((((f163 * f164) - f165) / f156) * f166) + f162, f167, 0.8f);
                } else if (fbcVar2.w != null) {
                    i4 = 1;
                    if (fbcVar2.s.size() > 1) {
                        abc abcVar11 = fbcVar2.w;
                        RectF rectF16 = abcVar11.j;
                        float f168 = rectF16.top;
                        float f169 = rectF16.bottom;
                        float f170 = fbcVar2.B1 + fbcVar2.C1;
                        float f171 = abcVar11.f;
                        float f172 = abcVar11.g;
                        float f173 = abcVar11.e;
                        float f174 = fbcVar2.f;
                        float f175 = fbcVar2.y1;
                        float f176 = (((((f172 * f173) + f171) - f174) / f156) * f175) + f170;
                        float f177 = (((((abcVar11.h * f173) + f171) - f174) / f156) * f175) + f170;
                        canvas3 = canvas;
                        fbcVar2.d(canvas3, paint5, f168, f169, f176, f177, 0.8f);
                    } else {
                        canvas3 = canvas;
                    }
                    fbcVar = fbcVar2;
                    if (fbcVar.f0 > i4 && (abcVar3 = fbcVar.h) != null) {
                        float f178 = abcVar3.e;
                        float f179 = abcVar3.h;
                        float f180 = abcVar3.g;
                        j = (long) ((f179 - f180) * f178);
                        if (j > 68999) {
                            float f181 = fbcVar.C1 + fbcVar.B1;
                            i = i4;
                            float f182 = fbcVar.f;
                            float f183 = fbcVar.y1;
                            float f184 = ((((f180 * f178) - f182) / f156) * f183) + f181;
                            float f185 = ((((f179 * f178) - f182) / f156) * f183) + f181;
                            canvas3.save();
                            float f186 = fbcVar.A1 - fbcVar.D1;
                            canvas3.clipRect(f184, f186 - f12, f185, f186);
                            fbcVar.D0.setAlpha((int) (cm.U1(0.8f, 1.0f, f22) * 255.0f));
                            long j10 = 59000;
                            int min8 = (int) Math.min(fbcVar.f0 - 1, j / 59000);
                            int i42 = i;
                            while (i42 <= min8) {
                                if (Math.min(j10, j - (i42 * j10)) < 1000) {
                                    break;
                                }
                                float f187 = fbcVar.C1 + fbcVar.B1;
                                abc abcVar12 = fbcVar.h;
                                float f188 = ((((((long) (abcVar12.e * abcVar12.g)) + r2) - fbcVar.f) / f156) * fbcVar.y1) + f187;
                                Canvas canvas4 = canvas3;
                                canvas4.drawRect(f188, (fbcVar.A1 - fbcVar.D1) - f12, cm.M(1.0f) + f188, fbcVar.A1 - fbcVar.D1, fbcVar.D0);
                                canvas3 = canvas4;
                                StringBuilder sb = new StringBuilder("#");
                                i42++;
                                sb.append(i42);
                                canvas3.drawText(sb.toString(), f188 + cm.M(2.0f), ((fbcVar.A1 - fbcVar.D1) - f12) + cm.M(14.0f), fbcVar.I0);
                                j10 = 59000;
                            }
                            canvas3.restore();
                            e = fbcVar.f1.e(false, f25);
                            float contentHeight = ((fbcVar.A1 - fbcVar.getContentHeight()) + fbcVar.D1) - cm.O(2.3f);
                            float O4 = (fbcVar.A1 - fbcVar.D1) + cm.O(4.3f);
                            if (e > 0.0f) {
                                long j11 = fbcVar.g1;
                                if (j11 == -1) {
                                    abc abcVar13 = fbcVar.h;
                                    if (abcVar13 != null) {
                                        j11 = (long) (abcVar13.e * abcVar13.h);
                                    } else {
                                        abc abcVar14 = fbcVar.w;
                                        if (abcVar14 != null) {
                                            j11 = (long) ((abcVar14.h - abcVar14.g) * abcVar14.e);
                                        } else {
                                            if (fbcVar.I) {
                                                f30 = fbcVar.L;
                                                f31 = fbcVar.O;
                                            } else {
                                                f30 = fbcVar.V;
                                                f31 = fbcVar.a0;
                                            }
                                            j11 = (long) (f30 * f31);
                                        }
                                    }
                                }
                                Canvas canvas5 = canvas3;
                                f29 = contentHeight;
                                fbcVar2 = fbcVar;
                                fbcVar2.c(f29, O4, e * f19, j11, canvas5);
                            } else {
                                f29 = contentHeight;
                                fbcVar2 = fbcVar;
                            }
                            fbcVar2.c(f29, O4, (1.0f - e) * f19, fbcVar2.e, canvas);
                        }
                    }
                    i = i4;
                    e = fbcVar.f1.e(false, f25);
                    float contentHeight2 = ((fbcVar.A1 - fbcVar.getContentHeight()) + fbcVar.D1) - cm.O(2.3f);
                    float O42 = (fbcVar.A1 - fbcVar.D1) + cm.O(4.3f);
                    if (e > 0.0f) {
                    }
                    fbcVar2.c(f29, O42, (1.0f - e) * f19, fbcVar2.e, canvas);
                } else {
                    canvas3 = canvas;
                }
                fbcVar = fbcVar2;
                i4 = 1;
                if (fbcVar.f0 > i4) {
                    float f1782 = abcVar3.e;
                    float f1792 = abcVar3.h;
                    float f1802 = abcVar3.g;
                    j = (long) ((f1792 - f1802) * f1782);
                    if (j > 68999) {
                    }
                }
                i = i4;
                e = fbcVar.f1.e(false, f25);
                float contentHeight22 = ((fbcVar.A1 - fbcVar.getContentHeight()) + fbcVar.D1) - cm.O(2.3f);
                float O422 = (fbcVar.A1 - fbcVar.D1) + cm.O(4.3f);
                if (e > 0.0f) {
                }
                fbcVar2.c(f29, O422, (1.0f - e) * f19, fbcVar2.e, canvas);
            } else {
                i = 1;
            }
            if (z2) {
                canvas.restore();
            }
        } else {
            i = 1;
        }
        if (fbcVar2.q1) {
            float f189 = 1.0f / (1000.0f / cm.r);
            float f190 = fbcVar2.r1;
            long M4 = (long) ((cm.M(32.0f) / fbcVar2.y1) * min * f189 * f190);
            if (fbcVar2.b1) {
                fbcVar2.r1 = (f189 * 0.25f) + f190;
            }
            int i43 = fbcVar2.l1;
            if (i43 == 4 && (abcVar2 = fbcVar2.h) != null) {
                float f191 = abcVar2.g;
                long j12 = fbcVar2.f;
                long j13 = abcVar2.e;
                float f192 = j13;
                if (f191 < j12 / f192) {
                    i3 = -1;
                } else if (abcVar2.h > (j12 + min) / f192) {
                    i3 = i;
                } else {
                    fbcVar2.r1 = 1.0f;
                    i3 = 0;
                }
                long j14 = i3 * M4;
                fbcVar2.f = Utilities.k(j12 + j14, j13 - min, 0L);
                fbcVar2.e += j14;
                abc abcVar15 = fbcVar2.h;
                float f193 = (r3 - j12) / abcVar15.e;
                if (f193 > 0.0f) {
                    f3 = 1.0f;
                    max = Math.min(1.0f - abcVar15.h, f193);
                } else {
                    f3 = 1.0f;
                    max = Math.max(0.0f - abcVar15.g, f193);
                }
                abc abcVar16 = fbcVar2.h;
                abcVar16.g = Utilities.i(abcVar16.g + max, f3, 0.0f);
                abc abcVar17 = fbcVar2.h;
                abcVar17.h = Utilities.i(abcVar17.h + max, f3, 0.0f);
                zac zacVar = fbcVar2.a;
                if (zacVar != null) {
                    zacVar.I(false, fbcVar2.h.g);
                    fbcVar2.a.t0(fbcVar2.h.h);
                }
                fbcVar2.invalidate();
            } else if (i43 == 8) {
                float f194 = fbcVar2.W;
                long j15 = fbcVar2.U;
                float f195 = (-j15) + 100;
                long j16 = fbcVar2.V;
                float f196 = j16;
                if (f194 < f195 / f196) {
                    i2 = -1;
                } else if (fbcVar2.a0 >= ((r8 + min) - 100) / f196) {
                    i2 = i;
                } else {
                    fbcVar2.r1 = 1.0f;
                    i2 = 0;
                }
                if (i2 != 0) {
                    if (fbcVar2.T && (abcVar = fbcVar2.h) != null) {
                        long j17 = j15 - (i2 * M4);
                        float f197 = abcVar.h;
                        float f198 = abcVar.e;
                        k = Utilities.k(j17, (long) ((f197 * f198) - (f194 * f196)), (long) ((abcVar.g * f198) - (fbcVar2.a0 * f196)));
                        fbcVar2.U = k;
                    } else if (fbcVar2.K && fbcVar2.I) {
                        long j18 = j15 - (i2 * M4);
                        float f199 = fbcVar2.O;
                        float f200 = fbcVar2.L;
                        k = Utilities.k(j18, (long) ((f199 * f200) - (f194 * f196)), (long) ((fbcVar2.N * f200) - (fbcVar2.a0 * f196)));
                        fbcVar2.U = k;
                    } else {
                        k = Utilities.k(j15 - (i2 * M4), 0L, -(j16 - Math.min(fbcVar2.getBaseDuration(), fbcVar2.getMaxScrollDuration())));
                        fbcVar2.U = k;
                    }
                    float f201 = (-(k - j15)) / fbcVar2.V;
                    float min9 = f201 > 0.0f ? Math.min(1.0f - fbcVar2.a0, f201) : Math.max(0.0f - fbcVar2.W, f201);
                    if (fbcVar2.h == null) {
                        float f202 = fbcVar2.e;
                        float f203 = fbcVar2.V;
                        fbcVar2.e = (long) Utilities.i((min9 * f203) + f202, f203, 0.0f);
                    }
                    fbcVar2.W = Utilities.i(fbcVar2.W + min9, 1.0f, 0.0f);
                    fbcVar2.a0 = Utilities.i(fbcVar2.a0 + min9, 1.0f, 0.0f);
                    zac zacVar2 = fbcVar2.a;
                    if (zacVar2 != null) {
                        zacVar2.o0(fbcVar2.W);
                        fbcVar2.a.i0(fbcVar2.a0);
                        fbcVar2.a.y(fbcVar2.e, false);
                    }
                    fbcVar2.invalidate();
                } else {
                    fbcVar2.r1 = 1.0f;
                }
            } else {
                fbcVar2.r1 = 1.0f;
            }
        } else {
            fbcVar2.r1 = 1.0f;
        }
        int contentHeight3 = fbcVar2.getContentHeight();
        if (fbcVar2.c != contentHeight3) {
            fbcVar2.c = contentHeight3;
            Runnable runnable = fbcVar2.d;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void e(ViewGroup viewGroup, f6c f6cVar, tn0 tn0Var, etb etbVar) {
        int i;
        int i2 = this.n1;
        final byte b = 0;
        final byte b2 = 2;
        try {
            if (i2 == 2 && this.R) {
                t4b t4bVar = new t4b(getContext(), 0);
                t4bVar.b = 0.0f;
                t4bVar.c = 1.5f;
                t4bVar.c(this.c0);
                t4bVar.h = new yvc(this) { // from class: wac
                    public final /* synthetic */ fbc b;

                    {
                        this.b = this;
                    }

                    @Override // yvc
                    public final void a(Object obj) {
                        byte b3 = b;
                        fbc fbcVar = this.b;
                        Float f = (Float) obj;
                        switch (b3) {
                            case 0:
                                fbcVar.getClass();
                                fbcVar.c0 = f.floatValue();
                                zac zacVar = fbcVar.a;
                                if (zacVar != null) {
                                    zacVar.v(f.floatValue());
                                    break;
                                }
                                break;
                            case 1:
                                fbcVar.getClass();
                                fbcVar.P = f.floatValue();
                                zac zacVar2 = fbcVar.a;
                                if (zacVar2 != null) {
                                    zacVar2.p(f.floatValue());
                                    break;
                                }
                                break;
                            default:
                                fbcVar.h.i = f.floatValue();
                                zac zacVar3 = fbcVar.a;
                                if (zacVar3 != null) {
                                    zacVar3.W(f.floatValue());
                                    break;
                                }
                                break;
                        }
                    }
                };
                long min = Math.min(getBaseDuration(), getMaxScrollDuration());
                int i3 = this.z1;
                int i4 = this.C1;
                int i5 = this.B1;
                float min2 = Math.min((i3 - i4) - i5, ((((cm.U1(this.a0, 1.0f, this.j0.c) * this.V) + (this.U - this.f)) / min) * this.y1) + i4 + i5);
                y56 I = y56.I(viewGroup, f6cVar, this);
                I.q(t4bVar);
                I.o(true);
                I.b(R.drawable.msg_delete, on6.M0(2131744244, null), new vac(this, (byte) 1), false);
                I.Y(5);
                I.l0 = true;
                I.d0((-(this.z1 - min2)) + cm.M(18.0f), this.J0.top);
                I.c0();
                I.U(tn0Var, -etbVar.getX(), -etbVar.getY());
                performHapticFeedback(0, 1);
            } else {
                final byte b3 = 1;
                if (i2 == 1 && this.I) {
                    t4b t4bVar2 = new t4b(getContext(), 0);
                    t4bVar2.b = 0.0f;
                    t4bVar2.c = 1.5f;
                    t4bVar2.c(this.P);
                    t4bVar2.h = new yvc(this) { // from class: wac
                        public final /* synthetic */ fbc b;

                        {
                            this.b = this;
                        }

                        @Override // yvc
                        public final void a(Object obj) {
                            byte b32 = b3;
                            fbc fbcVar = this.b;
                            Float f = (Float) obj;
                            switch (b32) {
                                case 0:
                                    fbcVar.getClass();
                                    fbcVar.c0 = f.floatValue();
                                    zac zacVar = fbcVar.a;
                                    if (zacVar != null) {
                                        zacVar.v(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    fbcVar.getClass();
                                    fbcVar.P = f.floatValue();
                                    zac zacVar2 = fbcVar.a;
                                    if (zacVar2 != null) {
                                        zacVar2.p(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    fbcVar.h.i = f.floatValue();
                                    zac zacVar3 = fbcVar.a;
                                    if (zacVar3 != null) {
                                        zacVar3.W(f.floatValue());
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    long min3 = Math.min(getBaseDuration(), getMaxScrollDuration());
                    int i6 = this.z1;
                    int i7 = this.C1;
                    int i8 = this.B1;
                    float min4 = Math.min((i6 - i7) - i8, ((((cm.U1(this.O, 1.0f, this.h0.c) * this.L) + (this.M - this.f)) / min3) * this.y1) + i7 + i8);
                    y56 I2 = y56.I(viewGroup, f6cVar, this);
                    I2.q(t4bVar2);
                    I2.o(true);
                    I2.b(R.drawable.msg_delete, on6.M0(2131744008, null), new vac(this, b2), false);
                    I2.Y(5);
                    I2.l0 = true;
                    I2.d0((-(this.z1 - min4)) + cm.M(18.0f), this.B0.top);
                    I2.c0();
                    I2.U(tn0Var, -etbVar.getX(), -etbVar.getY());
                    performHapticFeedback(0, 1);
                } else if (i2 == 0 && this.h != null) {
                    t4b t4bVar3 = new t4b(getContext(), 0);
                    t4bVar3.b = 0.0f;
                    t4bVar3.c = 1.5f;
                    t4bVar3.c(this.h.i);
                    t4bVar3.h = new yvc(this) { // from class: wac
                        public final /* synthetic */ fbc b;

                        {
                            this.b = this;
                        }

                        @Override // yvc
                        public final void a(Object obj) {
                            byte b32 = b2;
                            fbc fbcVar = this.b;
                            Float f = (Float) obj;
                            switch (b32) {
                                case 0:
                                    fbcVar.getClass();
                                    fbcVar.c0 = f.floatValue();
                                    zac zacVar = fbcVar.a;
                                    if (zacVar != null) {
                                        zacVar.v(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    fbcVar.getClass();
                                    fbcVar.P = f.floatValue();
                                    zac zacVar2 = fbcVar.a;
                                    if (zacVar2 != null) {
                                        zacVar2.p(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    fbcVar.h.i = f.floatValue();
                                    zac zacVar3 = fbcVar.a;
                                    if (zacVar3 != null) {
                                        zacVar3.W(f.floatValue());
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    y56 I3 = y56.I(viewGroup, f6cVar, this);
                    I3.q(t4bVar3);
                    I3.Y(5);
                    I3.l0 = true;
                    I3.d0(cm.M(18.0f), this.x0.top);
                    I3.c0();
                    I3.U(tn0Var, -etbVar.getX(), -etbVar.getY());
                    performHapticFeedback(0, 1);
                } else {
                    if (i2 != 3 || (i = this.o1) < 0) {
                        return;
                    }
                    ArrayList arrayList = this.s;
                    if (i >= arrayList.size()) {
                        return;
                    }
                    abc abcVar = (abc) arrayList.get(this.o1);
                    t4b t4bVar4 = new t4b(getContext(), 0);
                    t4bVar4.b = 0.0f;
                    t4bVar4.c = 1.5f;
                    t4bVar4.c(abcVar.i);
                    t4bVar4.h = new tv9(this, abcVar, (byte) 22);
                    y56 I4 = y56.I(viewGroup, f6cVar, this);
                    I4.q(t4bVar4);
                    I4.Y(5);
                    I4.l0 = true;
                    I4.d0(cm.M(18.0f), abcVar.j.top);
                    I4.c0();
                    I4.U(tn0Var, -etbVar.getX(), -etbVar.getY());
                    performHapticFeedback(0, 1);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final long f() {
        return this.f0 * 59000;
    }

    public final long g() {
        return (long) Math.max(1000.0f, Math.min(getBaseDuration(), 59000L) * 0.15f);
    }

    public int getContentHeight() {
        return (int) (this.D1 + (this.h != null ? getVideoHeight() + cm.M(4.0f) : 0.0f) + (this.s.isEmpty() ? 0.0f : getCollageHeight() + cm.M(4.0f)) + (this.I ? getRoundHeight() + cm.M(4.0f) : 0.0f) + (this.R ? cm.M(4.0f) + getAudioHeight() : 0.0f) + this.D1);
    }

    public int getMaxCount() {
        return this.f0;
    }

    public long getMaxScrollDuration() {
        if (this.s.isEmpty()) {
            return Math.max(120000L, (long) (f() * 1.5f));
        }
        return 70000L;
    }

    public int getTimelineHeight() {
        return cm.X1(this.m0.c, cm.M(28.0f) + this.D1 + this.D1, getContentHeight());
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
        abc abcVar = this.h;
        if (abcVar == null && !this.I) {
            long j5 = this.U;
            long k3 = Utilities.k(j5 + ((long) f), 0L, -(this.V - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.U = k3;
            float f5 = k3 - j5;
            this.W = Utilities.i(this.W - (f5 / this.V), 1.0f, 0.0f);
            this.a0 = Utilities.i(this.a0 - (f5 / this.V), 1.0f, 0.0f);
            zac zacVar = this.a;
            if (zacVar != null) {
                zacVar.o0(this.W);
                this.a.i0(this.a0);
            }
        } else if (this.T) {
            if (abcVar != null) {
                float f6 = abcVar.g;
                long j6 = abcVar.e;
                f2 = j6 * f6;
                float f7 = abcVar.h;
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
                zac zacVar2 = this.a;
                if (zacVar2 != null) {
                    zacVar2.o0(this.W);
                    this.a.i0(this.a0);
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
                zac zacVar3 = this.a;
                if (zacVar3 != null) {
                    zacVar3.o0(this.W);
                    this.a.i0(this.a0);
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
        zac zacVar4 = this.a;
        if (zacVar4 != null) {
            zacVar4.D0(this.U + ((long) (this.W * this.V)));
        }
        if (!this.q1) {
            zac zacVar5 = this.a;
            if (zacVar5 != null) {
                zacVar5.Q(true);
                abc abcVar2 = this.h;
                if (abcVar2 != null) {
                    long j18 = this.U + ((long) (this.W * this.V));
                    float f17 = abcVar2.h;
                    float f18 = abcVar2.e;
                    k2 = Utilities.k(j18, (long) (f17 * f18), (long) (abcVar2.g * f18));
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
                    this.f1.e(true, 1.0f);
                }
                zac zacVar6 = this.a;
                this.e = k2;
                zacVar6.y(k2, false);
                return;
            }
            if (!this.v1) {
                return;
            }
        }
        abc abcVar3 = this.h;
        if (abcVar3 != null) {
            long j21 = this.U + ((long) (this.W * this.V));
            float f22 = abcVar3.h;
            float f23 = abcVar3.e;
            k = Utilities.k(j21, (long) (f22 * f23), (long) (abcVar3.g * f23));
            this.e = k;
        } else if (!this.I || abcVar3 == null) {
            float f24 = this.W;
            long j22 = this.V;
            k = Utilities.k((long) (f24 * j22), j22, 0L);
            this.e = k;
        } else {
            long j23 = this.U + ((long) (this.W * this.V));
            float f25 = this.O;
            float f26 = abcVar3.e;
            k = Utilities.k(j23, (long) (f25 * f26), (long) (this.N * f26));
            this.e = k;
        }
        zac zacVar7 = this.a;
        if (zacVar7 != null) {
            zacVar7.y(k, false);
        }
    }

    public final void i(abc abcVar, float f) {
        long k;
        long k2;
        long j;
        long j2;
        long j3;
        long j4;
        if (abcVar != null) {
            abc abcVar2 = this.w;
            if (abcVar2 != abcVar && abcVar2 != null) {
                if (this.n == this.s.indexOf(abcVar)) {
                    abc abcVar3 = this.w;
                    float f2 = abcVar3.e;
                    float f3 = abcVar.h;
                    float f4 = abcVar.e;
                    long j5 = (long) ((f2 * 1.0f) - (f3 * f4));
                    float f5 = abcVar.g;
                    long j6 = (long) ((f2 * 0.0f) - (f5 * f4));
                    float min = Math.min(f3 - f5, ((abcVar3.h - abcVar3.g) * f2) / f4);
                    long j7 = abcVar.f;
                    long j8 = (long) f;
                    long j9 = j7 + j8;
                    if (j9 > j5) {
                        float i = Utilities.i((((this.w.h * r2.e) - j7) - j8) / abcVar.e, 1.0f, min);
                        abcVar.h = i;
                        float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                        abcVar.g = i2;
                        abc abcVar4 = this.w;
                        float f6 = abcVar4.h;
                        float f7 = abcVar4.e;
                        float f8 = abcVar.h;
                        float f9 = abcVar.e;
                        long j10 = (long) ((f6 * f7) - (f8 * f9));
                        long j11 = (long) ((abcVar4.g * f7) - (i2 * f9));
                        if (j10 < j11) {
                            j4 = j11;
                            j3 = j10;
                        } else {
                            j3 = j11;
                            j4 = j10;
                        }
                        abcVar.f = Utilities.k(abcVar.f + j8, j4, j3);
                        zac zacVar = this.a;
                        if (zacVar != null) {
                            zacVar.f0(abcVar.g, abcVar.a);
                            this.a.r0(abcVar.h, abcVar.a);
                        }
                    } else if (j9 < j6) {
                        float i3 = Utilities.i((((this.w.g * r2.e) - j7) - j8) / abcVar.e, 1.0f - min, 0.0f);
                        abcVar.g = i3;
                        float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                        abcVar.h = i4;
                        abc abcVar5 = this.w;
                        float f10 = abcVar5.h;
                        float f11 = abcVar5.e;
                        float f12 = abcVar.e;
                        long j12 = (long) ((f10 * f11) - (i4 * f12));
                        long j13 = (long) ((abcVar5.g * f11) - (abcVar.g * f12));
                        if (j12 < j13) {
                            j2 = j13;
                            j = j12;
                        } else {
                            j = j13;
                            j2 = j12;
                        }
                        abcVar.f = Utilities.k(abcVar.f + j8, j2, j);
                        zac zacVar2 = this.a;
                        if (zacVar2 != null) {
                            zacVar2.f0(abcVar.g, abcVar.a);
                            this.a.r0(abcVar.h, abcVar.a);
                        }
                    } else {
                        abcVar.f = j9;
                    }
                } else {
                    long j14 = abcVar.f + ((long) f);
                    float baseDuration = getBaseDuration();
                    float f13 = abcVar.e;
                    abcVar.f = Utilities.k(j14, (long) (baseDuration - (abcVar.h * f13)), (long) ((-abcVar.g) * f13));
                }
            }
            invalidate();
            zac zacVar3 = this.a;
            if (zacVar3 != null) {
                zacVar3.B0(abcVar.a, abcVar.f);
            }
            if (!this.q1) {
                zac zacVar4 = this.a;
                if (zacVar4 != null) {
                    zacVar4.Q(true);
                    abc abcVar6 = this.w;
                    if (abcVar6 == abcVar || abcVar6 == null) {
                        float f14 = abcVar.g;
                        long j15 = abcVar.e;
                        k2 = Utilities.k((long) (f14 * j15), j15, 0L);
                    } else {
                        long j16 = abcVar.f + ((long) (abcVar.g * abcVar.e));
                        float f15 = abcVar6.h;
                        float f16 = abcVar6.e;
                        k2 = Utilities.k(j16, (long) (f15 * f16), (long) (abcVar6.g * f16));
                    }
                    abc abcVar7 = this.w;
                    if (abcVar7 != abcVar && abcVar7 != null && Math.abs(this.e - k2) > 400) {
                        this.g1 = this.e;
                        this.f1.e(true, 1.0f);
                    }
                    zac zacVar5 = this.a;
                    this.e = k2;
                    zacVar5.y(k2, false);
                    return;
                }
                if (!this.v1) {
                    return;
                }
            }
            abc abcVar8 = this.w;
            if (abcVar8 == abcVar || abcVar8 == null) {
                float f17 = abcVar.g;
                long j17 = abcVar.e;
                k = Utilities.k((long) (f17 * j17), j17, 0L);
                this.e = k;
            } else {
                long j18 = abcVar.f + ((long) (abcVar.g * abcVar.e));
                float f18 = abcVar8.h;
                float f19 = abcVar8.e;
                k = Utilities.k(j18, (long) (f18 * f19), (long) (abcVar8.g * f19));
                this.e = k;
            }
            zac zacVar6 = this.a;
            if (zacVar6 != null) {
                zacVar6.y(k, false);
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
        abc abcVar = this.h;
        if (abcVar == null) {
            long j5 = this.M;
            long k3 = Utilities.k(j5 + ((long) f), 0L, -(this.L - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.M = k3;
            float f2 = k3 - j5;
            this.N = Utilities.i(this.N - (f2 / this.L), 1.0f, 0.0f);
            this.O = Utilities.i(this.O - (f2 / this.L), 1.0f, 0.0f);
            zac zacVar = this.a;
            if (zacVar != null) {
                zacVar.M(this.N);
                this.a.y0(this.O);
            }
        } else if (this.K) {
            float f3 = abcVar.h;
            float f4 = abcVar.e;
            float f5 = this.O;
            float f6 = this.L;
            long j6 = (long) ((f3 * f4) - (f5 * f6));
            float f7 = abcVar.g;
            float f8 = this.N;
            long j7 = (long) ((f7 * f4) - (f8 * f6));
            float min = Math.min(f5 - f8, ((f3 - f7) * f4) / f6);
            long j8 = this.M;
            long j9 = (long) f;
            long j10 = j8 + j9;
            if (j10 > j6) {
                float i = Utilities.i((((this.h.h * r1.e) - j8) - j9) / this.L, 1.0f, min);
                this.O = i;
                float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                this.N = i2;
                abc abcVar2 = this.h;
                float f9 = abcVar2.h;
                float f10 = abcVar2.e;
                float f11 = this.O;
                float f12 = this.L;
                long j11 = (long) ((f9 * f10) - (f11 * f12));
                long j12 = (long) ((abcVar2.g * f10) - (i2 * f12));
                if (j11 < j12) {
                    j4 = j12;
                    j3 = j11;
                } else {
                    j3 = j12;
                    j4 = j11;
                }
                this.M = Utilities.k(this.M + j9, j4, j3);
                zac zacVar2 = this.a;
                if (zacVar2 != null) {
                    zacVar2.M(this.N);
                    this.a.y0(this.O);
                }
            } else if (j10 < j7) {
                float i3 = Utilities.i((((this.h.g * r1.e) - j8) - j9) / this.L, 1.0f - min, 0.0f);
                this.N = i3;
                float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                this.O = i4;
                abc abcVar3 = this.h;
                float f13 = abcVar3.h;
                float f14 = abcVar3.e;
                float f15 = this.L;
                long j13 = (long) ((f13 * f14) - (i4 * f15));
                long j14 = (long) ((abcVar3.g * f14) - (this.N * f15));
                if (j13 < j14) {
                    j2 = j14;
                    j = j13;
                } else {
                    j = j14;
                    j2 = j13;
                }
                this.M = Utilities.k(this.M + j9, j2, j);
                zac zacVar3 = this.a;
                if (zacVar3 != null) {
                    zacVar3.M(this.N);
                    this.a.y0(this.O);
                }
            } else {
                this.M = j10;
            }
        } else {
            long j15 = this.M + ((long) f);
            float baseDuration = getBaseDuration();
            float f16 = this.L;
            this.M = Utilities.k(j15, (long) (baseDuration - (this.O * f16)), (long) ((-this.N) * f16));
        }
        invalidate();
        zac zacVar4 = this.a;
        if (zacVar4 != null) {
            zacVar4.d0(this.M + ((long) (this.N * this.L)));
        }
        if (!this.q1) {
            zac zacVar5 = this.a;
            if (zacVar5 != null) {
                zacVar5.Q(true);
                abc abcVar4 = this.h;
                if (abcVar4 != null) {
                    long j16 = this.M + ((long) (this.N * this.L));
                    float f17 = abcVar4.h;
                    float f18 = abcVar4.e;
                    k2 = Utilities.k(j16, (long) (f17 * f18), (long) (abcVar4.g * f18));
                } else {
                    float f19 = this.N;
                    long j17 = this.L;
                    k2 = Utilities.k((long) (f19 * j17), j17, 0L);
                }
                if (this.h != null && Math.abs(this.e - k2) > 400) {
                    this.g1 = this.e;
                    this.f1.e(true, 1.0f);
                }
                zac zacVar6 = this.a;
                this.e = k2;
                zacVar6.y(k2, false);
                return;
            }
            if (!this.v1) {
                return;
            }
        }
        abc abcVar5 = this.h;
        if (abcVar5 != null) {
            long j18 = this.M + ((long) (this.N * this.L));
            float f20 = abcVar5.h;
            float f21 = abcVar5.e;
            k = Utilities.k(j18, (long) (f20 * f21), (long) (abcVar5.g * f21));
            this.e = k;
        } else {
            float f22 = this.N;
            long j19 = this.L;
            k = Utilities.k((long) (f22 * j19), j19, 0L);
            this.e = k;
        }
        zac zacVar7 = this.a;
        if (zacVar7 != null) {
            zacVar7.y(k, false);
        }
    }

    public final void k() {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        abc abcVar = this.h;
        float f = (abcVar.h + abcVar.g) / 2.0f;
        long j = abcVar.e;
        this.f = Utilities.k((long) ((f * j) - (min / 2.0f)), j - min, 0L);
        invalidate();
    }

    public final void l(boolean z) {
        if (z && this.I) {
            this.K = true;
            this.T = false;
        } else {
            this.K = false;
            this.T = this.R && this.h == null;
        }
        invalidate();
    }

    public final boolean m(boolean z, float f) {
        abc abcVar = this.h;
        ArrayList arrayList = this.s;
        if (abcVar == null && !this.R && arrayList.isEmpty()) {
            return false;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float f2 = ((f - this.C1) - this.B1) / this.y1;
        abc abcVar2 = this.w;
        long j = abcVar2 != null ? (long) ((abcVar2.g * abcVar2.e) + abcVar2.f) : 0L;
        float f3 = f2 * min;
        if (abcVar2 == null) {
            j = this.h == null ? this.U : 0L;
        }
        long i = (long) Utilities.i((f3 - j) + this.f, getBaseDuration(), 0.0f);
        abc abcVar3 = this.h;
        if (abcVar3 != null) {
            float f4 = i / abcVar3.e;
            if (f4 < abcVar3.g || f4 > abcVar3.h) {
                return false;
            }
        }
        abc abcVar4 = this.w;
        if (abcVar4 != null && (i < 0 || i >= ((long) ((abcVar4.h - abcVar4.g) * abcVar4.e)))) {
            return false;
        }
        if (this.R && abcVar3 == null && arrayList.isEmpty()) {
            float f5 = i / this.V;
            if (f5 < this.W || f5 > this.a0) {
                return false;
            }
        }
        this.e = i;
        invalidate();
        zac zacVar = this.a;
        if (zacVar != null) {
            zacVar.y(i, z);
        }
        hw9 hw9Var = this.h1;
        if (hw9Var != null) {
            cm.r(hw9Var);
            this.h1 = null;
        }
        if (!z) {
            return true;
        }
        hw9 hw9Var2 = new hw9(this, i, (byte) 12);
        this.h1 = hw9Var2;
        cm.g3(hw9Var2, 150L);
        return true;
    }

    public final void n(String str, long j, long j2, float f, float f2, float f3, boolean z) {
        boolean z2;
        long j3;
        boolean z3;
        abc abcVar;
        if (TextUtils.equals(this.J, str)) {
            return;
        }
        dbc dbcVar = this.Q;
        if (dbcVar != null) {
            dbcVar.a();
            this.Q = null;
        }
        long j4 = this.L;
        byte b = 0;
        if (str != null) {
            this.J = str;
            this.L = j;
            this.M = j2 - ((long) (j * f));
            this.N = f;
            this.O = f2;
            this.P = f3;
            if (getMeasuredWidth() <= 0 || this.Q != null || ((abcVar = this.h) != null && abcVar.e < 1)) {
                z2 = false;
                j3 = j4;
                z3 = true;
            } else {
                String str2 = this.J;
                int i = this.z1;
                int i2 = this.C1;
                int i3 = (i - i2) - i2;
                int M = cm.M(38.0f);
                long j5 = this.L;
                Long valueOf = j5 > 2 ? Long.valueOf(j5) : null;
                abc abcVar2 = this.h;
                j3 = j4;
                z2 = false;
                z3 = true;
                this.Q = new dbc(this, false, str2, i3, M, valueOf, abcVar2 != null ? abcVar2.e : getMaxScrollDuration(), -1L, -1L, new vac(this, b));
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
            p();
        }
        if (this.R && this.I && this.h == null) {
            this.W = 0.0f;
            this.a0 = Utilities.i(j / this.V, 1.0f, 0.0f);
        }
        if (!z) {
            this.h0.f(this.K, z3);
            this.j0.f(this.T, z3);
            this.g0.f(this.I, z3);
        }
        invalidate();
    }

    public final void o(boolean z, String str, long j, float f) {
        abc abcVar = this.h;
        if (TextUtils.equals(abcVar == null ? null : abcVar.d, str)) {
            return;
        }
        abc abcVar2 = this.h;
        if (abcVar2 != null) {
            dbc dbcVar = abcVar2.c;
            if (dbcVar != null) {
                dbcVar.a();
                this.h.c = null;
            }
            this.h = null;
        }
        if (str != null) {
            this.f = 0L;
            abc abcVar3 = new abc(this);
            this.h = abcVar3;
            abcVar3.b = z;
            abcVar3.d = str;
            abcVar3.e = j;
            abcVar3.i = f;
            abcVar3.a(false);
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

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.P0.setTextSize(cm.M(12.0f));
        this.T0.setTextSize(cm.M(12.0f));
        int M = cm.M(12.0f);
        this.C1 = M;
        int M2 = cm.M(5.0f);
        this.D1 = M2;
        setPadding(M, M2, cm.M(12.0f), cm.M(5.0f));
        int size = View.MeasureSpec.getSize(i);
        this.z1 = size;
        int M3 = cm.M(388.0f);
        this.A1 = M3;
        setMeasuredDimension(size, M3);
        int M4 = cm.M(10.0f);
        this.B1 = M4;
        this.y1 = (this.z1 - (M4 << 1)) - (this.C1 << 1);
        abc abcVar = this.h;
        if (abcVar != null && abcVar.d != null && abcVar.c == null) {
            abcVar.a(false);
        }
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                abc abcVar2 = (abc) obj;
                if (abcVar2.d != null && abcVar2.c == null) {
                    abcVar2.a(false);
                    abcVar2.b();
                }
            }
        }
        if (this.S == null || this.e0 != null) {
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
        hw9 hw9Var;
        boolean z2;
        VelocityTracker velocityTracker;
        zac zacVar;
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
        float A;
        float v;
        float A2;
        boolean z3;
        float v2;
        boolean z4;
        zac zacVar2;
        int i;
        float f;
        float f2;
        boolean z5;
        float f3;
        float i2;
        zac zacVar3;
        zac zacVar4;
        float f4;
        float f5;
        abc abcVar = this.h;
        ArrayList arrayList = this.s;
        if (abcVar != null || !arrayList.isEmpty() || this.R || this.I) {
            float timelineHeight = this.A1 - getTimelineHeight();
            if (motionEvent.getAction() != 0 || motionEvent.getY() >= timelineHeight) {
                long currentTimeMillis = System.currentTimeMillis();
                int action = motionEvent.getAction();
                tba tbaVar = this.a1;
                keb kebVar = this.c1;
                if (action == 0) {
                    hw9 hw9Var2 = this.h1;
                    if (hw9Var2 != null) {
                        cm.r(hw9Var2);
                        this.h1 = null;
                    }
                    tbaVar.a();
                    this.m1 = -1;
                    this.l1 = b(motionEvent);
                    this.n1 = -1;
                    this.o1 = -1;
                    int i3 = this.A1 - this.D1;
                    if (!this.n0) {
                        if (this.s0.contains(motionEvent.getX(), motionEvent.getY())) {
                            this.n1 = 10;
                            this.l1 = -1;
                        }
                    }
                    float f6 = 2.0f;
                    if (this.n1 != -1 || this.h == null) {
                        f4 = 4.0f;
                    } else {
                        float f7 = i3;
                        if (motionEvent.getY() < f7) {
                            f4 = 4.0f;
                            if (motionEvent.getY() > (f7 - getVideoHeight()) - cm.M(2.0f)) {
                                this.n1 = 0;
                            }
                        } else {
                            f4 = 4.0f;
                        }
                        i3 = (int) (f7 - (getVideoHeight() + cm.M(f4)));
                    }
                    if (this.n1 == -1 && !arrayList.isEmpty()) {
                        int i4 = 0;
                        while (i4 < arrayList.size()) {
                            f5 = f6;
                            float X1 = cm.X1(((abc) arrayList.get(i4)).k.c, cm.M(28.0f), cm.M(38.0f));
                            float f8 = i3;
                            if (motionEvent.getY() < f8 && motionEvent.getY() > (f8 - X1) - cm.M(f5)) {
                                this.n1 = 3;
                                this.o1 = i4;
                                break;
                            }
                            i3 = (int) (f8 - (X1 + cm.M(f4)));
                            i4++;
                            f6 = f5;
                        }
                    }
                    f5 = f6;
                    if (this.n1 == -1 && this.I) {
                        float f9 = i3;
                        if (motionEvent.getY() < f9 && motionEvent.getY() > (f9 - getRoundHeight()) - cm.M(f5)) {
                            this.n1 = 1;
                        }
                        i3 = (int) (f9 - (getRoundHeight() + cm.M(f4)));
                    }
                    if (this.n1 == -1 && this.R) {
                        float f10 = i3;
                        if (motionEvent.getY() < f10 && motionEvent.getY() > (f10 - getAudioHeight()) - cm.M(f5)) {
                            this.n1 = 2;
                        }
                        getAudioHeight();
                        Typeface typeface = cm.a;
                    }
                    this.j1 = System.currentTimeMillis();
                    int i5 = this.l1;
                    this.p1 = i5 == 0 || i5 == -1 || i5 == 1;
                    this.s1 = false;
                    if (i5 == 1 || i5 == 5 || i5 == 8) {
                        this.t1 = VelocityTracker.obtain();
                    } else {
                        VelocityTracker velocityTracker7 = this.t1;
                        if (velocityTracker7 != null) {
                            velocityTracker7.recycle();
                            this.t1 = null;
                        }
                    }
                    this.r1 = 1.0f;
                    this.q1 = false;
                    this.k1 = motionEvent.getX();
                    if (!this.b1) {
                        cm.r(kebVar);
                        cm.g3(kebVar, ViewConfiguration.getLongPressTimeout());
                    }
                } else if (motionEvent.getAction() == 2) {
                    float x = motionEvent.getX() - this.k1;
                    if (this.n0 && (this.q1 || Math.abs(x) > cm.e)) {
                        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
                        abc abcVar2 = this.h;
                        if (abcVar2 != null) {
                            int i6 = this.l1;
                            if (i6 == 1) {
                                this.f = (long) Utilities.i(this.f - ((x / this.y1) * min), abcVar2.e - min, 0.0f);
                                invalidate();
                                if (!this.q1) {
                                    this.r1 = 1.0f;
                                }
                                this.q1 = true;
                                this.p1 = false;
                            } else if (i6 == 2 || i6 == 3 || i6 == 4) {
                                float f11 = abcVar2.e;
                                float f12 = (min / f11) * (x / this.y1);
                                if (i6 == 2) {
                                    abcVar2.g = Utilities.i(abcVar2.g + f12, abcVar2.h - (1000.0f / f11), 0.0f);
                                    zac zacVar5 = this.a;
                                    if (zacVar5 != null) {
                                        zacVar5.I(false, this.h.g);
                                    }
                                    abc abcVar3 = this.h;
                                    float f13 = abcVar3.h - abcVar3.g;
                                    float f14 = f();
                                    abc abcVar4 = this.h;
                                    if (f13 > f14 / abcVar4.e) {
                                        abcVar4.h = ny6.A(f(), this.h.e, abcVar4.g, 1.0f);
                                        zac zacVar6 = this.a;
                                        if (zacVar6 != null) {
                                            zacVar6.t0(this.h.h);
                                        }
                                    }
                                } else if (i6 == 3) {
                                    abcVar2.h = Utilities.i(abcVar2.h + f12, 1.0f, (1000.0f / f11) + abcVar2.g);
                                    zac zacVar7 = this.a;
                                    if (zacVar7 != null) {
                                        zacVar7.t0(this.h.h);
                                    }
                                    abc abcVar5 = this.h;
                                    float f15 = abcVar5.h - abcVar5.g;
                                    float f16 = f();
                                    abc abcVar6 = this.h;
                                    if (f15 > f16 / abcVar6.e) {
                                        abcVar6.g = fr1.v(f(), this.h.e, abcVar6.h, 0.0f);
                                        zac zacVar8 = this.a;
                                        if (zacVar8 != null) {
                                            zacVar8.I(false, this.h.g);
                                        }
                                    }
                                } else if (i6 == 4) {
                                    float min2 = f12 > 0.0f ? Math.min(1.0f - abcVar2.h, f12) : Math.max(-abcVar2.g, f12);
                                    abc abcVar7 = this.h;
                                    float f17 = abcVar7.g + min2;
                                    abcVar7.g = f17;
                                    abcVar7.h += min2;
                                    zac zacVar9 = this.a;
                                    if (zacVar9 != null) {
                                        zacVar9.I(false, f17);
                                        this.a.t0(this.h.h);
                                    }
                                }
                                float f18 = this.e;
                                abc abcVar8 = this.h;
                                float f19 = abcVar8.e;
                                float f20 = f18 / f19;
                                float f21 = abcVar8.g;
                                if (f20 < f21 || f20 > abcVar8.h) {
                                    long j5 = (long) (f21 * f19);
                                    this.e = j5;
                                    zac zacVar10 = this.a;
                                    if (zacVar10 != null) {
                                        zacVar10.y(j5, false);
                                    }
                                }
                                invalidate();
                                if (!this.q1) {
                                    this.r1 = 1.0f;
                                }
                                this.q1 = true;
                                this.p1 = false;
                            }
                            this.k1 = motionEvent.getX();
                        }
                        int i7 = this.l1;
                        if (i7 == 6 || i7 == 7 || i7 == 8) {
                            float f22 = (min / this.V) * (x / this.y1);
                            if (i7 == 6) {
                                float g = this.a0 - (g() / this.V);
                                float max = Math.max(0L, this.f - this.U);
                                float f23 = this.V;
                                float f24 = max / f23;
                                abc abcVar9 = this.h;
                                if (abcVar9 != null) {
                                    v = xv2.C((abcVar9.g * abcVar9.e) + this.f, this.U, f23, f24);
                                } else {
                                    abc abcVar10 = this.w;
                                    if (abcVar10 != null) {
                                        v = xv2.C((abcVar10.g * abcVar10.e) + this.f, this.U, f23, f24);
                                    } else if (this.I) {
                                        v = xv2.C((this.N * this.L) + this.f, this.U, f23, f24);
                                    } else {
                                        v = fr1.v(f(), this.V, this.a0, f24);
                                        if (!this.s1 && f22 < 0.0f && this.W <= this.a0 - (f() / this.V)) {
                                            this.l1 = 8;
                                        }
                                    }
                                }
                                float f25 = this.W;
                                float i8 = Utilities.i(f25 + f22, g, v);
                                this.W = i8;
                                if (Math.abs(f25 - i8) > 0.01f) {
                                    this.s1 = true;
                                }
                                zac zacVar11 = this.a;
                                if (zacVar11 != null) {
                                    zacVar11.D0(this.U + ((long) (this.W * this.V)));
                                }
                                zac zacVar12 = this.a;
                                if (zacVar12 != null) {
                                    zacVar12.o0(this.W);
                                }
                            } else if (i7 == 7) {
                                float min3 = Math.min(1.0f, Math.max(0L, (this.f - this.U) + min) / this.V);
                                float f26 = this.W;
                                float g2 = g();
                                float f27 = this.V;
                                float f28 = (g2 / f27) + f26;
                                abc abcVar11 = this.h;
                                if (abcVar11 != null) {
                                    A = Math.min(min3, (((abcVar11.h * abcVar11.e) + this.f) - this.U) / f27);
                                } else {
                                    abc abcVar12 = this.w;
                                    if (abcVar12 != null) {
                                        A = Math.min(min3, (((abcVar12.h * abcVar12.e) + this.f) - this.U) / f27);
                                    } else if (this.I) {
                                        A = Math.min(min3, (((this.O * this.L) + this.f) - this.U) / f27);
                                    } else {
                                        A = ny6.A(f(), this.V, this.W, min3);
                                        if (!this.s1 && f22 > 0.0f) {
                                            if (this.a0 >= (f() / this.V) + this.W) {
                                                this.l1 = 8;
                                            }
                                        }
                                    }
                                }
                                float f29 = this.a0;
                                float i9 = Utilities.i(f29 + f22, A, f28);
                                this.a0 = i9;
                                if (Math.abs(f29 - i9) > 0.01f) {
                                    this.s1 = true;
                                }
                                zac zacVar13 = this.a;
                                if (zacVar13 != null) {
                                    zacVar13.i0(this.a0);
                                }
                            }
                            if (this.l1 == 8) {
                                float min4 = f22 > 0.0f ? Math.min(Math.max(0.0f, Math.min(1.0f, Math.max(0L, (this.f - this.U) + min) / this.V) - this.a0), f22) : Math.max(Math.min(0.0f, (Math.max(0L, this.f - this.U) / this.V) - this.W), f22);
                                float f30 = this.W + min4;
                                this.W = f30;
                                this.a0 += min4;
                                zac zacVar14 = this.a;
                                if (zacVar14 != null) {
                                    zacVar14.o0(f30);
                                    this.a.D0(this.U + ((long) (this.W * this.V)));
                                    this.a.i0(this.a0);
                                }
                                zac zacVar15 = this.a;
                                if (zacVar15 != null) {
                                    zacVar15.Q(true);
                                }
                            }
                            if (this.h == null && !this.I) {
                                this.e = (long) (this.W * this.V);
                                zac zacVar16 = this.a;
                                if (zacVar16 != null) {
                                    zacVar16.Q(true);
                                    this.a.y(this.e, false);
                                }
                            }
                            invalidate();
                            if (!this.q1) {
                                this.r1 = 1.0f;
                            }
                            this.q1 = true;
                            this.p1 = false;
                        } else if (i7 == 10 || i7 == 11 || i7 == 12) {
                            float f31 = (min / this.L) * (x / this.y1);
                            if (i7 == 10) {
                                float g3 = this.O - (g() / this.L);
                                float max2 = Math.max(0L, this.f - this.M);
                                float f32 = this.L;
                                float f33 = max2 / f32;
                                abc abcVar13 = this.h;
                                if (abcVar13 != null) {
                                    v2 = xv2.C((abcVar13.g * abcVar13.e) + this.f, this.M, f32, f33);
                                } else {
                                    abc abcVar14 = this.w;
                                    if (abcVar14 != null) {
                                        v2 = xv2.C((abcVar14.g * abcVar14.e) + this.f, this.M, f32, f33);
                                    } else {
                                        v2 = fr1.v(f(), this.L, this.O, f33);
                                        if (!this.s1 && f31 < 0.0f && this.N <= this.O - (f() / this.L)) {
                                            this.l1 = 8;
                                        }
                                    }
                                }
                                float f34 = this.N;
                                float i10 = Utilities.i(f34 + f31, g3, v2);
                                this.N = i10;
                                if (Math.abs(f34 - i10) > 0.01f) {
                                    this.s1 = true;
                                }
                                zac zacVar17 = this.a;
                                if (zacVar17 != null) {
                                    zacVar17.d0(this.M + ((long) (this.N * this.L)));
                                }
                                zac zacVar18 = this.a;
                                if (zacVar18 != null) {
                                    zacVar18.M(this.N);
                                }
                            } else if (i7 == 11) {
                                float min5 = Math.min(1.0f, Math.max(0L, (this.f - this.M) + min) / this.L);
                                float f35 = this.N;
                                float g4 = g();
                                float f36 = this.L;
                                float f37 = (g4 / f36) + f35;
                                abc abcVar15 = this.h;
                                if (abcVar15 != null) {
                                    min5 = Math.min(min5, (((abcVar15.h * abcVar15.e) + this.f) - this.M) / f36);
                                }
                                abc abcVar16 = this.w;
                                if (abcVar16 != null) {
                                    A2 = Math.min(min5, (((abcVar16.h * abcVar16.e) + this.f) - this.M) / this.L);
                                } else {
                                    A2 = ny6.A(f(), this.L, this.N, min5);
                                    if (!this.s1 && f31 > 0.0f) {
                                        if (this.O >= (f() / this.L) + this.N) {
                                            this.l1 = 8;
                                        }
                                    }
                                }
                                float f38 = this.O;
                                float i11 = Utilities.i(f38 + f31, A2, f37);
                                this.O = i11;
                                if (Math.abs(f38 - i11) > 0.01f) {
                                    this.s1 = true;
                                }
                                zac zacVar19 = this.a;
                                if (zacVar19 != null) {
                                    zacVar19.y0(this.O);
                                }
                            }
                            if (this.l1 == 12) {
                                float min6 = f31 > 0.0f ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - this.M) + min) / this.L) - this.O, f31) : Math.max((Math.max(0L, this.f - this.M) / this.L) - this.N, f31);
                                float f39 = this.N + min6;
                                this.N = f39;
                                this.O += min6;
                                zac zacVar20 = this.a;
                                if (zacVar20 != null) {
                                    zacVar20.M(f39);
                                    this.a.d0(this.M + ((long) (this.N * this.L)));
                                    this.a.y0(this.O);
                                }
                                zac zacVar21 = this.a;
                                if (zacVar21 != null) {
                                    zacVar21.Q(true);
                                }
                            }
                            if (this.h == null) {
                                this.e = (long) (this.N * this.L);
                                zac zacVar22 = this.a;
                                if (zacVar22 != null) {
                                    zacVar22.Q(true);
                                    z3 = false;
                                    this.a.y(this.e, false);
                                    invalidate();
                                    if (!this.q1) {
                                        this.r1 = 1.0f;
                                    }
                                    this.q1 = true;
                                    this.p1 = z3;
                                }
                            }
                            z3 = false;
                            invalidate();
                            if (!this.q1) {
                            }
                            this.q1 = true;
                            this.p1 = z3;
                        } else {
                            int i12 = this.m1;
                            if (i12 < 0 || i12 >= arrayList.size() || !((i = this.l1) == 13 || i == 14 || i == 15)) {
                                int i13 = this.l1;
                                if (i13 == 5) {
                                    h((x / this.y1) * min);
                                    if (!this.q1) {
                                        this.r1 = 1.0f;
                                    }
                                    this.q1 = true;
                                    this.p1 = false;
                                } else if (i13 == 9) {
                                    j((x / this.y1) * min);
                                    if (!this.q1) {
                                        this.r1 = 1.0f;
                                    }
                                    this.q1 = true;
                                    this.p1 = false;
                                } else {
                                    int i14 = this.m1;
                                    if (i14 >= 0 && i14 < arrayList.size() && this.l1 == 16) {
                                        i((abc) arrayList.get(this.m1), (x / this.y1) * min);
                                        if (!this.q1) {
                                            this.r1 = 1.0f;
                                        }
                                        this.q1 = true;
                                        this.p1 = false;
                                    } else if (this.p1) {
                                        m(currentTimeMillis - this.i1 < 350, motionEvent.getX());
                                        if (this.q1 || (zacVar2 = this.a) == null) {
                                            z4 = true;
                                        } else {
                                            z4 = true;
                                            zacVar2.Q(true);
                                        }
                                        if (!this.q1) {
                                            this.r1 = 1.0f;
                                        }
                                        this.q1 = z4;
                                    }
                                }
                            } else {
                                abc abcVar17 = (abc) arrayList.get(this.m1);
                                float f40 = (min / abcVar17.e) * (x / this.y1);
                                int i15 = this.l1;
                                if (i15 == 13) {
                                    float g5 = abcVar17.h - (g() / abcVar17.e);
                                    float max3 = Math.max(0L, this.f - abcVar17.f) / abcVar17.e;
                                    if (abcVar17 == this.w) {
                                        f = f40;
                                        max3 = fr1.v(f(), abcVar17.e, abcVar17.h, max3);
                                        if (!this.s1 && f < 0.0f) {
                                            f2 = 0.0f;
                                            if (abcVar17.g <= abcVar17.h - (f() / abcVar17.e)) {
                                                this.l1 = 15;
                                            }
                                            f3 = abcVar17.g;
                                            i2 = Utilities.i(f3 + f, g5, max3);
                                            abcVar17.g = i2;
                                            if (Math.abs(f3 - i2) > 0.01f) {
                                                this.s1 = true;
                                            }
                                            zacVar3 = this.a;
                                            if (zacVar3 != null) {
                                                zacVar3.B0(abcVar17.a, abcVar17.f);
                                            }
                                            zacVar4 = this.a;
                                            if (zacVar4 != null) {
                                                zacVar4.f0(abcVar17.g, abcVar17.a);
                                            }
                                        }
                                    } else {
                                        f = f40;
                                    }
                                    f2 = 0.0f;
                                    f3 = abcVar17.g;
                                    i2 = Utilities.i(f3 + f, g5, max3);
                                    abcVar17.g = i2;
                                    if (Math.abs(f3 - i2) > 0.01f) {
                                    }
                                    zacVar3 = this.a;
                                    if (zacVar3 != null) {
                                    }
                                    zacVar4 = this.a;
                                    if (zacVar4 != null) {
                                    }
                                } else {
                                    f = f40;
                                    f2 = 0.0f;
                                    if (i15 == 14) {
                                        float min7 = Math.min(1.0f, Math.max(0L, (this.f - abcVar17.f) + min) / abcVar17.e);
                                        float g6 = (g() / abcVar17.e) + abcVar17.g;
                                        if (abcVar17 == this.w) {
                                            min7 = ny6.A(f(), abcVar17.e, abcVar17.g, min7);
                                            if (!this.s1 && f > 0.0f) {
                                                if (abcVar17.h >= (f() / abcVar17.e) + abcVar17.g) {
                                                    this.l1 = 15;
                                                }
                                            }
                                        }
                                        float f41 = abcVar17.h;
                                        float i16 = Utilities.i(f41 + f, min7, g6);
                                        abcVar17.h = i16;
                                        if (Math.abs(f41 - i16) > 0.01f) {
                                            this.s1 = true;
                                        }
                                        zac zacVar23 = this.a;
                                        if (zacVar23 != null) {
                                            zacVar23.r0(abcVar17.h, abcVar17.a);
                                        }
                                    }
                                }
                                if (this.l1 == 15) {
                                    float min8 = f > f2 ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - abcVar17.f) + min) / abcVar17.e) - abcVar17.h, f) : Math.max((Math.max(0L, this.f - abcVar17.f) / abcVar17.e) - abcVar17.g, f);
                                    float f42 = abcVar17.g + min8;
                                    abcVar17.g = f42;
                                    abcVar17.h += min8;
                                    zac zacVar24 = this.a;
                                    if (zacVar24 != null) {
                                        zacVar24.f0(f42, abcVar17.a);
                                        this.a.B0(abcVar17.a, abcVar17.f);
                                        this.a.r0(abcVar17.h, abcVar17.a);
                                    }
                                    zac zacVar25 = this.a;
                                    if (zacVar25 != null) {
                                        z5 = true;
                                        zacVar25.Q(true);
                                        invalidate();
                                        if (!this.q1) {
                                            this.r1 = 1.0f;
                                        }
                                        this.q1 = z5;
                                        this.p1 = false;
                                    }
                                }
                                z5 = true;
                                invalidate();
                                if (!this.q1) {
                                }
                                this.q1 = z5;
                                this.p1 = false;
                            }
                        }
                        this.k1 = motionEvent.getX();
                    }
                    if (this.q1) {
                        cm.r(kebVar);
                    }
                    int i17 = this.l1;
                    if ((i17 == 1 || i17 == 5 || i17 == 8) && (velocityTracker6 = this.t1) != null) {
                        velocityTracker6.addMovement(motionEvent);
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    cm.r(kebVar);
                    tbaVar.a();
                    if (motionEvent.getAction() == 1) {
                        if ((System.currentTimeMillis() - this.j1 > ViewConfiguration.getTapTimeout() || this.q1) && this.n0) {
                            int i18 = this.l1;
                            if (i18 == 16 && (velocityTracker5 = this.t1) != null) {
                                velocityTracker5.computeCurrentVelocity(1000);
                                int xVelocity = (int) this.t1.getXVelocity();
                                this.u1 = true;
                                if (this.h != null && Math.abs(xVelocity) > cm.M(100.0f)) {
                                    long min9 = Math.min(this.h.e, getMaxScrollDuration());
                                    int i19 = this.C1;
                                    float f43 = i19;
                                    float f44 = min9;
                                    float f45 = this.y1;
                                    int i20 = (int) (((this.f / f44) * f45) + f43);
                                    int B = (int) y40.B(this.h.e - min9, f44, f45, f43);
                                    this.v1 = true;
                                    this.w1 = i20;
                                    this.a1.c(i20, 0, -xVelocity, 0, i19, B, 0, 0);
                                    z = false;
                                }
                            } else if (i18 == 1 && (velocityTracker4 = this.t1) != null) {
                                velocityTracker4.computeCurrentVelocity(1000);
                                int xVelocity2 = (int) this.t1.getXVelocity();
                                this.u1 = true;
                                if (this.h != null && Math.abs(xVelocity2) > cm.M(100.0f)) {
                                    long min10 = Math.min(this.h.e, getMaxScrollDuration());
                                    int i21 = this.C1;
                                    float f46 = i21;
                                    float f47 = min10;
                                    float f48 = this.y1;
                                    int i22 = (int) (((this.f / f47) * f48) + f46);
                                    int B2 = (int) y40.B(this.h.e - min10, f47, f48, f46);
                                    this.v1 = true;
                                    this.w1 = i22;
                                    this.a1.c(i22, 0, -xVelocity2, 0, i21, B2, 0, 0);
                                    z = false;
                                }
                            } else if ((i18 == 5 || (i18 == 8 && !this.q1)) && this.T && (velocityTracker2 = this.t1) != null) {
                                velocityTracker2.computeCurrentVelocity(this.h == null ? 1500 : 1000);
                                int xVelocity3 = (int) this.t1.getXVelocity();
                                this.u1 = false;
                                if (Math.abs(xVelocity3) > cm.M(100.0f)) {
                                    float min11 = Math.min(getBaseDuration(), getMaxScrollDuration());
                                    int i23 = (int) (((this.U / min11) * this.y1) + this.C1 + this.B1);
                                    abc abcVar18 = this.h;
                                    if (abcVar18 != null) {
                                        float f49 = abcVar18.h;
                                        float f50 = abcVar18.e;
                                        j = (long) ((abcVar18.g * f50) - this.V);
                                        j2 = (long) ((f49 * f50) - 0.0f);
                                    } else if (this.I) {
                                        float f51 = this.O;
                                        float f52 = this.L;
                                        j2 = (long) ((f51 * f52) - 0.0f);
                                        j = (long) ((this.N * f52) - this.V);
                                    } else {
                                        j = -(this.V - Math.min(getBaseDuration(), getMaxScrollDuration()));
                                        j2 = 0;
                                    }
                                    this.v1 = true;
                                    this.w1 = i23;
                                    float f53 = this.C1 + this.B1;
                                    float f54 = this.y1;
                                    this.a1.c(i23, 0, xVelocity3, 0, (int) (((j / min11) * f54) + f53), (int) y40.B(j2, min11, f54, f53), 0, 0);
                                    z = false;
                                }
                            } else if ((i18 == 9 || (i18 == 12 && !this.q1)) && this.K && (velocityTracker3 = this.t1) != null) {
                                velocityTracker3.computeCurrentVelocity(this.h == null ? 1500 : 1000);
                                int xVelocity4 = (int) this.t1.getXVelocity();
                                this.u1 = false;
                                if (Math.abs(xVelocity4) > cm.M(100.0f)) {
                                    float min12 = Math.min(getBaseDuration(), getMaxScrollDuration());
                                    int i24 = (int) (((this.M / min12) * this.y1) + this.C1 + this.B1);
                                    abc abcVar19 = this.h;
                                    if (abcVar19 != null) {
                                        float f55 = abcVar19.h;
                                        float f56 = abcVar19.e;
                                        j3 = (long) ((abcVar19.g * f56) - this.L);
                                        j4 = (long) ((f55 * f56) - 0.0f);
                                    } else {
                                        j3 = -(this.L - Math.min(getBaseDuration(), getMaxScrollDuration()));
                                        j4 = 0;
                                    }
                                    this.v1 = true;
                                    this.w1 = i24;
                                    float f57 = this.C1 + this.B1;
                                    float f58 = this.y1;
                                    this.a1.c(i24, 0, xVelocity4, 0, (int) (((j3 / min12) * f58) + f57), (int) y40.B(j4, min12, f58, f57), 0, 0);
                                    z = false;
                                }
                            }
                            hw9Var = this.h1;
                            if (hw9Var != null) {
                                cm.r(hw9Var);
                                this.h1 = null;
                            }
                            if (this.q1 || !z || (zacVar = this.a) == null) {
                                z2 = false;
                            } else {
                                z2 = false;
                                zacVar.Q(false);
                            }
                            this.r1 = 1.0f;
                            this.q1 = z2;
                            this.p1 = z2;
                            this.j1 = -1L;
                            this.l1 = -1;
                            velocityTracker = this.t1;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                this.t1 = null;
                            }
                        } else if (this.n0) {
                            if (!this.b1 || this.h == null) {
                                int i25 = this.n1;
                                if (i25 == 3) {
                                    int i26 = (this.T || this.K) ? -1 : this.n;
                                    int i27 = this.o1;
                                    if (i26 != i27) {
                                        this.T = false;
                                        this.K = false;
                                        this.n = i27;
                                        if (this.a != null && i27 >= 0 && i27 < arrayList.size()) {
                                            this.a.m(((abc) arrayList.get(this.o1)).a);
                                        }
                                        invalidate();
                                    }
                                }
                                if (i25 == 2 && !this.T) {
                                    this.T = true;
                                    this.K = false;
                                    zac zacVar26 = this.a;
                                    if (zacVar26 != null) {
                                        zacVar26.e0(false);
                                    }
                                    invalidate();
                                } else if (i25 == 1 && !this.K) {
                                    this.T = false;
                                    this.K = true;
                                    zac zacVar27 = this.a;
                                    if (zacVar27 != null) {
                                        zacVar27.e0(true);
                                    }
                                    invalidate();
                                } else if (i25 != 2 && this.T) {
                                    this.T = false;
                                    this.K = false;
                                    zac zacVar28 = this.a;
                                    if (zacVar28 != null) {
                                        zacVar28.e0(false);
                                    }
                                    invalidate();
                                } else if (i25 == 1 || !this.K) {
                                    long j6 = this.e;
                                    if (m(false, motionEvent.getX()) && Math.abs(this.e - j6) > 400) {
                                        this.g1 = j6;
                                        this.f1.e(true, 1.0f);
                                        invalidate();
                                    }
                                } else {
                                    this.T = false;
                                    this.K = false;
                                    zac zacVar29 = this.a;
                                    if (zacVar29 != null) {
                                        zacVar29.e0(false);
                                    }
                                    invalidate();
                                }
                            } else {
                                long i28 = (long) Utilities.i(((((motionEvent.getX() - this.C1) - this.B1) / this.y1) * Math.min(getBaseDuration(), getMaxScrollDuration())) + this.f, getBaseDuration(), 0.0f);
                                abc abcVar20 = this.h;
                                float f59 = abcVar20.h - abcVar20.g;
                                abcVar20.g = (1.0f - f59) * (i28 / getBaseDuration());
                                abc abcVar21 = this.h;
                                float f60 = abcVar21.g;
                                abcVar21.h = f59 + f60;
                                zac zacVar30 = this.a;
                                if (zacVar30 != null) {
                                    zacVar30.I(true, f60);
                                    this.a.t0(this.h.h);
                                }
                                invalidate();
                            }
                        } else if (this.n1 == 10 && (runnable = this.b) != null) {
                            runnable.run();
                        }
                    }
                    z = true;
                    hw9Var = this.h1;
                    if (hw9Var != null) {
                    }
                    if (this.q1) {
                    }
                    z2 = false;
                    this.r1 = 1.0f;
                    this.q1 = z2;
                    this.p1 = z2;
                    this.j1 = -1L;
                    this.l1 = -1;
                    velocityTracker = this.t1;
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
        if (getMeasuredWidth() > 0) {
            if (this.e0 == null || this.d0) {
                this.e0 = new yac(this, this.S, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                this.b0 = false;
                this.k0.e(true, 1.0f);
            }
        }
    }

    public final void q() {
        lfa lfaVar = new lfa((byte) 19);
        ArrayList arrayList = this.s;
        Collections.sort(arrayList, lfaVar);
        abc abcVar = arrayList.isEmpty() ? null : (abc) arrayList.get(0);
        this.w = abcVar;
        if (abcVar != null) {
            long j = abcVar.f;
        }
    }

    public void setCollage(ArrayList<aqb> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        dbc dbcVar;
        int i = 0;
        while (true) {
            arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            abc abcVar = (abc) arrayList2.get(i);
            if (abcVar != null && (dbcVar = abcVar.c) != null) {
                dbcVar.a();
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
            yac yacVar = (yac) arrayList3.get(i2);
            if (yacVar != null) {
                yacVar.a();
            }
            i2++;
        }
        arrayList3.clear();
        this.l0.e(true, 1.0f);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(null);
                aqb aqbVar = arrayList.get(i3);
                if (aqbVar.K) {
                    abc abcVar2 = new abc(this);
                    abcVar2.a = i3;
                    abcVar2.b = false;
                    abcVar2.d = aqbVar.L.getAbsolutePath();
                    abcVar2.e = aqbVar.h0;
                    abcVar2.f = aqbVar.X;
                    abcVar2.i = aqbVar.P;
                    abcVar2.g = aqbVar.V;
                    abcVar2.h = aqbVar.W;
                    abcVar2.a(false);
                    abcVar2.b();
                    arrayList2.add(abcVar2);
                }
            }
        }
        q();
        this.n = 0;
    }

    public void setDelegate(zac zacVar) {
        this.a = zacVar;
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
        r9.f1.e(true, 1.0f);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setProgress(long j) {
        abc abcVar = this.h;
        if (abcVar != null) {
            if (j < this.e) {
                float f = j;
                float f2 = abcVar.e;
                if (f <= (abcVar.g * f2) + 240.0f) {
                }
            }
        }
        if (this.R && !this.I && abcVar == null) {
            if (j < this.e) {
                float f3 = j;
                float f4 = this.V;
                if (f3 <= (this.W * f4) + 240.0f) {
                }
            }
        }
        if (this.I && abcVar == null) {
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
        n(null, 0L, 0L, 0.0f, 0.0f, 0.0f, z);
    }

    public void setVideoLeft(float f) {
        abc abcVar = this.h;
        if (abcVar == null) {
            return;
        }
        abcVar.g = f;
        invalidate();
    }

    public void setVideoRight(float f) {
        abc abcVar = this.h;
        if (abcVar == null) {
            return;
        }
        abcVar.h = f;
        invalidate();
    }
}
