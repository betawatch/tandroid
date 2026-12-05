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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class up0 {
    public final Runnable a;
    public boolean b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public asb h;
    public TL_keyboard.KeyboardInlineButton i;
    public gr0 j;
    public er0 k;
    public boolean l;
    public boolean m;
    private final Path n = new Path();
    public final Paint o = new Paint(1);
    public final RectF p = new RectF();
    public final float[] q = new float[8];
    public gf6 r;
    public fg0 s;
    public Drawable t;
    public em u;
    public boolean v;
    public float w;
    public ValueAnimator x;

    public up0(Runnable runnable) {
        this.a = runnable;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Canvas canvas, RectF rectF, boolean z, boolean z2, boolean z3, hvb hvbVar) {
        float b = b();
        canvas.save();
        if (b != 1.0f) {
            canvas.scale(b, b, rectF.centerX(), rectF.centerY());
        }
        float M = pl.M(Math.min(6.75f, tla.T0));
        float[] fArr = this.q;
        Arrays.fill(fArr, M);
        if ((this.g & 9) == 9) {
            float M2 = pl.M(tla.T0);
            fArr[7] = M2;
            fArr[6] = M2;
        }
        if ((this.g & 10) == 10) {
            float M3 = pl.M(tla.T0);
            fArr[5] = M3;
            fArr[4] = M3;
        }
        this.n.rewind();
        this.n.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.n, lvb.U0("paintChatActionBackground", hvbVar));
        er0 er0Var = this.k;
        boolean z4 = true;
        int a = er0Var != null ? er0Var.a() : 1;
        if (a != 1) {
            int F = xq8.F(a);
            Paint paint = this.o;
            if (F == 1) {
                paint.setColor(lvb.p1(0.7f, lvb.v0(lvb.Ul, hvbVar)));
            } else if (F == 2) {
                paint.setColor(lvb.p1(0.7f, lvb.v0(lvb.Wl, hvbVar)));
            } else if (F == 3) {
                paint.setColor(lvb.p1(0.7f, lvb.v0(lvb.Vl, hvbVar)));
            }
            canvas.drawPath(this.n, paint);
        }
        if ((hvbVar != null ? hvbVar.h() : lvb.b1()) && (a == 1 || (hvbVar != null && hvbVar.b()))) {
            canvas.drawPath(this.n, lvb.h2);
        }
        canvas.save();
        canvas.clipPath(this.n);
        gf6 gf6Var = this.r;
        if (z) {
            if (gf6Var == null) {
                gf6 gf6Var2 = new gf6();
                this.r = gf6Var2;
                gf6Var2.j(5.5f);
                gf6 gf6Var3 = this.r;
                gf6Var3.D = true;
                gf6Var3.x.setStrokeWidth(pl.O(1.25f));
            } else if (gf6Var.c() || this.r.d()) {
                gf6 gf6Var4 = this.r;
                gf6Var4.b = -1L;
                gf6Var4.c = -1L;
            }
        } else if (gf6Var != null && !gf6Var.d() && !this.r.c()) {
            this.r.a();
        }
        gf6 gf6Var5 = this.r;
        if (gf6Var5 == null || !(z || gf6Var5.d())) {
            z4 = false;
        } else {
            RectF rectF2 = this.p;
            rectF2.set(rectF);
            rectF2.inset(pl.O(0.625f), pl.O(0.625f));
            this.r.i(fArr);
            this.r.e(rectF2);
            int p1 = z3 ? lvb.p1(0.125f, lvb.v0(lvb.Ha, hvbVar)) : lvb.v0(lvb.ed, hvbVar);
            this.r.g(lvb.p1(1.0f, p1), lvb.p1(2.5f, p1), lvb.p1(3.0f, p1), lvb.p1(10.0f, p1));
            this.r.setAlpha(rt7.d4);
            this.r.draw(canvas);
        }
        fg0 fg0Var = this.s;
        if (fg0Var != null) {
            fg0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.s.setAlpha(rt7.d4);
            this.s.draw(canvas);
        }
        canvas.restore();
        canvas.save();
        float M4 = (this.t == null && this.u == null) ? 0 : pl.M(26.0f);
        float y = cq1.y(rectF.width() - (this.h.j() + (this.t != null ? pl.M(4.0f) : 0)), M4, 2.0f, rectF.left);
        if (this.u == null) {
            if (this.t != null) {
                int centerY = (int) (rectF.centerY() - (pl.M(24.0f) / 2.0f));
                int i = (int) y;
                this.t.setBounds(i, centerY, pl.M(24.0f) + i, pl.M(24.0f) + centerY);
                this.t.setAlpha(this.m ? 128 : rt7.d4);
                this.t.draw(canvas);
            }
            this.h.p = Math.max(1.0f, (rectF.width() - pl.M(15.0f)) - M4);
            this.h.f(canvas, y, rectF.centerY(), this.m ? 0.5f : 1.0f);
            canvas.restore();
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) nob.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (this.j == null) {
                if (this.m) {
                    Drawable Q0 = lvb.Q0("drawableBotLock", hvbVar);
                    hg0.t(Q0, (((int) rectF.right) - pl.M(3.0f)) - Q0.getIntrinsicWidth(), rectF.top + pl.M(3.0f));
                    Q0.draw(canvas);
                }
            } else if (nob.b(this.i)) {
                Drawable Q02 = lvb.Q0("drawableBotWebView", hvbVar);
                hg0.t(Q02, (((int) rectF.right) - pl.M(3.0f)) - Q02.getIntrinsicWidth(), rectF.top + pl.M(3.0f));
                Q02.draw(canvas);
            } else if (tL_inlineButtonTypeUrl != null) {
                Drawable Q03 = na6.q(tL_inlineButtonTypeUrl.url) ? lvb.Q0("drawableBotWebView", hvbVar) : this.l ? lvb.Q0("drawable_botInvite", hvbVar) : lvb.Q0("drawableBotLink", hvbVar);
                hg0.t(Q03, (((int) rectF.right) - pl.M(3.0f)) - Q03.getIntrinsicWidth(), rectF.top + pl.M(3.0f));
                Q03.draw(canvas);
            } else if (nob.c(this.i, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || nob.c(this.i, TL_keyboard.TL_buttonTypeRequestPeer.class)) {
                Drawable Q04 = lvb.Q0("drawableBotInline", hvbVar);
                hg0.t(Q04, (((int) rectF.right) - pl.M(3.0f)) - Q04.getIntrinsicWidth(), rectF.top + pl.M(3.0f));
                Q04.draw(canvas);
            } else if (nob.c(this.i, TL_keyboard.TL_inlineButtonTypeBuy.class) && z2) {
                hg0.t(lvb.w4, (((int) rectF.right) - pl.M(5.0f)) - lvb.w4.getIntrinsicWidth(), rectF.top + pl.M(4.0f));
                lvb.w4.draw(canvas);
            }
            canvas.restore();
            return z4;
        }
        int centerY2 = (int) (rectF.centerY() - (pl.M(20.0f) / 2.0f));
        int i2 = (int) y;
        this.u.setBounds(i2, centerY2, pl.M(20.0f) + i2, pl.M(20.0f) + centerY2);
        this.u.setAlpha(this.m ? 128 : rt7.d4);
        this.u.draw(canvas);
        y += M4;
        this.h.p = Math.max(1.0f, (rectF.width() - pl.M(15.0f)) - M4);
        this.h.f(canvas, y, rectF.centerY(), this.m ? 0.5f : 1.0f);
        canvas.restore();
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl2 = (TL_keyboard.TL_inlineButtonTypeUrl) nob.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (this.j == null) {
        }
        canvas.restore();
        return z4;
    }

    public final float b() {
        if (this.v) {
            float f = this.w;
            if (f != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / pl.r) / 100.0f) + f;
                this.w = min;
                this.w = Utilities.i(min, 1.0f, 0.0f);
                this.a.run();
            }
        }
        return tg4.A(1.0f, this.w, 0.04f, 0.96f);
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
                a10.o(2.0f, this.x);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
    }
}
