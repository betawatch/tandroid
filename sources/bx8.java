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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class bx8 extends FrameLayout {
    public static final /* synthetic */ int R = 0;
    public RadialGradient E;
    public final Matrix F;
    public final Paint G;
    public int H;
    public int I;
    public final tl J;
    public final lm K;
    public boolean L;
    public boolean M;
    public final Paint N;
    public final RectF O;
    public boolean P;
    public final /* synthetic */ ProfileActivity Q;
    public int a;
    public final Paint b;
    public boolean c;
    public final lm d;
    public int e;
    public int f;
    public final kl h;
    public final kl n;
    public int r;
    public int s;
    public int w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.Q = profileActivity;
        this.b = new Paint();
        q53 q53Var = q53.h;
        this.d = new lm(350L, this, q53Var);
        this.h = new kl(this, 350L, q53Var);
        this.n = new kl(this, 350L, q53Var);
        this.F = new Matrix();
        this.G = new Paint(1);
        this.J = new tl(gl.M(20.0f), 13, this, false);
        this.K = new lm(this, 0L, 440L, q53Var);
        new lm(this, 0L, 440L, q53Var);
        this.N = new Paint();
        this.O = new RectF();
        setWillNotDraw(false);
    }

    public final void a(vf7 vf7Var, boolean z) {
        ProfileActivity profileActivity = this.Q;
        if (vf7Var != null) {
            this.c = true;
            this.e = vf7Var.c(etb.I.o());
            int d = vf7Var.d(etb.I.o());
            this.f = d;
            profileActivity.c1 = yn2.f(0.25f, this.e, d);
            int i = vf7Var.a;
            if (i != 0) {
                this.H = i;
                this.I = etb.p1(0.45f, i);
            } else {
                this.H = r88.z0(this.e);
                this.I = etb.p1(0.15f, r88.z0(this.e));
            }
        } else {
            profileActivity.c1 = this.a;
            this.c = false;
            int i2 = etb.s8;
            if (gl.B(etb.v0(i2, profileActivity.A0)) > 0.8f) {
                this.H = -1;
                this.I = -1;
            } else {
                float B = gl.B(etb.v0(i2, profileActivity.A0));
                atb atbVar = profileActivity.A0;
                if (B < 0.2f) {
                    this.H = etb.p1(0.5f, etb.a(0.02f, 0.25f, etb.v0(i2, atbVar)));
                    this.I = etb.p1(0.35f, etb.a(0.02f, 0.25f, etb.v0(i2, profileActivity.A0)));
                } else {
                    this.H = r88.z0(etb.v0(i2, atbVar));
                    this.I = etb.p1(0.15f, r88.z0(etb.v0(i2, profileActivity.A0)));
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
        tl tlVar = this.J;
        boolean z2 = true;
        tlVar.j(j, true);
        tlVar.k(Integer.valueOf(this.H));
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
        zv8 zv8Var;
        float f2;
        a aVar2;
        a aVar3;
        float f3;
        float f4;
        float f5;
        a aVar4;
        a aVar5;
        ml mlVar;
        j15 j15Var;
        boolean z = this.P;
        ProfileActivity profileActivity = this.Q;
        if (!z) {
            j15Var = ((e) profileActivity).glassEngine;
            j15Var.g();
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) profileActivity).actionBar;
        float f6 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? gl.m : 0) + profileActivity.Q1 + profileActivity.U1;
        int i = (int) ((1.0f - profileActivity.W5) * f6);
        boolean z2 = true;
        boolean z3 = profileActivity.G5 > 0.0f && i != 0;
        if (z3) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), i, (int) ((1.0f - profileActivity.G5) * 255.0f));
        }
        if (i != 0) {
            int i2 = this.a;
            Paint paint = this.b;
            paint.setColor(i2);
            int a = this.h.a(this.e, false);
            int a2 = this.n.a(this.f, false);
            tt8 tt8Var = profileActivity.a0;
            if (tt8Var != null) {
                int i3 = this.I;
                boolean z4 = this.c;
                f2 = 1.0f;
                if (tt8Var.Q == null || tt8Var.O != i3 || tt8Var.P != z4) {
                    tt8Var.O = i3;
                    tt8Var.P = z4;
                    tt8Var.g();
                }
            } else {
                f2 = 1.0f;
            }
            mz8 mz8Var = profileActivity.c0;
            if (mz8Var != null) {
                mz8Var.d(this.I, this.c);
            }
            jx8 jx8Var = profileActivity.O5;
            if (jx8Var != null) {
                int i4 = this.I;
                boolean z5 = this.c;
                if (jx8Var.i != i4 || jx8Var.j != z5) {
                    jx8Var.i = i4;
                    jx8Var.j = z5;
                    jx8Var.a();
                }
            }
            int width = getWidth() / 2;
            RadialGradient radialGradient = this.E;
            f = 0.0f;
            Paint paint2 = this.G;
            if (radialGradient != null && this.r == a && this.s == a2 && this.w == width) {
                f3 = 2.0f;
            } else {
                this.x = gl.M(96.0f) << 1;
                aVar2 = ((e) profileActivity).actionBar;
                float currentActionBarHeight2 = (a.getCurrentActionBarHeight() + (aVar2.getOccupyStatusBar() ? gl.m : 0)) - (gl.p * 21.0f);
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
            float d = this.d.d(this.c) * (profileActivity.J1 == 0 ? f2 : profileActivity.T1);
            if (d < f2) {
                f4 = 255.0f;
                f5 = f3;
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), i, paint);
            } else {
                f4 = 255.0f;
                f5 = f3;
            }
            if (d > 0.0f) {
                paint2.setAlpha((int) (d * f4));
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), i, paint2);
            } else {
                canvas2 = canvas;
            }
            if (this.L && !this.P) {
                boolean z6 = this.M;
                tl tlVar = this.J;
                if (!z6) {
                    if (tlVar != null) {
                        Drawable drawable = tlVar.f[0];
                        if ((drawable instanceof vl) && (mlVar = ((vl) drawable).k) != null && mlVar.C()) {
                            this.M = true;
                        }
                    }
                    z2 = false;
                }
                float d2 = this.K.d(z2);
                if ((!profileActivity.G1 || profileActivity.J1 != 2) && d2 > 0.0f && profileActivity.Y != null) {
                    canvas2.save();
                    canvas2.clipRect(0, 0, getMeasuredWidth(), i);
                    aVar4 = ((e) profileActivity).actionBar;
                    float f9 = aVar4.getOccupyStatusBar() ? gl.m : 0.0f;
                    aVar5 = ((e) profileActivity).actionBar;
                    float z7 = pp1.z(aVar5.getHeight(), f9, f5, profileActivity.e2() + f9);
                    int measuredWidth = getMeasuredWidth();
                    float D1 = profileActivity.D1();
                    f56 f56Var = profileActivity.Y;
                    float[][] fArr = wva.a;
                    RectF rectF = gl.P;
                    rectF.set(f56Var.getX(), f56Var.getY(), (f56Var.getScaleX() * f56Var.getWidth()) + f56Var.getX(), (f56Var.getScaleY() * f56Var.getHeight()) + f56Var.getY());
                    canvas2 = canvas;
                    wva.c(canvas2, tlVar, measuredWidth, z7, D1, rectF, 1.0f);
                    canvas2.restore();
                }
            }
            Object obj = profileActivity.m5;
            if (obj != null) {
                a actionBar = ((e) obj).getActionBar();
                r6 r6Var = actionBar.F;
                View view = (View) actionBar.getParent();
                if (r6Var != null && view != null) {
                    RectF rectF2 = this.O;
                    if (eoc.c(r6Var, view, rectF2)) {
                        int save = canvas2.save();
                        canvas2.translate(rectF2.left, rectF2.top);
                        canvas2.saveLayerAlpha(0.0f, 0.0f, r6Var.getMeasuredWidth(), r6Var.getMeasuredHeight(), (int) ((f2 - profileActivity.T1) * f4), 31);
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
        if (profileActivity.W5 > f) {
            float f10 = i;
            if (f10 >= f6 || (zv8Var = profileActivity.O) == null || !zv8Var.isAttachedToWindow()) {
                return;
            }
            float y = (profileActivity.O.getY() + profileActivity.a.getY()) - profileActivity.a6;
            if (y > f10) {
                int v0 = etb.v0(etb.a7, profileActivity.A0);
                Paint paint3 = this.N;
                paint3.setColor(v0);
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
            this.Q.c1 = this.a;
        }
    }
}
