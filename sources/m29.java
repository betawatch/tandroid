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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class m29 extends FrameLayout {
    public static final /* synthetic */ int V = 0;
    public RadialGradient H;
    public final Matrix I;
    public final Paint J;
    public int K;
    public int L;
    public final an M;
    public final sn N;
    public boolean O;
    public boolean P;
    public final Paint Q;
    public final RectF R;
    public boolean S;
    public boolean T;
    public final /* synthetic */ ProfileActivity U;
    public int a;
    public final Paint b;
    public boolean c;
    public final sn d;
    public int e;
    public int f;
    public final rm h;
    public final rm n;
    public int r;
    public int s;
    public int w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m29(ProfileActivity profileActivity, Context context) {
        super(context);
        this.U = profileActivity;
        this.b = new Paint();
        i63 i63Var = i63.h;
        this.d = new sn(350L, this, i63Var);
        this.h = new rm(this, 350L, i63Var);
        this.n = new rm(this, 350L, i63Var);
        this.I = new Matrix();
        this.J = new Paint(1);
        this.M = new an(nm.M(20.0f), 13, this, false);
        this.N = new sn(this, 0L, 440L, i63Var);
        new sn(this, 0L, 440L, i63Var);
        this.Q = new Paint();
        this.R = new RectF();
        setWillNotDraw(false);
    }

    public final void a(ck7 ck7Var, boolean z) {
        ProfileActivity profileActivity = this.U;
        if (ck7Var != null) {
            this.c = true;
            this.e = ck7Var.c(yle.I.o());
            int d = ck7Var.d(yle.I.o());
            this.f = d;
            profileActivity.f1 = so2.f(0.25f, this.e, d);
            int i = ck7Var.a;
            if (i != 0) {
                this.K = i;
                this.L = yle.q1(0.45f, i);
            } else {
                this.K = ne8.H0(this.e);
                this.L = yle.q1(0.15f, ne8.H0(this.e));
            }
        } else {
            profileActivity.f1 = this.a;
            this.c = false;
            int i2 = yle.m8;
            if (nm.B(yle.u0(i2, profileActivity.D0)) > 0.8f) {
                this.K = -1;
                this.L = -1;
            } else {
                float B = nm.B(yle.u0(i2, profileActivity.D0));
                ule uleVar = profileActivity.D0;
                if (B < 0.2f) {
                    this.K = yle.q1(0.5f, yle.a(0.02f, 0.25f, yle.u0(i2, uleVar)));
                    this.L = yle.q1(0.35f, yle.a(0.02f, 0.25f, yle.u0(i2, profileActivity.D0)));
                } else {
                    this.K = ne8.H0(yle.u0(i2, uleVar));
                    this.L = yle.q1(0.15f, ne8.H0(yle.u0(i2, profileActivity.D0)));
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
        an anVar = this.M;
        boolean z2 = true;
        anVar.j(j, true);
        anVar.k(Integer.valueOf(this.K));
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
        Canvas canvas2;
        float f;
        e09 e09Var;
        float f2;
        a aVar2;
        a aVar3;
        float f3;
        float f4;
        float f5;
        a aVar4;
        a aVar5;
        tm tmVar;
        d65 d65Var;
        boolean z = this.S;
        ProfileActivity profileActivity = this.U;
        if (!z && !this.T) {
            d65Var = ((e) profileActivity).glassEngine;
            d65Var.g();
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) profileActivity).actionBar;
        float f6 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? nm.m : 0) + profileActivity.T1 + profileActivity.X1;
        int i = (int) ((1.0f - profileActivity.i6) * f6);
        boolean z2 = true;
        boolean z3 = profileActivity.R5 > 0.0f && i != 0;
        if (z3) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), i, (int) ((1.0f - profileActivity.R5) * 255.0f));
        }
        if (i != 0) {
            int i2 = this.a;
            Paint paint = this.b;
            paint.setColor(i2);
            int a = this.h.a(this.e, false);
            int a2 = this.n.a(this.f, false);
            dz8 dz8Var = profileActivity.d0;
            if (dz8Var != null) {
                int i3 = this.L;
                boolean z4 = this.c;
                f2 = 1.0f;
                if (dz8Var.T == null || dz8Var.R != i3 || dz8Var.S != z4) {
                    dz8Var.R = i3;
                    dz8Var.S = z4;
                    dz8Var.g();
                }
            } else {
                f2 = 1.0f;
            }
            e59 e59Var = profileActivity.f0;
            if (e59Var != null) {
                e59Var.d(this.L, this.c);
            }
            u29 u29Var = profileActivity.a6;
            if (u29Var != null) {
                int i4 = this.L;
                boolean z5 = this.c;
                if (u29Var.j != i4 || u29Var.k != z5) {
                    u29Var.j = i4;
                    u29Var.k = z5;
                    u29Var.b();
                }
            }
            int width = getWidth() / 2;
            RadialGradient radialGradient = this.H;
            f = 0.0f;
            Paint paint2 = this.J;
            if (radialGradient != null && this.r == a && this.s == a2 && this.w == width) {
                f3 = 2.0f;
            } else {
                this.x = nm.M(96.0f) << 1;
                aVar2 = ((e) profileActivity).actionBar;
                float currentActionBarHeight2 = (a.getCurrentActionBarHeight() + (aVar2.getOccupyStatusBar() ? nm.m : 0)) - (nm.p * 21.0f);
                aVar3 = ((e) profileActivity).actionBar;
                this.y = aVar3.getTranslationY() + currentActionBarHeight2;
                this.w = width;
                float f7 = this.y;
                f3 = 2.0f;
                float f8 = this.x;
                this.s = a2;
                this.r = a;
                RadialGradient radialGradient2 = new RadialGradient(width, (f8 / 2.0f) + f7, f8, new int[]{a2, a}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.H = radialGradient2;
                radialGradient2.setLocalMatrix(this.I);
                paint2.setShader(this.H);
            }
            float e = this.d.e(this.c) * (profileActivity.M1 == 0 ? f2 : profileActivity.W1);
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
            if (this.O && !this.S) {
                boolean z6 = this.P;
                an anVar = this.M;
                if (!z6) {
                    if (anVar != null) {
                        Drawable drawable = anVar.f[0];
                        if ((drawable instanceof cn) && (tmVar = ((cn) drawable).k) != null && tmVar.B()) {
                            this.P = true;
                        }
                    }
                    z2 = false;
                }
                float e2 = this.N.e(z2);
                if ((!profileActivity.J1 || profileActivity.M1 != 2) && e2 > 0.0f && profileActivity.b0 != null) {
                    canvas2.save();
                    canvas2.clipRect(0, 0, getMeasuredWidth(), i);
                    aVar4 = ((e) profileActivity).actionBar;
                    float f9 = aVar4.getOccupyStatusBar() ? nm.m : 0.0f;
                    aVar5 = ((e) profileActivity).actionBar;
                    float x = oq1.x(aVar5.getHeight(), f9, f5, profileActivity.s2() + f9);
                    int measuredWidth = getMeasuredWidth();
                    float Q1 = profileActivity.Q1();
                    tx5 tx5Var = profileActivity.b0;
                    float[][] fArr = s0b.a;
                    RectF rectF = nm.P;
                    rectF.set(tx5Var.getX(), tx5Var.getY(), (tx5Var.getScaleX() * tx5Var.getWidth()) + tx5Var.getX(), (tx5Var.getScaleY() * tx5Var.getHeight()) + tx5Var.getY());
                    canvas2 = canvas;
                    s0b.c(canvas2, anVar, measuredWidth, x, Q1, rectF, 1.0f);
                    canvas2.restore();
                }
            }
            Object obj = profileActivity.v5;
            if (obj != null) {
                a actionBar = ((e) obj).getActionBar();
                r6 r6Var = actionBar.I;
                View view = (View) actionBar.getParent();
                if (r6Var != null && view != null) {
                    RectF rectF2 = this.R;
                    if (tjf.c(r6Var, view, rectF2)) {
                        int save = canvas2.save();
                        canvas2.translate(rectF2.left, rectF2.top);
                        canvas2.saveLayerAlpha(0.0f, 0.0f, r6Var.getMeasuredWidth(), r6Var.getMeasuredHeight(), (int) ((f2 - profileActivity.W1) * f4), 31);
                        r6Var.draw(canvas2);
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
        if (profileActivity.i6 > f) {
            float f10 = i;
            if (f10 >= f6 || (e09Var = profileActivity.R) == null || !e09Var.isAttachedToWindow()) {
                return;
            }
            float y = (profileActivity.R.getY() + profileActivity.a.getY()) - profileActivity.m6;
            if (y > f10) {
                int u0 = yle.u0(yle.U6, profileActivity.D0);
                Paint paint3 = this.Q;
                paint3.setColor(u0);
                canvas.drawRect(0.0f, f10, getMeasuredWidth(), Math.min(f6, y), paint3);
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
            this.U.f1 = this.a;
        }
    }
}
