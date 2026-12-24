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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class dq0 {
    public final Runnable a;
    public boolean b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public dxb h;
    public TL_keyboard.KeyboardInlineButton i;
    public pr0 j;
    public nr0 k;
    public boolean l;
    public boolean m;
    private final Path n = new Path();
    public final Paint o = new Paint(1);
    public final RectF p = new RectF();
    public final float[] q = new float[8];
    public ci6 r;
    public tx9 s;
    public Drawable t;
    public qm u;
    public boolean v;
    public float w;
    public ValueAnimator x;

    public dq0(Runnable runnable) {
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
    public final boolean a(Canvas canvas, RectF rectF, boolean z, boolean z2, boolean z3, k0c k0cVar, wja wjaVar) {
        float f;
        float b = b();
        canvas.save();
        if (b != 1.0f) {
            canvas.scale(b, b, rectF.centerX(), rectF.centerY());
        }
        float M = bm.M(Math.min(6.75f, hqa.V0));
        float[] fArr = this.q;
        Arrays.fill(fArr, M);
        if (z3) {
            Arrays.fill(fArr, bm.M(hqa.V0));
        } else if ((this.g & 9) == 9) {
            float M2 = bm.M(hqa.V0);
            fArr[7] = M2;
            fArr[6] = M2;
        }
        if ((this.g & 10) == 10) {
            float M3 = bm.M(hqa.V0);
            fArr[5] = M3;
            fArr[4] = M3;
        }
        this.n.rewind();
        this.n.addRoundRect(rectF, fArr, Path.Direction.CW);
        boolean z4 = true;
        canvas.drawPath(this.n, wjaVar.b(1.0f, 1));
        nr0 nr0Var = this.k;
        int a = nr0Var != null ? nr0Var.a() : 1;
        if (a != 1) {
            int F = vu8.F(a);
            Paint paint = this.o;
            if (F == 1) {
                paint.setColor(p0c.p1(0.7f, p0c.u0(p0c.Ml, k0cVar)));
            } else if (F == 2) {
                paint.setColor(p0c.p1(0.7f, p0c.u0(p0c.Ol, k0cVar)));
            } else if (F == 3) {
                paint.setColor(p0c.p1(0.7f, p0c.u0(p0c.Nl, k0cVar)));
            }
            canvas.drawPath(this.n, paint);
        }
        canvas.save();
        canvas.clipPath(this.n);
        ci6 ci6Var = this.r;
        if (z) {
            if (ci6Var == null) {
                ci6 ci6Var2 = new ci6();
                this.r = ci6Var2;
                ci6Var2.k(5.5f);
                ci6 ci6Var3 = this.r;
                ci6Var3.D = true;
                ci6Var3.x.setStrokeWidth(bm.O(1.25f));
            } else if (ci6Var.c() || this.r.d()) {
                ci6 ci6Var4 = this.r;
                ci6Var4.b = -1L;
                ci6Var4.c = -1L;
            }
        } else if (ci6Var != null && !ci6Var.d() && !this.r.c()) {
            this.r.a();
        }
        ci6 ci6Var5 = this.r;
        int i = xw7.d4;
        if (ci6Var5 == null || !(z || ci6Var5.d())) {
            z4 = false;
        } else {
            RectF rectF2 = this.p;
            rectF2.set(rectF);
            rectF2.inset(bm.O(0.625f), bm.O(0.625f));
            this.r.j(fArr);
            this.r.f(rectF2);
            if (z3) {
                int i2 = p0c.Ba;
                p0c.p1(0.125f, p0c.u0(i2, k0cVar));
                int u0 = p0c.u0(i2, k0cVar);
                this.r.h(p0c.p1(0.03f, u0), p0c.p1(0.07f, u0), p0c.p1(0.12f, u0), p0c.p1(0.28f, u0));
            } else {
                int u02 = p0c.u0(p0c.Yc, k0cVar);
                this.r.h(p0c.p1(1.0f, u02), p0c.p1(2.5f, u02), p0c.p1(3.0f, u02), p0c.p1(10.0f, u02));
            }
            this.r.setAlpha(xw7.d4);
            this.r.draw(canvas);
        }
        tx9 tx9Var = this.s;
        if (tx9Var != null) {
            tx9Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.s.setAlpha(xw7.d4);
            this.s.draw(canvas);
        }
        canvas.restore();
        canvas.save();
        float M4 = (this.t == null && this.u == null) ? 0 : bm.M(26.0f);
        float y = xr1.y(rectF.width() - (this.h.j() + (this.t != null ? bm.M(4.0f) : 0)), M4, 2.0f, rectF.left);
        if (this.u == null) {
            f = 3.0f;
            if (this.t != null) {
                int centerY = (int) (rectF.centerY() - (bm.M(24.0f) / 2.0f));
                int i3 = (int) y;
                this.t.setBounds(i3, centerY, bm.M(24.0f) + i3, bm.M(24.0f) + centerY);
                Drawable drawable = this.t;
                if (this.m) {
                    i = 128;
                }
                drawable.setAlpha(i);
                this.t.draw(canvas);
            }
            this.h.p = Math.max(1.0f, (rectF.width() - bm.M(15.0f)) - M4);
            this.h.f(canvas, y, rectF.centerY(), !this.m ? 0.5f : 1.0f);
            canvas.restore();
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) rtb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
            int M5 = bm.M(f);
            if (z3) {
                M5 = Math.max(M5, Math.round(bm.O(1.5f) + (bm.M(hqa.V0) * 0.29289323f)));
            }
            if (this.j == null) {
                if (this.m) {
                    Drawable R0 = p0c.R0("drawableBotLock", k0cVar);
                    rg0.s(R0, (((int) rectF.right) - M5) - R0.getIntrinsicWidth(), rectF.top + M5);
                    R0.draw(canvas);
                }
            } else if (rtb.b(this.i)) {
                Drawable R02 = p0c.R0("drawableBotWebView", k0cVar);
                rg0.s(R02, (((int) rectF.right) - M5) - R02.getIntrinsicWidth(), rectF.top + M5);
                R02.draw(canvas);
            } else if (tL_inlineButtonTypeUrl != null) {
                Drawable R03 = jd6.r(tL_inlineButtonTypeUrl.url) ? p0c.R0("drawableBotWebView", k0cVar) : this.l ? p0c.R0("drawable_botInvite", k0cVar) : p0c.R0("drawableBotLink", k0cVar);
                rg0.s(R03, (((int) rectF.right) - M5) - R03.getIntrinsicWidth(), rectF.top + M5);
                R03.draw(canvas);
            } else if (rtb.c(this.i, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || rtb.c(this.i, TL_keyboard.TL_buttonTypeRequestPeer.class)) {
                Drawable R04 = p0c.R0("drawableBotInline", k0cVar);
                rg0.s(R04, (((int) rectF.right) - M5) - R04.getIntrinsicWidth(), rectF.top + M5);
                R04.draw(canvas);
            } else if (rtb.c(this.i, TL_keyboard.TL_inlineButtonTypeBuy.class) && z2) {
                rg0.s(p0c.q4, j47.x(2.0f, (int) rectF.right, M5) - p0c.q4.getIntrinsicWidth(), rectF.top + bm.M(1.0f) + M5);
                p0c.q4.draw(canvas);
            }
            canvas.restore();
            return z4;
        }
        int centerY2 = (int) (rectF.centerY() - (bm.M(20.0f) / 2.0f));
        int i4 = (int) y;
        f = 3.0f;
        this.u.setBounds(i4, centerY2, bm.M(20.0f) + i4, bm.M(20.0f) + centerY2);
        qm qmVar = this.u;
        if (this.m) {
            i = 128;
        }
        qmVar.setAlpha(i);
        this.u.draw(canvas);
        y += M4;
        this.h.p = Math.max(1.0f, (rectF.width() - bm.M(15.0f)) - M4);
        this.h.f(canvas, y, rectF.centerY(), !this.m ? 0.5f : 1.0f);
        canvas.restore();
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl2 = (TL_keyboard.TL_inlineButtonTypeUrl) rtb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
        int M52 = bm.M(f);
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
                float min = (Math.min(40.0f, 1000.0f / bm.r) / 100.0f) + f;
                this.w = min;
                this.w = Utilities.i(min, 1.0f, 0.0f);
                this.a.run();
            }
        }
        return ho4.z(1.0f, this.w, 0.04f, 0.96f);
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
                ofFloat.addUpdateListener(new g0(this, (byte) 17));
                this.x.addListener(new h0(this, (byte) 24));
                o40.p(2.0f, this.x);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
    }
}
