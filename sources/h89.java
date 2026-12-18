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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class h89 extends FrameLayout {
    public static final /* synthetic */ int U = 0;
    public RadialGradient H;
    public final Matrix I;
    public final Paint J;
    public int K;
    public int L;
    public final pm M;
    public final hn N;
    public boolean O;
    public boolean P;
    public final Paint Q;
    public final RectF R;
    public boolean S;
    public final /* synthetic */ ProfileActivity T;
    public int a;
    public final Paint b;
    public boolean c;
    public final hn d;
    public int e;
    public int f;
    public final gm h;
    public final gm n;
    public int r;
    public int s;
    public int w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h89(ProfileActivity profileActivity, Context context) {
        super(context);
        this.T = profileActivity;
        this.b = new Paint();
        i83 i83Var = i83.h;
        this.d = new hn(350L, this, i83Var);
        this.h = new gm(this, 350L, i83Var);
        this.n = new gm(this, 350L, i83Var);
        this.I = new Matrix();
        this.J = new Paint(1);
        this.M = new pm(cm.M(20.0f), 13, this, false);
        this.N = new hn(this, 0L, 440L, i83Var);
        new hn(this, 0L, 440L, i83Var);
        this.Q = new Paint();
        this.R = new RectF();
        setWillNotDraw(false);
    }

    public final void a(uo7 uo7Var, boolean z) {
        View view;
        h89 h89Var;
        ProfileActivity profileActivity = this.T;
        if (uo7Var != null) {
            this.c = true;
            this.e = uo7Var.c(j6c.I.o());
            int d = uo7Var.d(j6c.I.o());
            this.f = d;
            profileActivity.f1 = lq2.f(0.25f, this.e, d);
            int i = uo7Var.a;
            if (i != 0) {
                this.K = i;
                this.L = j6c.p1(0.45f, i);
            } else {
                this.K = qj8.H0(this.e);
                this.L = j6c.p1(0.15f, qj8.H0(this.e));
            }
        } else {
            profileActivity.f1 = this.a;
            this.c = false;
            int i2 = j6c.m8;
            if (cm.B(j6c.u0(i2, profileActivity.D0)) > 0.8f) {
                this.K = -1;
                this.L = -1;
            } else {
                float B = cm.B(j6c.u0(i2, profileActivity.D0));
                f6c f6cVar = profileActivity.D0;
                if (B < 0.2f) {
                    this.K = j6c.p1(0.5f, j6c.a(0.02f, 0.25f, j6c.u0(i2, f6cVar)));
                    this.L = j6c.p1(0.35f, j6c.a(0.02f, 0.25f, j6c.u0(i2, profileActivity.D0)));
                } else {
                    this.K = qj8.H0(j6c.u0(i2, f6cVar));
                    this.L = j6c.p1(0.15f, qj8.H0(j6c.u0(i2, profileActivity.D0)));
                }
            }
        }
        if (!z) {
            this.h.a(this.e, true);
            this.n.a(this.f, true);
        }
        invalidate();
        RectF rectF = ProfileActivity.v7;
        boolean z2 = profileActivity.K5 && (h89Var = profileActivity.g1) != null && h89Var.c;
        if (z2) {
            h89 h89Var2 = profileActivity.g1;
            z2 = cm.B(lq2.f(0.5f, h89Var2.e, h89Var2.f)) < 0.78f;
        }
        if (profileActivity.O5 == z2) {
            if (profileActivity.P5 != null) {
                return;
            }
            if (profileActivity.N5 == (z2 ? 1.0f : 0.0f)) {
                return;
            }
        }
        profileActivity.O5 = z2;
        ValueAnimator valueAnimator = profileActivity.P5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            profileActivity.P5 = null;
        }
        if (!z || (view = profileActivity.fragmentView) == null || !view.isAttachedToWindow()) {
            profileActivity.N5 = z2 ? 1.0f : 0.0f;
            profileActivity.L1();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(profileActivity.N5, z2 ? 1.0f : 0.0f);
        profileActivity.P5 = ofFloat;
        ofFloat.addUpdateListener(new v49(profileActivity, (byte) 3));
        profileActivity.P5.addListener(new i69(profileActivity, (byte) 4));
        profileActivity.P5.setDuration(350L);
        profileActivity.P5.setInterpolator(i83.h);
        profileActivity.P5.start();
    }

    public final void b(long j, boolean z) {
        pm pmVar = this.M;
        boolean z2 = true;
        pmVar.j(j, true);
        pmVar.k(Integer.valueOf(this.K));
        if (!this.O && (j == 0 || j == -1)) {
            z2 = false;
        }
        this.O = z2;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.M.b();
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
        s59 s59Var;
        int i3;
        float f2;
        boolean z3;
        im imVar;
        a aVar4;
        a aVar5;
        View view;
        float[] fArr;
        int[] iArr;
        b95 b95Var;
        ProfileActivity profileActivity = this.T;
        i89 i89Var = profileActivity.J5;
        if (!this.S) {
            b95Var = ((e) profileActivity).glassEngine;
            b95Var.g();
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) profileActivity).actionBar;
        float f3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? cm.m : 0) + profileActivity.T1 + profileActivity.X1;
        int i4 = (int) ((1.0f - profileActivity.q6) * f3);
        boolean z4 = profileActivity.X5 > 0.0f && i4 != 0;
        if (z4) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), i4, (int) ((1.0f - profileActivity.X5) * 255.0f));
        }
        int a = this.h.a(this.e, false);
        int a2 = this.n.a(this.f, false);
        r49 r49Var = profileActivity.d0;
        if (r49Var != null) {
            int i5 = this.L;
            boolean z5 = this.c;
            if (r49Var.T == null || r49Var.R != i5 || r49Var.S != z5) {
                r49Var.R = i5;
                r49Var.S = z5;
                r49Var.g();
            }
        }
        ta9 ta9Var = profileActivity.f0;
        if (ta9Var != null) {
            ta9Var.d(this.L, this.c);
        }
        q89 q89Var = profileActivity.i6;
        if (q89Var != null) {
            int i6 = this.L;
            boolean z6 = this.c;
            if (q89Var.j != i6 || q89Var.k != z6) {
                q89Var.j = i6;
                q89Var.k = z6;
                q89Var.b();
            }
        }
        if (!profileActivity.K5 || (view = profileActivity.fragmentView) == null) {
            z = z4;
            z2 = true;
            f = 2.0f;
            i = 2;
        } else {
            int width = view.getWidth();
            int height = profileActivity.fragmentView.getHeight();
            f = 2.0f;
            boolean o = j6c.I.o();
            z2 = true;
            Matrix matrix = i89Var.f;
            i = 2;
            float[] fArr2 = i89Var.i;
            int[] iArr2 = i89Var.j;
            Paint paint = i89Var.d;
            if (width <= 0 || height <= 0 || (i89Var.a != null && i89Var.k == width && i89Var.l == height && i89Var.m == a2 && i89Var.n == a && i89Var.o == o)) {
                z = z4;
            } else {
                i89Var.k = width;
                i89Var.l = height;
                i89Var.m = a2;
                i89Var.n = a;
                if (i89Var.o != o || paint.getColorFilter() == null) {
                    i89Var.o = o;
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
                i89Var.p = Math.max(width, height) / 160.0f;
                float f5 = width;
                int ceil = ((int) Math.ceil(f5 / r4)) + 1;
                float f6 = height;
                int ceil2 = ((int) Math.ceil(f6 / i89Var.p)) + 1;
                Bitmap bitmap = i89Var.a;
                if (bitmap == null || bitmap.getWidth() != ceil || i89Var.a.getHeight() != ceil2) {
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    i89Var.a = Bitmap.createBitmap(ceil, ceil2, config);
                    i89Var.b = Bitmap.createBitmap(ceil, ceil2, config);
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
                iArr[1] = lq2.f(0.5f, a2, a);
                iArr[2] = a;
                Utilities.generateQrBackdrop(i89Var.a, null, i89Var.p, 1, fArr, iArr, null);
                i89Var.b.eraseColor(0);
                new Canvas(i89Var.b).drawBitmap(i89Var.a, 0.0f, 0.0f, paint);
                i89Var.h.c(i89Var.b);
                float f8 = i89Var.p;
                matrix.setScale(f8, f8);
                float f9 = (-i89Var.p) / 2.0f;
                matrix.postTranslate(f9, f9);
                View view2 = profileActivity.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                }
                ProfileActivity.H2(profileActivity.a);
                s59 s59Var2 = profileActivity.R;
                if (s59Var2 != null && s59Var2.getParent() != profileActivity.a) {
                    ProfileActivity.H2(profileActivity.R);
                }
                q89 q89Var2 = profileActivity.i6;
                if (q89Var2 != null && q89Var2.l != null && q89Var2.k) {
                    q89Var2.b();
                }
            }
        }
        int width2 = getWidth() / 2;
        RadialGradient radialGradient = this.H;
        Paint paint2 = this.J;
        if (radialGradient != null && this.r == a && this.s == a2 && this.w == width2) {
            i2 = i;
        } else {
            this.x = cm.M(96.0f) << 1;
            aVar2 = ((e) profileActivity).actionBar;
            float currentActionBarHeight2 = (a.getCurrentActionBarHeight() + (aVar2.getOccupyStatusBar() ? cm.m : 0)) - (cm.p * 21.0f);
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
            this.H = radialGradient2;
            radialGradient2.setLocalMatrix(this.I);
            paint2.setShader(this.H);
        }
        float d = this.d.d(this.c);
        float f12 = (profileActivity.M1 == 0 ? 1.0f : profileActivity.W1) * d;
        if (profileActivity.M5 != d) {
            s59 s59Var3 = profileActivity.R;
            if (s59Var3 != null) {
                for (hza hzaVar : s59Var3.b0) {
                    if (hzaVar != null) {
                        hzaVar.invalidate();
                        bya byaVar = hzaVar.n;
                        if (byaVar != null) {
                            byaVar.invalidate();
                        }
                    }
                }
            }
            View view3 = profileActivity.fragmentView;
            if (view3 != null) {
                view3.invalidate();
            }
        }
        profileActivity.M5 = d;
        profileActivity.L5 = f12;
        if (i4 != 0) {
            int i7 = this.a;
            Paint paint3 = this.b;
            paint3.setColor(i7);
            if (f12 < 1.0f) {
                float f13 = profileActivity.M1 == 0 ? 1.0f : profileActivity.W1;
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
                if (i89Var.a != null) {
                    canvas2.save();
                    canvas2.clipRect(0, 0, getMeasuredWidth(), i4);
                    i89Var.a(canvas2, f12);
                    canvas2.restore();
                } else {
                    paint2.setAlpha((int) (f12 * 255.0f));
                    canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), i4, paint2);
                }
            }
            if (this.O && !this.S) {
                boolean z7 = this.P;
                pm pmVar = this.M;
                if (z7) {
                    z3 = z2;
                } else {
                    if (pmVar != null) {
                        Drawable drawable = pmVar.f[0];
                        if ((drawable instanceof rm) && (imVar = ((rm) drawable).k) != null && imVar.B()) {
                            z3 = z2;
                            this.P = z3;
                        }
                    }
                    z3 = false;
                }
                float d2 = this.N.d(z3);
                if ((!profileActivity.J1 || profileActivity.M1 != i3) && d2 > 0.0f && profileActivity.b0 != null) {
                    canvas2.save();
                    canvas2.clipRect(0, 0, getMeasuredWidth(), i4);
                    aVar4 = ((e) profileActivity).actionBar;
                    float f14 = aVar4.getOccupyStatusBar() ? cm.m : 0.0f;
                    aVar5 = ((e) profileActivity).actionBar;
                    float x = fr1.x(aVar5.getHeight(), f14, f2, profileActivity.w2() + f14);
                    int measuredWidth = getMeasuredWidth();
                    float Q1 = profileActivity.Q1();
                    la6 la6Var = profileActivity.b0;
                    float[][] fArr4 = k8b.a;
                    RectF rectF = cm.P;
                    rectF.set(la6Var.getX(), la6Var.getY(), (la6Var.getScaleX() * la6Var.getWidth()) + la6Var.getX(), (la6Var.getScaleY() * la6Var.getHeight()) + la6Var.getY());
                    canvas2 = canvas;
                    k8b.c(canvas2, pmVar, measuredWidth, x, Q1, rectF, 1.0f);
                    canvas2.restore();
                }
            }
            Object obj = profileActivity.p5;
            if (obj != null) {
                a actionBar = ((e) obj).getActionBar();
                s6 s6Var = actionBar.I;
                View view4 = (View) actionBar.getParent();
                if (s6Var != null && view4 != null) {
                    RectF rectF2 = this.R;
                    if (s3d.c(s6Var, view4, rectF2)) {
                        int save = canvas2.save();
                        canvas2.translate(rectF2.left, rectF2.top);
                        canvas2.saveLayerAlpha(0.0f, 0.0f, s6Var.getMeasuredWidth(), s6Var.getMeasuredHeight(), (int) ((1.0f - profileActivity.W1) * 255.0f), 31);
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
        if (profileActivity.q6 > 0.0f) {
            float f15 = i4;
            if (f15 >= f3 || (s59Var = profileActivity.R) == null || !s59Var.isAttachedToWindow()) {
                return;
            }
            float y = (profileActivity.R.getY() + profileActivity.a.getY()) - profileActivity.u6;
            if (y > f15) {
                float n2 = profileActivity.n2();
                if (n2 < 1.0f) {
                    int u0 = j6c.u0(j6c.U6, profileActivity.D0);
                    Paint paint4 = this.Q;
                    paint4.setColor(u0);
                    canvas2.drawRect(0.0f, f15, getMeasuredWidth(), Math.min(f3, y), paint4);
                }
                if (n2 > 0.0f) {
                    canvas2.save();
                    canvas2.clipRect(0.0f, f15, getMeasuredWidth(), Math.min(f3, y));
                    i89Var.a(canvas2, n2);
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
            this.T.f1 = this.a;
        }
    }
}
