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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qr0 {
    public final Runnable a;
    public boolean b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public vmd h;
    public TL_keyboard.KeyboardInlineButton i;
    public ct0 j;
    public at0 k;
    public boolean l;
    public boolean m;
    private final Path n = new Path();
    public final Paint o = new Paint(1);
    public final RectF p = new RectF();
    public final float[] q = new float[8];
    public un6 r;
    public f3a s;
    public Drawable t;
    public pn u;
    public boolean v;
    public float w;
    public ValueAnimator x;

    public qr0(Runnable runnable) {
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
    public final boolean a(Canvas canvas, RectF rectF, boolean z, boolean z2, boolean z3, bqd bqdVar, hqa hqaVar) {
        float f;
        float b = b();
        canvas.save();
        if (b != 1.0f) {
            canvas.scale(b, b, rectF.centerX(), rectF.centerY());
        }
        float M = an.M(Math.min(6.75f, pwa.U0));
        float[] fArr = this.q;
        Arrays.fill(fArr, M);
        if (z3) {
            Arrays.fill(fArr, an.M(pwa.U0));
        } else if ((this.g & 9) == 9) {
            float M2 = an.M(pwa.U0);
            fArr[7] = M2;
            fArr[6] = M2;
        }
        if ((this.g & 10) == 10) {
            float M3 = an.M(pwa.U0);
            fArr[5] = M3;
            fArr[4] = M3;
        }
        this.n.rewind();
        this.n.addRoundRect(rectF, fArr, Path.Direction.CW);
        boolean z4 = true;
        canvas.drawPath(this.n, hqaVar.b(1.0f, 1));
        at0 at0Var = this.k;
        int a = at0Var != null ? at0Var.a() : 1;
        if (a != 1) {
            int F = g09.F(a);
            Paint paint = this.o;
            if (F == 1) {
                paint.setColor(fqd.q1(0.7f, fqd.u0(fqd.Ml, bqdVar)));
            } else if (F == 2) {
                paint.setColor(fqd.q1(0.7f, fqd.u0(fqd.Ol, bqdVar)));
            } else if (F == 3) {
                paint.setColor(fqd.q1(0.7f, fqd.u0(fqd.Nl, bqdVar)));
            }
            canvas.drawPath(this.n, paint);
        }
        canvas.save();
        canvas.clipPath(this.n);
        un6 un6Var = this.r;
        if (z) {
            if (un6Var == null) {
                un6 un6Var2 = new un6();
                this.r = un6Var2;
                un6Var2.k(5.5f);
                un6 un6Var3 = this.r;
                un6Var3.D = true;
                un6Var3.x.setStrokeWidth(an.O(1.25f));
            } else if (un6Var.c() || this.r.d()) {
                un6 un6Var4 = this.r;
                un6Var4.b = -1L;
                un6Var4.c = -1L;
            }
        } else if (un6Var != null && !un6Var.d() && !this.r.c()) {
            this.r.a();
        }
        un6 un6Var5 = this.r;
        int i = q28.d4;
        if (un6Var5 == null || !(z || un6Var5.d())) {
            z4 = false;
        } else {
            RectF rectF2 = this.p;
            rectF2.set(rectF);
            rectF2.inset(an.O(0.625f), an.O(0.625f));
            this.r.j(fArr);
            this.r.f(rectF2);
            if (z3) {
                int i2 = fqd.Ba;
                fqd.q1(0.125f, fqd.u0(i2, bqdVar));
                int u0 = fqd.u0(i2, bqdVar);
                this.r.h(fqd.q1(0.03f, u0), fqd.q1(0.07f, u0), fqd.q1(0.12f, u0), fqd.q1(0.28f, u0));
            } else {
                int u02 = fqd.u0(fqd.Yc, bqdVar);
                this.r.h(fqd.q1(1.0f, u02), fqd.q1(2.5f, u02), fqd.q1(3.0f, u02), fqd.q1(10.0f, u02));
            }
            this.r.setAlpha(q28.d4);
            this.r.draw(canvas);
        }
        f3a f3aVar = this.s;
        if (f3aVar != null) {
            f3aVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.s.setAlpha(q28.d4);
            this.s.draw(canvas);
        }
        canvas.restore();
        canvas.save();
        float M4 = (this.t == null && this.u == null) ? 0 : an.M(26.0f);
        float x = wr1.x(rectF.width() - (this.h.j() + (this.t != null ? an.M(4.0f) : 0)), M4, 2.0f, rectF.left);
        if (this.u == null) {
            f = 3.0f;
            if (this.t != null) {
                int centerY = (int) (rectF.centerY() - (an.M(24.0f) / 2.0f));
                int i3 = (int) x;
                this.t.setBounds(i3, centerY, an.M(24.0f) + i3, an.M(24.0f) + centerY);
                Drawable drawable = this.t;
                if (this.m) {
                    i = 128;
                }
                drawable.setAlpha(i);
                this.t.draw(canvas);
            }
            this.h.p = Math.max(1.0f, (rectF.width() - an.M(15.0f)) - M4);
            this.h.f(canvas, x, rectF.centerY(), !this.m ? 0.5f : 1.0f);
            canvas.restore();
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) wpc.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
            int M5 = an.M(f);
            if (z3) {
                M5 = Math.max(M5, Math.round(an.O(1.5f) + (an.M(pwa.U0) * 0.29289323f)));
            }
            if (this.j == null) {
                if (this.m) {
                    Drawable S0 = fqd.S0("drawableBotLock", bqdVar);
                    ai0.p(S0, (((int) rectF.right) - M5) - S0.getIntrinsicWidth(), rectF.top + M5);
                    S0.draw(canvas);
                }
            } else if (wpc.b(this.i)) {
                Drawable S02 = fqd.S0("drawableBotWebView", bqdVar);
                ai0.p(S02, (((int) rectF.right) - M5) - S02.getIntrinsicWidth(), rectF.top + M5);
                S02.draw(canvas);
            } else if (tL_inlineButtonTypeUrl != null) {
                Drawable S03 = cj6.r(tL_inlineButtonTypeUrl.url) ? fqd.S0("drawableBotWebView", bqdVar) : this.l ? fqd.S0("drawable_botInvite", bqdVar) : fqd.S0("drawableBotLink", bqdVar);
                ai0.p(S03, (((int) rectF.right) - M5) - S03.getIntrinsicWidth(), rectF.top + M5);
                S03.draw(canvas);
            } else if (wpc.c(this.i, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || wpc.c(this.i, TL_keyboard.TL_buttonTypeRequestPeer.class)) {
                Drawable S04 = fqd.S0("drawableBotInline", bqdVar);
                ai0.p(S04, (((int) rectF.right) - M5) - S04.getIntrinsicWidth(), rectF.top + M5);
                S04.draw(canvas);
            } else if (wpc.c(this.i, TL_keyboard.TL_inlineButtonTypeBuy.class) && z2) {
                ai0.p(fqd.q4, cz6.z(2.0f, (int) rectF.right, M5) - fqd.q4.getIntrinsicWidth(), rectF.top + an.M(1.0f) + M5);
                fqd.q4.draw(canvas);
            }
            canvas.restore();
            return z4;
        }
        int centerY2 = (int) (rectF.centerY() - (an.M(20.0f) / 2.0f));
        int i4 = (int) x;
        f = 3.0f;
        this.u.setBounds(i4, centerY2, an.M(20.0f) + i4, an.M(20.0f) + centerY2);
        pn pnVar = this.u;
        if (this.m) {
            i = 128;
        }
        pnVar.setAlpha(i);
        this.u.draw(canvas);
        x += M4;
        this.h.p = Math.max(1.0f, (rectF.width() - an.M(15.0f)) - M4);
        this.h.f(canvas, x, rectF.centerY(), !this.m ? 0.5f : 1.0f);
        canvas.restore();
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl2 = (TL_keyboard.TL_inlineButtonTypeUrl) wpc.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
        int M52 = an.M(f);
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
                float min = (Math.min(40.0f, 1000.0f / an.r) / 100.0f) + f;
                this.w = min;
                this.w = Utilities.i(min, 1.0f, 0.0f);
                this.a.run();
            }
        }
        return jl4.z(1.0f, this.w, 0.04f, 0.96f);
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
                this.x.addListener(new g0(this, (byte) 26));
                w50.p(2.0f, this.x);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
    }
}
