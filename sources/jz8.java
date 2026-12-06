// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jz8 extends FrameLayout {
    public static final /* synthetic */ int R = 0;
    public RadialGradient E;
    public final Matrix F;
    public final Paint G;
    public int H;
    public int I;
    public final hm J;
    public final zm K;
    public boolean L;
    public boolean M;
    public final Paint N;
    public final RectF O;
    public boolean P;
    public final /* synthetic */ ProfileActivity Q;
    public int a;
    public final Paint b;
    public boolean c;
    public final zm d;
    public int e;
    public int f;
    public final yl h;
    public final yl n;
    public int r;
    public int s;
    public int w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.Q = profileActivity;
        this.b = new Paint();
        n63 n63Var = n63.h;
        this.d = new zm(350L, this, n63Var);
        this.h = new yl(this, 350L, n63Var);
        this.n = new yl(this, 350L, n63Var);
        this.F = new Matrix();
        this.G = new Paint(1);
        this.J = new hm(ul.M(20.0f), 13, this, false);
        this.K = new zm(this, 0L, 440L, n63Var);
        new zm(this, 0L, 440L, n63Var);
        this.N = new Paint();
        this.O = new RectF();
        setWillNotDraw(false);
    }

    public final void a(gh7 gh7Var, boolean z) {
        View view;
        jz8 jz8Var;
        ProfileActivity profileActivity = this.Q;
        if (gh7Var != null) {
            this.c = true;
            this.e = gh7Var.c(svb.I.o());
            int d = gh7Var.d(svb.I.o());
            this.f = d;
            profileActivity.c1 = qo2.f(0.25f, this.e, d);
            int i = gh7Var.a;
            if (i != 0) {
                this.H = i;
                this.I = svb.r1(0.45f, i);
            } else {
                this.H = wa8.z0(this.e);
                this.I = svb.r1(0.15f, wa8.z0(this.e));
            }
        } else {
            profileActivity.c1 = this.a;
            this.c = false;
            int i2 = svb.s8;
            if (ul.B(svb.w0(i2, profileActivity.A0)) > 0.8f) {
                this.H = -1;
                this.I = -1;
            } else {
                float B = ul.B(svb.w0(i2, profileActivity.A0));
                nvb nvbVar = profileActivity.A0;
                if (B < 0.2f) {
                    this.H = svb.r1(0.5f, svb.a(0.02f, 0.25f, svb.w0(i2, nvbVar)));
                    this.I = svb.r1(0.35f, svb.a(0.02f, 0.25f, svb.w0(i2, profileActivity.A0)));
                } else {
                    this.H = wa8.z0(svb.w0(i2, nvbVar));
                    this.I = svb.r1(0.15f, wa8.z0(svb.w0(i2, profileActivity.A0)));
                }
            }
        }
        if (!z) {
            this.h.a(this.e, true);
            this.n.a(this.f, true);
        }
        invalidate();
        RectF rectF = ProfileActivity.s7;
        boolean z2 = profileActivity.H5 && (jz8Var = profileActivity.d1) != null && jz8Var.c;
        if (z2) {
            jz8 jz8Var2 = profileActivity.d1;
            z2 = ul.B(qo2.f(0.5f, jz8Var2.e, jz8Var2.f)) < 0.78f;
        }
        if (profileActivity.L5 == z2) {
            if (profileActivity.M5 != null) {
                return;
            }
            if (profileActivity.K5 == (z2 ? 1.0f : 0.0f)) {
                return;
            }
        }
        profileActivity.L5 = z2;
        ValueAnimator valueAnimator = profileActivity.M5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            profileActivity.M5 = null;
        }
        if (!z || (view = profileActivity.fragmentView) == null || !view.isAttachedToWindow()) {
            profileActivity.K5 = z2 ? 1.0f : 0.0f;
            profileActivity.D1();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(profileActivity.K5, z2 ? 1.0f : 0.0f);
        profileActivity.M5 = ofFloat;
        ofFloat.addUpdateListener(new aw8(profileActivity, (byte) 3));
        profileActivity.M5.addListener(new lx8(profileActivity, (byte) 4));
        profileActivity.M5.setDuration(350L);
        profileActivity.M5.setInterpolator(n63.h);
        profileActivity.M5.start();
    }

    public final void b(long j, boolean z) {
        hm hmVar = this.J;
        boolean z2 = true;
        hmVar.j(j, true);
        hmVar.k(Integer.valueOf(this.H));
        if (!this.L && (j == 0 || j == -1)) {
            z2 = false;
        }
        this.L = z2;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J.b();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        boolean z;
        boolean z2;
        float f;
        int i;
        a aVar2;
        a aVar3;
        int i2;
        Canvas canvas2;
        vw8 vw8Var;
        int i3;
        float f2;
        boolean z3;
        am amVar;
        a aVar4;
        a aVar5;
        View view;
        float[] fArr;
        int[] iArr;
        t25 t25Var;
        ProfileActivity profileActivity = this.Q;
        kz8 kz8Var = profileActivity.G5;
        if (!this.P) {
            t25Var = ((e) profileActivity).glassEngine;
            t25Var.g();
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) profileActivity).actionBar;
        float f3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? ul.m : 0) + profileActivity.Q1 + profileActivity.U1;
        int i4 = (int) ((1.0f - profileActivity.n6) * f3);
        boolean z4 = profileActivity.U5 > 0.0f && i4 != 0;
        if (z4) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), i4, (int) ((1.0f - profileActivity.U5) * 255.0f));
        }
        int a = this.h.a(this.e, false);
        int a2 = this.n.a(this.f, false);
        wv8 wv8Var = profileActivity.a0;
        if (wv8Var != null) {
            int i5 = this.I;
            boolean z5 = this.c;
            if (wv8Var.Q == null || wv8Var.O != i5 || wv8Var.P != z5) {
                wv8Var.O = i5;
                wv8Var.P = z5;
                wv8Var.g();
            }
        }
        u19 u19Var = profileActivity.c0;
        if (u19Var != null) {
            u19Var.d(this.I, this.c);
        }
        sz8 sz8Var = profileActivity.f6;
        if (sz8Var != null) {
            int i6 = this.I;
            boolean z6 = this.c;
            if (sz8Var.j != i6 || sz8Var.k != z6) {
                sz8Var.j = i6;
                sz8Var.k = z6;
                sz8Var.b();
            }
        }
        if (!profileActivity.H5 || (view = profileActivity.fragmentView) == null) {
            z = z4;
            z2 = true;
            f = 2.0f;
            i = 2;
        } else {
            int width = view.getWidth();
            int height = profileActivity.fragmentView.getHeight();
            f = 2.0f;
            boolean o = svb.I.o();
            z2 = true;
            Matrix matrix = kz8Var.f;
            i = 2;
            float[] fArr2 = kz8Var.i;
            int[] iArr2 = kz8Var.j;
            Paint paint = kz8Var.d;
            if (width <= 0 || height <= 0 || (kz8Var.a != null && kz8Var.k == width && kz8Var.l == height && kz8Var.m == a2 && kz8Var.n == a && kz8Var.o == o)) {
                z = z4;
            } else {
                kz8Var.k = width;
                kz8Var.l = height;
                kz8Var.m = a2;
                kz8Var.n = a;
                if (kz8Var.o != o || paint.getColorFilter() == null) {
                    kz8Var.o = o;
                    fArr = fArr2;
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(o ? 1.25f : 1.4f);
                    ColorMatrix colorMatrix2 = new ColorMatrix();
                    iArr = iArr2;
                    z = z4;
                    float f4 = o ? 0.79f : 0.75f;
                    colorMatrix2.setScale(f4, f4, f4, 1.0f);
                    colorMatrix.postConcat(colorMatrix2);
                    paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                } else {
                    fArr = fArr2;
                    iArr = iArr2;
                    z = z4;
                }
                kz8Var.p = Math.max(width, height) / 160.0f;
                float f5 = width;
                int ceil = ((int) Math.ceil(f5 / r4)) + 1;
                float f6 = height;
                int ceil2 = ((int) Math.ceil(f6 / kz8Var.p)) + 1;
                Bitmap bitmap = kz8Var.a;
                if (bitmap == null || bitmap.getWidth() != ceil || kz8Var.a.getHeight() != ceil2) {
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    kz8Var.a = Bitmap.createBitmap(ceil, ceil2, config);
                    kz8Var.b = Bitmap.createBitmap(ceil, ceil2, config);
                }
                float f7 = f5 / 2.0f;
                fArr[0] = 1.0f;
                fArr[1] = f7;
                fArr[2] = f6 * 0.2f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 1.0f / ((float) Math.hypot(f7, f6 - r5));
                fArr[6] = 0.5f;
                iArr[0] = a2;
                iArr[1] = qo2.f(0.5f, a2, a);
                iArr[2] = a;
                Utilities.generateQrBackdrop(kz8Var.a, null, kz8Var.p, 1, fArr, iArr, null);
                kz8Var.b.eraseColor(0);
                new Canvas(kz8Var.b).drawBitmap(kz8Var.a, 0.0f, 0.0f, paint);
                kz8Var.h.b(kz8Var.b);
                float f8 = kz8Var.p;
                matrix.setScale(f8, f8);
                float f9 = (-kz8Var.p) / 2.0f;
                matrix.postTranslate(f9, f9);
                View view2 = profileActivity.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                }
                ProfileActivity.z2(profileActivity.a);
                vw8 vw8Var2 = profileActivity.O;
                if (vw8Var2 != null && vw8Var2.getParent() != profileActivity.a) {
                    ProfileActivity.z2(profileActivity.O);
                }
                sz8 sz8Var2 = profileActivity.f6;
                if (sz8Var2 != null && sz8Var2.l != null && sz8Var2.k) {
                    sz8Var2.b();
                }
            }
        }
        int width2 = getWidth() / 2;
        RadialGradient radialGradient = this.E;
        Paint paint2 = this.G;
        if (radialGradient != null && this.r == a && this.s == a2 && this.w == width2) {
            i2 = i;
        } else {
            this.x = ul.M(96.0f) << 1;
            aVar2 = ((e) profileActivity).actionBar;
            float currentActionBarHeight2 = (a.getCurrentActionBarHeight() + (aVar2.getOccupyStatusBar() ? ul.m : 0)) - (ul.p * 21.0f);
            aVar3 = ((e) profileActivity).actionBar;
            this.y = aVar3.getTranslationY() + currentActionBarHeight2;
            this.w = width2;
            float f10 = this.y;
            float f11 = this.x;
            this.s = a2;
            this.r = a;
            int[] iArr3 = {a2, a};
            i2 = i;
            float[] fArr3 = new float[i2];
            // fill-array-data instruction
            fArr3[0] = 0.0f;
            fArr3[1] = 1.0f;
            RadialGradient radialGradient2 = new RadialGradient(width2, (f11 / f) + f10, f11, iArr3, fArr3, Shader.TileMode.CLAMP);
            this.E = radialGradient2;
            radialGradient2.setLocalMatrix(this.F);
            paint2.setShader(this.E);
        }
        float d = this.d.d(this.c);
        float f12 = (profileActivity.J1 == 0 ? 1.0f : profileActivity.T1) * d;
        if (profileActivity.J5 != d) {
            vw8 vw8Var3 = profileActivity.O;
            if (vw8Var3 != null) {
                for (jpa jpaVar : vw8Var3.n0) {
                    if (jpaVar != null) {
                        jpaVar.invalidate();
                        doa doaVar = jpaVar.s;
                        if (doaVar != null) {
                            doaVar.invalidate();
                        }
                    }
                }
            }
            View view3 = profileActivity.fragmentView;
            if (view3 != null) {
                view3.invalidate();
            }
        }
        profileActivity.J5 = d;
        profileActivity.I5 = f12;
        if (i4 != 0) {
            int i7 = this.a;
            Paint paint3 = this.b;
            paint3.setColor(i7);
            if (f12 < 1.0f) {
                float f13 = profileActivity.J1 == 0 ? 1.0f : profileActivity.T1;
                float l = Utilities.l((1.0f - (f13 > 0.0f ? f12 / f13 : 0.0f)) / (1.0f - f12));
                if (l < 1.0f) {
                    paint3.setAlpha(Math.round(paint3.getAlpha() * l));
                }
                i3 = i2;
                f2 = f;
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), i4, paint3);
            } else {
                i3 = i2;
                f2 = f;
                canvas2 = canvas;
            }
            if (f12 > 0.0f) {
                if (kz8Var.a != null) {
                    canvas2.save();
                    canvas2.clipRect(0, 0, getMeasuredWidth(), i4);
                    kz8Var.a(canvas2, f12);
                    canvas2.restore();
                } else {
                    paint2.setAlpha((int) (f12 * 255.0f));
                    canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), i4, paint2);
                }
            }
            if (this.L && !this.P) {
                boolean z7 = this.M;
                hm hmVar = this.J;
                if (z7) {
                    z3 = z2;
                } else {
                    if (hmVar != null) {
                        Drawable drawable = hmVar.f[0];
                        if ((drawable instanceof jm) && (amVar = ((jm) drawable).k) != null && amVar.C()) {
                            z3 = z2;
                            this.M = z3;
                        }
                    }
                    z3 = false;
                }
                float d2 = this.K.d(z3);
                if ((!profileActivity.G1 || profileActivity.J1 != i3) && d2 > 0.0f && profileActivity.Y != null) {
                    canvas2.save();
                    canvas2.clipRect(0, 0, getMeasuredWidth(), i4);
                    aVar4 = ((e) profileActivity).actionBar;
                    float f14 = aVar4.getOccupyStatusBar() ? ul.m : 0.0f;
                    aVar5 = ((e) profileActivity).actionBar;
                    float y = iq1.y(aVar5.getHeight(), f14, f2, profileActivity.o2() + f14);
                    int measuredWidth = getMeasuredWidth();
                    float I1 = profileActivity.I1();
                    p66 p66Var = profileActivity.Y;
                    float[][] fArr4 = lya.a;
                    RectF rectF = ul.P;
                    rectF.set(p66Var.getX(), p66Var.getY(), (p66Var.getScaleX() * p66Var.getWidth()) + p66Var.getX(), (p66Var.getScaleY() * p66Var.getHeight()) + p66Var.getY());
                    canvas2 = canvas;
                    lya.c(canvas2, hmVar, measuredWidth, y, I1, rectF, 1.0f);
                    canvas2.restore();
                }
            }
            Object obj = profileActivity.m5;
            if (obj != null) {
                a actionBar = ((e) obj).getActionBar();
                s6 s6Var = actionBar.F;
                View view4 = (View) actionBar.getParent();
                if (s6Var != null && view4 != null) {
                    RectF rectF2 = this.O;
                    if (wqc.c(s6Var, view4, rectF2)) {
                        int save = canvas2.save();
                        canvas2.translate(rectF2.left, rectF2.top);
                        canvas2.saveLayerAlpha(0.0f, 0.0f, s6Var.getMeasuredWidth(), s6Var.getMeasuredHeight(), (int) ((1.0f - profileActivity.T1) * 255.0f), 31);
                        s6Var.draw(canvas2);
                        canvas2.restoreToCount(save);
                    }
                }
            }
        } else {
            canvas2 = canvas;
        }
        if (z) {
            canvas2.restore();
        }
        if (profileActivity.n6 > 0.0f) {
            float f15 = i4;
            if (f15 >= f3 || (vw8Var = profileActivity.O) == null || !vw8Var.isAttachedToWindow()) {
                return;
            }
            float y2 = (profileActivity.O.getY() + profileActivity.a.getY()) - profileActivity.r6;
            if (y2 > f15) {
                float f22 = profileActivity.f2();
                if (f22 < 1.0f) {
                    int w0 = svb.w0(svb.a7, profileActivity.A0);
                    Paint paint4 = this.N;
                    paint4.setColor(w0);
                    canvas2.drawRect(0.0f, f15, getMeasuredWidth(), Math.min(f3, y2), paint4);
                }
                if (f22 > 0.0f) {
                    canvas2.save();
                    canvas2.clipRect(0.0f, f15, getMeasuredWidth(), Math.min(f3, y2));
                    kz8Var.a(canvas2, f22);
                    canvas2.restore();
                }
            }
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        if (i != this.a) {
            this.a = i;
            this.b.setColor(i);
            invalidate();
            if (this.c) {
                return;
            }
            this.Q.c1 = this.a;
        }
    }
}
