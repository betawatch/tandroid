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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class j19 extends FrameLayout {
    public static final /* synthetic */ int R = 0;
    public RadialGradient E;
    public final Matrix F;
    public final Paint G;
    public int H;
    public int I;
    public final om J;
    public final gn K;
    public boolean L;
    public boolean M;
    public final Paint N;
    public final RectF O;
    public boolean P;
    public final /* synthetic */ ProfileActivity Q;
    public int a;
    public final Paint b;
    public boolean c;
    public final gn d;
    public int e;
    public int f;
    public final fm h;
    public final fm n;
    public int r;
    public int s;
    public int w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j19(ProfileActivity profileActivity, Context context) {
        super(context);
        this.Q = profileActivity;
        this.b = new Paint();
        f73 f73Var = f73.h;
        this.d = new gn(350L, this, f73Var);
        this.h = new fm(this, 350L, f73Var);
        this.n = new fm(this, 350L, f73Var);
        this.F = new Matrix();
        this.G = new Paint(1);
        this.J = new om(bm.M(20.0f), 13, this, false);
        this.K = new gn(this, 0L, 440L, f73Var);
        new gn(this, 0L, 440L, f73Var);
        this.N = new Paint();
        this.O = new RectF();
        setWillNotDraw(false);
    }

    public final void a(xi7 xi7Var, boolean z) {
        View view;
        j19 j19Var;
        ProfileActivity profileActivity = this.Q;
        if (xi7Var != null) {
            this.c = true;
            this.e = xi7Var.c(vxb.I.o());
            int d = xi7Var.d(vxb.I.o());
            this.f = d;
            profileActivity.c1 = hp2.f(0.25f, this.e, d);
            int i = xi7Var.a;
            if (i != 0) {
                this.H = i;
                this.I = vxb.p1(0.45f, i);
            } else {
                this.H = uc8.A0(this.e);
                this.I = vxb.p1(0.15f, uc8.A0(this.e));
            }
        } else {
            profileActivity.c1 = this.a;
            this.c = false;
            int i2 = vxb.m8;
            if (bm.B(vxb.u0(i2, profileActivity.A0)) > 0.8f) {
                this.H = -1;
                this.I = -1;
            } else {
                float B = bm.B(vxb.u0(i2, profileActivity.A0));
                rxb rxbVar = profileActivity.A0;
                if (B < 0.2f) {
                    this.H = vxb.p1(0.5f, vxb.a(0.02f, 0.25f, vxb.u0(i2, rxbVar)));
                    this.I = vxb.p1(0.35f, vxb.a(0.02f, 0.25f, vxb.u0(i2, profileActivity.A0)));
                } else {
                    this.H = uc8.A0(vxb.u0(i2, rxbVar));
                    this.I = vxb.p1(0.15f, uc8.A0(vxb.u0(i2, profileActivity.A0)));
                }
            }
        }
        if (!z) {
            this.h.a(this.e, true);
            this.n.a(this.f, true);
        }
        invalidate();
        RectF rectF = ProfileActivity.s7;
        boolean z2 = profileActivity.H5 && (j19Var = profileActivity.d1) != null && j19Var.c;
        if (z2) {
            j19 j19Var2 = profileActivity.d1;
            z2 = bm.B(hp2.f(0.5f, j19Var2.e, j19Var2.f)) < 0.78f;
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
            profileActivity.E1();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(profileActivity.K5, z2 ? 1.0f : 0.0f);
        profileActivity.M5 = ofFloat;
        ofFloat.addUpdateListener(new wx8(profileActivity, (byte) 3));
        profileActivity.M5.addListener(new iz8(profileActivity, (byte) 4));
        profileActivity.M5.setDuration(350L);
        profileActivity.M5.setInterpolator(f73.h);
        profileActivity.M5.start();
    }

    public final void b(long j, boolean z) {
        om omVar = this.J;
        boolean z2 = true;
        omVar.j(j, true);
        omVar.k(Integer.valueOf(this.H));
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
        sy8 sy8Var;
        int i3;
        float f2;
        boolean z3;
        hm hmVar;
        a aVar4;
        a aVar5;
        View view;
        float[] fArr;
        int[] iArr;
        j45 j45Var;
        ProfileActivity profileActivity = this.Q;
        k19 k19Var = profileActivity.G5;
        if (!this.P) {
            j45Var = ((e) profileActivity).glassEngine;
            j45Var.g();
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) profileActivity).actionBar;
        float f3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? bm.m : 0) + profileActivity.Q1 + profileActivity.U1;
        int i4 = (int) ((1.0f - profileActivity.n6) * f3);
        boolean z4 = profileActivity.U5 > 0.0f && i4 != 0;
        if (z4) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), i4, (int) ((1.0f - profileActivity.U5) * 255.0f));
        }
        int a = this.h.a(this.e, false);
        int a2 = this.n.a(this.f, false);
        sx8 sx8Var = profileActivity.a0;
        if (sx8Var != null) {
            int i5 = this.I;
            boolean z5 = this.c;
            if (sx8Var.Q == null || sx8Var.O != i5 || sx8Var.P != z5) {
                sx8Var.O = i5;
                sx8Var.P = z5;
                sx8Var.g();
            }
        }
        v39 v39Var = profileActivity.c0;
        if (v39Var != null) {
            v39Var.d(this.I, this.c);
        }
        s19 s19Var = profileActivity.f6;
        if (s19Var != null) {
            int i6 = this.I;
            boolean z6 = this.c;
            if (s19Var.j != i6 || s19Var.k != z6) {
                s19Var.j = i6;
                s19Var.k = z6;
                s19Var.b();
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
            boolean o = vxb.I.o();
            z2 = true;
            Matrix matrix = k19Var.f;
            i = 2;
            float[] fArr2 = k19Var.i;
            int[] iArr2 = k19Var.j;
            Paint paint = k19Var.d;
            if (width <= 0 || height <= 0 || (k19Var.a != null && k19Var.k == width && k19Var.l == height && k19Var.m == a2 && k19Var.n == a && k19Var.o == o)) {
                z = z4;
            } else {
                k19Var.k = width;
                k19Var.l = height;
                k19Var.m = a2;
                k19Var.n = a;
                if (k19Var.o != o || paint.getColorFilter() == null) {
                    k19Var.o = o;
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
                k19Var.p = Math.max(width, height) / 160.0f;
                float f5 = width;
                int ceil = ((int) Math.ceil(f5 / r4)) + 1;
                float f6 = height;
                int ceil2 = ((int) Math.ceil(f6 / k19Var.p)) + 1;
                Bitmap bitmap = k19Var.a;
                if (bitmap == null || bitmap.getWidth() != ceil || k19Var.a.getHeight() != ceil2) {
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    k19Var.a = Bitmap.createBitmap(ceil, ceil2, config);
                    k19Var.b = Bitmap.createBitmap(ceil, ceil2, config);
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
                iArr[1] = hp2.f(0.5f, a2, a);
                iArr[2] = a;
                Utilities.generateQrBackdrop(k19Var.a, null, k19Var.p, 1, fArr, iArr, null);
                k19Var.b.eraseColor(0);
                new Canvas(k19Var.b).drawBitmap(k19Var.a, 0.0f, 0.0f, paint);
                k19Var.h.c(k19Var.b);
                float f8 = k19Var.p;
                matrix.setScale(f8, f8);
                float f9 = (-k19Var.p) / 2.0f;
                matrix.postTranslate(f9, f9);
                View view2 = profileActivity.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                }
                ProfileActivity.A2(profileActivity.a);
                sy8 sy8Var2 = profileActivity.O;
                if (sy8Var2 != null && sy8Var2.getParent() != profileActivity.a) {
                    ProfileActivity.A2(profileActivity.O);
                }
                s19 s19Var2 = profileActivity.f6;
                if (s19Var2 != null && s19Var2.l != null && s19Var2.k) {
                    s19Var2.b();
                }
            }
        }
        int width2 = getWidth() / 2;
        RadialGradient radialGradient = this.E;
        Paint paint2 = this.G;
        if (radialGradient != null && this.r == a && this.s == a2 && this.w == width2) {
            i2 = i;
        } else {
            this.x = bm.M(96.0f) << 1;
            aVar2 = ((e) profileActivity).actionBar;
            float currentActionBarHeight2 = (a.getCurrentActionBarHeight() + (aVar2.getOccupyStatusBar() ? bm.m : 0)) - (bm.p * 21.0f);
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
            sy8 sy8Var3 = profileActivity.O;
            if (sy8Var3 != null) {
                for (gra graVar : sy8Var3.n0) {
                    if (graVar != null) {
                        graVar.invalidate();
                        aqa aqaVar = graVar.s;
                        if (aqaVar != null) {
                            aqaVar.invalidate();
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
                if (k19Var.a != null) {
                    canvas2.save();
                    canvas2.clipRect(0, 0, getMeasuredWidth(), i4);
                    k19Var.a(canvas2, f12);
                    canvas2.restore();
                } else {
                    paint2.setAlpha((int) (f12 * 255.0f));
                    canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), i4, paint2);
                }
            }
            if (this.L && !this.P) {
                boolean z7 = this.M;
                om omVar = this.J;
                if (z7) {
                    z3 = z2;
                } else {
                    if (omVar != null) {
                        Drawable drawable = omVar.f[0];
                        if ((drawable instanceof qm) && (hmVar = ((qm) drawable).k) != null && hmVar.C()) {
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
                    float f14 = aVar4.getOccupyStatusBar() ? bm.m : 0.0f;
                    aVar5 = ((e) profileActivity).actionBar;
                    float y = ds1.y(aVar5.getHeight(), f14, f2, profileActivity.p2() + f14);
                    int measuredWidth = getMeasuredWidth();
                    float J1 = profileActivity.J1();
                    q86 q86Var = profileActivity.Y;
                    float[][] fArr4 = l0b.a;
                    RectF rectF = bm.P;
                    rectF.set(q86Var.getX(), q86Var.getY(), (q86Var.getScaleX() * q86Var.getWidth()) + q86Var.getX(), (q86Var.getScaleY() * q86Var.getHeight()) + q86Var.getY());
                    canvas2 = canvas;
                    l0b.c(canvas2, omVar, measuredWidth, y, J1, rectF, 1.0f);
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
                    if (ysc.c(s6Var, view4, rectF2)) {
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
            if (f15 >= f3 || (sy8Var = profileActivity.O) == null || !sy8Var.isAttachedToWindow()) {
                return;
            }
            float y2 = (profileActivity.O.getY() + profileActivity.a.getY()) - profileActivity.r6;
            if (y2 > f15) {
                float g2 = profileActivity.g2();
                if (g2 < 1.0f) {
                    int u0 = vxb.u0(vxb.U6, profileActivity.A0);
                    Paint paint4 = this.N;
                    paint4.setColor(u0);
                    canvas2.drawRect(0.0f, f15, getMeasuredWidth(), Math.min(f3, y2), paint4);
                }
                if (g2 > 0.0f) {
                    canvas2.save();
                    canvas2.clipRect(0.0f, f15, getMeasuredWidth(), Math.min(f3, y2));
                    k19Var.a(canvas2, g2);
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
