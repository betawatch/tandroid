// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sq0 {
    public final Runnable a;
    public boolean b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public mie h;
    public TL_keyboard.KeyboardInlineButton i;
    public es0 j;
    public cs0 k;
    public boolean l;
    public boolean m;
    private final Path n = new Path();
    public final Paint o = new Paint(1);
    public final RectF p = new RectF();
    public final float[] q = new float[8];
    public uh6 r;
    public qw9 s;
    public Drawable t;
    public cn u;
    public boolean v;
    public float w;
    public ValueAnimator x;

    public sq0(Runnable runnable) {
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
    public final boolean a(Canvas canvas, RectF rectF, boolean z, boolean z2, boolean z3, ule uleVar, xia xiaVar) {
        float f;
        float b = b();
        canvas.save();
        if (b != 1.0f) {
            canvas.scale(b, b, rectF.centerX(), rectF.centerY());
        }
        float M = nm.M(Math.min(6.75f, apa.U0));
        float[] fArr = this.q;
        Arrays.fill(fArr, M);
        if (z3) {
            Arrays.fill(fArr, nm.M(apa.U0));
        } else if ((this.g & 9) == 9) {
            float M2 = nm.M(apa.U0);
            fArr[7] = M2;
            fArr[6] = M2;
        }
        if ((this.g & 10) == 10) {
            float M3 = nm.M(apa.U0);
            fArr[5] = M3;
            fArr[4] = M3;
        }
        this.n.rewind();
        this.n.addRoundRect(rectF, fArr, Path.Direction.CW);
        boolean z4 = true;
        canvas.drawPath(this.n, xiaVar.b(1.0f, 1));
        cs0 cs0Var = this.k;
        int a = cs0Var != null ? cs0Var.a() : 1;
        if (a != 1) {
            int F = nu8.F(a);
            Paint paint = this.o;
            if (F == 1) {
                paint.setColor(yle.q1(0.7f, yle.u0(yle.Ml, uleVar)));
            } else if (F == 2) {
                paint.setColor(yle.q1(0.7f, yle.u0(yle.Ol, uleVar)));
            } else if (F == 3) {
                paint.setColor(yle.q1(0.7f, yle.u0(yle.Nl, uleVar)));
            }
            canvas.drawPath(this.n, paint);
        }
        canvas.save();
        canvas.clipPath(this.n);
        uh6 uh6Var = this.r;
        if (z) {
            if (uh6Var == null) {
                uh6 uh6Var2 = new uh6();
                this.r = uh6Var2;
                uh6Var2.j(5.5f);
                uh6 uh6Var3 = this.r;
                uh6Var3.D = true;
                uh6Var3.x.setStrokeWidth(nm.O(1.25f));
            } else if (uh6Var.c() || this.r.d()) {
                uh6 uh6Var4 = this.r;
                uh6Var4.b = -1L;
                uh6Var4.c = -1L;
            }
        } else if (uh6Var != null && !uh6Var.d() && !this.r.c()) {
            this.r.a();
        }
        uh6 uh6Var5 = this.r;
        int i = ex7.d4;
        if (uh6Var5 == null || !(z || uh6Var5.d())) {
            z4 = false;
        } else {
            RectF rectF2 = this.p;
            rectF2.set(rectF);
            rectF2.inset(nm.O(0.625f), nm.O(0.625f));
            this.r.i(fArr);
            this.r.e(rectF2);
            if (z3) {
                int i2 = yle.Ba;
                yle.q1(0.125f, yle.u0(i2, uleVar));
                int u0 = yle.u0(i2, uleVar);
                this.r.g(yle.q1(0.03f, u0), yle.q1(0.07f, u0), yle.q1(0.12f, u0), yle.q1(0.28f, u0));
            } else {
                int u02 = yle.u0(yle.Yc, uleVar);
                this.r.g(yle.q1(1.0f, u02), yle.q1(2.5f, u02), yle.q1(3.0f, u02), yle.q1(10.0f, u02));
            }
            this.r.setAlpha(ex7.d4);
            this.r.draw(canvas);
        }
        qw9 qw9Var = this.s;
        if (qw9Var != null) {
            qw9Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.s.setAlpha(ex7.d4);
            this.s.draw(canvas);
        }
        canvas.restore();
        canvas.save();
        float M4 = (this.t == null && this.u == null) ? 0 : nm.M(26.0f);
        float x = oq1.x(rectF.width() - (this.h.j() + (this.t != null ? nm.M(4.0f) : 0)), M4, 2.0f, rectF.left);
        if (this.u == null) {
            f = 3.0f;
            if (this.t != null) {
                int centerY = (int) (rectF.centerY() - (nm.M(24.0f) / 2.0f));
                int i3 = (int) x;
                this.t.setBounds(i3, centerY, nm.M(24.0f) + i3, nm.M(24.0f) + centerY);
                Drawable drawable = this.t;
                if (this.m) {
                    i = 128;
                }
                drawable.setAlpha(i);
                this.t.draw(canvas);
            }
            this.h.p = Math.max(1.0f, (rectF.width() - nm.M(15.0f)) - M4);
            this.h.f(canvas, x, rectF.centerY(), !this.m ? 0.5f : 1.0f);
            canvas.restore();
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) hmd.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
            int M5 = nm.M(f);
            if (z3) {
                M5 = Math.max(M5, Math.round(nm.O(1.5f) + (nm.M(apa.U0) * 0.29289323f)));
            }
            if (this.j == null) {
                if (this.m) {
                    Drawable S0 = yle.S0("drawableBotLock", uleVar);
                    hh0.s(S0, (((int) rectF.right) - M5) - S0.getIntrinsicWidth(), rectF.top + M5);
                    S0.draw(canvas);
                }
            } else if (hmd.b(this.i)) {
                Drawable S02 = yle.S0("drawableBotWebView", uleVar);
                hh0.s(S02, (((int) rectF.right) - M5) - S02.getIntrinsicWidth(), rectF.top + M5);
                S02.draw(canvas);
            } else if (tL_inlineButtonTypeUrl != null) {
                Drawable S03 = dd6.r(tL_inlineButtonTypeUrl.url) ? yle.S0("drawableBotWebView", uleVar) : this.l ? yle.S0("drawable_botInvite", uleVar) : yle.S0("drawableBotLink", uleVar);
                hh0.s(S03, (((int) rectF.right) - M5) - S03.getIntrinsicWidth(), rectF.top + M5);
                S03.draw(canvas);
            } else if (hmd.c(this.i, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || hmd.c(this.i, TL_keyboard.TL_buttonTypeRequestPeer.class)) {
                Drawable S04 = yle.S0("drawableBotInline", uleVar);
                hh0.s(S04, (((int) rectF.right) - M5) - S04.getIntrinsicWidth(), rectF.top + M5);
                S04.draw(canvas);
            } else if (hmd.c(this.i, TL_keyboard.TL_inlineButtonTypeBuy.class) && z2) {
                hh0.s(yle.q4, zt6.A(2.0f, (int) rectF.right, M5) - yle.q4.getIntrinsicWidth(), rectF.top + nm.M(1.0f) + M5);
                yle.q4.draw(canvas);
            }
            canvas.restore();
            return z4;
        }
        int centerY2 = (int) (rectF.centerY() - (nm.M(20.0f) / 2.0f));
        int i4 = (int) x;
        f = 3.0f;
        this.u.setBounds(i4, centerY2, nm.M(20.0f) + i4, nm.M(20.0f) + centerY2);
        cn cnVar = this.u;
        if (this.m) {
            i = 128;
        }
        cnVar.setAlpha(i);
        this.u.draw(canvas);
        x += M4;
        this.h.p = Math.max(1.0f, (rectF.width() - nm.M(15.0f)) - M4);
        this.h.f(canvas, x, rectF.centerY(), !this.m ? 0.5f : 1.0f);
        canvas.restore();
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl2 = (TL_keyboard.TL_inlineButtonTypeUrl) hmd.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
        int M52 = nm.M(f);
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
                float min = (Math.min(40.0f, 1000.0f / nm.r) / 100.0f) + f;
                this.w = min;
                this.w = Utilities.i(min, 1.0f, 0.0f);
                this.a.run();
            }
        }
        return sh4.z(1.0f, this.w, 0.04f, 0.96f);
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
                h50.p(2.0f, this.x);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
    }
}
