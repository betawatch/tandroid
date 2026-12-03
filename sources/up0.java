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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class up0 {
    public final Runnable a;
    public boolean b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public nqb h;
    public TL_keyboard.KeyboardInlineButton i;
    public gr0 j;
    public er0 k;
    public boolean l;
    public boolean m;
    private final Path n = new Path();
    public final Paint o = new Paint(1);
    public final RectF p = new RectF();
    public final float[] q = new float[8];
    public we6 r;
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
    public final boolean a(Canvas canvas, RectF rectF, boolean z, boolean z2, boolean z3, stb stbVar) {
        float b = b();
        canvas.save();
        if (b != 1.0f) {
            canvas.scale(b, b, rectF.centerX(), rectF.centerY());
        }
        float M = pl.M(Math.min(6.75f, mka.T0));
        float[] fArr = this.q;
        Arrays.fill(fArr, M);
        if ((this.g & 9) == 9) {
            float M2 = pl.M(mka.T0);
            fArr[7] = M2;
            fArr[6] = M2;
        }
        if ((this.g & 10) == 10) {
            float M3 = pl.M(mka.T0);
            fArr[5] = M3;
            fArr[4] = M3;
        }
        this.n.rewind();
        this.n.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.n, wtb.U0("paintChatActionBackground", stbVar));
        er0 er0Var = this.k;
        boolean z4 = true;
        int a = er0Var != null ? er0Var.a() : 1;
        if (a != 1) {
            int F = op8.F(a);
            Paint paint = this.o;
            if (F == 1) {
                paint.setColor(wtb.p1(0.7f, wtb.v0(wtb.Ul, stbVar)));
            } else if (F == 2) {
                paint.setColor(wtb.p1(0.7f, wtb.v0(wtb.Wl, stbVar)));
            } else if (F == 3) {
                paint.setColor(wtb.p1(0.7f, wtb.v0(wtb.Vl, stbVar)));
            }
            canvas.drawPath(this.n, paint);
        }
        if ((stbVar != null ? stbVar.h() : wtb.b1()) && (a == 1 || (stbVar != null && stbVar.b()))) {
            canvas.drawPath(this.n, wtb.h2);
        }
        canvas.save();
        canvas.clipPath(this.n);
        we6 we6Var = this.r;
        if (z) {
            if (we6Var == null) {
                we6 we6Var2 = new we6();
                this.r = we6Var2;
                we6Var2.j(5.5f);
                we6 we6Var3 = this.r;
                we6Var3.D = true;
                we6Var3.x.setStrokeWidth(pl.O(1.25f));
            } else if (we6Var.c() || this.r.d()) {
                we6 we6Var4 = this.r;
                we6Var4.b = -1L;
                we6Var4.c = -1L;
            }
        } else if (we6Var != null && !we6Var.d() && !this.r.c()) {
            this.r.a();
        }
        we6 we6Var5 = this.r;
        if (we6Var5 == null || !(z || we6Var5.d())) {
            z4 = false;
        } else {
            RectF rectF2 = this.p;
            rectF2.set(rectF);
            rectF2.inset(pl.O(0.625f), pl.O(0.625f));
            this.r.i(fArr);
            this.r.e(rectF2);
            int p1 = z3 ? wtb.p1(0.125f, wtb.v0(wtb.Ha, stbVar)) : wtb.v0(wtb.ed, stbVar);
            this.r.g(wtb.p1(1.0f, p1), wtb.p1(2.5f, p1), wtb.p1(3.0f, p1), wtb.p1(10.0f, p1));
            this.r.setAlpha(es7.d4);
            this.r.draw(canvas);
        }
        fg0 fg0Var = this.s;
        if (fg0Var != null) {
            fg0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.s.setAlpha(es7.d4);
            this.s.draw(canvas);
        }
        canvas.restore();
        canvas.save();
        float M4 = (this.t == null && this.u == null) ? 0 : pl.M(26.0f);
        float z5 = dq1.z(rectF.width() - (this.h.j() + (this.t != null ? pl.M(4.0f) : 0)), M4, 2.0f, rectF.left);
        if (this.u == null) {
            if (this.t != null) {
                int centerY = (int) (rectF.centerY() - (pl.M(24.0f) / 2.0f));
                int i = (int) z5;
                this.t.setBounds(i, centerY, pl.M(24.0f) + i, pl.M(24.0f) + centerY);
                this.t.setAlpha(this.m ? 128 : es7.d4);
                this.t.draw(canvas);
            }
            this.h.p = Math.max(1.0f, (rectF.width() - pl.M(15.0f)) - M4);
            this.h.f(canvas, z5, rectF.centerY(), this.m ? 0.5f : 1.0f);
            canvas.restore();
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) anb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (this.j == null) {
                if (this.m) {
                    Drawable Q0 = wtb.Q0("drawableBotLock", stbVar);
                    hg0.t(Q0, (((int) rectF.right) - pl.M(3.0f)) - Q0.getIntrinsicWidth(), rectF.top + pl.M(3.0f));
                    Q0.draw(canvas);
                }
            } else if (anb.b(this.i)) {
                Drawable Q02 = wtb.Q0("drawableBotWebView", stbVar);
                hg0.t(Q02, (((int) rectF.right) - pl.M(3.0f)) - Q02.getIntrinsicWidth(), rectF.top + pl.M(3.0f));
                Q02.draw(canvas);
            } else if (tL_inlineButtonTypeUrl != null) {
                Drawable Q03 = da6.q(tL_inlineButtonTypeUrl.url) ? wtb.Q0("drawableBotWebView", stbVar) : this.l ? wtb.Q0("drawable_botInvite", stbVar) : wtb.Q0("drawableBotLink", stbVar);
                hg0.t(Q03, (((int) rectF.right) - pl.M(3.0f)) - Q03.getIntrinsicWidth(), rectF.top + pl.M(3.0f));
                Q03.draw(canvas);
            } else if (anb.c(this.i, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || anb.c(this.i, TL_keyboard.TL_buttonTypeRequestPeer.class)) {
                Drawable Q04 = wtb.Q0("drawableBotInline", stbVar);
                hg0.t(Q04, (((int) rectF.right) - pl.M(3.0f)) - Q04.getIntrinsicWidth(), rectF.top + pl.M(3.0f));
                Q04.draw(canvas);
            } else if (anb.c(this.i, TL_keyboard.TL_inlineButtonTypeBuy.class) && z2) {
                hg0.t(wtb.w4, (((int) rectF.right) - pl.M(5.0f)) - wtb.w4.getIntrinsicWidth(), rectF.top + pl.M(4.0f));
                wtb.w4.draw(canvas);
            }
            canvas.restore();
            return z4;
        }
        int centerY2 = (int) (rectF.centerY() - (pl.M(20.0f) / 2.0f));
        int i2 = (int) z5;
        this.u.setBounds(i2, centerY2, pl.M(20.0f) + i2, pl.M(20.0f) + centerY2);
        this.u.setAlpha(this.m ? 128 : es7.d4);
        this.u.draw(canvas);
        z5 += M4;
        this.h.p = Math.max(1.0f, (rectF.width() - pl.M(15.0f)) - M4);
        this.h.f(canvas, z5, rectF.centerY(), this.m ? 0.5f : 1.0f);
        canvas.restore();
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl2 = (TL_keyboard.TL_inlineButtonTypeUrl) anb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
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
        return en4.z(1.0f, this.w, 0.04f, 0.96f);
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
