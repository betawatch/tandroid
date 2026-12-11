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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fq0 {
    public final Runnable a;
    public boolean b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public ysb h;
    public TL_keyboard.KeyboardInlineButton i;
    public rr0 j;
    public pr0 k;
    public boolean l;
    public boolean m;
    private final Path n = new Path();
    public final Paint o = new Paint(1);
    public final RectF p = new RectF();
    public final float[] q = new float[8];
    public pg6 r;
    public pg0 s;
    public Drawable t;
    public pm u;
    public boolean v;
    public float w;
    public ValueAnimator x;

    public fq0(Runnable runnable) {
        this.a = runnable;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Canvas canvas, RectF rectF, boolean z, boolean z2, boolean z3, ewb ewbVar) {
        float b = b();
        canvas.save();
        if (b != 1.0f) {
            canvas.scale(b, b, rectF.centerX(), rectF.centerY());
        }
        float M = am.M(Math.min(6.75f, uma.T0));
        float[] fArr = this.q;
        Arrays.fill(fArr, M);
        if ((this.g & 9) == 9) {
            float M2 = am.M(uma.T0);
            fArr[7] = M2;
            fArr[6] = M2;
        }
        if ((this.g & 10) == 10) {
            float M3 = am.M(uma.T0);
            fArr[5] = M3;
            fArr[4] = M3;
        }
        this.n.rewind();
        this.n.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.n, jwb.V0("paintChatActionBackground", ewbVar));
        pr0 pr0Var = this.k;
        boolean z4 = true;
        int a = pr0Var != null ? pr0Var.a() : 1;
        if (a != 1) {
            int F = zr8.F(a);
            Paint paint = this.o;
            if (F == 1) {
                paint.setColor(jwb.r1(0.7f, jwb.w0(jwb.Sl, ewbVar)));
            } else if (F == 2) {
                paint.setColor(jwb.r1(0.7f, jwb.w0(jwb.Ul, ewbVar)));
            } else if (F == 3) {
                paint.setColor(jwb.r1(0.7f, jwb.w0(jwb.Tl, ewbVar)));
            }
            canvas.drawPath(this.n, paint);
        }
        if ((ewbVar != null ? ewbVar.h() : jwb.d1()) && (a == 1 || (ewbVar != null && ewbVar.b()))) {
            canvas.drawPath(this.n, jwb.h2);
        }
        canvas.save();
        canvas.clipPath(this.n);
        pg6 pg6Var = this.r;
        if (z) {
            if (pg6Var == null) {
                pg6 pg6Var2 = new pg6();
                this.r = pg6Var2;
                pg6Var2.j(5.5f);
                pg6 pg6Var3 = this.r;
                pg6Var3.D = true;
                pg6Var3.x.setStrokeWidth(am.O(1.25f));
            } else if (pg6Var.c() || this.r.d()) {
                pg6 pg6Var4 = this.r;
                pg6Var4.b = -1L;
                pg6Var4.c = -1L;
            }
        } else if (pg6Var != null && !pg6Var.d() && !this.r.c()) {
            this.r.a();
        }
        pg6 pg6Var5 = this.r;
        if (pg6Var5 == null || !(z || pg6Var5.d())) {
            z4 = false;
        } else {
            RectF rectF2 = this.p;
            rectF2.set(rectF);
            rectF2.inset(am.O(0.625f), am.O(0.625f));
            this.r.i(fArr);
            this.r.e(rectF2);
            int r1 = z3 ? jwb.r1(0.125f, jwb.w0(jwb.Ha, ewbVar)) : jwb.w0(jwb.ed, ewbVar);
            this.r.g(jwb.r1(1.0f, r1), jwb.r1(2.5f, r1), jwb.r1(3.0f, r1), jwb.r1(10.0f, r1));
            this.r.setAlpha(ru7.d4);
            this.r.draw(canvas);
        }
        pg0 pg0Var = this.s;
        if (pg0Var != null) {
            pg0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.s.setAlpha(ru7.d4);
            this.s.draw(canvas);
        }
        canvas.restore();
        canvas.save();
        float M4 = (this.t == null && this.u == null) ? 0 : am.M(26.0f);
        float y = kq1.y(rectF.width() - (this.h.j() + (this.t != null ? am.M(4.0f) : 0)), M4, 2.0f, rectF.left);
        if (this.u == null) {
            if (this.t != null) {
                int centerY = (int) (rectF.centerY() - (am.M(24.0f) / 2.0f));
                int i = (int) y;
                this.t.setBounds(i, centerY, am.M(24.0f) + i, am.M(24.0f) + centerY);
                this.t.setAlpha(this.m ? 128 : ru7.d4);
                this.t.draw(canvas);
            }
            this.h.p = Math.max(1.0f, (rectF.width() - am.M(15.0f)) - M4);
            this.h.f(canvas, y, rectF.centerY(), this.m ? 0.5f : 1.0f);
            canvas.restore();
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) npb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (this.j == null) {
                if (this.m) {
                    Drawable R0 = jwb.R0("drawableBotLock", ewbVar);
                    rg0.t(R0, (((int) rectF.right) - am.M(3.0f)) - R0.getIntrinsicWidth(), rectF.top + am.M(3.0f));
                    R0.draw(canvas);
                }
            } else if (npb.b(this.i)) {
                Drawable R02 = jwb.R0("drawableBotWebView", ewbVar);
                rg0.t(R02, (((int) rectF.right) - am.M(3.0f)) - R02.getIntrinsicWidth(), rectF.top + am.M(3.0f));
                R02.draw(canvas);
            } else if (tL_inlineButtonTypeUrl != null) {
                Drawable R03 = wb6.r(tL_inlineButtonTypeUrl.url) ? jwb.R0("drawableBotWebView", ewbVar) : this.l ? jwb.R0("drawable_botInvite", ewbVar) : jwb.R0("drawableBotLink", ewbVar);
                rg0.t(R03, (((int) rectF.right) - am.M(3.0f)) - R03.getIntrinsicWidth(), rectF.top + am.M(3.0f));
                R03.draw(canvas);
            } else if (npb.c(this.i, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || npb.c(this.i, TL_keyboard.TL_buttonTypeRequestPeer.class)) {
                Drawable R04 = jwb.R0("drawableBotInline", ewbVar);
                rg0.t(R04, (((int) rectF.right) - am.M(3.0f)) - R04.getIntrinsicWidth(), rectF.top + am.M(3.0f));
                R04.draw(canvas);
            } else if (npb.c(this.i, TL_keyboard.TL_inlineButtonTypeBuy.class) && z2) {
                rg0.t(jwb.w4, (((int) rectF.right) - am.M(5.0f)) - jwb.w4.getIntrinsicWidth(), rectF.top + am.M(4.0f));
                jwb.w4.draw(canvas);
            }
            canvas.restore();
            return z4;
        }
        int centerY2 = (int) (rectF.centerY() - (am.M(20.0f) / 2.0f));
        int i2 = (int) y;
        this.u.setBounds(i2, centerY2, am.M(20.0f) + i2, am.M(20.0f) + centerY2);
        this.u.setAlpha(this.m ? 128 : ru7.d4);
        this.u.draw(canvas);
        y += M4;
        this.h.p = Math.max(1.0f, (rectF.width() - am.M(15.0f)) - M4);
        this.h.f(canvas, y, rectF.centerY(), this.m ? 0.5f : 1.0f);
        canvas.restore();
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl2 = (TL_keyboard.TL_inlineButtonTypeUrl) npb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (this.j == null) {
        }
        canvas.restore();
        return z4;
    }

    public final float b() {
        if (this.v) {
            float f = this.w;
            if (f != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / am.r) / 100.0f) + f;
                this.w = min;
                this.w = Utilities.i(min, 1.0f, 0.0f);
                this.a.run();
            }
        }
        return ah4.A(1.0f, this.w, 0.04f, 0.96f);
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
                j10.o(2.0f, this.x);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
    }
}
