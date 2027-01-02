// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hq0 {
    public final Runnable a;
    public boolean b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public tre h;
    public v7c i;
    public tr0 j;
    public rr0 k;
    public boolean l;
    public boolean m;
    private final Path n = new Path();
    public final Paint o = new Paint(1);
    public final RectF p = new RectF();
    public final float[] q = new float[8];
    public ec6 r;
    public km9 s;
    public Drawable t;
    public en u;
    public boolean v;
    public float w;
    public ValueAnimator x;

    public hq0(Runnable runnable) {
        this.a = runnable;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0290  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Canvas canvas, RectF rectF, boolean z, boolean z2, boolean z3, ave aveVar, d8a d8aVar) {
        float f;
        float b = b();
        canvas.save();
        if (b != 1.0f) {
            canvas.scale(b, b, rectF.centerX(), rectF.centerY());
        }
        float M = pm.M(Math.min(6.75f, yda.U0));
        float[] fArr = this.q;
        Arrays.fill(fArr, M);
        if (z3) {
            Arrays.fill(fArr, pm.M(yda.U0));
        } else if ((this.g & 9) == 9) {
            float M2 = pm.M(yda.U0);
            fArr[7] = M2;
            fArr[6] = M2;
        }
        if ((this.g & 10) == 10) {
            float M3 = pm.M(yda.U0);
            fArr[5] = M3;
            fArr[4] = M3;
        }
        this.n.rewind();
        this.n.addRoundRect(rectF, fArr, Path.Direction.CW);
        boolean z4 = true;
        canvas.drawPath(this.n, d8aVar.b(1.0f, 1));
        rr0 rr0Var = this.k;
        int a = rr0Var != null ? rr0Var.a() : 1;
        if (a != 1) {
            int F = qm8.F(a);
            Paint paint = this.o;
            if (F == 1) {
                paint.setColor(eve.q1(0.7f, eve.u0(eve.Ml, aveVar)));
            } else if (F == 2) {
                paint.setColor(eve.q1(0.7f, eve.u0(eve.Ol, aveVar)));
            } else if (F == 3) {
                paint.setColor(eve.q1(0.7f, eve.u0(eve.Nl, aveVar)));
            }
            canvas.drawPath(this.n, paint);
        }
        canvas.save();
        canvas.clipPath(this.n);
        ec6 ec6Var = this.r;
        if (z) {
            if (ec6Var == null) {
                ec6 ec6Var2 = new ec6();
                this.r = ec6Var2;
                ec6Var2.j(5.5f);
                ec6 ec6Var3 = this.r;
                ec6Var3.D = true;
                ec6Var3.x.setStrokeWidth(pm.O(1.25f));
            } else if (ec6Var.c() || this.r.d()) {
                ec6 ec6Var4 = this.r;
                ec6Var4.b = -1L;
                ec6Var4.c = -1L;
            }
        } else if (ec6Var != null && !ec6Var.d() && !this.r.c()) {
            this.r.a();
        }
        ec6 ec6Var5 = this.r;
        int i = jq7.d4;
        if (ec6Var5 == null || !(z || ec6Var5.d())) {
            z4 = false;
        } else {
            RectF rectF2 = this.p;
            rectF2.set(rectF);
            rectF2.inset(pm.O(0.625f), pm.O(0.625f));
            this.r.i(fArr);
            this.r.e(rectF2);
            if (z3) {
                int i2 = eve.Ba;
                eve.q1(0.125f, eve.u0(i2, aveVar));
                int u0 = eve.u0(i2, aveVar);
                this.r.g(eve.q1(0.03f, u0), eve.q1(0.07f, u0), eve.q1(0.12f, u0), eve.q1(0.28f, u0));
            } else {
                int u02 = eve.u0(eve.Yc, aveVar);
                this.r.g(eve.q1(1.0f, u02), eve.q1(2.5f, u02), eve.q1(3.0f, u02), eve.q1(10.0f, u02));
            }
            this.r.setAlpha(jq7.d4);
            this.r.draw(canvas);
        }
        km9 km9Var = this.s;
        if (km9Var != null) {
            km9Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.s.setAlpha(jq7.d4);
            this.s.draw(canvas);
        }
        canvas.restore();
        canvas.save();
        float M4 = (this.t == null && this.u == null) ? 0 : pm.M(26.0f);
        float x = op1.x(rectF.width() - (this.h.j() + (this.t != null ? pm.M(4.0f) : 0)), M4, 2.0f, rectF.left);
        if (this.u == null) {
            f = 3.0f;
            if (this.t != null) {
                int centerY = (int) (rectF.centerY() - (pm.M(24.0f) / 2.0f));
                int i3 = (int) x;
                this.t.setBounds(i3, centerY, pm.M(24.0f) + i3, pm.M(24.0f) + centerY);
                Drawable drawable = this.t;
                if (this.m) {
                    i = 128;
                }
                drawable.setAlpha(i);
                this.t.draw(canvas);
            }
            this.h.p = Math.max(1.0f, (rectF.width() - pm.M(15.0f)) - M4);
            this.h.f(canvas, x, rectF.centerY(), !this.m ? 0.5f : 1.0f);
            canvas.restore();
            ixb ixbVar = (ixb) ovd.b(this.i, ixb.class);
            int M5 = pm.M(f);
            if (z3) {
                M5 = Math.max(M5, Math.round(pm.O(1.5f) + (pm.M(yda.U0) * 0.29289323f)));
            }
            if (this.j == null) {
                if (this.m) {
                    Drawable S0 = eve.S0("drawableBotLock", aveVar);
                    ah0.r(S0, (((int) rectF.right) - M5) - S0.getIntrinsicWidth(), rectF.top + M5);
                    S0.draw(canvas);
                }
            } else if (ovd.c(this.i)) {
                Drawable S02 = eve.S0("drawableBotWebView", aveVar);
                ah0.r(S02, (((int) rectF.right) - M5) - S02.getIntrinsicWidth(), rectF.top + M5);
                S02.draw(canvas);
            } else if (ixbVar != null) {
                Drawable S03 = m76.r(ixbVar.url) ? eve.S0("drawableBotWebView", aveVar) : this.l ? eve.S0("drawable_botInvite", aveVar) : eve.S0("drawableBotLink", aveVar);
                ah0.r(S03, (((int) rectF.right) - M5) - S03.getIntrinsicWidth(), rectF.top + M5);
                S03.draw(canvas);
            } else if (ovd.d(this.i, hxb.class) || ovd.d(this.i, mib.class)) {
                Drawable S04 = eve.S0("drawableBotInline", aveVar);
                ah0.r(S04, (((int) rectF.right) - M5) - S04.getIntrinsicWidth(), rectF.top + M5);
                S04.draw(canvas);
            } else if (ovd.d(this.i, cxb.class) && z2) {
                ah0.r(eve.q4, tm6.B(2.0f, (int) rectF.right, M5) - eve.q4.getIntrinsicWidth(), rectF.top + pm.M(1.0f) + M5);
                eve.q4.draw(canvas);
            }
            canvas.restore();
            return z4;
        }
        int centerY2 = (int) (rectF.centerY() - (pm.M(20.0f) / 2.0f));
        int i4 = (int) x;
        f = 3.0f;
        this.u.setBounds(i4, centerY2, pm.M(20.0f) + i4, pm.M(20.0f) + centerY2);
        en enVar = this.u;
        if (this.m) {
            i = 128;
        }
        enVar.setAlpha(i);
        this.u.draw(canvas);
        x += M4;
        this.h.p = Math.max(1.0f, (rectF.width() - pm.M(15.0f)) - M4);
        this.h.f(canvas, x, rectF.centerY(), !this.m ? 0.5f : 1.0f);
        canvas.restore();
        ixb ixbVar2 = (ixb) ovd.b(this.i, ixb.class);
        int M52 = pm.M(f);
        if (z3) {
        }
        if (this.j == null) {
        }
        canvas.restore();
        return z4;
    }

    public final float b() {
        if (this.v) {
            float f = this.w;
            if (f != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / pm.r) / 100.0f) + f;
                this.w = min;
                this.w = Utilities.i(min, 1.0f, 0.0f);
                this.a.run();
            }
        }
        return vd4.A(1.0f, this.w, 0.04f, 0.96f);
    }

    public final void c(boolean z) {
        ValueAnimator valueAnimator;
        if (this.v != z) {
            this.v = z;
            this.a.run();
            if (z && (valueAnimator = this.x) != null) {
                valueAnimator.removeAllListeners();
                this.x.cancel();
            }
            if (z) {
                return;
            }
            float f = this.w;
            if (f != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new f0(this, (byte) 18));
                this.x.addListener(new g0(this, (byte) 25));
                b50.p(2.0f, this.x);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
    }
}
