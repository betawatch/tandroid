// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class b39 extends FrameLayout {
    public static final /* synthetic */ int S = 0;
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
    public boolean Q;
    public final /* synthetic */ ProfileActivity R;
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
    public b39(ProfileActivity profileActivity, Context context) {
        super(context);
        this.R = profileActivity;
        this.b = new Paint();
        a73 a73Var = a73.h;
        this.d = new gn(350L, this, a73Var);
        this.h = new fm(this, 350L, a73Var);
        this.n = new fm(this, 350L, a73Var);
        this.F = new Matrix();
        this.G = new Paint(1);
        this.J = new om(bm.M(20.0f), 13, this, false);
        this.K = new gn(this, 0L, 440L, a73Var);
        new gn(this, 0L, 440L, a73Var);
        this.N = new Paint();
        this.O = new RectF();
        setWillNotDraw(false);
    }

    public final void a(fk7 fk7Var, boolean z) {
        ProfileActivity profileActivity = this.R;
        if (fk7Var != null) {
            this.c = true;
            this.e = fk7Var.c(p0c.I.o());
            int d = fk7Var.d(p0c.I.o());
            this.f = d;
            profileActivity.c1 = fp2.f(0.25f, this.e, d);
            int i = fk7Var.a;
            if (i != 0) {
                this.H = i;
                this.I = p0c.p1(0.45f, i);
            } else {
                this.H = oe8.A0(this.e);
                this.I = p0c.p1(0.15f, oe8.A0(this.e));
            }
        } else {
            profileActivity.c1 = this.a;
            this.c = false;
            int i2 = p0c.m8;
            if (bm.B(p0c.u0(i2, profileActivity.A0)) > 0.8f) {
                this.H = -1;
                this.I = -1;
            } else {
                float B = bm.B(p0c.u0(i2, profileActivity.A0));
                k0c k0cVar = profileActivity.A0;
                if (B < 0.2f) {
                    this.H = p0c.p1(0.5f, p0c.a(0.02f, 0.25f, p0c.u0(i2, k0cVar)));
                    this.I = p0c.p1(0.35f, p0c.a(0.02f, 0.25f, p0c.u0(i2, profileActivity.A0)));
                } else {
                    this.H = oe8.A0(p0c.u0(i2, k0cVar));
                    this.I = p0c.p1(0.15f, oe8.A0(p0c.u0(i2, profileActivity.A0)));
                }
            }
        }
        if (!z) {
            this.h.a(this.e, true);
            this.n.a(this.f, true);
        }
        invalidate();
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
        Canvas canvas2;
        float f;
        o09 o09Var;
        float f2;
        a aVar2;
        a aVar3;
        float f3;
        float f4;
        float f5;
        a aVar4;
        a aVar5;
        hm hmVar;
        x45 x45Var;
        boolean z = this.P;
        ProfileActivity profileActivity = this.R;
        if (!z && !this.Q) {
            x45Var = ((e) profileActivity).glassEngine;
            x45Var.g();
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) profileActivity).actionBar;
        float f6 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? bm.m : 0) + profileActivity.Q1 + profileActivity.U1;
        int i = (int) ((1.0f - profileActivity.a6) * f6);
        boolean z2 = true;
        boolean z3 = profileActivity.J5 > 0.0f && i != 0;
        if (z3) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), i, (int) ((1.0f - profileActivity.J5) * 255.0f));
        }
        if (i != 0) {
            int i2 = this.a;
            Paint paint = this.b;
            paint.setColor(i2);
            int a = this.h.a(this.e, false);
            int a2 = this.n.a(this.f, false);
            nz8 nz8Var = profileActivity.a0;
            if (nz8Var != null) {
                int i3 = this.I;
                boolean z4 = this.c;
                f2 = 1.0f;
                if (nz8Var.Q == null || nz8Var.O != i3 || nz8Var.P != z4) {
                    nz8Var.O = i3;
                    nz8Var.P = z4;
                    nz8Var.g();
                }
            } else {
                f2 = 1.0f;
            }
            v59 v59Var = profileActivity.c0;
            if (v59Var != null) {
                v59Var.d(this.I, this.c);
            }
            j39 j39Var = profileActivity.S5;
            if (j39Var != null) {
                int i4 = this.I;
                boolean z5 = this.c;
                if (j39Var.j != i4 || j39Var.k != z5) {
                    j39Var.j = i4;
                    j39Var.k = z5;
                    j39Var.b();
                }
            }
            int width = getWidth() / 2;
            RadialGradient radialGradient = this.E;
            f = 0.0f;
            Paint paint2 = this.G;
            if (radialGradient != null && this.r == a && this.s == a2 && this.w == width) {
                f3 = 2.0f;
            } else {
                this.x = bm.M(96.0f) << 1;
                aVar2 = ((e) profileActivity).actionBar;
                float currentActionBarHeight2 = (a.getCurrentActionBarHeight() + (aVar2.getOccupyStatusBar() ? bm.m : 0)) - (bm.p * 21.0f);
                aVar3 = ((e) profileActivity).actionBar;
                this.y = aVar3.getTranslationY() + currentActionBarHeight2;
                this.w = width;
                float f7 = this.y;
                f3 = 2.0f;
                float f8 = this.x;
                this.s = a2;
                this.r = a;
                RadialGradient radialGradient2 = new RadialGradient(width, (f8 / 2.0f) + f7, f8, new int[]{a2, a}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.E = radialGradient2;
                radialGradient2.setLocalMatrix(this.F);
                paint2.setShader(this.E);
            }
            float e = this.d.e(this.c) * (profileActivity.J1 == 0 ? f2 : profileActivity.T1);
            if (e < f2) {
                f4 = 255.0f;
                f5 = f3;
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), i, paint);
            } else {
                f4 = 255.0f;
                f5 = f3;
            }
            if (e > 0.0f) {
                paint2.setAlpha((int) (e * f4));
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), i, paint2);
            } else {
                canvas2 = canvas;
            }
            if (this.L && !this.P) {
                boolean z6 = this.M;
                om omVar = this.J;
                if (!z6) {
                    if (omVar != null) {
                        Drawable drawable = omVar.f[0];
                        if ((drawable instanceof qm) && (hmVar = ((qm) drawable).k) != null && hmVar.B()) {
                            this.M = true;
                        }
                    }
                    z2 = false;
                }
                float e2 = this.K.e(z2);
                if ((!profileActivity.G1 || profileActivity.J1 != 2) && e2 > 0.0f && profileActivity.Y != null) {
                    canvas2.save();
                    canvas2.clipRect(0, 0, getMeasuredWidth(), i);
                    aVar4 = ((e) profileActivity).actionBar;
                    float f9 = aVar4.getOccupyStatusBar() ? bm.m : 0.0f;
                    aVar5 = ((e) profileActivity).actionBar;
                    float y = xr1.y(aVar5.getHeight(), f9, f5, profileActivity.k2() + f9);
                    int measuredWidth = getMeasuredWidth();
                    float I1 = profileActivity.I1();
                    bm6 bm6Var = profileActivity.Y;
                    float[][] fArr = l2b.a;
                    RectF rectF = bm.P;
                    rectF.set(bm6Var.getX(), bm6Var.getY(), (bm6Var.getScaleX() * bm6Var.getWidth()) + bm6Var.getX(), (bm6Var.getScaleY() * bm6Var.getHeight()) + bm6Var.getY());
                    canvas2 = canvas;
                    l2b.c(canvas2, omVar, measuredWidth, y, I1, rectF, 1.0f);
                    canvas2.restore();
                }
            }
            Object obj = profileActivity.n5;
            if (obj != null) {
                a actionBar = ((e) obj).getActionBar();
                s6 s6Var = actionBar.F;
                View view = (View) actionBar.getParent();
                if (s6Var != null && view != null) {
                    RectF rectF2 = this.O;
                    if (rwc.c(s6Var, view, rectF2)) {
                        int save = canvas2.save();
                        canvas2.translate(rectF2.left, rectF2.top);
                        canvas2.saveLayerAlpha(0.0f, 0.0f, s6Var.getMeasuredWidth(), s6Var.getMeasuredHeight(), (int) ((f2 - profileActivity.T1) * f4), 31);
                        s6Var.draw(canvas2);
                        canvas2.restoreToCount(save);
                    }
                }
            }
        } else {
            canvas2 = canvas;
            f = 0.0f;
        }
        if (z3) {
            canvas2.restore();
        }
        if (profileActivity.a6 > f) {
            float f10 = i;
            if (f10 >= f6 || (o09Var = profileActivity.O) == null || !o09Var.isAttachedToWindow()) {
                return;
            }
            float y2 = (profileActivity.O.getY() + profileActivity.a.getY()) - profileActivity.e6;
            if (y2 > f10) {
                int u0 = p0c.u0(p0c.U6, profileActivity.A0);
                Paint paint3 = this.N;
                paint3.setColor(u0);
                canvas.drawRect(0.0f, f10, getMeasuredWidth(), Math.min(f6, y2), paint3);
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
            this.R.c1 = this.a;
        }
    }
}
